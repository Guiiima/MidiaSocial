import adapters.IGerenciadorMidiaSocial;
import adapters.InstagramAdapter;
import adapters.LinkedInAdapter;
import adapters.TwitterAdapter;
import apis.InstagramAPI;
import apis.LinkedInAPI;
import apis.TwitterAPI;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public final class SocialMediaFactory {
    private final Map<String, IGerenciadorMidiaSocial> adapters;

    public SocialMediaFactory(Properties config) {
        this.adapters = new HashMap<>();

        if (config.containsKey("twitter.api.key")) {
            final IGerenciadorMidiaSocial adapter = new TwitterAdapter(new TwitterAPI());
            adapter.authenticate(config.getProperty("twitter.api.key"));
            this.adapters.put("twitter", adapter);
        }

        if (config.containsKey("instagram.api.key")) {
            final IGerenciadorMidiaSocial adapter = new InstagramAdapter(new InstagramAPI());
            adapter.authenticate(config.getProperty("instagram.api.key"));
            this.adapters.put("instagram", adapter);
        }

        if (config.containsKey("linkedin.api.key")) {
            final IGerenciadorMidiaSocial adapter = new LinkedInAdapter(new LinkedInAPI());
            adapter.authenticate(config.getProperty("linkedin.api.key"));
            this.adapters.put("linkedin", adapter);
        }
    }

    public IGerenciadorMidiaSocial getAdapter(String name) {
        return this.adapters.get(name.toLowerCase());
    }
}
