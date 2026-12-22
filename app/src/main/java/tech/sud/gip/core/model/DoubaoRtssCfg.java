package tech.sud.gip.core.model;

import android.text.TextUtils;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
public class DoubaoRtssCfg {
    public String access_key;
    public String app_key;
    public JSONArray languages;
    public String model_name;
    public String resource_id;
    public String url;

    public boolean canRecognitionLanguage(String str) {
        JSONArray jSONArray;
        if (!TextUtils.isEmpty(str) && (jSONArray = this.languages) != null && jSONArray.length() != 0) {
            for (int i10 = 0; i10 < this.languages.length(); i10++) {
                if (str.equals(this.languages.optString(i10))) {
                    return true;
                }
            }
        }
        return false;
    }
}
