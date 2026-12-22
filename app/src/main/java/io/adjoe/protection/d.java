package io.adjoe.protection;

import android.content.Context;
import com.vk.silentauth.SilentAuthInfo;
import io.adjoe.protection.e;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
final class d extends e.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f27499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f27500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f27501c;

    public d(m mVar, Context context, boolean z10) {
        this.f27499a = mVar;
        this.f27500b = context;
        this.f27501c = z10;
    }

    @Override // io.adjoe.protection.e.d
    public final void a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString(SilentAuthInfo.KEY_UUID);
            String unused = AdjoeProtectionLibrary.f27383c = jSONObject.getString("externalUserId");
            String strOptString = jSONObject.optString("integrityCPN");
            this.f27499a.a("user_uuid", string);
            AdjoeProtectionLibrary.f27381a.a("init_success", this.f27499a);
            this.f27500b.getSharedPreferences("adjoe-protection", 0).edit().putBoolean("create-finished", true).putString(SilentAuthInfo.KEY_UUID, string).commit();
            AdjoeProtectionLibrary.a(this.f27500b, strOptString, this.f27501c);
            AdjoeProtectionLibrary.c(string, AdjoeProtectionLibrary.f27383c);
        } catch (JSONException e10) {
            AdjoeProtectionLibrary.f27381a.a("init_fail", this.f27499a, e10);
            AdjoeProtectionLibrary.c(new AdjoeProtectionException("Can not get user ids", e10));
            AdjoeProtectionLibrary.f27391k = false;
        }
    }

    @Override // io.adjoe.protection.e.c
    public final void a(Exception exc) {
        AdjoeProtectionLibrary.f27381a.a("init_fail", this.f27499a, exc);
        AdjoeProtectionLibrary.c(new AdjoeProtectionException("Could not post create", exc));
        AdjoeProtectionLibrary.f27391k = false;
    }
}
