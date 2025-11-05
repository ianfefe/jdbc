package Teste;

import classes.Carro;
import classes.Comprador;
import db.CarroDAO;

import java.util.List;
import java.util.Scanner;

public class CarroCRUD {

    static Scanner teclado = new Scanner(System.in);

    static void inserir(){
        Carro c = new Carro();
        System.out.println("Nome: ");
        c.setNome(teclado.nextLine());
        System.out.println("Placa: ");
        c.setPlaca(teclado.nextLine());
        System.out.println("Selecione um dos compradores abaixo");
        List<Comprador> compradorList = CompradorCRUD.listar();
        c.setComprador(compradorList.get(teclado.nextInt()-1));
        CarroDAO.save(c);
    }

    static void atualizar(){
        System.out.println("Escolha o cadastro a ser atualizado");
        List<Carro> carroList = listar();
        Carro c = carroList.get(Integer.parseInt(teclado.nextLine())-1);
        System.out.println("Nome: ");
        c.setNome(teclado.nextLine());
        System.out.println("Placa: ");
        c.setPlaca(teclado.nextLine());
        CarroDAO.update(c);
    }

    static void deletar(){
        System.out.println("Escolha o cadastro a ser deletado");
        List<Carro> carroList = listar();
        Carro c = carroList.get(Integer.parseInt(teclado.nextLine())-1);
        CarroDAO.delete(c);
    }

    static List<Carro> listar(){
        List<Carro> carroList = CarroDAO.selectAll();
        int i = 1;
        for(Carro carro : carroList){
            Carro c = carroList.get(carroList.indexOf(carro));
            System.out.println(i++ + " - " + c.getNome() + " - " + c.getPlaca() + " - " + c.getComprador().getNome());
        }
        return carroList;
    }

    static List<Carro> buscarPorNome(String nome){
        List<Carro> carroList = CarroDAO.searchByNamePreparedStatement(nome);
        int i = 1;
        for(Carro carro : carroList){
            Carro c = carroList.get(carroList.indexOf(carro));
            System.out.println(i++ + " - " + c.getNome() + " - " + c.getPlaca() + " - " + c.getComprador().getNome());
        }
        return carroList;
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
