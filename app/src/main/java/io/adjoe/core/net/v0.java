package io.adjoe.core.net;

import android.content.Context;
import android.widget.FrameLayout;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 extends g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f26634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r5 f26635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f26636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f26637e;

    public v0(c1 c1Var, Context context, r5 r5Var, FrameLayout frameLayout) {
        this.f26637e = c1Var;
        this.f26634b = context;
        this.f26635c = r5Var;
        this.f26636d = frameLayout;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        ((JoeLogger) e7.f26033a.getValue()).debug("JSONObject").withTag(c1.f25927n).withData(io.adjoe.sdk.internal.o.a("response", jSONObject)).log();
        try {
            if (jSONObject.has("Campaigns") && jSONObject.get("Campaigns") != JSONObject.NULL) {
                JSONArray jSONArray = jSONObject.getJSONArray("Campaigns");
                ArrayList<lg> arrayList = new ArrayList();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    arrayList.add(new lg(jSONArray.getJSONObject(i10)));
                }
                for (lg lgVar : arrayList) {
                    this.f26637e.a(this.f26634b, lgVar.f26311b, lgVar.f26312c, this.f26635c, new u0(this, lgVar));
                }
            }
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Pokemon"), new LogTag[]{c1.f25927n}, e10);
        }
    }
}
