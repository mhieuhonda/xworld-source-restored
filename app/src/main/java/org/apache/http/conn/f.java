package org.apache.http.conn;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public interface f {
    void abortConnection() throws IOException;

    void releaseConnection() throws IOException;
}
