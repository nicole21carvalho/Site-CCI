import { Routes, Route } from 'react-router-dom';
import LoginPage from './pages/LoginPage';
import PaginaRegistro from './pages/PaginaRegistro';
import DashboardPage from './pages/DashboardPage';
import PaginaTransacoes from './pages/PaginaTransacoes';
import PaginaRelatorios from './pages/PaginaRelatorios';
import RotaProtegida from './components/RotaProtegida';
import './index.css';

function App() {
  return (
    <div className="App" style={{ minHeight: '100vh', background: '#f5f5f5' }}>
      <h1 style={{ padding: '20px', color: '#333' }}>Sistema Financeiro - Teste</h1>
      <Routes>
        <Route path="/" element={<LoginPage />} />
        <Route path="/registro" element={<PaginaRegistro />} />
        
        <Route 
          path="/dashboard" 
          element={<RotaProtegida elemento={<DashboardPage />} />} 
        />
        
        <Route 
          path="/transacoes" 
          element={<RotaProtegida elemento={<PaginaTransacoes />} />} 
        />
        
        <Route 
          path="/relatorios" 
          element={<RotaProtegida elemento={<PaginaRelatorios />} />} 
        />
        
        <Route path="*" element={<h1 style={{ padding: '20px' }}>404 | Não Encontrado</h1>} />
      </Routes>
    </div>
  );
}

export default App;