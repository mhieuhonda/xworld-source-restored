package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 extends TopicsManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public b0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) x.a());
        Intrinsics.checkNotNullExpressionValue(systemService, "context.getSystemService…opicsManager::class.java)");
        super(y.a(systemService));
    }

    @Override // androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon
    @NotNull
    public GetTopicsRequest convertRequest$ads_adservices_release(@NotNull b request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return g.INSTANCE.convertRequestWithRecordObservation$ads_adservices_release(request);
    }
}
