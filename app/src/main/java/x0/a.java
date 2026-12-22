package x0;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public boolean f47658Suddo;
    public String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public String f47659Sudif;
    public String Sudint;
    public List Sudnew;
    public List Sudtry;

    public final String Suddo() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHit", this.f47658Suddo);
            jSONObject.put("keyWord", this.f47659Sudif);
            jSONObject.put("text", this.Sudfor);
            jSONObject.put("wordType", this.Sudint);
            List list = this.Sudnew;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.Sudnew.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject.put("keyWordList", jSONArray);
            }
            List list2 = this.Sudtry;
            if (list2 != null && list2.size() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = this.Sudtry.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put((Integer) it2.next());
                }
                jSONObject.put("numberList", jSONArray2);
            }
            return jSONObject.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
