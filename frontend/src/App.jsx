import { Routes, Route } from "react-router-dom";
import Header from "./components/common/Header";
import Footer from "./components/common/Footer";
import Warehouses from "./pages/Warehouses";
import WarehouseDetail from "./pages/WarehouseDetail";
import SectionDetail from "./pages/SectionDetail";
import Items from "./pages/Items";
import Inventory from "./pages/Inventory";
import "./App.css";
import "./styles/styles.css";

function App() {
  return (
    <div className="App">
      <Header />
      <main className="main-content">
        <Routes>
          <Route path="/warehouses" element={<Warehouses />} />
          <Route path="/warehouses/:id" element={<WarehouseDetail />} />
          <Route
            path="/warehouses/:warehouseId/sections/:sectionNumber"
            element={<SectionDetail />}
          />
          <Route path="/items" element={<Items />} />
          <Route path="/inventory" element={<Inventory />} />
        </Routes>
      </main>
      <Footer />
    </div>
  );
}

export default App;
