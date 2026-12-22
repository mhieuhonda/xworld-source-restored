package androidx.privacysandbox.ads.adservices.adselection;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends AdSelectionManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public v(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) t.a());
        Intrinsics.checkNotNullExpressionValue(systemService, "context.getSystemService…ctionManager::class.java)");
        super(u.a(systemService));
    }
}
