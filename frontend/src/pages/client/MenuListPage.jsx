import { useEffect, useState } from "react";

import { menuService } from "../../services/menuService";
import MenuItemCard from "../../components/client/MenuItemCard";
import Cart from "../../components/client/Cart";
import { orderService } from "../../services/orderService";
import { useNavigate } from "react-router-dom";
import "../../styles/client/menu-list.css";

function MenuListPage() {
  // Danh sách món ăn lấy từ Menu Service
  const [menuItems, setMenuItems] = useState([]);

  // Khôi phục giỏ hàng đã lưu khi khách hàng mở lại trang
  const [cartItems, setCartItems] = useState(() => {
    try {
      const savedCart = localStorage.getItem("cafe_cart");
      return savedCart ? JSON.parse(savedCart) : [];
    } catch {
      return [];
    }
  });
  // Trạng thái tải dữ liệu
  const [loading, setLoading] = useState(false);

  // Thông báo lỗi
  const [error, setError] = useState("");

  // Trạng thái đang gửi đơn hàng
  const [submitting, setSubmitting] = useState(false);

  const navigate = useNavigate();

  // Tự động lưu giỏ hàng mỗi khi danh sách món thay đổi
  useEffect(() => {
    localStorage.setItem("cafe_cart", JSON.stringify(cartItems));
  }, [cartItems]);

  // Lấy danh sách món ăn khi trang được mở
  useEffect(() => {
    const fetchMenuItems = async () => {
      try {
        setLoading(true);
        setError("");

        const data = await menuService.getAll();

        // API hiện tại trả về danh sách món ăn
        setMenuItems(Array.isArray(data) ? data : []);
      } catch (error) {
        console.error("Lỗi lấy danh sách món ăn:", error);
        setError("Không thể tải thực đơn. Vui lòng thử lại.");
      } finally {
        setLoading(false);
      }
    };

    fetchMenuItems();
  }, []);

  // Thêm món ăn vào giỏ hàng
  const handleAddToCart = (item) => {
    setCartItems((previousItems) => {
      const existingItem = previousItems.find(
        (cartItem) => cartItem.id === item.id,
      );

      if (existingItem) {
        return previousItems.map((cartItem) =>
          cartItem.id === item.id
            ? { ...cartItem, quantity: cartItem.quantity + 1 }
            : cartItem,
        );
      }

      return [...previousItems, { ...item, quantity: 1 }];
    });
  };

  // Thay đổi số lượng món ăn
  const handleQuantityChange = (id, quantity) => {
    if (quantity < 1) return;

    setCartItems((previousItems) =>
      previousItems.map((item) =>
        item.id === id ? { ...item, quantity } : item,
      ),
    );
  };

  // Xóa món ăn khỏi giỏ hàng
  const handleRemove = (id) => {
    setCartItems((previousItems) =>
      previousItems.filter((item) => item.id !== id),
    );
  };

  // Gửi đơn hàng đến Order Service
  const handleCheckout = async () => {
    if (cartItems.length === 0) {
      alert("Vui lòng chọn ít nhất một món ăn!");
      return;
    }

    try {
      setSubmitting(true);

      // Chuyển dữ liệu giỏ hàng thành cấu trúc API yêu cầu
      const orderData = {
        items: cartItems.map((item) => ({
          menuItemId: item.id,
          quantity: Number(item.quantity),
        })),
        tableId: null,
      };

      // Gửi yêu cầu đặt món đến API tạo đơn hàng từ thực đơn
      const response = await orderService.createFromMenu(orderData);
      // Xóa giỏ hàng cả trong giao diện và trình duyệt sau khi đặt thành công
      setCartItems([]);
      localStorage.removeItem("cafe_cart");

      // Chuyển sang trang thông báo đặt hàng thành công
      navigate("/order-success", {
        state: {
          order: response,
        },
      });
    } catch (error) {
      console.error("Lỗi đặt hàng:", error);

      alert(
        error.response?.data?.message || "Đặt hàng thất bại. Vui lòng thử lại!",
      );
    } finally {
      setSubmitting(false);
    }
  };

  // Hiển thị giao diện
  return (
    <div className="menu-page">
      <h1>Thực đơn quán cà phê</h1>

      {/* Danh sách món ăn */}
      <section className="menu-list">
        <h2>Danh sách món</h2>

        {loading && <p>Đang tải thực đơn...</p>}

        {error && <p>{error}</p>}

        {!loading && !error && (
          <div className="menu-grid">
            {menuItems.length > 0 ? (
              menuItems.map((item) => (
                <MenuItemCard
                  key={item.id}
                  item={item}
                  onAddToCart={handleAddToCart}
                />
              ))
            ) : (
              <p>Chưa có món ăn nào.</p>
            )}
          </div>
        )}
      </section>

      {/* Giỏ hàng */}
      <section className="cart-section">
        <Cart
          items={cartItems}
          onQuantityChange={handleQuantityChange}
          onRemove={handleRemove}
          onCheckout={handleCheckout}
          loading={submitting}
        />
      </section>
    </div>
  );
}

export default MenuListPage;
