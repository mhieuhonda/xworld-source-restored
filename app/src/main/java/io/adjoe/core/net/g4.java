package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g4 implements RewardsConnectRegistrationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j4 f26114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f26115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f26116c;

    public g4(j4 j4Var, Activity activity, boolean z10) {
        this.f26114a = j4Var;
        this.f26115b = activity;
        this.f26116c = z10;
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onFailure(RewardsConnectRegistrationFailureException e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        j4 j4Var = this.f26114a;
        j4Var.f26233j = false;
        j4Var.f26230g.f26195a.set("iaf", true);
        Iterator it = this.f26114a.f26234k.iterator();
        while (it.hasNext()) {
            ((RewardsConnectRegistrationListener) it.next()).onFailure(e10);
        }
        this.f26114a.f26234k.clear();
        Intrinsics.checkNotNullParameter("playtime_login_cancelled_by_the_user", "name");
        this.f26114a.f26229f.a(this.f26115b, new c9("playtime_login_cancelled_by_the_user", d9.f25990a));
        if (!this.f26116c) {
            dd ddVar = this.f26114a.f26231h;
            Activity activity = this.f26115b;
            ddVar.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            ddVar.a(activity, u6.f26614g, u6.f26615h);
        }
        this.f26114a.b();
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onSuccess() {
        j0 j0Var = this.f26114a.f26226c;
        j0Var.f26219a.set("iua", true);
        j0Var.f26220b = true;
        this.f26114a.f26230g.f26195a.set("iaf", true);
        Iterator it = this.f26114a.f26234k.iterator();
        while (it.hasNext()) {
            ((RewardsConnectRegistrationListener) it.next()).onSuccess();
        }
        this.f26114a.f26234k.clear();
        Intrinsics.checkNotNullParameter("playtime_login_screen_registration", "name");
        this.f26114a.f26229f.a(this.f26115b, new c9("playtime_login_screen_registration", d9.f25990a));
        if (!this.f26116c) {
            dd ddVar = this.f26114a.f26231h;
            Activity activity = this.f26115b;
            ddVar.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            ddVar.a(activity, u6.f26612e, u6.f26613f);
        }
        this.f26114a.b();
    }
}
