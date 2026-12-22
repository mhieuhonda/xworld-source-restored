package ho;

import android.content.Context;
import android.net.Uri;
import java.io.FileNotFoundException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import rxhttp.wrapper.utils.p;
import rxhttp.wrapper.utils.q;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f25548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f25549b;

    public k(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f25548a = context;
        this.f25549b = uri;
    }

    @Override // ho.h
    public long offsetSize() {
        return p.length(this.f25549b, this.f25548a);
    }

    @Override // ho.h
    @NotNull
    public ko.c openOutputStream(@NotNull Response response) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(response, "response");
        ko.c cVarOpen = ko.c.open(this.f25548a, this.f25549b, q.isPartialContent(response));
        Intrinsics.checkNotNullExpressionValue(cVarOpen, "open(...)");
        return cVarOpen;
    }
}
