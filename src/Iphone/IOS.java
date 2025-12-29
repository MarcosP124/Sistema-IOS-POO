package Iphone;

import NavegadorInternet.NavegadorInternet;
import AparelhoTelefonico.AparelhoTelefonico;
import ReprodutorMusical.ReprodutorMusical;

public class IOS implements AparelhoTelefonico, NavegadorInternet, ReprodutorMusical {
    public void adicionarNovaAba(){
        System.out.println("SISTEMA IOS - Adicionando nova aba");
}
    public void exibirPagina(){
        System.out.println("SISTEMA IOS - Exibindo página");
}
        public void atualizarPagina(){
            System.out.println("SISTEMA IOS - Atualizando página");
        }
        
    public void tocar(){
        System.out.println("SISTEMA IOS - Tocando música");
    }

    public void pausar(){
        System.out.println("SISTEMA IOS - Pausando música");
    }

    public void selecionarMusica(String musica){
        System.out.println("SISTEMA IOS - Selecionando música");
    }

    public void ligar(){
        System.out.println("SISTEMA IOS - Ligando...");
    }

    public void atender(){
        System.out.println("SISTEMA IOS - Atendendo...");
    }

    public void iniciarCorreioVoz(){
        System.out.println("SISTEMA IOS - Iniciando correio de voz...");
    }




}
