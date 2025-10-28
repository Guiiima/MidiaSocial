package adapters;

import apis.InstagramAPI;
import exceptions.ConteudoException;
import models.Conteudo;
import models.Estatistica;
import models.Publicacao;

import java.time.LocalDate;

public final class InstagramAdapter implements IGerenciadorMidiaSocial {
    private final InstagramAPI api;
    private String apiKey;

    public InstagramAdapter(final InstagramAPI api) {
        this.api = api;
    }

    @Override
    public void authenticate(String apiKey) {
        this.apiKey = apiKey;
        System.out.println( "[InstagramAdapter] autenticado: " + apiKey);
    }

    @Override
    public Publicacao post(Conteudo conteudo) {
        if (conteudo == null) {
            throw new ConteudoException("Não é possível postar sem conteúdo!");
        }

        if (conteudo.getFiles() == null || conteudo.getFiles().isEmpty()) {
            throw new ConteudoException("[Instagram] Não é possível postar sem arquivos!");
        }

        final byte[][] files = conteudo.getFiles().toArray(new byte[0][0]);
        String id  = api.post(apiKey, conteudo.getContent(), files);
        return new Publicacao(id, conteudo, "https://instagram.com/" + id, LocalDate.now());
    }

    @Override
    public Estatistica getStats(String idPublicacao) {
        final int[] stats = api.getStats(idPublicacao);
        return new Estatistica(stats[0], stats[1], stats[2], stats[3]);
    }
}
