package db;

import JDBC.ConexaoFactory;
import classes.Comprador;
import classes.MyRowSetListener;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompradorDB {
    public static void save(Comprador comprador) {
        String sql = "INSERT INTO `agencia`.`comprador` (`cpf`, `nome`) VALUES ('" + comprador.getCpf() + "' , '" + comprador.getNome() + "');\n";
        Connection conn = ConexaoFactory.getConexao();
        try {
            Statement stmt = conn.createStatement();
            System.out.println(stmt.executeUpdate(sql));
            ConexaoFactory.close(conn, stmt);
            System.out.println("Registro inserido com sucesso.");
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public static void saveTransaction() throws SQLException {
        String sql = "INSERT INTO `agencia`.`comprador` (`cpf`, `nome`) VALUES ('TESTE1' , 'TESTE1');\n";
        String sql2 = "INSERT INTO `agencia`.`comprador` (`cpf`, `nome`) VALUES ('TESTE2' , 'TESTE2');\n";
        String sql3 = "INSERT INTO `agencia`.`comprador` (`cpf`, `nome`) VALUES ('TESTE3' , 'TESTE3');\n";
        Connection conn = ConexaoFactory.getConexao();
        Savepoint savepoint = null;

        try {
            conn.setAutoCommit(false);
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);
            savepoint = conn.setSavepoint("One");
            stmt.executeUpdate(sql2);
            if(true)
                throw new SQLException();
            stmt.executeUpdate(sql3);
            conn.commit();
            // conn.setAutoCommit(true); >>>se nao for fechar a conexao e for continuar utilizando
            ConexaoFactory.close(conn, stmt);
            System.out.println("Registro inserido com sucesso.");
        } catch (SQLException e) {
            e.printStackTrace();
            conn.rollback(savepoint);
            //conn.releaseSavepoint(savepoint); ->>>> liberar savepoint quando nao permite mais de 1
            conn.commit();
        }

    }

    public static void delete(Comprador comprador) {

        if (comprador == null || comprador.getId() == null) {
            System.out.println("Não foi possivel excluir o registro.");
            return;
        }
        String sql = "DELETE FROM `agencia`.`comprador` WHERE (`id` = '" + comprador.getId() + "')";

        Connection conn = ConexaoFactory.getConexao();
        try {
            Statement stmt = conn.createStatement();
            System.out.println(stmt.executeUpdate(sql));
            ConexaoFactory.close(conn, stmt);
            System.out.println("Registro excluido com sucesso.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void update(Integer id, Comprador comprador) {

        String sql = "UPDATE `agencia`.`comprador` SET `cpf` = '" + comprador.getCpf() + "', `nome` = '" + comprador.getNome() + "' WHERE (`id` = '" + id + "');\n";

        Connection conn = ConexaoFactory.getConexao();
        try {
            Statement stmt = conn.createStatement();
            System.out.println(stmt.executeUpdate(sql));
            ConexaoFactory.close(conn, stmt);
            System.out.println("Registro atualizado com sucesso.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updatePreparedStatement(Comprador comprador) {

            String sql = "UPDATE agencia.comprador SET nome = ?, cpf = ? WHERE id = ?";
            Connection conn = ConexaoFactory.getConexao();
            try {
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1,"ps da silva");
                ps.setString(2,"999.999.999-99");
                ps.setInt(3, 1);
                System.out.println(ps.executeUpdate());
                ConexaoFactory.close(conn, ps);
                System.out.println("Registro atualizado com sucesso.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

    public static List<Comprador> selectAll() {

        String sql = "SELECT id, nome, cpf FROM agencia.comprador;";
        Connection conn = ConexaoFactory.getConexao();
        List<Comprador> compradorList = new ArrayList<>();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next()){
                compradorList.add(new Comprador(rs.getInt("id"),rs.getString("nome"),rs.getString("cpf")));
            }
            ConexaoFactory.close(conn, stmt, rs);
            return compradorList;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<Comprador> searchByName(String nome) {

        String sql = "SELECT id, nome, cpf FROM agencia.comprador where nome like '%"+ nome +"';";
        Connection conn = ConexaoFactory.getConexao();
        List<Comprador> compradorList = new ArrayList<>();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next()){
                compradorList.add(new Comprador(rs.getInt("id"),rs.getString("nome"),rs.getString("cpf")));
            }
            ConexaoFactory.close(conn, stmt, rs);
            return compradorList;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public static List<Comprador> searchByNamePreparedStatement(String nome) {

        String sql = "SELECT id, nome, cpf FROM agencia.comprador where nome like ?";
        Connection conn = ConexaoFactory.getConexao();
        List<Comprador> compradorList = new ArrayList<>();
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%"+nome+"%");
            ResultSet rs = pstmt.executeQuery();
            while(rs.next()){
                compradorList.add(new Comprador(rs.getInt("id"),rs.getString("nome"),rs.getString("cpf")));
            }
            ConexaoFactory.close(conn, pstmt, rs);
            return compradorList;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<Comprador> searchByNameRowSet(String nome) {

        String sql = "SELECT id, nome, cpf FROM agencia.comprador where nome like ?";
        JdbcRowSet jrs = ConexaoFactory.getRowSetConnection();
        List<Comprador> compradorList = new ArrayList<>();
        try {
            jrs.setCommand(sql);
            jrs.setString(1, "%"+nome+"%");
            jrs.execute();
            while(jrs.next()){
                compradorList.add(new Comprador(jrs.getInt("id"),jrs.getString("nome"),jrs.getString("cpf")));
            }
            ConexaoFactory.close(jrs);
            return compradorList;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<Comprador> searchByNameCallableStatement(String nome) {

        String sql = "CALL `agencia`.`SP_GetCompradoresOrPorNome`(?) ";
        Connection conn = ConexaoFactory.getConexao();
        List<Comprador> compradorList = new ArrayList<>();
        try {
            CallableStatement cs = conn.prepareCall(sql);
            cs.setString(1, "%"+nome+"%");
            ResultSet rs = cs.executeQuery();
            while(rs.next()){
                compradorList.add(new Comprador(rs.getInt("id"),rs.getString("nome"),rs.getString("cpf")));
            }
            ConexaoFactory.close(conn, cs, rs);
            return compradorList;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void selectMetaData(){
        String sql = "SELECT * FROM agencia.comprador";
        Connection conn = ConexaoFactory.getConexao();
        List<Comprador> compradorList = new ArrayList<>();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            ResultSetMetaData rsmd = rs.getMetaData();
            rs.next();

            int qntCol = rsmd.getColumnCount();
            System.out.println("Quantidade de colunas: " + qntCol);
            for (int i = 1; i <= qntCol; i++) {
                System.out.println("Tabela: "+ rsmd.getTableName(i));
                System.out.println("Nome da coluna: " + rsmd.getColumnName(i));
                System.out.println("Tamanho da coluna: " + rsmd.getColumnDisplaySize(i));
            }
            ConexaoFactory.close(conn,stmt,rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void checkDriverStatus(){
        Connection conn = ConexaoFactory.getConexao();
        try{
            DatabaseMetaData dmbd = conn.getMetaData();
            if(dmbd.supportsResultSetType(ResultSet.TYPE_FORWARD_ONLY)){
                System.out.println("Suporta TYPE_FORWARD_ONLY");
                if(dmbd.supportsResultSetConcurrency(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_UPDATABLE)){
                    System.out.println("tambem suporta CONCUR_UPDATABLE");
                }
            }
            if(dmbd.supportsResultSetType(ResultSet.TYPE_SCROLL_INSENSITIVE)){
                System.out.println("Suporta TYPE_SCROLL_INSENSITIVE");
                if(dmbd.supportsResultSetConcurrency(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE)){
                    System.out.println("tambem suporta CONCUR_UPDATABLE");
                }
            }
            if(dmbd.supportsResultSetType(ResultSet.TYPE_SCROLL_SENSITIVE)){
                System.out.println("Suporta TYPE_SCROLL_SENSITIVE");
                if(dmbd.supportsResultSetConcurrency(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE)){
                    System.out.println("tambem suporta CONCUR_UPDATABLE");
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static void testTypeScroll() {

        //FUNCIONA BASEADO NO SELECT (ORDEM)

        String sql = "SELECT id, nome, cpf FROM agencia.comprador;";

        Connection conn = ConexaoFactory.getConexao();
        try {
            Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet rs = stmt.executeQuery(sql);
            if(rs.last()) {
                System.out.println("Ultima linha " + new Comprador(rs.getInt("id"), rs.getString("cpf"), rs.getString("nome")));
                System.out.println("Numero ultima linha: " + rs.getRow());

                rs.absolute(3);
                System.out.println("Linha: "+ rs.getRow());

                rs.relative(-1);
                System.out.println("Linha: "+ rs.getRow());

                //se sair da tabela da SQLException
            }
            ConexaoFactory.close(conn, stmt, rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateNameToLowerCase() {
        String sql = "SELECT * from agencia.comprador;";
        Connection conn = ConexaoFactory.getConexao();
        try {
            DatabaseMetaData dbmd = conn.getMetaData();

            Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println(dbmd.deletesAreDetected(ResultSet.TYPE_SCROLL_INSENSITIVE));
            System.out.println(dbmd.insertsAreDetected(ResultSet.TYPE_SCROLL_INSENSITIVE));
            System.out.println(dbmd.updatesAreDetected(ResultSet.TYPE_SCROLL_INSENSITIVE));

            while(rs.next()){
                rs.updateString("nome", rs.getString("nome").toLowerCase());
                rs.updateRow();
            }

            rs.absolute(2);
            String nome = rs.getString("nome");
            System.out.println(nome);
            rs.moveToInsertRow();

            rs.updateString("nome",nome.toUpperCase());
            rs.cancelRowUpdates();

            rs.updateString("cpf","010.101.010-10");
            System.out.println(nome.toUpperCase());

            rs.insertRow();
            System.out.println(rs.getRow());

            rs.moveToCurrentRow();
            System.out.println(rs.getRow());
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public static void updateRowSet(Comprador comprador){
        if(comprador == null || comprador.getId() == null){
            System.out.println("Não foi póssivel atualizar o registro");
            return;
        }
        String sql = "SELECT * from agencia.comprador WHERE id = ?";
        JdbcRowSet jrs = ConexaoFactory.getRowSetConnection();
        jrs.addRowSetListener(new MyRowSetListener() );

        try{
            jrs.setCommand(sql);
            jrs.setInt(1, comprador.getId());
            jrs.execute();
            jrs.next();
            jrs.updateString("nome", "WILLIAN");
            jrs.updateRow();
            ConexaoFactory.close(jrs);
            System.out.println("Registro alterado com sucesso.");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static void updateCachedRowSet(Comprador comprador){
        if(comprador == null || comprador.getId() == null){
            System.out.println("Não foi póssivel atualizar o registro");
            return;
        }
        String sql = "SELECT * from agencia.comprador WHERE id = ?";
        CachedRowSet crs = ConexaoFactory.getRowSetConnectionCached();
        crs.addRowSetListener(new MyRowSetListener() );

        try{
            crs.setCommand(sql);
            crs.setInt(1, comprador.getId());
            crs.execute();
            crs.next();
            crs.updateString("nome", "hello");
            crs.updateRow();
            crs.acceptChanges();
            System.out.println("Registro alterado com sucesso.");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
