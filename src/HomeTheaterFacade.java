class Luzes { void desligar() { System.out.println("Luzes apagadas."); } }
class Projetor { void ligar() { System.out.println("Projetor ligado."); } }
class Som { void setVolume(int vol) { System.out.println("Volume em " + vol); } }

public class HomeTheaterFacade {
    private Luzes luzes;
    private Projetor projetor;
    private Som som;

    public HomeTheaterFacade() {
        this.luzes = new Luzes();
        this.projetor = new Projetor();
        this.som = new Som();
    }

    public void assistirFilme() {
        System.out.println("Preparando o cinema...");
        luzes.desligar();
        projetor.ligar();
        som.setVolume(10);
    }
}