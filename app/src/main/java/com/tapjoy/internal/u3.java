package com.tapjoy.internal;

import com.tapjoy.internal.k3;
import com.tapjoy.internal.r3;
import j$.util.DesugarCollections;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class u3 extends q3 {
    public u3(r3.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(bVar, hashSet, jSONObject, j10);
    }

    @Override // com.tapjoy.internal.r3, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        v2 v2Var = v2.f23250c;
        if (v2Var != null) {
            for (q2 q2Var : DesugarCollections.unmodifiableCollection(v2Var.f23251a)) {
                if (this.f23097c.contains(q2Var.f23094h)) {
                    k3 k3Var = q2Var.f23091e;
                    if (this.f23099e >= k3Var.f22862e) {
                        k3.a aVar = k3Var.f22861d;
                        k3.a aVar2 = k3.a.AD_STATE_NOTVISIBLE;
                        if (aVar != aVar2) {
                            k3Var.f22861d = aVar2;
                            a3.f22331a.b(k3Var.e(), str);
                        }
                    }
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    public /* synthetic */ String doInBackground(Object[] objArr) {
        return this.f23098d.toString();
    }
}
