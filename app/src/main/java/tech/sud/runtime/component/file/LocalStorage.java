package tech.sud.runtime.component.file;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.face.ModuleDescriptor;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import tech.sud.runtime.core.b;

/* JADX INFO: loaded from: classes8.dex */
public class LocalStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SharedPreferences f46316a;

    public LocalStorage(String str) {
        this.f46316a = null;
        Context contextB = b.b();
        if (contextB == null) {
            return;
        }
        this.f46316a = contextB.getSharedPreferences(str, 0);
    }

    public void clear() {
        SharedPreferences sharedPreferences = this.f46316a;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public String getItem(String str) {
        SharedPreferences sharedPreferences = this.f46316a;
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.getString(str, null);
    }

    public String getItemKeyList() {
        SharedPreferences sharedPreferences = this.f46316a;
        if (sharedPreferences == null) {
            return "";
        }
        try {
            Map<String, ?> all = sharedPreferences.getAll();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("limitSize", ModuleDescriptor.MODULE_VERSION);
            jSONObject.put("currentSize", all.size() * 10);
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = all.keySet().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put(UserMetadata.KEYDATA_FILENAME, jSONArray);
            return jSONObject.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public void removeItem(String str) {
        SharedPreferences sharedPreferences = this.f46316a;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public void setItem(String str, String str2) {
        SharedPreferences sharedPreferences = this.f46316a;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }
}
