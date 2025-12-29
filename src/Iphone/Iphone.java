package Iphone;

import java.util.Scanner;
import NavegadorInternet.*;
import ReprodutorMusical.*;
import AparelhoTelefonico.*;


public class Iphone extends IOS {
    Scanner sc = new Scanner(System.in);
    private NavegadorInternet navegadorSelecionado;
    private ReprodutorMusical reprodutorSelecionado;
    private AparelhoTelefonico telefoneSelecionado;
    public void selecionarNavegador(){
        System.out.print("Selecione seu navegador: "+
            "\n1 - Chrome"+
            "\n2 - FireFox"+
            "\nDigite sua opção: ");
            int opcao = sc.nextInt();
            switch(opcao){
                case 1:
                    this.navegadorSelecionado = new Chrome();
                    System.out.println("Navegador Chrome selecionado!");
                    break;
                    case 2:
                    this.navegadorSelecionado = new Firefox();
                    System.out.println("Navegador FireFox selecionado!");
                    break;
                    default:
                        this.navegadorSelecionado = this;
                        System.out.println("\033[1;31mOPÇÃO INVÁLIDA!\033[0m, Navegador padrão IOS selecionado!");
                        break;
            }
            
    }
    public void utilizarNavegador(){
        navegadorSelecionado.adicionarNovaAba(); 
        navegadorSelecionado.exibirPagina();
        navegadorSelecionado.atualizarPagina();
    }
    public void selecionarReprodutorMusical(){
        System.out.print("Selecione seu reprodutor musical: "+
            "\n1 - SoundCloud"+
            "\n2 - Spotfy"+
            "\nDigite sua opção: ");
            int opcao = sc.nextInt();
            switch(opcao){
                case 1:
                    this.reprodutorSelecionado = new SoundCloud();
                    System.out.println("SoundCloud selecionado!");
                    break;
                    case 2:
                    this.reprodutorSelecionado = new Spotfy();
                    System.out.println("Spotfy selecionado!");
                    break;
                    default:
                        this.reprodutorSelecionado = this;
                        System.out.println("\033[1;31mOPÇÃO INVÁLIDA!\033[0m, Reprodutor padrão IOS selecionado!");
                        break;
            }

    }
    public void utilizarReprodutorMusical(){
        reprodutorSelecionado.tocar();
        reprodutorSelecionado.pausar();
        reprodutorSelecionado.selecionarMusica("Desconhecida");
    }
    public void selecionarTipoTelefone(){
            System.out.print("Selecione o tipo de telefone: "+
            "\n1 - Padrão (IOS)"+
            "\n2 - Telefone"+
            "\nDigite sua opção: ");
            int opcao = sc.nextInt();
            switch(opcao){
                case 1:
                    this.telefoneSelecionado = this;
                    System.out.println("IOS Selecionado!");
                    break;
                    case 2:
                    this.telefoneSelecionado = new Telefone();
                    System.out.println("Telefone Selecionado!");
                    break;
                    default:
                        this.telefoneSelecionado = this;
                        System.out.println("\033[1;31mOPÇÃO INVÁLIDA!\033[0m, padrão IOS selecionado!");
                        break;
            }
        }
        public void utilizarTelefone(){
            telefoneSelecionado.ligar();
            telefoneSelecionado.atender();
            telefoneSelecionado.iniciarCorreioVoz();
        }
}
