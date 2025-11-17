package br.com.cci.controller;

import br.com.cci.model.Transacao;
import br.com.cci.service.TransacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transacoes")
public class TransacaoController {

    @Autowired
    private TransacaoService transacaoService;

    // GET /api/transacoes/usuario/{usuarioId}
    // Retorna o resumo (via VIEW) e os detalhes
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<Map<String, Object>> listarTransacoesE_Resumo(@PathVariable String usuarioId) {

        Map<String, Object> resumo = transacaoService.listarResumoFinanceiro(usuarioId);
        List<Transacao> detalhes = transacaoService.listarTransacoesPorUsuario(usuarioId);

        Map<String, Object> response = Map.of(
                "resumo", resumo,
                "detalhes", detalhes
        );

        return ResponseEntity.ok(response);
    }

    // POST /api/transacoes
    @PostMapping
    public ResponseEntity<?> criarTransacao(@RequestBody Transacao transacao) {
        try {
            // Em uma aplicação real, o autorId viria do token JWT. Aqui, usamos o ID do objeto.
            String autorId = transacao.getUsuarioId();
            if (autorId == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "ID do usuário é obrigatório."));
            }

            Transacao novaTransacao = transacaoService.salvarTransacao(transacao, autorId);
            return ResponseEntity.status(HttpStatus.CREATED).body(novaTransacao);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", "Erro ao criar transação: " + e.getMessage()));
        }
    }

    // DELETE /api/transacoes/{transacaoId}?usuarioId={usuarioId}
    @DeleteMapping("/{transacaoId}")
    public ResponseEntity<?> excluirTransacao(
            @PathVariable String transacaoId,
            @RequestParam String usuarioId) {
        try {
            // O Service chama o DAO, que executa a PR_EXCLUIR_TRANSACAO_SEGURA
            transacaoService.excluirTransacao(transacaoId, usuarioId);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            if (e.getMessage().contains("proibida")) {
                // Se a procedure falhar por regra de negócio (permissão), retorna 403
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message", e.getMessage()));
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", "Erro ao excluir: " + e.getMessage()));
        }
    }
}