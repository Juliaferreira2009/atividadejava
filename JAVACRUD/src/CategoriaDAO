import java.sql.*;
import java.util.*;

public class CategoriaDAO {
    
    public void inserir(Categoria c) {
        String sql = "INSERT INTO categorias (nome, ativo) VALUES (?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                
                stmt.setString(1, c.getNome());
                stmt.setBoolean(2, c.isAtivo());
                
                int rowsAffected = stmt.executeUpdate();
                
                if (rowsAffected > 0) {
                    try (ResultSet rs = stmt.getGeneratedKeys()) {
                        if (rs.next()) {
                            c.setId(rs.getInt(1));
                        }
                    }
                    System.out.println("Categoria inserida com sucesso!");
                }
                
        } catch(SQLException e) {
            System.err.println("Erro ao inserir categoria: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Categoria> listar() {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categorias ORDER BY id";
        
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
                
                while (rs.next()) {
                    Categoria c = new Categoria(
                        rs.getString("nome"),
                        rs.getBoolean("ativo")
                    );
                    c.setId(rs.getInt("id"));
                    lista.add(c);
                }
                
        } catch(SQLException e) {
            System.err.println("Erro ao listar categorias: " + e.getMessage());
            e.printStackTrace();
        }
        
        return lista;
    }

    public Categoria buscarPorId(int id) {
        String sql = "SELECT * FROM categorias WHERE id = ?";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                
                stmt.setInt(1, id);
                
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        Categoria c = new Categoria(
                            rs.getString("nome"),
                            rs.getBoolean("ativo")
                        );
                        c.setId(rs.getInt("id"));
                        return c;
                    }
                }
                
        } catch(SQLException e) {
            System.err.println("Erro ao buscar categoria: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }

    public void atualizar(Categoria c) {
        String sql = "UPDATE categorias SET nome=?, ativo=? WHERE id=?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                
                stmt.setString(1, c.getNome());
                stmt.setBoolean(2, c.isAtivo());
                stmt.setInt(3, c.getId());
                
                int rowsAffected = stmt.executeUpdate();
                
                if (rowsAffected > 0) {
                    System.out.println("Categoria atualizada com sucesso!");
                } else {
                    System.out.println("Categoria nao encontrada para atualizacao");
                }
                
        } catch(SQLException e) {
            System.err.println("Erro ao atualizar categoria: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM categorias WHERE id=?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Categoria deletada com sucesso!");
            } else {
                System.out.println("Categoria nao encontrada");
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao deletar categoria: " + e.getMessage());
            e.printStackTrace();
        }
    }
}