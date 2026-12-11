
function AdminLayout({ children }) {
    return (
        <div className="admin-layout">
            {/* Thanh điều hướng quản trị */}
            <header className="admin-header">
                <h1>Cafe Management - Admin</h1>

                <nav>
                    <a href="/admin">Tổng quan</a>
                    <a href="/admin/menu-items">Quản lý món ăn</a>
                    <a href="/admin/categories">Quản lý danh mục</a>
                    <a href="/admin/orders">Quản lý đơn hàng</a>
                </nav>
            </header>

            {/* Nội dung trang quản trị */}
            <main className="admin-content">
                {children}
            </main>
        </div>
    );
}

export default AdminLayout;
