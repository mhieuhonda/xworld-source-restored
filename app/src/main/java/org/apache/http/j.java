package org.apache.http;

/* JADX INFO: loaded from: classes7.dex */
public interface j {
    Object getMetric(String str);

    long getReceivedBytesCount();

    long getRequestCount();

    long getResponseCount();

    long getSentBytesCount();

    void reset();
}
