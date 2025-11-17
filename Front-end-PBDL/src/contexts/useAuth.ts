import { useContext } from 'react';
import { AuthContext } from './auth.context';

export const useAuth = () => {
  const context = useContext(AuthContext);
  if (context === undefined) {
    throw new Error('useAuth deve ser usado dentro de um ProvedorAutenticacao');
  }

  //Função de login
  const login = async (email: string, senha: string)=> {
    try {
      const response = await fetch('/api/auth/login', {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({email, senha})
      });

      if (!response.ok) {
        const erro = await response.json();
        throw new Error(erro.message || "Erro ao autenticar");
      }

      const user = await response.json();
      context.setUser(user);

      return user;

    } catch(error) {
      console.error("Erro no login:", error);
      throw error;
    }

    return {
      ...context, login
    }

  };
};
