package androidx.privacysandbox.ads.adservices.adselection;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends AdSelectionManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public s(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        android.adservices.adselection.AdSelectionManager adSelectionManager = android.adservices.adselection.AdSelectionManager.get(context);
        Intrinsics.checkNotNullExpressionValue(adSelectionManager, "get(context)");
        super(adSelectionManager);
    }
}
