
import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";

import ClientLayout from "../layouts/ClientLayout";
import MenuListPage from "../pages/client/MenuListPage";
import OrderSuccessPage from "../pages/client/OrderSuccessPage";

import AdminLayout from "../layouts/AdminLayout";
import DashboardPage from "../pages/admin/DashboardPage";
import MenuItemsPage from "../pages/admin/MenuItemsPage";
import CategoriesPage from "../pages/admin/CategoriesPage";
import OrdersPage from "../pages/admin/OrdersPage";
import LoginPage from "../pages/admin/LoginPage";

import ProtectedRoute from "../components/ProtectedRoute";

function AppRoutes() {
  return (
    <BrowserRouter>
      <Routes>
        {/* Trang mặc định */}
        <Route path="/" element={<Navigate to="/menu" replace />} />

        {/* Khu vực Client */}
        <Route
          path="/menu"
          element={
            <ClientLayout>
              <MenuListPage />
            </ClientLayout>
          }
        />

        <Route
          path="/order-success"
          element={
            <ClientLayout>
              <OrderSuccessPage />
            </ClientLayout>
          }
        />

        {/* Trang đăng nhập Admin */}
        <Route path="/admin/login" element={<LoginPage />} />

        {/* Các trang Admin cần đăng nhập */}
        <Route element={<ProtectedRoute />}>
          <Route
            path="/admin"
            element={
              <AdminLayout>
                <DashboardPage />
              </AdminLayout>
            }
          />

          <Route
            path="/admin/orders"
            element={
              <AdminLayout>
                <OrdersPage />
              </AdminLayout>
            }
          />

          <Route
            path="/admin/menu-items"
            element={
              <AdminLayout>
                <MenuItemsPage />
              </AdminLayout>
            }
          />

          <Route
            path="/admin/categories"
            element={
              <AdminLayout>
                <CategoriesPage />
              </AdminLayout>
            }
          />
        </Route>

        {/* Đường dẫn không tồn tại */}
        <Route path="*" element={<Navigate to="/menu" replace />} />
      </Routes>
    </BrowserRouter>
  );
}

export default AppRoutes;
