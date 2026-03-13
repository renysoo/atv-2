interface InterfaceVideo { void reproduzir(); }

class VideoReal implements InterfaceVideo {
    private String arquivo;
    public VideoReal(String arquivo) {
        this.arquivo = arquivo;
        carregarDoDisco();
    }
    private void carregarDoDisco() { System.out.println("Carregando " + arquivo); }
    public void reproduzir() { System.out.println("Exibindo " + arquivo); }
}

public class VideoProxy implements InterfaceVideo {
    private VideoReal videoReal;
    private String arquivo;

    public VideoProxy(String arquivo) { this.arquivo = arquivo; }

    @Override
    public void reproduzir() {
        if (videoReal == null) {
            videoReal = new VideoReal(arquivo); // Só cria quando realmente precisa
        }
        videoReal.reproduzir();
    }
}
