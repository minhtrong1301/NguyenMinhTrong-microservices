import { useEffect, useState } from "react";
import { orderService } from "../../services/orderService";
import "../../styles/admin/orders.css";

function OrdersPage() {
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  // Trạng thái quản lý cửa sổ chi tiết
  const [selectedOrder, setSelectedOrder] = useState(null);
  const [detailLoading, setDetailLoading] = useState(false);

  // Tải danh sách đơn hàng
  const fetchOrders = async () => {
    try {
      setLoading(true);
      setError("");

      const data = await orderService.getAll();
      setOrders(Array.isArray(data) ? data : []);
    } catch (err) {
      console.error("Lỗi tải danh sách đơn hàng:", err);
      setError(
        err.response?.data?.message || "Không thể tải danh sách đơn hàng.",
      );
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchOrders();
  }, []);

  // Lấy chi tiết đơn hàng từ Backend
  const handleViewDetail = async (id) => {
    try {
      setDetailLoading(true);
      setSelectedOrder(null);

      const data = await orderService.getDetail(id);
      setSelectedOrder(data);
    } catch (err) {
      console.error("Lỗi tải chi tiết đơn hàng:", err);
      alert(err.response?.data?.message || "Không thể tải chi tiết đơn hàng.");
    } finally {
      setDetailLoading(false);
    }
  };

  // Chuyển mã trạng thái thành nội dung dễ đọc
  const getStatusLabel = (status) => {
    switch (status) {
      case 0:
        return "Đã hủy";
      case 1:
        return "Chờ xử lý";
      case 2:
        return "Đang chuẩn bị";
      case 3:
        return "Hoàn thành";
      default:
        return "Không xác định";
    }
  };

  // Xử lý trạng thái đơn hàng theo nghiệp vụ
  const handleUpdateStatus = async (order, action) => {
    try {
      let message = "";

      switch (action) {
        case "confirm":
          await orderService.confirm(order.id);
          message = "Xác nhận đơn hàng thành công!";
          break;

        case "complete":
          await orderService.complete(order.id);
          message = "Hoàn thành đơn hàng thành công!";
          break;

        case "cancel":
          if (!window.confirm("Bạn có chắc muốn hủy đơn hàng này?")) {
            return;
          }
          await orderService.cancel(order.id);
          message = "Hủy đơn hàng thành công!";
          break;

        default:
          return;
      }

      alert(message);

      await fetchOrders();

      if (selectedOrder?.id === order.id) {
        const updatedDetail = await orderService.getDetail(order.id);
        setSelectedOrder(updatedDetail);
      }
    } catch (err) {
      console.error("Lỗi cập nhật trạng thái:", err);

      alert(
        err.response?.data?.message ||
          "Không thể cập nhật trạng thái đơn hàng.",
      );
    }
  };

  // Định dạng ngày giờ
  const formatDate = (date) => {
    if (!date) return "—";
    return new Date(date).toLocaleString("vi-VN");
  };

  // Định dạng tiền Việt Nam
  const formatCurrency = (amount) => {
    return Number(amount || 0).toLocaleString("vi-VN") + " đ";
  };

  return (
    <div className="admin-orders">
      <div className="orders-heading">
        <div>
          <h2>Quản lý đơn hàng</h2>
          <p>Danh sách đơn hàng trong hệ thống Cafe.</p>
        </div>

        <button type="button" onClick={fetchOrders} disabled={loading}>
          Làm mới
        </button>
      </div>

      {error && <div className="orders-error">{error}</div>}

      {loading ? (
        <p>Đang tải danh sách đơn hàng...</p>
      ) : (
        <div className="orders-table-wrapper">
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Mã đơn hàng</th>
                <th>Ngày đặt</th>
                <th>Bàn</th>
                <th>Tổng tiền</th>
                <th>Trạng thái</th>
                <th>Thao tác</th>
              </tr>
            </thead>

            <tbody>
              {orders.length > 0 ? (
                orders.map((order) => (
                  <tr key={order.id}>
                    <td>{order.id}</td>
                    <td>{order.orderCode}</td>
                    <td>{formatDate(order.orderDate)}</td>
                    <td>{order.tableNumber || "Mang đi"}</td>
                    <td>{formatCurrency(order.totalAmount)}</td>

                    <td>
                      {/* Hiển thị trạng thái hiện tại */}
                      <span className={`order-status status-${order.status}`}>
                        {getStatusLabel(order.status)}
                      </span>

                      {/* Cho phép Admin thay đổi trạng thái */}

                      <div className="order-actions">
                        {order.status === 1 && (
                          <>
                            <button
                              type="button"
                              onClick={() =>
                                handleUpdateStatus(order, "confirm")
                              }
                            >
                              Xác nhận
                            </button>

                            <button
                              type="button"
                              onClick={() =>
                                handleUpdateStatus(order, "cancel")
                              }
                            >
                              Hủy đơn
                            </button>
                          </>
                        )}

                        {order.status === 2 && (
                          <button
                            type="button"
                            onClick={() =>
                              handleUpdateStatus(order, "complete")
                            }
                          >
                            Hoàn thành
                          </button>
                        )}

                        {(order.status === 0 || order.status === 3) && (
                          <span>Không có thao tác</span>
                        )}
                      </div>
                    </td>

                    <td>
                      <button
                        type="button"
                        className="order-detail-button"
                        onClick={() => handleViewDetail(order.id)}
                      >
                        Xem chi tiết
                      </button>
                    </td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="7" className="orders-empty">
                    Chưa có đơn hàng nào.
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      )}

      {/* Cửa sổ hiển thị chi tiết đơn hàng */}
      {(detailLoading || selectedOrder) && (
        <div className="order-detail-overlay">
          <div className="order-detail-modal">
            <div className="order-detail-header">
              <h3>Chi tiết đơn hàng</h3>
              <button type="button" onClick={() => setSelectedOrder(null)}>
                Đóng
              </button>
            </div>

            {detailLoading ? (
              <p>Đang tải chi tiết...</p>
            ) : (
              selectedOrder && (
                <>
                  <div className="order-detail-information">
                    <p>
                      Mã đơn hàng:
                      <strong>{selectedOrder.orderCode}</strong>
                    </p>
                    <p>
                      Ngày đặt:
                      <strong>{formatDate(selectedOrder.orderDate)}</strong>
                    </p>
                    <p>
                      Bàn:
                      <strong>{selectedOrder.tableNumber || "Mang đi"}</strong>
                    </p>
                    <p>
                      Trạng thái:
                      <strong>{getStatusLabel(selectedOrder.status)}</strong>
                    </p>
                  </div>

                  <h4>Danh sách món ăn</h4>

                  <div className="order-detail-table-wrapper">
                    <table>
                      <thead>
                        <tr>
                          <th>Tên món</th>
                          <th>Số lượng</th>
                          <th>Đơn giá</th>
                          <th>Thành tiền</th>
                        </tr>
                      </thead>

                      <tbody>
                        {selectedOrder.items?.length > 0 ? (
                          selectedOrder.items.map((item) => (
                            <tr key={item.id}>
                              <td>{item.menuItemName}</td>
                              <td>{item.quantity}</td>
                              <td>{formatCurrency(item.price)}</td>
                              <td>{formatCurrency(item.subtotal)}</td>
                            </tr>
                          ))
                        ) : (
                          <tr>
                            <td colSpan="4">
                              Đơn hàng chưa có chi tiết món ăn.
                            </td>
                          </tr>
                        )}
                      </tbody>
                    </table>
                  </div>

                  <div className="order-detail-total">
                    Tổng tiền: {formatCurrency(selectedOrder.totalAmount)}
                  </div>
                </>
              )
            )}
          </div>
        </div>
      )}
    </div>
  );
}

export default OrdersPage;
