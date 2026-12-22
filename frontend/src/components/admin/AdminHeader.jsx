
import { LogOut } from "lucide-react";
import { useAuth } from "../../context/AuthContext";
import "../../styles/admin/header.css";
function AdminHeader({ currentPage, onLogout }) {
    const { user } = useAuth();

    return (
        <header className="admin-topbar">
            <div className="admin-topbar-title">
                <span>TRANG QUẢN TRỊ</span>
                <h1>{currentPage}</h1>
            </div>

            <div className="admin-topbar-account">
                <div className="admin-avatar">
                    {user?.username?.charAt(0).toUpperCase() || "A"}
                </div>

                <div className="admin-account-info">
                    <strong>{user?.username || "Admin"}</strong>
                    <span>Quản trị viên</span>
                </div>

                <button
                    type="button"
                    className="admin-logout-btn"
                    onClick={onLogout}
                    title="Đăng xuất"
                >
                    <LogOut size={16} />
                    <span>Đăng xuất</span>
                </button>
            </div>
        </header>
    );
}

export default AdminHeader;
