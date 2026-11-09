package com.dreggcake.src.Utility;

import com.dreggcake.src.Config.Config;
import java.util.List;

public class ConfigServerIpProvider implements ServerIpProvider {

    private static final String JAVA_KEY = "messages.ips.java";
    private static final String BEDROCK_KEY = "messages.ips.bedrock";
    private static final String PORT_KEY = "messages.port";
    private static final int DEFAULT_PORT = 29032;

    @Override
    public List<String> javaIps() {
        return Config.getStringList(JAVA_KEY);
    }

    @Override
    public List<String> bedrockIps() {
        return Config.getStringList(BEDROCK_KEY);
    }

    @Override
    public int port() {
        return Config.getInt(PORT_KEY, DEFAULT_PORT);
    }
}
