package ho;

import com.google.api.client.json.Json;
import java.io.IOException;
import java.lang.reflect.Type;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface g extends e {
    public static final MediaType MEDIA_TYPE = MediaType.get(Json.MEDIA_TYPE);

    @Override // ho.e
    @NotNull
    /* synthetic */ Object convert(@NotNull ResponseBody responseBody, @NotNull Type type, boolean z10) throws IOException;

    @Override // ho.e
    /* bridge */ /* synthetic */ RequestBody convert(Object obj) throws IOException;
}
