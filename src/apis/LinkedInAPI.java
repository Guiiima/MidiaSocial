package apis;

import java.util.Arrays;
import java.util.Map;

public final class LinkedInAPI {

    public String post(String apiKey, String text, byte[]... files) {
        System.out.println("[LinkedInAPI] Autenticado: " + apiKey);
        System.out.println("[LinkedInAPI] Post: '" + text + "'");
        System.out.println("[LinkedInAPI] Arquivos:");
        for (byte[] file : files) {
            System.out.println(Arrays.toString(file));
        }

        return "linkedin_" + apiKey;
    }

    public Map<String, Long> getStats(String idPublicacao) {
        return Map.of("likes", 100L, "reposts", 50L, "comments", 10L, "views", 1000L);
    }
}
