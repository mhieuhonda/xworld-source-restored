package com.appsflyer.internal;

import java.text.ParseException;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ\u001b\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002H'¢\u0006\u0004\b\u0006\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lcom/appsflyer/internal/AFh1fSDK;", "", "", "", "AFKeystoreWrapper", "()Ljava/util/Map;", "AFInAppEventParameterName", "", "values", "()V", "valueOf", "AFa1zSDK"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AFh1fSDK {

    /* JADX INFO: renamed from: AFa1zSDK, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.AFKeystoreWrapper;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFh1fSDK$AFa1zSDK, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion AFKeystoreWrapper = new Companion();

        private Companion() {
        }
    }

    @NotNull
    Map<String, Object> AFInAppEventParameterName();

    @NotNull
    Map<String, Object> AFKeystoreWrapper() throws ParseException;

    void valueOf();

    void values();
}
