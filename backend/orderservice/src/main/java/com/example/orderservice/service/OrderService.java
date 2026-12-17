
package com.example.orderservice.service;

import com.example.orderservice.dto.OrderRequest;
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

        // Tao don hang
        public OrderResponse createOrder(OrderRequest request) {

                Order order = new Order();

                order.setOrderCode(request.orderCode());
                order.setTotalAmount(request.totalAmount());
                order.setStatus(request.status());

                // Tu dong lay thoi gian tao don
                order.setOrderDate(LocalDateTime.now());

                // Gan ban cho don hang neu co tableId
                if (request.tableId() != null) {

                        CafeTable cafeTable = cafeTableRepository
                                        .findById(request.tableId())
                                        .orElseThrow(() -> new ResourceNotFoundException(
                                                        "Khong tim thay ban co ID: " + request.tableId()));

                        order.setCafeTable(cafeTable);
                }

                Order savedOrder = orderRepository.save(order);

                return convertToResponse(savedOrder);
        }

        // Cap nhat don hang
        public OrderResponse updateOrder(Long id, OrderRequest request) {

                Order order = orderRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Khong tim thay don hang co ID: " + id));

                order.setOrderCode(request.orderCode());
                order.setTotalAmount(request.totalAmount());
                order.setStatus(request.status());

                // Cap nhat ban cho don hang
                if (request.tableId() != null) {

                        CafeTable cafeTable = cafeTableRepository
                                        .findById(request.tableId())
                                        .orElseThrow(() -> new ResourceNotFoundException(
                                                        "Khong tim thay ban co ID: " + request.tableId()));

                        order.setCafeTable(cafeTable);

                } else {
                        order.setCafeTable(null);
                }

                Order updatedOrder = orderRepository.save(order);

                return convertToResponse(updatedOrder);
        }

        // Xoa don hang
        public void deleteOrder(Long id) {

                Order order = orderRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Khong tim thay don hang co ID: " + id));

                orderRepository.delete(order);
        }

        // Lay thong tin mon an tu Menu Service
        public MenuItemResponse getMenuItem(Long menuItemId) {
                return menuClient.getMenuItem(menuItemId);
        }

        // Tao don hang tu danh sach mon an trong Menu Service
        @Transactional
        public CreateOrderResponse createOrderFromMenu(CreateOrderRequest request) {

                // Tao don hang moi
                Order order = new Order();

                // Tu dong sinh ma don hang
                order.setOrderCode("ORD-" + UUID.randomUUID().toString().substring(0, 8));

                // Trang thai ban dau: Cho xu ly
                order.setStatus(1);

                // Thoi gian tao don
                order.setOrderDate(LocalDateTime.now());

                // Gan ban cho don hang neu co tableId
                if (request.tableId() != null) {

                        CafeTable cafeTable = cafeTableRepository
                                        .findById(request.tableId())
                                        .orElseThrow(() -> new ResourceNotFoundException(
                                                        "Khong tim thay ban co ID: " + request.tableId()));

                        order.setCafeTable(cafeTable);
                }

                // Khoi tao tong tien ban dau bang 0
                BigDecimal totalAmount = BigDecimal.ZERO;

                // Luu don hang truoc de co ID
                order.setTotalAmount(totalAmount);
                Order savedOrder = orderRepository.save(order);

                // Duyet danh sach mon an
                for (OrderItemRequest itemRequest : request.items()) {

                        // Goi Menu Service lay thong tin mon an
                        MenuItemResponse menuItem = menuClient.getMenuItem(itemRequest.menuItemId());

                        // Tinh thanh tien cua mon an
                        BigDecimal subtotal = menuItem.price()
                                        .multiply(BigDecimal.valueOf(itemRequest.quantity()));

                        // Cong vao tong tien don hang
                        totalAmount = totalAmount.add(subtotal);

                        // Tao chi tiet don hang
                        OrderItem orderItem = new OrderItem();

                        orderItem.setMenuItemId(menuItem.id());
                        orderItem.setMenuItemName(menuItem.name());
                        orderItem.setQuantity(itemRequest.quantity());
                        orderItem.setPrice(menuItem.price());
                        orderItem.setSubtotal(subtotal);
                        orderItem.setOrder(savedOrder);

                        // Luu chi tiet don hang
                        orderItemRepository.save(orderItem);
                }

                // Cap nhat tong tien don hang
                savedOrder.setTotalAmount(totalAmount);
                orderRepository.save(savedOrder);

                // Tra ket qua tao don hang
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
