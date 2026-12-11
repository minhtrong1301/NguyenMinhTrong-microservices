
import { Link, useLocation } from "react-router-dom";
import "../../styles/client/order-success.css";

function OrderSuccessPage() {
    // Nhận thông tin đơn hàng từ trang thực đơn
    const location = useLocation();
    const order = location.state?.order;

    // Định dạng ngày đặt hàng
    const formatDate = (date) => {
        if (!date) return "Không có thông tin";

        return new Date(date).toLocaleString("vi-VN");
    };

    return (
        <div className="order-success-page">
            <div className="order-success-content">
                <div className="success-icon">✓</div>

                <h1>Đặt hàng thành công!</h1>

                <p>Cảm ơn bạn đã đặt hàng tại Cafe Management.</p>

                {order ? (
                    <div className="order-information">
                        <h2>Thông tin đơn hàng</h2>

                        <p>
                            Mã đơn hàng:
                            <strong> #{order.id}</strong>
                        </p>

                        <p>
                            Ngày đặt hàng:
                            <strong> {formatDate(order.orderDate)}</strong>
                        </p>

                        <p>
                            Trạng thái:
                            <strong> Chờ xử lý</strong>
                        </p>

                        <p className="order-total">
                            Tổng tiền:
                            <strong>
                                {" "}
                                {Number(order.totalAmount).toLocaleString("vi-VN")} đ
                            </strong>
                        </p>
                    </div>
                ) : (
                    <p>Đơn hàng của bạn đã được ghi nhận.</p>
                )}

                <Link to="/menu" className="back-to-menu">
                    Quay lại thực đơn
                </Link>
            </div>
        </div>
    );
}

export default OrderSuccessPage;
