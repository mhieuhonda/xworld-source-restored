package com.appsflyer.internal;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\u000fJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lcom/appsflyer/internal/AFc1cSDK;", "", "", "values", "()Z", "Landroid/content/Context;", "p0", "Lcom/appsflyer/internal/AFc1cSDK$AFa1uSDK;", "p1", "", "AFKeystoreWrapper", "(Landroid/content/Context;Lcom/appsflyer/internal/AFc1cSDK$AFa1uSDK;)V", "AFInAppEventType", "()V", "AFa1tSDK", "AFa1uSDK"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AFc1cSDK {

    /* JADX INFO: renamed from: AFa1tSDK, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.valueOf;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFc1cSDK$AFa1tSDK, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion valueOf = new Companion();
        private static long AFKeystoreWrapper = 500;

        private Companion() {
        }

        public static long values() {
            return AFKeystoreWrapper;
        }
    }

    public interface AFa1uSDK {
        void AFKeystoreWrapper(@NotNull AFg1vSDK aFg1vSDK);

        void valueOf();
    }

    void AFInAppEventType();

    void AFKeystoreWrapper(@NotNull Context p02, @NotNull AFa1uSDK p12);

    boolean values();
}
