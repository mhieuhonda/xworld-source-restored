package na;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33450a;

    public b(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f33450a = url;
    }

    @Override // na.a
    @NotNull
    public Request createRequest() {
        return new Request.Builder().url(this.f33450a).build();
    }
}
