package qj;

import androidx.appcompat.app.d0;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mj.a f43557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f43558b;

    public a(@NotNull mj.a _koin) {
        Intrinsics.checkNotNullParameter(_koin, "_koin");
        this.f43557a = _koin;
        this.f43558b = new HashMap();
    }

    public final void close() {
        Collection collectionValues = this.f43558b.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        if (it.hasNext()) {
            d0.a(it.next());
            throw null;
        }
    }

    public final /* synthetic */ <T extends b> T getExtension(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        b bVar = getExtensions().get(id2);
        Intrinsics.reifiedOperationMarker(2, o5.a.GPS_DIRECTION_TRUE);
        d0.a(bVar);
        throw new IllegalStateException(("Koin extension '" + id2 + "' not found.").toString());
    }

    public final /* synthetic */ <T extends b> T getExtensionOrNull(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        b bVar = getExtensions().get(id2);
        Intrinsics.reifiedOperationMarker(2, o5.a.GPS_DIRECTION_TRUE);
        d0.a(bVar);
        return null;
    }

    @NotNull
    public final HashMap<String, b> getExtensions() {
        return this.f43558b;
    }

    @NotNull
    public final mj.a get_koin$koin_core() {
        return this.f43557a;
    }

    public final <T extends b> void registerExtension(@NotNull String id2, @NotNull T extension) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(extension, "extension");
        this.f43558b.put(id2, extension);
        extension.a(this.f43557a);
    }

    public static /* synthetic */ void getExtensions$annotations() {
    }
}
