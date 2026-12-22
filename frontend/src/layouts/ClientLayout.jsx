
import Header from "../components/client/Header";
import Footer from "../components/client/Footer";

function ClientLayout({ children }) {
    return (
        <div className="client-layout">
            {/* Phần đầu trang */}
            <Header />

            {/* Nội dung của từng trang */}
            <main className="client-content">
                {children}
            </main>

            {/* Phần cuối trang */}
            <Footer />
        </div>
    );
}

export default ClientLayout;
