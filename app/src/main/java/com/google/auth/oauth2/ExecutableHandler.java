package com.google.auth.oauth2;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
interface ExecutableHandler {

    public interface ExecutableOptions {
        Map<String, String> getEnvironmentMap();

        String getExecutableCommand();

        int getExecutableTimeoutMs();

        String getOutputFilePath();
    }

    String retrieveTokenFromExecutable(ExecutableOptions executableOptions) throws IOException;
}
