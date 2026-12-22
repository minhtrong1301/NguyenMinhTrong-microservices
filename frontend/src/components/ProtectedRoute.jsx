
import { Navigate, Outlet } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

function ProtectedRoute() {
  const { isAuthenticated, user } = useAuth();

  // Chưa đăng nhập thì chuyển về trang đăng nhập
  if (!isAuthenticated) {
    return <Navigate to="/admin/login" replace />;
  }

  // Không có quyền Admin thì chuyển về trang thực đơn
  if (user?.role !== "ADMIN") {
    return <Navigate to="/menu" replace />;
  }

  return <Outlet />;
}

export default ProtectedRoute;
