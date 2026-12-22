package ho;

import java.io.IOException;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface e {
    @NotNull
    <T> T convert(@NotNull ResponseBody responseBody, @NotNull Type type, boolean z10) throws IOException;

    <T> RequestBody convert(T t10) throws IOException;
}
