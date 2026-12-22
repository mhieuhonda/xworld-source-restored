package androidx.privacysandbox.ads.adservices.adid;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends AdIdManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) d.a());
        Intrinsics.checkNotNullExpressionValue(systemService, "context.getSystemService….AdIdManager::class.java)");
        super(e.a(systemService));
    }
}
