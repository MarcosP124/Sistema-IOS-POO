package ReprodutorMusical;

public class SoundCloud implements ReprodutorMusical {
    public void tocar(){
        System.out.println("Tocando música no SoundCloud");
    }
    public void pausar(){
        System.out.println("Música pausada!");
    }
    public void selecionarMusica(String musica){
        System.out.println("Música " + musica + " selecionada no SoundCloud");

    
    }
}
