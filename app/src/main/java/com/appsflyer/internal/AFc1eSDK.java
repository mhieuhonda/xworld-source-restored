package com.appsflyer.internal;

import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import com.appsflyer.internal.AFh1aSDK;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class AFc1eSDK {
    public static Uri values(Intent intent) {
        if (intent == null) {
            return null;
        }
        AFh1aSDK aFh1aSDK = new AFh1aSDK(intent);
        Intrinsics.checkNotNullParameter("android.intent.extra.REFERRER", "");
        AFh1aSDK.AnonymousClass4 anonymousClass4 = new Function0() { // from class: com.appsflyer.internal.AFh1aSDK.4
            private /* synthetic */ String $AFInAppEventType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(String str) {
                super(0);
                str = str;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventParameterName */
            public final Parcelable invoke() {
                return AFh1aSDK.this.AFInAppEventType.getParcelableExtra(str);
            }
        };
        StringBuilder sb2 = new StringBuilder("Error while trying to read ");
        sb2.append("android.intent.extra.REFERRER");
        sb2.append(" extra from intent");
        Uri uri = (Uri) ((Parcelable) aFh1aSDK.valueOf(anonymousClass4, sb2.toString(), null, true));
        if (uri != null) {
            return uri;
        }
        String strAFKeystoreWrapper = aFh1aSDK.AFKeystoreWrapper("android.intent.extra.REFERRER_NAME");
        if (strAFKeystoreWrapper != null) {
            return Uri.parse(strAFKeystoreWrapper);
        }
        return null;
    }
}
