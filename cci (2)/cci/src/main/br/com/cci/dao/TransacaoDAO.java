package br.com.cci.dao;

import br.com.cci.model.Transacao;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;

// DAO Mockado: A implementação real usaria JDBC para chamar Views e Procedures.
@Repository
public class TransacaoDAO {

    private final List<Transacao> mockDb = new ArrayList<>();

    // Inicializa com dados para a Empreendedora 'Vovó Maria' (ID: USU000000000002)
    public TransacaoDAO() {
        Transacao t1 = new Transacao();
        t1.setId("TRA1A1B1C1D1E1F");
        t1.setUsuarioId("USU000000000002");
        t1.setTipo("RECEITA");
        t1.setValor(new BigDecimal("500.00"));
        t1.setDataTransacao(LocalDate.now().minusDays(5));
        t1.setDescricao("Venda de doces na feira");
        t1.setCategoria("Vendas");
        mockDb.add(t1);

        Transacao t2 = new Transacao();
        t2.setId("TRA2A2B2C2D2E2F");
        t2.setUsuarioId("USU000000000002");
        t2.setTipo("DESPESA");
        t2.setValor(new BigDecimal("150.00"));
        t2.setDataTransacao(LocalDate.now().minusDays(3));
        t2.setDescricao("Compra de farinha e açúcar");
        t2.setCategoria("Insumos");
        mockDb.add(t2);
    }

    /**
     * Simula a execução da Stored Procedure PR_CRIAR_TRANSACAO para inserção.
     */
    public Transacao salvar(Transacao transacao) {
        // Simula a FN_GERAR_ID_TRANSACAO e insere no BD
        transacao.setId("TRA" + System.currentTimeMillis());
        transacao.setDataTransacao(LocalDate.now());
        mockDb.add(transacao);
        return transacao;
    }

    /**
     * Simula a consulta de transações.
     */
    public List<Transacao> buscarPorUsuario(String usuarioId) {
        return mockDb.stream()
                .filter(t -> t.getUsuarioId().equals(usuarioId))
                .collect(Collectors.toList());
    }

    /**
     * Simula a chamada da Stored Procedure PR_EXCLUIR_TRANSACAO_SEGURA.
     */
    public boolean excluirComSeguranca(String transacaoId, String usuarioId) throws Exception {
        Transacao transacao = mockDb.stream()
                .filter(t -> t.getId().equals(transacaoId))
                .findFirst()
                .orElse(null);

        // A regra de segurança é imposta aqui: Transação deve existir E pertencer ao usuário.
        if (transacao != null && transacao.getUsuarioId().equals(usuarioId)) {
            mockDb.remove(transacao);
            return true;
        } else {
            // Lança exceção se a regra de segurança for violada (como a Procedure faria).
            return false;
        }
    }

    /**
     * Simula a busca de resumo financeiro usando a VIEW_FINANCEIRO_RESUMO.
     */
    public Map<String, Object> buscarResumoFinanceiro(String usuarioId) {
        // Lógica que seria substituída por: SELECT * FROM VIEW_FINANCEIRO_RESUMO WHERE usuario_id = ?

        BigDecimal receita = mockDb.stream()
                .filter(t -> t.getUsuarioId().equals(usuarioId) && t.getTipo().equals("RECEITA"))
                .map(Transacao::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal despesa = mockDb.stream()
                .filter(t -> t.getUsuarioId().equals(usuarioId) && t.getTipo().equals("DESPESA"))
                .map(Transacao::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return Map.of(
                "totalReceita", receita,
                "totalDespesa", despesa,
                "saldo", receita.subtract(despesa)
        );
    }
}