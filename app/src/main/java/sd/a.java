package sd;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final int DEFAULT_CONNECT_TIMEOUT = 7000;
    public static final int DEFAULT_MAX_RETRY_COUNT = 0;
    public static final int DEFAULT_READ_TIMEOUT = 7000;

    /* JADX INFO: renamed from: sd.a$a, reason: collision with other inner class name */
    public interface InterfaceC0661a {
        int getCode() throws IOException;

        @NonNull
        InputStream getContent() throws IOException;

        String getContentEncoding();

        long getContentLength();

        String getContentType();

        String getHeaderField(@NonNull String str);

        int getHeaderFieldInt(@NonNull String str, int i10);

        long getHeaderFieldLong(@NonNull String str, long j10);

        String getHeadersString();

        String getMessage() throws IOException;

        boolean isContentChunked();

        void releaseConnection();
    }

    @NonNull
    a addExtraHeaders(Map<String, String> map);

    boolean canRetry(@NonNull Throwable th2);

    Map<String, String> getAddExtraHeaders();

    int getConnectTimeout();

    Map<String, String> getExtraHeaders();

    int getMaxRetryCount();

    int getReadTimeout();

    @NonNull
    InterfaceC0661a getResponse(String str) throws IOException;

    String getUserAgent();

    @NonNull
    a setConnectTimeout(int i10);

    @NonNull
    a setExtraHeaders(Map<String, String> map);

    @NonNull
    a setMaxRetryCount(int i10);

    @NonNull
    a setReadTimeout(int i10);

    @NonNull
    a setUserAgent(String str);
}
