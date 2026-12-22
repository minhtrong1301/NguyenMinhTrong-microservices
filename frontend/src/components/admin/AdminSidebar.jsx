
import { NavLink } from "react-router-dom";
import {
    LayoutDashboard,
    Coffee,
    FolderOpen,
    ShoppingBag,
} from "lucide-react";
import "../../styles/admin/sidebar.css";
const menuItems = [
    {
        path: "/admin",
        label: "Tổng quan",
        icon: LayoutDashboard,
        end: true,
    },
    {
        path: "/admin/menu-items",
        label: "Quản lý món ăn",
        icon: Coffee,
    },
    {
        path: "/admin/categories",
        label: "Quản lý danh mục",
        icon: FolderOpen,
    },
    {
        path: "/admin/orders",
        label: "Quản lý đơn hàng",
        icon: ShoppingBag,
    },
];

function AdminSidebar() {
    return (
        <aside className="admin-sidebar">
            <div className="admin-sidebar-brand">
                <div className="admin-logo">
                    <Coffee size={24} strokeWidth={2.2} />
                </div>

                <div className="admin-brand-text">
                    <h2>Cafe House</h2>
                    <span>MANAGEMENT SYSTEM</span>
                </div>
            </div>

            <div className="admin-sidebar-section">
                <span className="admin-sidebar-label">
                    MENU QUẢN LÝ
                </span>

                <nav className="admin-sidebar-nav">
                    {menuItems.map((item) => {
                        const Icon = item.icon;

                        return (
                            <NavLink
                                key={item.path}
                                to={item.path}
                                end={item.end}
                                className={({ isActive }) =>
                                    `admin-nav-item ${
                                        isActive ? "active" : ""
                                    }`
                                }
                            >
                                <span className="admin-nav-icon">
                                    <Icon size={19} strokeWidth={2} />
                                </span>

                                <span>{item.label}</span>
                            </NavLink>
                        );
                    })}
                </nav>
            </div>

            <div className="admin-sidebar-bottom">
                <div className="admin-sidebar-note">
                    <span className="admin-status-dot"></span>
                    Hệ thống quản lý Cafe
                </div>

                <span className="admin-version">
                    Cafe Management v1.0
                </span>
            </div>
        </aside>
    );
}

export default AdminSidebar;
