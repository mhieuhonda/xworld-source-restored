package mo;

import java.util.List;
import java.util.Map;
import okhttp3.CacheControl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface j {
    q add(String str, Object obj);

    q addAll(@NotNull Map<String, ?> map);

    q addAllEncodedQuery(String str, List<?> list);

    q addAllEncodedQuery(@NotNull Map<String, ?> map);

    q addAllQuery(String str, List<?> list);

    q addAllQuery(@NotNull Map<String, ?> map);

    q addEncodedPath(String str, Object obj);

    q addEncodedQuery(String str, Object obj);

    q addPath(String str, Object obj);

    q addQuery(String str, Object obj);

    q cacheControl(CacheControl cacheControl);

    boolean isAssemblyEnabled();

    q removeAllQuery(String str);

    q setAssemblyEnabled(boolean z10);

    q setEncodedQuery(String str, Object obj);

    q setQuery(String str, Object obj);

    q setUrl(@NotNull String str);

    <T> q tag(Class<? super T> cls, T t10);

    q tag(Object obj);
}
