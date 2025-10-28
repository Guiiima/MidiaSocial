import models.Conteudo;
import models.Estatistica;
import models.Publicacao;

import java.util.Collections;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        Properties config = new Properties();
        config.setProperty("twitter.api.key", "key_twitter_12345");
        config.setProperty("instagram.api.key", "key_instagram_12345");
        config.setProperty("linkedin.api.key", "linkedin_key_12345");

        SocialMediaFactory factory = new SocialMediaFactory(config);
        Gerenciador gerenciador = new Gerenciador(factory);

        Conteudo postTwitter = new Conteudo("Olá Mundo! Este é um post via Adapter Pattern.", null);
        Conteudo postInstagram = new Conteudo("Confira nossa nova logo!", Collections.singletonList(new byte[2048]));
        Conteudo postLinkedIn = new Conteudo("Estamos contratando! Veja nosso artigo sobre cultura empresarial.", null);

        Publicacao publicacaoTwitter = gerenciador.post("twitter", postTwitter);
        Publicacao publicacaoInstagram = gerenciador.post("instagram", postInstagram);
        Publicacao publicacaoLinkedIn = gerenciador.post("linkedin", postLinkedIn);

        Estatistica estatisticaTwitter = gerenciador.getStats("twitter", publicacaoTwitter.getIdPublicacao());
        Estatistica estatisticaInstagram = gerenciador.getStats("instagram", publicacaoInstagram.getIdPublicacao());
        Estatistica estatisticaLinkedIn = gerenciador.getStats("linkedin", publicacaoLinkedIn.getIdPublicacao());

        System.out.println("-".repeat(100));

        System.out.println(estatisticaTwitter);
        System.out.println(estatisticaInstagram);
        System.out.println(estatisticaLinkedIn);
    }
}