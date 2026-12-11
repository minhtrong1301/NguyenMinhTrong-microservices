import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";

import ClientLayout from "../layouts/ClientLayout";
import MenuListPage from "../pages/client/MenuListPage";
import OrderSuccessPage from "../pages/client/OrderSuccessPage";
import AdminLayout from "../layouts/AdminLayout";
import DashboardPage from "../pages/admin/DashboardPage";
// Trang quản lý món ăn trong Admin
import MenuItemsPage from "../pages/admin/MenuItemsPage";
// Trang quản lý danh mục trong Admin
import CategoriesPage from "../pages/admin/CategoriesPage";
// Trang quản lý đơn hàng
import OrdersPage from "../pages/admin/OrdersPage";
function AppRoutes() {
  return (
    <BrowserRouter>
      <Routes>
        {/* Trang quản lý đơn hàng */}
        <Route
          path="/admin/orders"
          element={
            <AdminLayout>
              <OrdersPage />
            </AdminLayout>
          }
        />
        {/* Trang mặc định chuyển đến thực đơn */}
        <Route path="/" element={<Navigate to="/menu" replace />} />

        {/* Trang thực đơn */}
        <Route
          path="/menu"
          element={
            <ClientLayout>
              <MenuListPage />
            </ClientLayout>
          }
        />

        {/* Trang đặt hàng thành công */}
        <Route
          path="/order-success"
          element={
            <ClientLayout>
              <OrderSuccessPage />
            </ClientLayout>
          }
        />

        {/* Đường dẫn không tồn tại */}
        <Route path="*" element={<Navigate to="/menu" replace />} />

        <Route
          path="/admin"
          element={
            <AdminLayout>
              <DashboardPage />
            </AdminLayout>
          }
        />

        {/* Quản lý món ăn */}
        <Route
          path="/admin/menu-items"
          element={
            <AdminLayout>
              <MenuItemsPage />
            </AdminLayout>
          }
        />
        {/* Quản lý danh mục */}
        <Route
          path="/admin/categories"
          element={
            <AdminLayout>
              <CategoriesPage />
            </AdminLayout>
          }
        />
      </Routes>
    </BrowserRouter>
  );
}

export default AppRoutes;
