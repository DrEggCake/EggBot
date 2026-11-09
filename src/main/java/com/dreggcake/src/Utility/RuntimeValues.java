package com.dreggcake.src.Utility;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Config values that can change at runtime via config reload.
 */
public final class RuntimeValues {

    public static List<String> JAVA_IPS = List.of();
    public static List<String> BEDROCK_IPS = List.of();
    public static String STORE;
    public static int PORT = 29032;

    private RuntimeValues() {
    }

    public static void reload() {
        System.out.println("========== Loading Runtime Config Values ==========");
        ServerIpProvider provider = new ConfigServerIpProvider();
        JAVA_IPS = toSafeList(provider.javaIps());
        BEDROCK_IPS = toSafeList(provider.bedrockIps());
        STORE = ConfigResolver.requireString("messages.store");
        PORT = provider.port();
        System.out.println("JAVA_IPS = " + JAVA_IPS);
        System.out.println("BEDROCK_IPS = " + BEDROCK_IPS);
        System.out.println("PORT = " + PORT);
        System.out.println("========== Loading Runtime Config Values Finished ==========");
    }

    private static List<String> toSafeList(List<String> list) {
        if (list == null) {
            return List.of();
        }
        return list.stream()
                .filter(java.util.Objects::nonNull)
                .collect(Collectors.toList());
    }
}
