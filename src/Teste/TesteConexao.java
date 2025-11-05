package Teste;

import classes.Comprador;
import db.CompradorDB;

import java.sql.SQLException;
import java.util.List;

public class TesteConexao {
    static void main() throws SQLException {
        //System.out.println(CompradorDB.searchByNamePreparedStatement("IAN"));  //SQL INJECTION IN STATEMENT -> USE PREPARED STATEMENT

        //CompradorDB.updatePreparedStatement(new Comprador(1,"999,123,123-12","ian"));
        //System.out.println(CompradorDB.searchByNameCallableStatement("ly"));
        //CompradorDB.searchByNameRowSet("ian");

        //CompradorDB.updateCachedRowSet(new Comprador(1,"999,123,123-12","ian"));
        CompradorDB.saveTransaction();
    }

    static void inserir(){
        Comprador comprador = new Comprador("111.111.111-22", "Ethan");
        CompradorDB.save(comprador);
    }

    static void deletar() {
        Comprador comprador = new Comprador();
        comprador.setId(2);
        CompradorDB.delete(comprador);
    }

    static void atualizar() {
        Comprador comprador = new Comprador("000.000.000-00", "Mário");
        CompradorDB.update(1,comprador);
    }

    static List<Comprador> selecionarTudo() {
        return CompradorDB.selectAll();
    }

    static List<Comprador> procurarPorNome() {
        return CompradorDB.searchByName("nielly");
    }
}
