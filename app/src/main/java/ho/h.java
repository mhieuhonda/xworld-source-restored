package ho;

import java.io.IOException;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h {
    public long offsetSize() {
        return 0L;
    }

    @NotNull
    public abstract ko.c openOutputStream(@NotNull Response response) throws IOException;
}
