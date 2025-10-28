package adapters;

import apis.TwitterAPI;
import exceptions.ConteudoException;
import models.Conteudo;
import models.Estatistica;
import models.Publicacao;

import java.time.LocalDate;

public final class TwitterAdapter implements IGerenciadorMidiaSocial {
    private final TwitterAPI api;
    private String apiKey;

    public TwitterAdapter(final TwitterAPI api) {
        this.api = api;
    }

    @Override
    public void authenticate(final String apiKey) {
        this.apiKey = apiKey;
        System.out.println( "[TwitterAdapter] autenticado: " + apiKey);
    }

    @Override
    public Publicacao post(final Conteudo conteudo) {
        if (conteudo == null) {
            throw new ConteudoException("Não é possível postar sem conteúdo!");
        }

        if (conteudo.getContent() != null && conteudo.getContent().length() > 280) {
            throw new ConteudoException("[Twitter] Não é possível postar tweets com mais de 280 caracteres");
        }

        if (conteudo.getFiles() != null && conteudo.getFiles().size() > 4) {
            throw new ConteudoException("[Twitter] Não é possível postar tweets com mais de 4 arquivos");
        }

        final byte[][] files = conteudo.getFiles() != null ? conteudo.getFiles().toArray(new byte[0][0]) : new byte[0][0];
        String id  = api.tweet(apiKey, conteudo.getContent(), files);
        return new Publicacao(id, conteudo, "https://twitter.com/" + id, LocalDate.now());
    }

    @Override
    public Estatistica getStats(String idPublicacao) {
        final int[] stats = api.getStats(idPublicacao);
        return new Estatistica(stats[0], stats[1], stats[2], stats[3]);
    }
}
