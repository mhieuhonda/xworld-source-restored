package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends TopicsManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public w(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        android.adservices.topics.TopicsManager topicsManager = android.adservices.topics.TopicsManager.get(context);
        Intrinsics.checkNotNullExpressionValue(topicsManager, "get(context)");
        super(topicsManager);
    }

    @Override // androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon
    @NotNull
    public GetTopicsRequest convertRequest$ads_adservices_release(@NotNull b request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return g.INSTANCE.convertRequestWithRecordObservation$ads_adservices_release(request);
    }
}
