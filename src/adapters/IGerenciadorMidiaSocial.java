package adapters;

import models.Conteudo;
import models.Estatistica;
import models.Publicacao;

public sealed interface IGerenciadorMidiaSocial permits TwitterAdapter,
                                                        InstagramAdapter,
                                                        LinkedInAdapter {

    void authenticate(String apiKey);

    Publicacao post(Conteudo conteudo);

    Estatistica getStats(String idPublicacao);
}
