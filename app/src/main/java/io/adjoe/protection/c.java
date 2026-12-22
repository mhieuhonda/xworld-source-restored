package io.adjoe.protection;

import android.content.Context;
import io.adjoe.protection.e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
final class c extends e.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f27441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f27442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f27443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f27444d;

    public c(m mVar, Context context, boolean z10, String str) {
        this.f27441a = mVar;
        this.f27442b = context;
        this.f27443c = z10;
        this.f27444d = str;
    }

    @Override // io.adjoe.protection.e.d
    public final void a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("integrityCPN");
        AdjoeProtectionLibrary.f27381a.a("init_success", this.f27441a);
        AdjoeProtectionLibrary.a(this.f27442b, strOptString, this.f27443c);
        AdjoeProtectionLibrary.c(this.f27444d, AdjoeProtectionLibrary.f27383c);
    }

    @Override // io.adjoe.protection.e.c
    public final void a(Exception exc) {
        AdjoeProtectionLibrary.f27381a.a("init_fail", this.f27441a, exc);
        AdjoeProtectionLibrary.c(new AdjoeProtectionException("Could not post update", exc));
        AdjoeProtectionLibrary.f27391k = false;
    }
}
