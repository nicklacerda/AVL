import java.util.Scanner;

public class Main{


    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        AVl automovelTree = new AVl();

        System.out.println("=======MENU=======");
        System.out.println("1 - INSERIR OBJETO");
        System.out.println("2 - ELIMINAR UM OBJETO DA ÁRVORE");
        System.out.println("3 - MOSTRAR OS ATRAVESSAMENTOS");
        System.out.println("4 - PESQUISAR AUTOMÓVEL PELA PLACA");

        int menu = input.nextInt();


        if(menu == 1){
            System.out.println("Digite a placa: ");
            String placa = input.nextLine();
            String marca = input.nextLine();
            int anoFab = input.nextInt();
            double preco = input.nextDouble();

            Automovel Carro1 = new Automovel(placa, marca, anoFab, preco);

        }

        if (menu == 3){


            System.out.println("1 - PRÉ-ORDEM");
            System.out.println("2 - EM-ORDEM");
            System.out.println("3 - PÓS-ORDEM");
            System.out.println("4 - EM NÍVEL");

            if(menu == )

        }
        
        
        



    }
}