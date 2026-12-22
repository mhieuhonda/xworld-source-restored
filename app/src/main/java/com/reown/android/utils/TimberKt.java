package com.reown.android.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.logging.h;
import so.a;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"plantTimber", "", "android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TimberKt {

    /* JADX INFO: renamed from: com.reown.android.utils.TimberKt$plantTimber$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/reown/android/utils/TimberKt$plantTimber$1", "Lso/a$a;", "", h.PRIORITY_KEY, "", "tag", "message", "", "t", "", "log", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 extends a.C0663a {
        @Override // so.a.C0663a, so.a.c
        public void log(int priority, String tag, String message, Throwable t10) {
            Intrinsics.checkNotNullParameter(message, "message");
            super.log(priority, "WalletConnectV2", message, t10);
        }
    }

    public static final void plantTimber() {
    }
}
