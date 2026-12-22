package mo;

import java.util.Map;
import okhttp3.Headers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface h {
    q addAllHeader(@NotNull Map<String, String> map);

    q addAllHeader(Headers headers);

    q addHeader(String str);

    q addHeader(String str, String str2);

    q addNonAsciiHeader(String str, String str2);

    String getHeader(String str);

    Headers getHeaders();

    Headers.Builder getHeadersBuilder();

    q removeAllHeader(String str);

    q setAllHeader(@NotNull Map<String, String> map);

    q setHeader(String str, String str2);

    q setHeadersBuilder(Headers.Builder builder);

    q setNonAsciiHeader(String str, String str2);

    q setRangeHeader(long j10);

    q setRangeHeader(long j10, long j11);
}
