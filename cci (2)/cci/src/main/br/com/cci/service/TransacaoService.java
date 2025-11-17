package br.com.cci.service;

import br.com.cci.dao.TransacaoDAO;
import br.com.cci.model.LogAuditoria;
import br.com.cci.model.Transacao;
import br.com.cci.repository.LogAuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TransacaoService {

    @Autowired
    private TransacaoDAO transacaoDAO;

    @Autowired
    private LogAuditoriaRepository logRepo;

    public Transacao salvarTransacao(Transacao transacao, String autorId) {
        // 1. Salva a transação (DAO chama Stored Procedure para garantir ID customizado)
        Transacao novaTransacao = transacaoDAO.salvar(transacao);

        // 2. Loga a ação no MongoDB (NoSQL)
        LogAuditoria log = new LogAuditoria();
        log.setUserId(autorId);
        log.setEventType("CREATE_TRANSACAO");
        log.setDetails(Map.of(
                "transacaoId", novaTransacao.getId(),
                "valor", novaTransacao.getValor(),
                "tipo", novaTransacao.getTipo()
        ));
        logRepo.save(log);

        return novaTransacao;
    }

    public List<Transacao> listarTransacoesPorUsuario(String usuarioId) {
        return transacaoDAO.buscarPorUsuario(usuarioId);
    }

    /**
     * Busca o resumo financeiro, simulando a consulta à VIEW_FINANCEIRO_RESUMO.
     */
    public Map<String, Object> listarResumoFinanceiro(String usuarioId) {
        return transacaoDAO.buscarResumoFinanceiro(usuarioId);
    }

    public void excluirTransacao(String transacaoId, String usuarioId) throws Exception {
        // 1. Exclui a transação (DAO chama Stored Procedure PR_EXCLUIR_TRANSACAO_SEGURA)
        boolean sucesso = transacaoDAO.excluirComSeguranca(transacaoId, usuarioId);

        // 2. Loga a ação no MongoDB (NoSQL)
        LogAuditoria log = new LogAuditoria();
        log.setUserId(usuarioId);
        log.setEventType(sucesso ? "DELETE_TRANSACAO_SUCESSO" : "DELETE_TRANSACAO_FALHA");
        log.setDetails(Map.of(
                "transacaoId", transacaoId,
                "status", sucesso ? "Sucesso" : "Falha de Permissão"
        ));
        logRepo.save(log);

        if (!sucesso) {
            throw new Exception("Erro ao excluir transação. Permissão negada ou transação inexistente.");
        }
    }
}