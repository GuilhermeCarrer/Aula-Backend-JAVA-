package org.example;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Olá Mundo!");
        exercicio01();
        exercicio02();
        exercicio03();
        exercicio04();
        exercicio05();
        exercicio06();
        exercicio07();
        exercicio08();
    }

    static void exercicio01(){
        System.out.println("Bem-vindo ao Sistema de Geração de Jogadores!");
    }
    static void exercicio02(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Cargo: ");
        String cargo =sc.nextLine();
        System.out.print("Salário: ");
        String salario = sc.nextLine();


        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: " + salario);

    }
    static void exercicio03(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Produto: ");
        String produto = sc.nextLine();
        System.out.print("Código: ");
        int codigo = Integer.parseInt(sc.nextLine());
        System.out.print("Preço: ");
        double preco = Double.parseDouble(sc.nextLine());
        System.out.print("Promoção: ");
        boolean promocao = Boolean.parseBoolean(sc.nextLine());

        System.out.println("Produto: " + produto);
        System.out.println("Código: " + codigo);
        System.out.println("Preço: " + preco);
        System.out.println("Promoção: " + promocao);
    }
    static void exercicio04() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Valor total da compra: ");
        int valortotal = Integer.parseInt(sc.nextLine());
        int valordesconto = 0;
        if (valortotal > 100) {
            valordesconto = (int) ((10.0 / 100.0) * valortotal);
        }

        double valorcomdesconto = valortotal - valordesconto;
        System.out.println("Valor com desconto: " + valorcomdesconto);
    }
    static void exercicio05(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe sua idade: ");
        int idade = Integer.parseInt(sc.nextLine());
        if(idade<12){
            System.out.println("Categoria infantil");
        } else if (idade >= 12 && idade <=  17)  {
            System.out.println("Categoria adolescente");
        } else if (idade >= 18){
            System.out.println("Categoria adulto");
        }
    }
    static void exercicio06(){
        int notas[] = {7, 8, 6, 9, 10};
        int soma =0 ;

        for (int numero : notas){
            soma += numero;
        }
        double average = (double) soma / notas.length;
        System.out.println("Notas: " + Arrays.toString(notas));
        System.out.println("Média: " + average);
    }
    static void exercicio07(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe seu peso: ");
        double peso = Double.parseDouble(sc.nextLine());
        System.out.print("Informe sua altura: ");
        double altura = Double.parseDouble(sc.nextLine());
        double imc = (peso/(altura*altura));
        System.out.println("IMC calculado: "+imc);
    }
    static void exercicio08() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe seu nome completo: ");
        String nome = sc.nextLine();
        String textomaisuculo = nome.toUpperCase();
        String nomee = nome.replaceAll("\\s+", "");
        int caracteretexto = nomee.length();
        String palavra ="silva";
        boolean contemPalavra = nome.toLowerCase().contains(palavra.toLowerCase());

        System.out.println("Número de caracteres:" + caracteretexto);
        System.out.println("Maiúsculas: " + textomaisuculo);
        System.out.println("Contém \"Silva\": " + contemPalavra);


    }

}