import "../../styles/client/cart.css";

function Cart({ items, onQuantityChange, onRemove, onCheckout, loading }) {
    // Tính tổng tiền dự kiến
    const totalAmount = items.reduce((total, item) => {
        return total + Number(item.price) * Number(item.quantity);
    }, 0);

    return (
        <div className="cart">
            <h2>Giỏ hàng</h2>

            {items.length === 0 ? (
                <p>Giỏ hàng đang trống.</p>
            ) : (
                <>
                    {/* Danh sách món đã chọn */}
                    {items.map((item) => (
                        <div className="cart-item" key={item.id}>
                            <div>
                                <h4>{item.name}</h4>
                                <p>
                                    {Number(item.price).toLocaleString("vi-VN")} đ
                                </p>
                            </div>

                            {/* Thay đổi số lượng */}
                            <input
                                type="number"
                                min="1"
                                value={item.quantity}
                                onChange={(event) =>
                                    onQuantityChange(
                                        item.id,
                                        Number(event.target.value)
                                    )
                                }
                            />

                            {/* Xóa món khỏi giỏ */}
                            <button onClick={() => onRemove(item.id)}>
                                Xóa
                            </button>
                        </div>
                    ))}

                    {/* Tổng tiền */}
                    <h3>
                        Tổng tiền: {totalAmount.toLocaleString("vi-VN")} đ
                    </h3>

                    {/* Nút đặt hàng */}
                    <button
                        onClick={onCheckout}
                        disabled={loading}
                    >
                        {loading ? "Đang xử lý..." : "Đặt hàng"}
                    </button>
                </>
            )}
        </div>
    );
}

export default Cart;
