public class App {
    public static void main(String[] args) throws Exception {
        Controle controleRemoto = new Controle("Preto", "Samsung");

        controleRemoto.ligarDesligar();
        controleRemoto.aumentarVolume();
        controleRemoto.aumentarVolume();
        controleRemoto.diminuirVolume();
        controleRemoto.mudarCanal(5.5);
        controleRemoto.mostrarStatus();

        controleRemoto.ligarDesligar();
        controleRemoto.mostrarStatus();

        
    }
}
