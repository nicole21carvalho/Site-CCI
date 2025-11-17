package br.com.cci.service;

import br.com.cci.dao.UsuarioDAO;
import br.com.cci.model.LogAuditoria;
import br.com.cci.model.Usuario;
import br.com.cci.repository.LogAuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UsuarioDAO usuarioDAO; // MySQL

    @Autowired
    private LogAuditoriaRepository logRepo; // MongoDB

    public Usuario login(String email, String senha) throws Exception {
        Usuario usuario = usuarioDAO.buscarPorEmailESenha(email, senha);

        String logEventType;
        Object logDetails;

        if (usuario != null) {
            logEventType = "LOGIN_SUCESSO";
            logDetails = Map.of("grupo", usuario.getGrupoNome());
        } else {
            logEventType = "LOGIN_FALHA";
            logDetails = Map.of("tentativa_email", email, "data", LocalDateTime.now());
        }

        // 2. Registra o evento no MongoDB (NoSQL) antes de sair
        LogAuditoria log = new LogAuditoria();
        log.setUserId(usuario != null ? usuario.getId() : "N/A");
        log.setUserEmail(email);
        log.setEventType(logEventType);
        log.setDetails(logDetails);
        logRepo.save(log);

        // 3. Finaliza a requisição
        if (usuario != null) {
            return usuario.withoutSenha(); // Retorna sem a senha
        } else {
            throw new Exception("Email ou senha inválidos.");
        }
    }
}