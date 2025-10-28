import adapters.IGerenciadorMidiaSocial;
import models.Conteudo;
import models.Estatistica;
import models.Publicacao;

public final class Gerenciador {
    private final SocialMediaFactory factory;

    public Gerenciador(final SocialMediaFactory factory) {
        this.factory = factory;
    }

    public Publicacao post(String name, Conteudo conteudo) {
        IGerenciadorMidiaSocial adapter = factory.getAdapter(name);

        return adapter.post(conteudo);
    }

    public Estatistica getStats(String name, String idPublicacao) {
        IGerenciadorMidiaSocial adapter = factory.getAdapter(name);

        return adapter.getStats(idPublicacao);
    }
}
