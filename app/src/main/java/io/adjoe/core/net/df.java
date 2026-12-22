package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeGender;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeUserProfile;
import io.adjoe.sdk.internal.StartupInitializer;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class df extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f26005a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(StartupInitializer startupInitializer, Context context) {
        super(0);
        this.f26005a = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (!d6.f25985b.get()) {
            Context context = this.f26005a;
            LogTag logTag = StartupInitializer.f27776a;
            PlaytimeOptions playtimeOptions = new PlaytimeOptions();
            cf cfVar = (cf) z3.Z.getValue();
            cfVar.getClass();
            Intrinsics.checkNotNullParameter("g", v8.a.DID_METHOD_KEY);
            Intrinsics.checkNotNullParameter("", "defaultValue");
            String str = cfVar.f25970a.get("g", "");
            if (str != null) {
                playtimeOptions.setUserId(str);
            }
            Intrinsics.checkNotNullParameter("bb", v8.a.DID_METHOD_KEY);
            Intrinsics.checkNotNullParameter("", "defaultValue");
            String str2 = cfVar.f25970a.get("bb", "");
            Intrinsics.checkNotNullParameter("bc", v8.a.DID_METHOD_KEY);
            Intrinsics.checkNotNullParameter("", "defaultValue");
            String str3 = cfVar.f25970a.get("bc", "");
            if (str2 == null || str2.length() <= 0) {
                str2 = null;
            }
            PlaytimeGender genderFromBackendResponse = str2 != null ? PlaytimeUserProfile.INSTANCE.getGenderFromBackendResponse(str2) : null;
            if (str3 == null || str3.length() <= 0) {
                str3 = null;
            }
            Date dateG = str3 != null ? io.adjoe.sdk.internal.o.g(str3) : null;
            playtimeOptions.setUserProfile((genderFromBackendResponse == null && dateG == null) ? null : new PlaytimeUserProfile(genderFromBackendResponse, dateG));
            playtimeOptions.setWrapper(((r6) z3.f26781f.getValue()).f26524a.a());
            ((JoeLogger) e7.f26033a.getValue()).debug("Wrapper").withTag(StartupInitializer.f27776a).withData("wrapper", playtimeOptions.getWrapper()).log();
            LogTag logTag2 = k9.f26275a;
            k9.a(context, (String) null, playtimeOptions, InitType.AUTO, new ef(), 32);
        }
        return Unit.INSTANCE;
    }
}
