import React from 'react';
import ReactDOM from 'react-dom/client';
import App from './App';
import './index.css';
import { HashRouter } from 'react-router-dom';
import { ProvedorAutenticacao } from './contexts/AuthContext';

const root = document.getElementById('root');

if (!root) {
  throw new Error('Root element not found');
}

try {
  ReactDOM.createRoot(root).render(
    <React.StrictMode>
      <HashRouter>
        <ProvedorAutenticacao>
          <App />
        </ProvedorAutenticacao>
      </HashRouter>
    </React.StrictMode>,
  );
} catch (error) {
  console.error('Error rendering app:', error);
  root.innerHTML = '<div style="padding: 20px; color: red;">Error loading application. Check console for details.</div>';
}