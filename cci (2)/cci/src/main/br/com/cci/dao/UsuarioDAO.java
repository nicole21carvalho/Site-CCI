package br.com.cci.dao;

import br.com.cci.model.Usuario;
import org.springframework.stereotype.Repository;

// DAO Mockado: A implementação real usaria JDBC ou JDBCTemplate
@Repository
public class UsuarioDAO {

    /**
     * Simula a busca no MySQL com join em grupos_usuarios.
     * @return Usuario completo ou null.
     */
    public Usuario buscarPorEmailESenha(String email, String senha) {
        // MOCK DE DADOS INICIAIS (ID e GrupoNome são definidos aqui)
        if ("admin@cci.com".equals(email) && "123456".equals(senha)) {
            Usuario admin = new Usuario();
            admin.setId("USU000000000001");
            admin.setNome("Admin CCI");
            admin.setEmail(email);
            admin.setGrupoNome("ADMIN");
            return admin;
        }
        if ("maria@negocio.com".equals(email) && "123456".equals(senha)) {
            Usuario empreendedora = new Usuario();
            empreendedora.setId("USU000000000002");
            empreendedora.setNome("Vovó Maria");
            empreendedora.setEmail(email);
            empreendedora.setGrupoNome("EMPREENDEDORA");
            return empreendedora;
        }
        return null;
    }
}