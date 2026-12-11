import { useEffect, useState } from "react";
import { menuService } from "../../services/menuService";
import "../../styles/admin/menu-items.css";

function MenuItemsPage() {
  // Lưu ID món ăn đang được chỉnh sửa
  const [editingId, setEditingId] = useState(null);

  // Danh sách món ăn và danh mục lấy từ Backend
  const [menuItems, setMenuItems] = useState([]);
  const [categories, setCategories] = useState([]);

  // Trạng thái tải dữ liệu và gửi biểu mẫu
  const [loading, setLoading] = useState(true);
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState("");

  // Điều khiển việc hiển thị form thêm món
  const [showForm, setShowForm] = useState(false);

  // Dữ liệu người dùng nhập vào form
  const [formData, setFormData] = useState({
    name: "",
    description: "",
    price: "",
    status: 1,
    categoryId: "",
  });

  // Tải danh sách món ăn và danh mục
  const fetchData = async () => {
    try {
      setLoading(true);
      setError("");

      const [items, categoryData] = await Promise.all([
        menuService.getAll(),
        menuService.getAllCategories(),
      ]);

      setMenuItems(Array.isArray(items) ? items : []);
      setCategories(Array.isArray(categoryData) ? categoryData : []);
    } catch (err) {
      console.error("Lỗi tải dữ liệu:", err);
      setError(
        err.response?.data?.message || "Không thể tải dữ liệu từ Backend.",
      );
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  // Cập nhật dữ liệu khi người dùng nhập form
  const handleChange = (event) => {
    const { name, value } = event.target;

    setFormData((previous) => ({
      ...previous,
      [name]: value,
    }));
  };

  // Gửi yêu cầu thêm món ăn đến Backend
  const handleCreate = async (event) => {
    event.preventDefault();

    try {
      setSubmitting(true);
      setError("");

      const requestData = {
        name: formData.name.trim(),
        description: formData.description.trim(),
        price: Number(formData.price),
        status: Number(formData.status),
        categoryId: Number(formData.categoryId),
      };

      // Phân biệt thao tác thêm mới và cập nhật món ăn
      if (editingId !== null) {
        await menuService.update(editingId, requestData);
        alert("Cập nhật món ăn thành công!");
      } else {
        await menuService.create(requestData);
        alert("Thêm món ăn thành công!");
      }

      // Đóng form, xóa dữ liệu cũ và tải lại danh sách
      setShowForm(false);
      setEditingId(null);

      // Đưa form về trạng thái ban đầu
      setFormData({
        name: "",
        description: "",
        price: "",
        status: 1,
        categoryId: "",
      });

      await fetchData();
    } catch (err) {
      console.error("Lỗi thêm món ăn:", err);

      const message =
        err.response?.data?.message ||
        err.response?.data?.error ||
        "Không thể thêm món ăn. Vui lòng kiểm tra dữ liệu.";

      setError(message);
    } finally {
      setSubmitting(false);
    }
  };

  // Mở form và đưa thông tin món ăn cần sửa vào các trường
  const handleEdit = (item) => {
    setEditingId(item.id);

    setFormData({
      name: item.name || "",
      description: item.description || "",
      price: item.price ?? "",
      status: item.status,
      categoryId: item.categoryId,
    });

    // Hiển thị form để người dùng chỉnh sửa
    setShowForm(true);
    setError("");

    // Cuộn lên đầu trang để dễ nhìn thấy form
    window.scrollTo({
      top: 0,
      behavior: "smooth",
    });
  };

 // Xóa món ăn theo ID
const handleDelete = async (id, name) => {
    // Xác nhận trước khi xóa để tránh thao tác nhầm
    const confirmed = window.confirm(
        `Bạn có chắc chắn muốn xóa món "${name}" không?`
    );

    if (!confirmed) {
        return;
    }

    try {
        setError("");

        // Gửi yêu cầu xóa món ăn đến Backend
        await menuService.delete(id);

        alert("Xóa món ăn thành công!");

        // Tải lại danh sách sau khi xóa
        await fetchData();
    } catch (err) {
        console.error("Lỗi xóa món ăn:", err);

        setError(
            err.response?.data?.message ||
            err.response?.data?.error ||
            "Không thể xóa món ăn. Vui lòng kiểm tra lại."
        );
    }
};

  return (
    <div className="admin-menu-items">
      <h2>Quản lý món ăn</h2>
      <p>Danh sách các món ăn hiện có trong hệ thống.</p>

      {/* Nút mở form thêm món ăn */}
      <button
        type="button"
        onClick={() => {
          setError("");
          setShowForm(!showForm);
        }}
      >
        {showForm ? "Đóng biểu mẫu" : "+ Thêm món ăn"}
      </button>

      {/* Form thêm món ăn */}
      {showForm && (
        <form onSubmit={handleCreate}>
          {/* Tiêu đề thay đổi theo chế độ thêm hoặc sửa */}
          <h3>{editingId !== null ? "Cập nhật món ăn" : "Thêm món ăn mới"}</h3>
          <div>
            <label>Tên món ăn</label>
            <input
              type="text"
              name="name"
              value={formData.name}
              onChange={handleChange}
              maxLength="150"
              required
            />
          </div>

          <div>
            <label>Mô tả</label>
            <textarea
              name="description"
              value={formData.description}
              onChange={handleChange}
              maxLength="1000"
            />
          </div>

          <div>
            <label>Giá bán</label>
            <input
              type="number"
              name="price"
              value={formData.price}
              onChange={handleChange}
              min="0.01"
              step="0.01"
              required
            />
          </div>

          <div>
            <label>Trạng thái</label>
            <select
              name="status"
              value={formData.status}
              onChange={handleChange}
            >
              <option value={1}>Đang bán</option>
              <option value={0}>Ngừng bán</option>
            </select>
          </div>

          <div>
            <label>Danh mục</label>
            <select
              name="categoryId"
              value={formData.categoryId}
              onChange={handleChange}
              required
            >
              <option value="">-- Chọn danh mục --</option>

              {categories.map((category) => (
                <option key={category.id} value={category.id}>
                  {category.name}
                </option>
              ))}
            </select>
          </div>

          {/* Nút lưu hiển thị đúng theo thao tác hiện tại */}
          <button type="submit" disabled={submitting}>
            {submitting
              ? "Đang lưu..."
              : editingId !== null
                ? "Cập nhật món ăn"
                : "Thêm món ăn"}
          </button>
        </form>
      )}

      {/* Hiển thị thông báo lỗi từ Backend */}
      {error && <p>{error}</p>}

      {/* Hiển thị danh sách món ăn */}
      {loading ? (
        <p>Đang tải danh sách món ăn...</p>
      ) : (
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Tên món</th>
              <th>Mô tả</th>
              <th>Giá</th>
              <th>Trạng thái</th>
              <th>Danh mục</th>
              <th>Thao tác</th>
            </tr>
          </thead>

          <tbody>
            {menuItems.length > 0 ? (
              menuItems.map((item) => (
                <tr key={item.id}>
                  <td>{item.id}</td>
                  <td>{item.name}</td>
                  <td>{item.description || "Không có mô tả"}</td>
                  <td>{Number(item.price).toLocaleString("vi-VN")} đ</td>
                  <td>{item.status === 1 ? "Đang bán" : "Ngừng bán"}</td>
                  <td>{item.categoryName}</td>
                  {/* Nút mở form chỉnh sửa món ăn */}
                 
{/* Các thao tác quản lý món ăn */}
<td>
    {/* Mở form chỉnh sửa món ăn */}
    <button
        type="button"
        onClick={() => handleEdit(item)}
    >
        Sửa
    </button>

    {/* Xóa món ăn sau khi xác nhận */}
    <button
        type="button"
        onClick={() => handleDelete(item.id, item.name)}
    >
        Xóa
    </button>
</td>

                </tr>
              ))
            ) : (
              <tr>
                <td colSpan="7">Chưa có món ăn nào.</td>
              </tr>
            )}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default MenuItemsPage;
