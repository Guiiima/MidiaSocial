package models;

import java.time.LocalDate;

public final class Publicacao {
    private String idPublicacao;
    private Conteudo content;
    private String url;
    private LocalDate date;

    public Publicacao(final String idPublicacao,
                      final Conteudo content,
                      final String url,
                      final LocalDate date) {
        this.idPublicacao = idPublicacao;
        this.content = content;
        this.url = url;
        this.date = date;
    }

    public String getIdPublicacao() {
        return idPublicacao;
    }

    public Conteudo getContent() {
        return content;
    }

    public String getUrl() {
        return url;
    }

    public LocalDate getDate() {
        return date;
    }
}
