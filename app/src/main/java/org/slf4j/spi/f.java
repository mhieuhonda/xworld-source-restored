package org.slf4j.spi;

/* JADX INFO: loaded from: classes7.dex */
public interface f {
    hk.a getLoggerFactory();

    d getMDCAdapter();

    hk.b getMarkerFactory();

    String getRequestedApiVersion();

    void initialize();
}
