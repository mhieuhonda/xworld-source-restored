package io.adjoe.core.net;

import android.view.View;
import io.adjoe.sdk.internal.AdjoeActivity;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdjoeActivity f26260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f26261b;

    public k(AdjoeActivity adjoeActivity, String str) {
        this.f26260a = adjoeActivity;
        this.f26261b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f26260a.b("onSnackbarClick(" + this.f26261b + ");");
    }
}
