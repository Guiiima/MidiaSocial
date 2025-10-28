package models;

import java.util.List;

public final class Conteudo {
    private String content;
    private List<byte[]> files;

    public Conteudo(final String content,
                    final List<byte[]> files) {
        this.content = content;
        this.files = files;
    }

    public String getContent() {
        return content;
    }

    public List<byte[]> getFiles() {
        return files;
    }
}
