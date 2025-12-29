package AparelhoTelefonico;

public class Telefone implements AparelhoTelefonico {
    public void ligar(){
        System.out.println("Ligando...");
    }

    public void atender(){
        System.out.println("Atendendo a ligação...");
    }

    public void iniciarCorreioVoz(){
        System.out.println("Iniciando correio de voz...");
    }
    
}
