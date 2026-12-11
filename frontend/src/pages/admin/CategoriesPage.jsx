
import { useEffect, useState } from "react";
import { menuService } from "../../services/menuService";

// CSS giao diện quản lý danh mục
import "../../styles/admin/categories.css";

function CategoriesPage() {
    // Danh sách danh mục lấy từ Backend
    const [categories, setCategories] = useState([]);

    // Trạng thái tải và lưu dữ liệu
    const [loading, setLoading] = useState(true);
    const [submitting, setSubmitting] = useState(false);

    // Quản lý thông báo lỗi
    const [error, setError] = useState("");

    // Điều khiển form thêm và sửa
    const [showForm, setShowForm] = useState(false);
    const [editingId, setEditingId] = useState(null);

    // Dữ liệu nhập trong form
    const [formData, setFormData] = useState({
        name: "",
        description: ""
    });

    // Tải danh sách danh mục từ Menu Service
    const fetchCategories = async () => {
        try {
            setLoading(true);
            setError("");

            const data = await menuService.getAllCategories();

            setCategories(Array.isArray(data) ? data : []);
        } catch (err) {
            console.error("Lỗi tải danh mục:", err);

            setError(
                err.response?.data?.message ||
                "Không thể tải danh sách danh mục."
            );
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchCategories();
    }, []);

    // Cập nhật dữ liệu khi nhập form
    const handleChange = (event) => {
        const { name, value } = event.target;

        setFormData((previous) => ({
            ...previous,
            [name]: value
        }));
    };

    // Mở form chỉnh sửa và điền dữ liệu cũ
    const handleEdit = (category) => {
        setEditingId(category.id);

        setFormData({
            name: category.name || "",
            description: category.description || ""
        });

        setShowForm(true);
        setError("");

        window.scrollTo({
            top: 0,
            behavior: "smooth"
        });
    };

    // Thêm mới hoặc cập nhật danh mục
    const handleSubmit = async (event) => {
        event.preventDefault();

        try {
            setSubmitting(true);
            setError("");

            const requestData = {
                name: formData.name.trim(),
                description: formData.description.trim()
            };

            // Kiểm tra chế độ thêm mới hay chỉnh sửa
            if (editingId !== null) {
                await menuService.updateCategory(editingId, requestData);
                alert("Cập nhật danh mục thành công!");
            } else {
                await menuService.createCategory(requestData);
                alert("Thêm danh mục thành công!");
            }

            // Đóng form và xóa dữ liệu cũ
            setShowForm(false);
            setEditingId(null);

            setFormData({
                name: "",
                description: ""
            });

            await fetchCategories();
        } catch (err) {
            console.error("Lỗi lưu danh mục:", err);

            setError(
                err.response?.data?.message ||
                err.response?.data?.error ||
                "Không thể lưu danh mục."
            );
        } finally {
            setSubmitting(false);
        }
    };

    // Xóa danh mục sau khi người dùng xác nhận
    const handleDelete = async (id, name) => {
        const confirmed = window.confirm(
            `Bạn có chắc chắn muốn xóa danh mục "${name}" không?`
        );

        if (!confirmed) {
            return;
        }

        try {
            setError("");

            await menuService.deleteCategory(id);

            alert("Xóa danh mục thành công!");

            await fetchCategories();
        } catch (err) {
            console.error("Lỗi xóa danh mục:", err);

            setError(
                err.response?.data?.message ||
                err.response?.data?.error ||
                "Không thể xóa danh mục. Có thể danh mục đang được sử dụng."
            );
        }
    };

    return (
        <div className="admin-categories">
            <h2>Quản lý danh mục</h2>
            <p>Quản lý các danh mục món ăn trong hệ thống.</p>

            {/* Nút mở hoặc đóng form */}
            <button
                type="button"
                className="category-add-button"
                onClick={() => {
                    setError("");

                    if (showForm) {
                        setShowForm(false);
                        setEditingId(null);
                        setFormData({ name: "", description: "" });
                    } else {
                        setShowForm(true);
                    }
                }}
            >
                {showForm ? "Đóng biểu mẫu" : "+ Thêm danh mục"}
            </button>

            {/* Form thêm hoặc sửa danh mục */}
            {showForm && (
                <form onSubmit={handleSubmit}>
                    <h3>
                        {editingId !== null
                            ? "Cập nhật danh mục"
                            : "Thêm danh mục mới"}
                    </h3>

                    <div>
                        <label>Tên danh mục</label>
                        <input
                            type="text"
                            name="name"
                            value={formData.name}
                            onChange={handleChange}
                            maxLength="100"
                            required
                        />
                    </div>

                    <div>
                        <label>Mô tả</label>
                        <textarea
                            name="description"
                            value={formData.description}
                            onChange={handleChange}
                            maxLength="500"
                        />
                    </div>

                    <button type="submit" disabled={submitting}>
                        {submitting
                            ? "Đang lưu..."
                            : editingId !== null
                                ? "Cập nhật danh mục"
                                : "Thêm danh mục"}
                    </button>
                </form>
            )}

            {/* Hiển thị lỗi từ Backend */}
            {error && <p className="category-error">{error}</p>}

            {/* Bảng danh sách danh mục */}
            {loading ? (
                <p>Đang tải danh sách danh mục...</p>
            ) : (
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Tên danh mục</th>
                            <th>Mô tả</th>
                            <th>Thao tác</th>
                        </tr>
                    </thead>

                    <tbody>
                        {categories.length > 0 ? (
                            categories.map((category) => (
                                <tr key={category.id}>
                                    <td>{category.id}</td>
                                    <td>{category.name}</td>
                                    <td>
                                        {category.description || "Không có mô tả"}
                                    </td>
                                    <td>
                                        {/* Nút chỉnh sửa danh mục */}
                                        <button
                                            type="button"
                                            onClick={() => handleEdit(category)}
                                        >
                                            Sửa
                                        </button>

                                        {/* Nút xóa danh mục */}
                                        <button
                                            type="button"
                                            onClick={() =>
                                                handleDelete(category.id, category.name)
                                            }
                                        >
                                            Xóa
                                        </button>
                                    </td>
                                </tr>
                            ))
                        ) : (
                            <tr>
                                <td colSpan="4">
                                    Chưa có danh mục nào.
                                </td>
                            </tr>
                        )}
                    </tbody>
                </table>
            )}
        </div>
    );
}

export default CategoriesPage;
