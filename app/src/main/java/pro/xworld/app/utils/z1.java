package pro.xworld.app.utils;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import pro.xworld.app.WorldApplication;

/* JADX INFO: loaded from: classes8.dex */
public class z1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f41631b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f41632a;

    public z1(String str, int i10) {
        this.f41632a = WorldApplication.INSTANCE.instance().getSharedPreferences(str, i10);
    }

    public static boolean a(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!Character.isWhitespace(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static z1 getInstance() {
        return getInstance("", 0);
    }

    public void clear() {
        clear(false);
    }

    public boolean contains(@NonNull String str) {
        return this.f41632a.contains(str);
    }

    public Map<String, ?> getAll() {
        return this.f41632a.getAll();
    }

    public boolean getBoolean(@NonNull String str) {
        return getBoolean(str, false);
    }

    public float getFloat(@NonNull String str) {
        return getFloat(str, -1.0f);
    }

    public int getInt(@NonNull String str) {
        return getInt(str, -1);
    }

    public long getLong(@NonNull String str) {
        return getLong(str, -1L);
    }

    public <T> T getObject(String str, Class<T> cls) {
        if (!contains(str)) {
            return null;
        }
        try {
            return (T) new Gson().fromJson(this.f41632a.getString(str, ""), (Class) cls);
        } catch (JsonSyntaxException unused) {
            return null;
        }
    }

    public String getString(@NonNull String str) {
        return getString(str, "");
    }

    public Set<String> getStringSet(@NonNull String str) {
        return getStringSet(str, Collections.EMPTY_SET);
    }

    public void put(@NonNull String str, String str2) {
        put(str, str2, false);
    }

    public void putObject(String str, Object obj) {
        if (obj == null) {
            return;
        }
        this.f41632a.edit().putString(str, new Gson().toJson(obj)).apply();
    }

    public void remove(@NonNull String str) {
        remove(str, false);
    }

    public static z1 getInstance(int i10) {
        return getInstance("", i10);
    }

    public void clear(boolean z10) {
        if (z10) {
            this.f41632a.edit().clear().commit();
        } else {
            this.f41632a.edit().clear().apply();
        }
    }

    public boolean getBoolean(@NonNull String str, boolean z10) {
        return !contains(str) ? z10 : this.f41632a.getBoolean(str, z10);
    }

    public float getFloat(@NonNull String str, float f10) {
        return !contains(str) ? f10 : this.f41632a.getFloat(str, f10);
    }

    public int getInt(@NonNull String str, int i10) {
        return !contains(str) ? i10 : this.f41632a.getInt(str, i10);
    }

    public long getLong(@NonNull String str, long j10) {
        return !contains(str) ? j10 : this.f41632a.getLong(str, j10);
    }

    public String getString(@NonNull String str, String str2) {
        return !contains(str) ? str2 : this.f41632a.getString(str, str2);
    }

    public Set<String> getStringSet(@NonNull String str, Set<String> set) {
        return !contains(str) ? set : this.f41632a.getStringSet(str, set);
    }

    public void put(@NonNull String str, String str2, boolean z10) {
        if (z10) {
            this.f41632a.edit().putString(str, str2).commit();
        } else {
            this.f41632a.edit().putString(str, str2).apply();
        }
    }

    public void remove(@NonNull String str, boolean z10) {
        if (z10) {
            this.f41632a.edit().remove(str).commit();
        } else {
            this.f41632a.edit().remove(str).apply();
        }
    }

    public static z1 getInstance(String str) {
        return getInstance(str, 0);
    }

    public static z1 getInstance(String str, int i10) {
        z1 z1Var;
        if (a(str)) {
            str = "spUtils";
        }
        Map map = f41631b;
        z1 z1Var2 = (z1) map.get(str);
        if (z1Var2 != null) {
            return z1Var2;
        }
        synchronized (z1.class) {
            try {
                z1Var = (z1) map.get(str);
                if (z1Var == null) {
                    z1Var = new z1(str, i10);
                    map.put(str, z1Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z1Var;
    }

    public void put(@NonNull String str, int i10) {
        put(str, i10, false);
    }

    public void put(@NonNull String str, int i10, boolean z10) {
        if (z10) {
            this.f41632a.edit().putInt(str, i10).commit();
        } else {
            this.f41632a.edit().putInt(str, i10).apply();
        }
    }

    public void put(@NonNull String str, long j10) {
        put(str, j10, false);
    }

    public void put(@NonNull String str, long j10, boolean z10) {
        if (z10) {
            this.f41632a.edit().putLong(str, j10).commit();
        } else {
            this.f41632a.edit().putLong(str, j10).apply();
        }
    }

    public void put(@NonNull String str, float f10) {
        put(str, f10, false);
    }

    public void put(@NonNull String str, float f10, boolean z10) {
        if (z10) {
            this.f41632a.edit().putFloat(str, f10).commit();
        } else {
            this.f41632a.edit().putFloat(str, f10).apply();
        }
    }

    public void put(@NonNull String str, boolean z10) {
        put(str, z10, false);
    }

    public void put(@NonNull String str, boolean z10, boolean z11) {
        if (z11) {
            this.f41632a.edit().putBoolean(str, z10).commit();
        } else {
            this.f41632a.edit().putBoolean(str, z10).apply();
        }
    }

    public void put(@NonNull String str, Set<String> set) {
        put(str, set, false);
    }

    public void put(@NonNull String str, Set<String> set, boolean z10) {
        if (z10) {
            this.f41632a.edit().putStringSet(str, set).commit();
        } else {
            this.f41632a.edit().putStringSet(str, set).apply();
        }
    }
}
