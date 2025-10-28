package apis;

import java.util.Arrays;
import java.util.UUID;

public final class InstagramAPI {

    public String post(String apiKey, String caption, byte[]... files) {
        System.out.println("[InstagramAPI] Autenticado: " + apiKey);
        System.out.println("[InstagramAPI] Post: '" + caption + "'");
        System.out.println("[InstagramAPI] Arquivos:");
        for (byte[] file : files) {
            System.out.println(Arrays.toString(file));
        }

        return "instagram_" + UUID.randomUUID();
    }

    public int[] getStats(String idPublicacao) {
        return new int[]{(int) (Math.random() * 100), (int) (Math.random() * 100),
                (int) (Math.random() * 100), (int) (Math.random() * 100)};
    }
}
