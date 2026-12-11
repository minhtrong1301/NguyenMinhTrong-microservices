
import { useEffect, useState } from "react";
import { menuService } from "../../services/menuService";
import { orderService } from "../../services/orderService";
import "../../styles/admin/dashboard.css";

function DashboardPage() {
    const [stats, setStats] = useState({
        menuItems: 0,
        categories: 0,
        orders: 0,
        pendingOrders: 0,
        totalAmount: 0
    });

    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    // Lấy dữ liệu thực tế từ hai Backend Service
    const fetchDashboardData = async () => {
        try {
            setLoading(true);
            setError("");

            const [menuData, categoryData, orderData] = await Promise.all([
                menuService.getAll(),
                menuService.getAllCategories(),
                orderService.getAll()
            ]);

            // Chỉ xử lý dữ liệu dạng danh sách
            const menuItems = Array.isArray(menuData) ? menuData : [];
            const categories = Array.isArray(categoryData) ? categoryData : [];
            const orders = Array.isArray(orderData) ? orderData : [];

            // Không tính giá trị của những đơn hàng đã hủy
            const validOrders = orders.filter(
                (order) => Number(order.status) !== 0
            );

            const totalAmount = validOrders.reduce(
                (total, order) => total + Number(order.totalAmount || 0),
                0
            );

            setStats({
                menuItems: menuItems.length,
                categories: categories.length,
                orders: orders.length,
                pendingOrders: orders.filter(
                    (order) => Number(order.status) === 1
                ).length,
                totalAmount
            });
        } catch (err) {
            console.error("Lỗi tải dữ liệu tổng quan:", err);
            setError("Không thể tải dữ liệu tổng quan. Vui lòng kiểm tra Backend Service.");
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchDashboardData();
    }, []);

    // Định dạng tiền Việt Nam
    const formatCurrency = (amount) => {
        return new Intl.NumberFormat("vi-VN", {
            style: "currency",
            currency: "VND"
        }).format(amount);
    };

    if (loading) {
        return <div className="dashboard-page">Đang tải dữ liệu...</div>;
    }

    if (error) {
        return (
            <div className="dashboard-page">
                <h2>Tổng quan quản trị</h2>
                <p className="dashboard-error">{error}</p>
                <button onClick={fetchDashboardData}>Thử lại</button>
            </div>
        );
    }

    return (
        <div className="dashboard-page">
            <div className="dashboard-heading">
                <div>
                    <h2>Tổng quan quản trị</h2>
                    <p>Chào mừng bạn đến với hệ thống quản lý Cafe.</p>
                </div>

                <button onClick={fetchDashboardData}>
                    Làm mới dữ liệu
                </button>
            </div>

            {/* Các thẻ thống kê */}
            <div className="dashboard-stats">
                <div className="dashboard-card">
                    <h3>Tổng số món ăn</h3>
                    <p>{stats.menuItems}</p>
                </div>

                <div className="dashboard-card">
                    <h3>Tổng số danh mục</h3>
                    <p>{stats.categories}</p>
                </div>

                <div className="dashboard-card">
                    <h3>Tổng số đơn hàng</h3>
                    <p>{stats.orders}</p>
                </div>

                <div className="dashboard-card">
                    <h3>Đơn hàng chờ xử lý</h3>
                    <p>{stats.pendingOrders}</p>
                </div>

                <div className="dashboard-card dashboard-card-wide">
                    <h3>Tổng giá trị đơn hàng (không tính đơn hủy)</h3>
                    <p>{formatCurrency(stats.totalAmount)}</p>
                </div>
            </div>
        </div>
    );
}

export default DashboardPage;
