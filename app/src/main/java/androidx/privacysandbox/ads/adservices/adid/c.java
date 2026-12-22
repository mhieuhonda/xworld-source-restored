package androidx.privacysandbox.ads.adservices.adid;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends AdIdManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        android.adservices.adid.AdIdManager adIdManager = android.adservices.adid.AdIdManager.get(context);
        Intrinsics.checkNotNullExpressionValue(adIdManager, "get(context)");
        super(adIdManager);
    }
}
