import "../../styles/client/menu-item-card.css";

function MenuItemCard({ item, onAddToCart }) {
    return (
        <div className="menu-item-card">
            {/* Tên món ăn */}
            <h3>{item.name}</h3>

            {/* Mô tả món ăn */}
            <p>{item.description}</p>

            {/* Giá món ăn */}
            <p className="menu-item-price">
                {Number(item.price).toLocaleString("vi-VN")} đ
            </p>

            {/* Nút thêm món vào giỏ hàng */}
            <button onClick={() => onAddToCart(item)}>
                Thêm vào giỏ
            </button>
        </div>
    );
}

export default MenuItemCard;
