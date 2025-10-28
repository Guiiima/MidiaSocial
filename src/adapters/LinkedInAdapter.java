package adapters;

import apis.LinkedInAPI;
import exceptions.ConteudoException;
import models.Conteudo;
import models.Estatistica;
import models.Publicacao;

import java.time.LocalDate;
import java.util.Map;

public final class LinkedInAdapter implements IGerenciadorMidiaSocial {
    private final LinkedInAPI api;
    private String apiKey;

    public LinkedInAdapter(final LinkedInAPI api) {
        this.api = api;
    }

    @Override
    public void authenticate(String apiKey) {
        this.apiKey = apiKey;
        System.out.println( "[LinkedInAdapter] autenticado: " + apiKey);
    }

    @Override
    public Publicacao post(Conteudo conteudo) {
        if (conteudo == null) {
            throw new ConteudoException("Não é possível postar sem conteúdo!");
        }

        if (conteudo.getContent() == null || conteudo.getContent().isBlank()) {
            throw new ConteudoException("[LinkedIn] Não é possível postar sem texto!");
        }

        final byte[][] files = conteudo.getFiles() != null ? conteudo.getFiles().toArray(new byte[0][0]) : new byte[0][0];
        String id  = api.post(apiKey, conteudo.getContent(), files);
        return new Publicacao(id, conteudo, "htpps://www.linkedin.com/" + id, LocalDate.now());
    }

    @Override
    public Estatistica getStats(String idPublicacao) {
        final Map<String, Long> stats = api.getStats(idPublicacao);
        return new Estatistica(stats.get("likes").intValue(), stats.get("reposts").intValue(),
                stats.get("comments").intValue(), stats.get("views").intValue());
    }
}
