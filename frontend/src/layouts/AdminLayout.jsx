
import { useNavigate, useLocation } from "react-router-dom";
import { useAuth } from "../context/AuthContext";
import AdminSidebar from "../components/admin/AdminSidebar";
import AdminHeader from "../components/admin/AdminHeader";
import "../styles/admin/layout.css";

const menuItems = [
    {
        path: "/admin",
        label: "Tổng quan",
        end: true,
    },
    {
        path: "/admin/menu-items",
        label: "Quản lý món ăn",
    },
    {
        path: "/admin/categories",
        label: "Quản lý danh mục",
    },
    {
        path: "/admin/orders",
        label: "Quản lý đơn hàng",
    },
];

function AdminLayout({ children }) {
    const { logout } = useAuth();
    const navigate = useNavigate();
    const location = useLocation();

    const currentPage =
        menuItems.find((item) =>
            item.end
                ? location.pathname === item.path
                : location.pathname.startsWith(item.path)
        )?.label || "Quản trị";

    const handleLogout = () => {
        const confirmed = window.confirm(
            "Bạn có chắc chắn muốn đăng xuất?"
        );

        if (confirmed) {
            logout();
            navigate("/admin/login", { replace: true });
        }
    };

    return (
        <div className="admin-layout">
            <AdminSidebar />

            <div className="admin-main">
                <AdminHeader
                    currentPage={currentPage}
                    onLogout={handleLogout}
                />

                <main className="admin-content">
                    {children}
                </main>
            </div>
        </div>
    );
}

export default AdminLayout;
