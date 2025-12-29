package ReprodutorMusical;

public class Spotfy implements ReprodutorMusical {
    public void tocar(){
        System.out.println("Tocando música no Spotfy");
    }

    public void pausar(){
        System.out.println("Música pausada!");
    }

    public void selecionarMusica(String musica){
        System.out.println("Música " + musica + " selecionada no Spotfy");
    }
}
