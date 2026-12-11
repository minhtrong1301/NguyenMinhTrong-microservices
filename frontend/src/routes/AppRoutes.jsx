
import {
    BrowserRouter,
    Routes,
    Route,
    Navigate
} from "react-router-dom";

import ClientLayout from "../layouts/ClientLayout";
import MenuListPage from "../pages/client/MenuListPage";
import OrderSuccessPage from "../pages/client/OrderSuccessPage";

function AppRoutes() {
    return (
        <BrowserRouter>
            <Routes>
                {/* Trang mặc định chuyển đến thực đơn */}
                <Route
                    path="/"
                    element={<Navigate to="/menu" replace />}
                />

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
                <Route
                    path="*"
                    element={<Navigate to="/menu" replace />}
                />
            </Routes>
        </BrowserRouter>
    );
}

export default AppRoutes;
