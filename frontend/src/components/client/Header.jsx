
function Header() {
    return (
        <header className="header">
            <div className="header-container">
                {/* Tên ứng dụng */}
                <h1 className="header-logo">Cafe Management</h1>

                {/* Thanh điều hướng */}
                <nav className="header-nav">
                    <a href="/">Trang chủ</a>
                    <a href="/menu">Thực đơn</a>
                </nav>
            </div>
        </header>
    );
}

export default Header;
