package com.dreggcake.src.Utility;

import java.util.List;

/**
 * Provides the configured server addresses for the {@code !ip} / {@code ip?} command.
 * <p>
 * Implementations decide where the addresses come from (config file, database, etc.).
 * The IP command depends on this interface, not on a concrete source (Dependency Inversion).
 */
public interface ServerIpProvider {
    List<String> javaIps();

    List<String> bedrockIps();

    int port();
}
