package Iphone;
import java.util.Scanner;

public class CelularPedrinho {
    Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Iphone iphone = new Iphone();
        iphone.selecionarNavegador();
        iphone.selecionarReprodutorMusical();
        iphone.selecionarTipoTelefone();
        while (true){
            System.out.println("O que deseja fazer?"+
            "\n1 - Utilizar Navegador"+
            "\n2 - Utilizar Reprodutor Musical"+
            "\n3 - Utilizar Aparelho Telefônico"+
            "\n4 - Sair"+
            "\nDigite sua opção: ");
            int opcao = iphone.sc.nextInt();
            if (opcao ==1){
                iphone.utilizarNavegador();
            } else if (opcao ==2){
                iphone.utilizarReprodutorMusical();
            } else if (opcao ==3){
                iphone.utilizarTelefone();
            } else if (opcao ==4){
                System.out.println("Encerrando programa...");
                break;
            } else {
                System.out.println("\033[1;31mOPÇÃO INVÁLIDA!\033[0m Tente novamente.");
            }
            


        }




    }
    
}
