package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import factory.ConsumivelFactory;

import model.consumiveis.Consumivel;
import model.consumiveis.DeckConsumivel;

public class DeckConsumivelDAO {

    /*
     * Método que insere todos os consumiveis que o jogador possue no BD
     */
    public static void inserirConsumivel(List<Consumivel> deckConsumivel, int idGameState) {
        if (deckConsumivelNotNull(deckConsumivel))
            return;
        String sql = "INSERT INTO consumivel_instancia (id_game_state, id_ingame, tipo_consumivel, nome) VALUES (?,?,?,?);";

        try (Connection conexao = Conexao.conectarBD();
                PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);) {
            conexao.setAutoCommit(false);
            try {
                for (Consumivel consumivel : deckConsumivel) {
                    stmt.setInt(1, idGameState);
                    stmt.setInt(2, consumivel.getIdIngameConsumivel());
                    stmt.setString(3, consumivel.getTipoConsumivel());
                    stmt.setString(4, consumivel.getNomeConsumivel());
                    stmt.addBatch();
                }

                stmt.executeBatch();
                conexao.commit();

                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    int i = 0;
                    while (rs.next() && deckConsumivel.size() > i) {
                        deckConsumivel.get(i).setIdDB(rs.getInt(1));
                        i++;
                    }
                } catch (Exception e) {
                    try {
                        conexao.rollback();
                    } catch (SQLException rollbackEx) {
                        e.addSuppressed(rollbackEx);
                    }
                    throw e;
                }

                // System.out.println("Consumiveis inseridos com sucesso ");
            } catch (Exception e) {
                try {
                    conexao.rollback();
                } catch (SQLException rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
                throw e;
            } finally {
                conexao.setAutoCommit(true);
            }

        } catch (Exception e) {
            throw new RuntimeException("Erro ao inserir consumiveis no banco: " + e.getMessage(), e);
        }
    }

    /*
     * Método que atualiza todos os consumiveis que estão no deckCoringa no BD
     * Ele pega em base a mão de consumiveis atual do jogador para alterá-las nos BD
     */
    public static void updateConsumivel(int idGameState, List<Consumivel> deckConsumivel) {
        if (deckConsumivelNotNull(deckConsumivel))
            return;
        String sql = "UPDATE consumivel_instancia SET id_game_state = ?, id_ingame = ?, tipo_consumivel = ?,nome = ? WHERE id_consumivel = ?;";

        try (Connection conexao = Conexao.conectarBD();
                PreparedStatement stmt = conexao.prepareStatement(sql);) {

            conexao.setAutoCommit(false);

            try {
                for (Consumivel cons : deckConsumivel) {
                    stmt.setInt(1, idGameState);
                    stmt.setInt(2, cons.getIdIngameConsumivel());
                    stmt.setString(3, cons.getTipoConsumivel());
                    stmt.setString(4, cons.getNomeConsumivel());
                    stmt.setInt(5, cons.getIdDB());
                    stmt.addBatch();
                }

                stmt.executeBatch();
                conexao.commit();

            } catch (Exception e) {
                try {
                    conexao.rollback();
                } catch (SQLException rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
                throw e;
            } finally {
                conexao.setAutoCommit(true);
            }

        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar os consumiveis no banco de dados: " + e.getMessage(), e);
        }
    }

    /*
     * Método que DELETA um consumivel específico que está no BD
     * Ele pega em base o id do consumivel que quero deletar para assim o deletar no
     * BD
     */
    public static void deletarConsumivel(int idGameState, int idConsDel) {
        String sql = "DELETE FROM consumivel_instancia WHERE id_game_state = ? AND id_consumivel = ?;";

        try (Connection conexao = Conexao.conectarBD();
                PreparedStatement stmt = conexao.prepareStatement(sql);) {

            stmt.setInt(1, idGameState);
            stmt.setInt(2, idConsDel);

            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao deletar consumivel no banco de dados: " + e.getMessage(), e);
        }
    }

    /*
     * Método que recebe os dados dos consumiveis que estão no BD
     * Ele pega em base o idInGame do consumivel
     * Para assim recriar ele usando a ConsumivelFactory
     */
    public static void receberDados(int idGameState) {
        String sql = "SELECT * FROM consumivel_instancia WHERE id_game_state = ? ORDER BY id_consumivel ASC;";
        List<Consumivel> consumiveis = new ArrayList<>();

        try (Connection conexao = Conexao.conectarBD();
                PreparedStatement stmt = conexao.prepareStatement(sql);) {
            stmt.setInt(1, idGameState);

            try (ResultSet rs = stmt.executeQuery();) {
                while (rs.next()) {
                    Consumivel cons = ConsumivelFactory.criarConsumivelPorId(rs.getInt("id_ingame"));
                    if (cons != null) {
                        cons.setIdDB(rs.getInt("id_consumivel"));
                        ;
                        consumiveis.add(cons);
                    }

                }
                DeckConsumivel.setDeckConsumivel(new ArrayList<>(consumiveis));

            }

        } catch (Exception e) {
            throw new RuntimeException("Erro ao receber dados dos consumiveis: " + e.getMessage(), e);
        }
    }

    /*
     * Simplificação que serve para verificar caso a lista esteja vazia
     */
    private static boolean deckConsumivelNotNull(List<Consumivel> deckConsumivel) {
        if (deckConsumivel == null || deckConsumivel.isEmpty()) {
            return true;
        }
        return false;
    }
}
