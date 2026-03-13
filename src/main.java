package REQ.atv-2.src;

public class Main {
    public static void main(String[] args) {
        
        // --- TESTANDO O PADRÃO FACADE (Fachada) ---
        System.out.println("=== TESTE: PADRÃO ESTRUTURAL FACADE ===");
        
        // O cliente não precisa instanciar Som, Luz e Projetor separadamente.
        // Ele usa apenas a interface simplificada da Fachada.
        HomeTheaterFacade cinemaEmCasa = new HomeTheaterFacade();
        
        System.out.println("Cliente: 'Quero assistir a um filme!'");
        cinemaEmCasa.assistirFilme();
        
        System.out.println("\n-------------------------------------------\n");


        // --- TESTANDO O PADRÃO PROXY (Procurador) ---
        System.out.println("=== TESTE: PADRÃO ESTRUTURAL PROXY ===");
        
        // Criamos o Proxy. O vídeo real ainda NÃO foi carregado na memória.
        InterfaceVideo video = new VideoProxy("aula_padroes_projeto.mp4");
        
        System.out.println("1. Chamando reproduzir() pela primeira vez:");
        // O Proxy percebe que o vídeo real não existe, cria-o e carrega do disco.
        video.reproduzir();
        
        System.out.println("\n2. Chamando reproduzir() novamente:");
        // O Proxy já tem a instância pronta, então pula o carregamento.
        video.reproduzir();

        System.out.println("\n===========================================");
    }
}
