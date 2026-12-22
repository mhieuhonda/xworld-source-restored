package i;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public int f25571Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public d f25572Sudif;

    public abstract void Suddo();

    public void Suddo(JSONObject jSONObject) {
    }

    public abstract void Sudfor();

    public void Sudif() {
    }

    public boolean Suddo(String str, JSONObject jSONObject) {
        return false;
    }

    public final void Sudif(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("obj", this.f25571Suddo);
            jSONObject2.put("cmd", str);
            if (jSONObject != null) {
                jSONObject2.put("data", jSONObject);
            }
            v vVar = this.f25572Sudif.f25556Suddo;
            if (vVar != null) {
                String string = jSONObject2.toString();
                tech.sud.runtime.a.c cVar = vVar.Sudfor;
                if (cVar == null) {
                    return;
                }
                cVar.a("RTObjMsg", string);
            }
        } catch (JSONException unused) {
        }
    }
}
