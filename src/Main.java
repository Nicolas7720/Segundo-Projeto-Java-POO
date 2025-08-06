import br.com.minhasmusicas.modelos.MinhasPreferidas;
import br.com.minhasmusicas.modelos.Musica;
import br.com.minhasmusicas.modelos.Podcast;

public class Main {
    public static void main(String[] args) {
        Musica minhaMusica = new Musica();
        minhaMusica.setTitulo("Forever");
        minhaMusica.setArtista("Kiss");

        for (int i = 0; i < 1000; i++) {
            minhaMusica.reproduz();
        }
        for (int i = 0; i < 50; i++) {
            minhaMusica.curte();
        }
        Podcast meuPodCast = new Podcast();
        meuPodCast.setTitulo("BolhaDev");
        meuPodCast.setApresentador("Marcus Mendes");

        for (int i = 0; i < 500; i++) {
            meuPodCast.reproduz();
        }
        for (int i = 0; i < 1000; i++) {
            meuPodCast.curte();
        }
        MinhasPreferidas preferidas = new MinhasPreferidas();
        preferidas.incluir(meuPodCast);
        preferidas.incluir(minhaMusica);
    }
}