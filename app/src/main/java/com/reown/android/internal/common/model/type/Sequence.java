package com.reown.android.internal.common.model.type;

import com.reown.android.internal.common.model.Expiry;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/reown/android/internal/common/model/type/Sequence;", "", "Lq8/e;", "getTopic", "()Lq8/e;", PushMessagingService.KEY_TOPIC, "Lcom/reown/android/internal/common/model/Expiry;", "getExpiry", "()Lcom/reown/android/internal/common/model/Expiry;", "expiry", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Sequence {
    @NotNull
    Expiry getExpiry();

    @NotNull
    e getTopic();
}
