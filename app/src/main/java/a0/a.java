package a0;

import android.content.SharedPreferences;
import java.util.HashMap;
import tech.sud.base.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public static final HashMap f81Sudif = new HashMap();

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final SharedPreferences f82Suddo;

    public a(String str) {
        this.f82Suddo = Utils.getApp().getSharedPreferences(str, 0);
    }

    public final void Suddo(String str, String str2, boolean z10) {
        if (z10) {
            this.f82Suddo.edit().putString(str, str2).commit();
        } else {
            this.f82Suddo.edit().putString(str, str2).apply();
        }
    }

    public final void Sudfor(String str) {
        this.f82Suddo.edit().remove(str).apply();
    }

    public final void Sudif(String str) {
        this.f82Suddo.edit().putBoolean(str, true).apply();
    }

    public final void Suddo() {
        this.f82Suddo.edit().clear().apply();
    }

    public static a Suddo(String str) {
        a aVar;
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                if (!Character.isWhitespace(str.charAt(i10))) {
                    break;
                }
                i10++;
            } else {
                str = "spUtils";
                break;
            }
        }
        HashMap map = f81Sudif;
        a aVar2 = (a) map.get(str);
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (a.class) {
            try {
                aVar = (a) map.get(str);
                if (aVar == null) {
                    aVar = new a(str);
                    map.put(str, aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }
}
