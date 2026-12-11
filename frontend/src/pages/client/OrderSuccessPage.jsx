
import { Link, useLocation } from "react-router-dom";

function OrderSuccessPage() {
    // Nhận thông tin đơn hàng được truyền từ trang thực đơn
    const location = useLocation();
    const order = location.state?.order;

    return (
        <div className="order-success-page">
            <h1>Đặt hàng thành công!</h1>

            <p>Cảm ơn bạn đã đặt hàng tại Cafe Management.</p>

            {order ? (
                <div className="order-information">
                    <p>
                        Mã đơn hàng: <strong>{order.id}</strong>
                    </p>

                    <p>
                        Tổng tiền:{" "}
                        <strong>
                            {Number(order.totalAmount).toLocaleString("vi-VN")} đ
                        </strong>
                    </p>
                </div>
            ) : (
                <p>Đơn hàng của bạn đã được ghi nhận.</p>
            )}

            <Link to="/menu">
                Quay lại thực đơn
            </Link>
        </div>
    );
}

export default OrderSuccessPage;
