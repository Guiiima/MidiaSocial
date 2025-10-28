package apis;

import java.util.Arrays;
import java.util.UUID;

public final class TwitterAPI {

    public String tweet(String apiKey, String text, byte[]... files) {
        System.out.println("[TwitterAPI] Autenticado: " + apiKey);
        System.out.println("[TwitterAPI] Tweet: '" + text + "'");
        System.out.println("[TwitterAPI] Arquivos:");
        for (byte[] file : files) {
            System.out.println(Arrays.toString(file));
        }

        return "tweet_" + UUID.randomUUID();
    }

    public int[] getStats(String idPublicacao) {
        return new int[]{(int) (Math.random() * 100), (int) (Math.random() * 100),
                (int) (Math.random() * 100), (int) (Math.random() * 100)};
    }
}
