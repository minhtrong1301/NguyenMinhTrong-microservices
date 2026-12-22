
package com.example.orderservice.service;

import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.entity.CafeTable;
import com.example.orderservice.entity.Order;
import com.example.orderservice.exception.ResourceNotFoundException;
import com.example.orderservice.repository.CafeTableRepository;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.client.MenuClient;
import com.example.orderservice.dto.MenuItemResponse;
import com.example.orderservice.dto.OrderItemRequest;
import com.example.orderservice.dto.CreateOrderRequest;
import com.example.orderservice.dto.CreateOrderResponse;
import com.example.orderservice.entity.OrderItem;
import com.example.orderservice.repository.OrderItemRepository;
import com.example.orderservice.dto.OrderConfirmedMessage;
import com.example.orderservice.producer.OrderPreparationCompletedProducer;
import com.example.orderservice.producer.OrderProducer;
import com.example.orderservice.dto.OrderCancelledMessage;
import com.example.orderservice.producer.OrderCancelledProducer;
import com.example.orderservice.dto.UpdateOrderRequest;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.stereotype.Service;
import com.example.orderservice.dto.OrderDetailResponse;
import com.example.orderservice.dto.OrderItemResponse;
import com.example.orderservice.dto.OrderPreparationCompletedMessage;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

        private final OrderRepository orderRepository;
        private final OrderItemRepository orderItemRepository;
        private final CafeTableRepository cafeTableRepository;
        private final MenuClient menuClient;
        private final OrderProducer orderProducer;
        private final OrderPreparationCompletedProducer preparationCompletedProducer;
        private final OrderCancelledProducer orderCancelledProducer;

        public OrderService(
                        OrderRepository orderRepository,
                        OrderItemRepository orderItemRepository,
                        CafeTableRepository cafeTableRepository,
                        MenuClient menuClient,
                        OrderProducer orderProducer,
                        OrderPreparationCompletedProducer preparationCompletedProducer,
                        OrderCancelledProducer orderCancelledProducer) {

                this.orderRepository = orderRepository;
                this.orderItemRepository = orderItemRepository;
                this.cafeTableRepository = cafeTableRepository;
                this.menuClient = menuClient;
                this.orderProducer = orderProducer;
                this.preparationCompletedProducer = preparationCompletedProducer;
                this.orderCancelledProducer = orderCancelledProducer;
        }

        // Chuyen Entity sang Response DTO
        private OrderResponse convertToResponse(Order order) {

                Long tableId = null;
                String tableNumber = null;

                if (order.getCafeTable() != null) {
                        tableId = order.getCafeTable().getId();
                        tableNumber = order.getCafeTable().getTableNumber();
                }

                return new OrderResponse(
                                order.getId(),
                                order.getOrderCode(),
                                order.getTotalAmount(),
                                order.getStatus(),
                                order.getOrderDate(),
                                tableId,
                                tableNumber);
        }

        // Lay danh sach don hang
        public List<OrderResponse> getAllOrders() {
                return orderRepository.findAll()
                                .stream()
                                .map(this::convertToResponse)
                                .toList();
        }

        // Lay don hang theo ID
        public OrderResponse getOrderById(Long id) {

                Order order = orderRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Khong tim thay don hang co ID: " + id));

                return convertToResponse(order);
        }

        // Lấy thông tin chi tiết đơn hàng kèm danh sách món ăn
        public OrderDetailResponse getOrderDetail(Long id) {

                // Tìm đơn hàng theo ID
                Order order = orderRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Khong tim thay don hang co ID: " + id));

                // Lấy danh sách món ăn thuộc đơn hàng
                List<OrderItemResponse> items = orderItemRepository
                                .findByOrder_Id(id)
                                .stream()
                                .map(item -> new OrderItemResponse(
                                                item.getId(),
                                                item.getMenuItemId(),
                                                item.getMenuItemName(),
                                                item.getQuantity(),
                                                item.getPrice(),
                                                item.getSubtotal()))
                                .toList();

                // Lấy thông tin bàn nếu đơn hàng có bàn
                Long tableId = null;
                String tableNumber = null;

                if (order.getCafeTable() != null) {
                        tableId = order.getCafeTable().getId();
                        tableNumber = order.getCafeTable().getTableNumber();
                }

                // Trả về thông tin đơn hàng và danh sách món ăn
                return new OrderDetailResponse(
                                order.getId(),
                                order.getOrderCode(),
                                order.getTotalAmount(),
                                order.getStatus(),
                                order.getOrderDate(),
                                tableId,
                                tableNumber,
                                items);
        }

        // // Tao don hang
        // public OrderResponse createOrder(OrderRequest request) {

        // Order order = new Order();

        // order.setOrderCode(request.orderCode());
        // order.setTotalAmount(request.totalAmount());
        // order.setStatus(request.status());

        // // Tu dong lay thoi gian tao don
        // order.setOrderDate(LocalDateTime.now());

        // // Gan ban cho don hang neu co tableId
        // if (request.tableId() != null) {

        // CafeTable cafeTable = cafeTableRepository
        // .findById(request.tableId())
        // .orElseThrow(() -> new ResourceNotFoundException(
        // "Khong tim thay ban co ID: " + request.tableId()));

        // order.setCafeTable(cafeTable);
        // }

        // Order savedOrder = orderRepository.save(order);

        // return convertToResponse(savedOrder);
        // }

        // Cap nhat don hang

        @Transactional
        public OrderResponse updateOrder(Long id, UpdateOrderRequest request) {

                // Tim don hang
                Order order = orderRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Khong tim thay don hang co ID: " + id));

                // Chi cho phep cap nhat don hang dang cho xu ly
                if (order.getStatus() == null || order.getStatus() != 1) {
                        throw new ResponseStatusException(
                                        HttpStatus.CONFLICT,
                                        "Chi co the cap nhat don hang dang cho xu ly");
                }

                // Kiem tra danh sach mon an
                if (request == null || request.items() == null || request.items().isEmpty()) {
                        throw new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "Don hang phai co it nhat mot mon an");
                }

                BigDecimal totalAmount = BigDecimal.ZERO;
                List<OrderItem> newOrderItems = new java.util.ArrayList<>();

                // Lay thong tin tung mon tu Menu Service
                for (OrderItemRequest itemRequest : request.items()) {

                        if (itemRequest == null
                                        || itemRequest.menuItemId() == null
                                        || itemRequest.menuItemId() <= 0
                                        || itemRequest.quantity() == null
                                        || itemRequest.quantity() <= 0) {

                                throw new ResponseStatusException(
                                                HttpStatus.BAD_REQUEST,
                                                "Thong tin mon an hoac so luong khong hop le");
                        }

                        MenuItemResponse menuItem = menuClient.getMenuItem(
                                        itemRequest.menuItemId());

                        if (menuItem.id() == null
                                        || menuItem.name() == null
                                        || menuItem.price() == null
                                        || menuItem.price().compareTo(BigDecimal.ZERO) <= 0) {

                                throw new ResponseStatusException(
                                                HttpStatus.BAD_GATEWAY,
                                                "Thong tin mon an tu Menu Service khong hop le");
                        }

                        if (menuItem.status() == null || menuItem.status() != 1) {
                                throw new ResponseStatusException(
                                                HttpStatus.CONFLICT,
                                                "Mon an hien khong kinh doanh: " + menuItem.name());
                        }

                        // Tinh thanh tien
                        BigDecimal subtotal = menuItem.price()
                                        .multiply(BigDecimal.valueOf(itemRequest.quantity()));

                        totalAmount = totalAmount.add(subtotal);

                        // Tao chi tiet mon moi
                        OrderItem orderItem = new OrderItem();
                        orderItem.setMenuItemId(menuItem.id());
                        orderItem.setMenuItemName(menuItem.name());
                        orderItem.setQuantity(itemRequest.quantity());
                        orderItem.setPrice(menuItem.price());
                        orderItem.setSubtotal(subtotal);

                        newOrderItems.add(orderItem);
                }

                // Kiem tra ban
                CafeTable cafeTable = null;

                if (request.tableId() != null) {
                        cafeTable = cafeTableRepository.findById(request.tableId())
                                        .orElseThrow(() -> new ResourceNotFoundException(
                                                        "Khong tim thay ban co ID: " + request.tableId()));
                }

                // Cap nhat thong tin don hang
                order.setTotalAmount(totalAmount);
                order.setCafeTable(cafeTable);

                orderRepository.save(order);

                // Xoa cac mon cu
                List<OrderItem> oldItems = orderItemRepository.findByOrder_Id(id);
                orderItemRepository.deleteAll(oldItems);

                // Luu danh sach mon moi
                for (OrderItem item : newOrderItems) {
                        item.setOrder(order);
                }

                orderItemRepository.saveAll(newOrderItems);

                return convertToResponse(order);
        }

        // Xoa don hang
        @Transactional
        public void deleteOrder(Long id) {
                Order order = orderRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Khong tim thay don hang co ID: " + id));

                // Chi cho phep xoa don hang dang cho xu ly
                if (order.getStatus() == null || order.getStatus() != 1) {
                        throw new ResponseStatusException(
                                        HttpStatus.CONFLICT,
                                        "Chi co the xoa don hang dang cho xu ly");
                }

                // Tim va xoa cac mon an thuoc don hang
                List<OrderItem> orderItems = orderItemRepository.findByOrder_Id(id);
                orderItemRepository.deleteAll(orderItems);

                // Sau do moi xoa don hang
                orderRepository.delete(order);
        }

        // Lay thong tin mon an tu Menu Service
        public MenuItemResponse getMenuItem(Long menuItemId) {

                if (menuItemId == null || menuItemId <= 0) {
                        throw new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "ID mon an khong hop le");
                }

                return menuClient.getMenuItem(menuItemId);
        }

        // Tao don hang tu danh sach mon an trong Menu Service
        @Transactional
        public CreateOrderResponse createOrderFromMenu(CreateOrderRequest request) {

                // Kiem tra request
                if (request == null || request.items() == null || request.items().isEmpty()) {
                        throw new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "Don hang phai co it nhat mot mon an");
                }

                // Khoi tao tong tien
                BigDecimal totalAmount = BigDecimal.ZERO;

                // Tao danh sach chi tiet don hang
                List<OrderItem> orderItems = new java.util.ArrayList<>();

                // Kiem tra va lay thong tin tung mon tu Menu Service
                for (OrderItemRequest itemRequest : request.items()) {

                        // Kiem tra du lieu mon an
                        if (itemRequest == null
                                        || itemRequest.menuItemId() == null
                                        || itemRequest.menuItemId() <= 0
                                        || itemRequest.quantity() == null
                                        || itemRequest.quantity() <= 0) {

                                throw new ResponseStatusException(
                                                HttpStatus.BAD_REQUEST,
                                                "Thong tin mon an hoac so luong khong hop le");
                        }

                        // Goi Menu Service lay thong tin mon an
                        MenuItemResponse menuItem = menuClient.getMenuItem(
                                        itemRequest.menuItemId());

                        // Kiem tra du lieu tra ve tu Menu Service
                        if (menuItem.id() == null
                                        || menuItem.name() == null
                                        || menuItem.price() == null
                                        || menuItem.price().compareTo(BigDecimal.ZERO) <= 0) {

                                throw new ResponseStatusException(
                                                HttpStatus.BAD_GATEWAY,
                                                "Thong tin mon an tu Menu Service khong hop le");
                        }

                        // Chi cho phep dat mon dang kinh doanh
                        if (menuItem.status() == null || menuItem.status() != 1) {

                                throw new ResponseStatusException(
                                                HttpStatus.CONFLICT,
                                                "Mon an hien khong kinh doanh: " + menuItem.name());
                        }

                        // Tinh thanh tien
                        BigDecimal subtotal = menuItem.price()
                                        .multiply(BigDecimal.valueOf(itemRequest.quantity()));

                        // Cong vao tong tien
                        totalAmount = totalAmount.add(subtotal);

                        // Tao chi tiet mon an
                        OrderItem orderItem = new OrderItem();

                        orderItem.setMenuItemId(menuItem.id());
                        orderItem.setMenuItemName(menuItem.name());
                        orderItem.setQuantity(itemRequest.quantity());
                        orderItem.setPrice(menuItem.price());
                        orderItem.setSubtotal(subtotal);

                        orderItems.add(orderItem);
                }

                // Kiem tra va gan ban neu co tableId
                CafeTable cafeTable = null;

                if (request.tableId() != null) {

                        cafeTable = cafeTableRepository.findById(request.tableId())
                                        .orElseThrow(() -> new ResourceNotFoundException(
                                                        "Khong tim thay ban co ID: " + request.tableId()));
                }

                // Tao don hang moi
                Order order = new Order();

                order.setOrderCode(
                                "ORD-" + UUID.randomUUID().toString().substring(0, 8));

                // Trang thai ban dau: Cho xu ly (1)
                order.setStatus(1);

                order.setOrderDate(LocalDateTime.now());
                order.setTotalAmount(totalAmount);
                order.setCafeTable(cafeTable);

                // Luu don hang
                Order savedOrder = orderRepository.save(order);

                // Luu cac chi tiet don hang
                for (OrderItem orderItem : orderItems) {

                        orderItem.setOrder(savedOrder);

                        orderItemRepository.save(orderItem);
                }

                // Tra ket qua
                return new CreateOrderResponse(
                                savedOrder.getId(),
                                savedOrder.getTotalAmount());
        }

        // Xac nhan don hang va gui Message sang Inventory Service
        @Transactional
        public OrderResponse confirmOrder(Long id) {

                // Tim don hang
                Order order = orderRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Khong tim thay don hang co ID: " + id));

                // Chi cho phep xac nhan don dang cho xu ly
                if (order.getStatus() == null || order.getStatus() != 1) {
                        throw new ResponseStatusException(
                                        HttpStatus.CONFLICT,
                                        "Don hang khong o trang thai cho xu ly");
                }

                // Lay danh sach mon trong don hang
                List<OrderItem> orderItems = orderItemRepository.findByOrder_Id(id);

                if (orderItems.isEmpty()) {
                        throw new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "Don hang chua co mon an");
                }

                // Chuyen danh sach mon thanh DTO de gui RabbitMQ
                List<OrderConfirmedMessage.OrderItemMessage> items = orderItems.stream()
                                .map(item -> new OrderConfirmedMessage.OrderItemMessage(
                                                item.getMenuItemId(),
                                                item.getQuantity()))
                                .toList();

                // Tao Message
                OrderConfirmedMessage message = new OrderConfirmedMessage(
                                order.getId(),
                                order.getOrderCode(),
                                items);

                // Cap nhat trang thai: Cho xu ly (1) -> Dang chuan bi (2)
                order.setStatus(2);

                Order updatedOrder = orderRepository.save(order);

                // Gui Message sang Inventory Service
                orderProducer.sendOrderConfirmed(message);

                return convertToResponse(updatedOrder);
        }

        // Hoan thanh pha che va gui thong bao sang Inventory Service
        @Transactional
        public OrderResponse completeOrder(Long id) {

                Order order = orderRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Khong tim thay don hang co ID: " + id));

                // Chi cho phep hoan thanh don dang chuan bi (status = 2)
                if (order.getStatus() == null || order.getStatus() != 2) {
                        throw new ResponseStatusException(
                                        HttpStatus.CONFLICT,
                                        "Don hang khong o trang thai dang chuan bi");
                }

                // Cap nhat trang thai hoan thanh (status = 3)
                order.setStatus(3);
                Order updatedOrder = orderRepository.save(order);

                // Gui thong bao sang Inventory Service
                OrderPreparationCompletedMessage message = new OrderPreparationCompletedMessage(
                                order.getId(),
                                order.getOrderCode());

                preparationCompletedProducer.sendPreparationCompleted(message);

                return convertToResponse(updatedOrder);
        }

        // Huy don hang va gui thong bao sang Inventory Service
        @Transactional
        public OrderResponse cancelOrder(Long id) {

                // Tim don hang theo ID
                Order order = orderRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Khong tim thay don hang co ID: " + id));

                // Chi cho phep huy don hang dang chuan bi (status = 2)
                if (order.getStatus() == null || order.getStatus() != 2) {
                        throw new ResponseStatusException(
                                        HttpStatus.CONFLICT,
                                        "Chi co the huy don hang dang chuan bi");
                }

                // Cap nhat trang thai: Dang chuan bi (2) -> Da huy (0)
                order.setStatus(0);

                Order cancelledOrder = orderRepository.save(order);

                // Tao Message thong bao huy don hang
                OrderCancelledMessage message = new OrderCancelledMessage(
                                order.getId(),
                                order.getOrderCode());

                // Gui thong bao qua RabbitMQ sang Inventory Service
                orderCancelledProducer.sendOrderCancelled(message);

                return convertToResponse(cancelledOrder);
        }
}
