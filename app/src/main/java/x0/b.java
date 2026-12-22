package x0;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public boolean f47660Suddo;
    public String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public ArrayList f47661Sudif;
    public String Sudint = "text";
    public boolean Sudnew = true;
    public boolean Sudtry = true;

    public static b Suddo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        b bVar = new b();
        try {
            JSONObject jSONObject = new JSONObject(str);
            bVar.f47660Suddo = jSONObject.optBoolean("isOpen");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("wordList");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    String string = jSONArrayOptJSONArray.getString(i10);
                    if (!string.isEmpty()) {
                        arrayList.add(string);
                    }
                }
                bVar.f47661Sudif = arrayList;
            }
            bVar.Sudfor = jSONObject.optString("wordLanguage");
            if (!jSONObject.isNull("wordType")) {
                bVar.Sudint = jSONObject.optString("wordType");
            }
            bVar.Sudnew = jSONObject.optBoolean("enableIsHit");
            bVar.Sudtry = jSONObject.optBoolean("enableIsReturnText");
            return bVar;
        } catch (Exception e10) {
            e10.printStackTrace();
            return bVar;
        }
    }
}
