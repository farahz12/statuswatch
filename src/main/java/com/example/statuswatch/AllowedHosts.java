package com.example.statuswatch;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AllowedHosts {

    private final List<String> allowed;

    public AllowedHosts(@Value("${app.allowed-hosts}") List<String> allowed) {
        this.allowed = allowed;
    }

    public boolean accepts(String url) {
        try {
            URI uri = new URI(url);
            boolean http = "http".equalsIgnoreCase(uri.getScheme());
            boolean https = "https".equalsIgnoreCase(uri.getScheme());
            if ((!http && !https) || uri.getHost() == null) {
                return false;
            }
            int port = uri.getPort();
            if (port == -1) {
                port = https ? 443 : 80;
            }
            return allowed.contains(uri.getHost().toLowerCase() + ":" + port);
        } catch (URISyntaxException e) {
            return false;
        }
    }
}