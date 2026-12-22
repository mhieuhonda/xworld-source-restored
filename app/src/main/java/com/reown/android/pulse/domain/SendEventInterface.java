package com.reown.android.pulse.domain;

import com.reown.android.pulse.model.SDKType;
import com.reown.android.pulse.model.properties.Props;
import com.tapjoy.TapjoyConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J7\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/reown/android/pulse/domain/SendEventInterface;", "", "send", "", "props", "Lcom/reown/android/pulse/model/properties/Props;", "sdkType", "Lcom/reown/android/pulse/model/SDKType;", TapjoyConstants.TJC_TIMESTAMP, "", "id", "(Lcom/reown/android/pulse/model/properties/Props;Lcom/reown/android/pulse/model/SDKType;Ljava/lang/Long;Ljava/lang/Long;)V", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SendEventInterface {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void send(@NotNull Props props, @NotNull SDKType sdkType, Long timestamp, Long id2);
}
