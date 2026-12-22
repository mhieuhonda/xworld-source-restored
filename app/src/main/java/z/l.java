package z;

import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static final String f48052Suddo = "SudGIP ".concat(l.class.getSimpleName());

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public static final ArrayList f48053Sudif = new ArrayList();

    public static String Suddo(int i10, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret_code", i10);
            jSONObject.put("ret_msg", str);
            return jSONObject.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
