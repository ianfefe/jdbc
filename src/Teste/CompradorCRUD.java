package Teste;

import classes.Comprador;
import db.CompradorDAO;

import java.util.List;
import java.util.Scanner;

public class CompradorCRUD {

     static Scanner teclado = new Scanner(System.in);

     static void inserir(){
        Comprador c= new Comprador();
        System.out.println("Nome: ");
        c.setNome(teclado.nextLine());
        System.out.println("Cpf: ");
        c.setCpf(teclado.nextLine());
        CompradorDAO.save(c);
    }

     static void atualizar(){
        System.out.println("Selecione um dos compradores abaixo");
        List<Comprador> compradorList = listar();
        Comprador c = compradorList.get(Integer.parseInt(teclado.nextLine())-1);
        System.out.println("Novo nome ou Enter para manter o mesmo");
        c.setNome(teclado.nextLine());
         System.out.println("Novo cpf ou Enter para manter o mesmo");
        c.setCpf(teclado.nextLine());
        if(c.getNome().equals("") || c.getCpf().equals("")){
            return;
        }
        CompradorDAO.update(c);
    }

     static void deletar(){
        System.out.println("Escolha o cadastro a ser deletado");
        List<Comprador> compradorList = listar();
        Comprador c = compradorList.get(Integer.parseInt(teclado.nextLine())-1);
        CompradorDAO.delete(c);
    }

     static List<Comprador> listar(){
        List<Comprador> compradorList = CompradorDAO.selectAll();
        int i = 1;
        for(Comprador comprador : compradorList){
            Comprador c = compradorList.get(compradorList.indexOf(comprador));
            System.out.println(i++ + " - " + c.getNome() + " - " + c.getCpf());
        }
        return compradorList;
    }

     static List<Comprador> buscarPorNome(String nome){
        List<Comprador> compradorList = CompradorDAO.searchByNamePreparedStatement(nome);
        int i = 1;
        for(Comprador comprador : compradorList){
            Comprador c = compradorList.get(compradorList.indexOf(comprador));
            System.out.println(i++ + " - " + c.getNome() + " - " + c.getCpf());
        }
        return compradorList;
    }

     static void executar(int op){
        switch (op){
            case 1:
                inserir();
                break;
            case 2:
                atualizar();
                break;
            case 3:
                listar();
                break;
            case 4:
                String nome = teclado.nextLine();
                buscarPorNome(nome);
                break;
            case 5:
                deletar();
                break;

        }
    }
}
