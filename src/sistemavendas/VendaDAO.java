package sistemavendas;

import java.sql.*;
import java.time.LocalDate;

public class VendaDAO {

    public void registrarVenda(Cliente cliente, Produto produto, int quantidade, double valorTotal) throws SQLException {
        String sql = "INSERT INTO venda (data_venda, cliente_id, produto_id, quantidade, valor_total) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(LocalDate.now()));
            stmt.setInt(2, cliente.getId());
            stmt.setInt(3, produto.getId());
            stmt.setInt(4, quantidade);
            stmt.setDouble(5, valorTotal);
            stmt.executeUpdate();

            ProdutoDAO produtoDAO = new ProdutoDAO();
            produtoDAO.atualizarEstoque(produto.getId(), produto.getQtdEstoque());
        }
    }
}
