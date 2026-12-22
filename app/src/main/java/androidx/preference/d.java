package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static final String KEY_HAS_SET_DEFAULT_VALUES = "_has_set_default_values";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14459a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f14461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.preference.b f14462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences.Editor f14463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f14465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14466h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PreferenceScreen f14468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AbstractC0210d f14469k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14460b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14467i = 0;

    public interface a {
    }

    public interface b {
    }

    public interface c {
    }

    /* JADX INFO: renamed from: androidx.preference.d$d, reason: collision with other inner class name */
    public static abstract class AbstractC0210d {
        public abstract boolean arePreferenceContentsTheSame(@NonNull Preference preference, @NonNull Preference preference2);

        public abstract boolean arePreferenceItemsTheSame(@NonNull Preference preference, @NonNull Preference preference2);
    }

    public d(@NonNull Context context) {
        this.f14459a = context;
        setSharedPreferencesName(b(context));
    }

    public static int a() {
        return 0;
    }

    public static String b(Context context) {
        return context.getPackageName() + "_preferences";
    }

    public static SharedPreferences getDefaultSharedPreferences(@NonNull Context context) {
        return context.getSharedPreferences(b(context), a());
    }

    public static void setDefaultValues(@NonNull Context context, int i10, boolean z10) {
        setDefaultValues(context, b(context), a(), i10, z10);
    }

    public SharedPreferences.Editor c() {
        if (this.f14462d != null) {
            return null;
        }
        if (!this.f14464f) {
            return getSharedPreferences().edit();
        }
        if (this.f14463e == null) {
            this.f14463e = getSharedPreferences().edit();
        }
        return this.f14463e;
    }

    @NonNull
    public PreferenceScreen createPreferenceScreen(@NonNull Context context) {
        PreferenceScreen preferenceScreen = new PreferenceScreen(context, null);
        preferenceScreen.onAttachedToHierarchy(this);
        return preferenceScreen;
    }

    public long d() {
        long j10;
        synchronized (this) {
            j10 = this.f14460b;
            this.f14460b = 1 + j10;
        }
        return j10;
    }

    public final void e(boolean z10) {
        SharedPreferences.Editor editor;
        if (!z10 && (editor = this.f14463e) != null) {
            editor.apply();
        }
        this.f14464f = z10;
    }

    public boolean f() {
        return !this.f14464f;
    }

    public <T extends Preference> T findPreference(@NonNull CharSequence charSequence) {
        PreferenceScreen preferenceScreen = this.f14468j;
        if (preferenceScreen == null) {
            return null;
        }
        return (T) preferenceScreen.findPreference(charSequence);
    }

    @NonNull
    public Context getContext() {
        return this.f14459a;
    }

    public a getOnDisplayPreferenceDialogListener() {
        return null;
    }

    public b getOnNavigateToScreenListener() {
        return null;
    }

    public c getOnPreferenceTreeClickListener() {
        return null;
    }

    public AbstractC0210d getPreferenceComparisonCallback() {
        return this.f14469k;
    }

    public androidx.preference.b getPreferenceDataStore() {
        return this.f14462d;
    }

    public PreferenceScreen getPreferenceScreen() {
        return this.f14468j;
    }

    public SharedPreferences getSharedPreferences() {
        if (getPreferenceDataStore() != null) {
            return null;
        }
        if (this.f14461c == null) {
            this.f14461c = (this.f14467i != 1 ? this.f14459a : ContextCompat.createDeviceProtectedStorageContext(this.f14459a)).getSharedPreferences(this.f14465g, this.f14466h);
        }
        return this.f14461c;
    }

    public int getSharedPreferencesMode() {
        return this.f14466h;
    }

    public String getSharedPreferencesName() {
        return this.f14465g;
    }

    @NonNull
    public PreferenceScreen inflateFromResource(@NonNull Context context, int i10, PreferenceScreen preferenceScreen) {
        e(true);
        PreferenceScreen preferenceScreen2 = (PreferenceScreen) new androidx.preference.c(context, this).inflate(i10, preferenceScreen);
        preferenceScreen2.onAttachedToHierarchy(this);
        e(false);
        return preferenceScreen2;
    }

    public boolean isStorageDefault() {
        return Build.VERSION.SDK_INT < 24 || this.f14467i == 0;
    }

    public boolean isStorageDeviceProtected() {
        return Build.VERSION.SDK_INT >= 24 && this.f14467i == 1;
    }

    public void setOnDisplayPreferenceDialogListener(a aVar) {
    }

    public void setOnNavigateToScreenListener(b bVar) {
    }

    public void setOnPreferenceTreeClickListener(c cVar) {
    }

    public void setPreferenceComparisonCallback(AbstractC0210d abstractC0210d) {
        this.f14469k = abstractC0210d;
    }

    public void setPreferenceDataStore(androidx.preference.b bVar) {
        this.f14462d = bVar;
    }

    public boolean setPreferences(PreferenceScreen preferenceScreen) {
        PreferenceScreen preferenceScreen2 = this.f14468j;
        if (preferenceScreen == preferenceScreen2) {
            return false;
        }
        if (preferenceScreen2 != null) {
            preferenceScreen2.onDetached();
        }
        this.f14468j = preferenceScreen;
        return true;
    }

    public void setSharedPreferencesMode(int i10) {
        this.f14466h = i10;
        this.f14461c = null;
    }

    public void setSharedPreferencesName(String str) {
        this.f14465g = str;
        this.f14461c = null;
    }

    public void setStorageDefault() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f14467i = 0;
            this.f14461c = null;
        }
    }

    public void setStorageDeviceProtected() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f14467i = 1;
            this.f14461c = null;
        }
    }

    public void showDialog(@NonNull Preference preference) {
    }

    public static void setDefaultValues(@NonNull Context context, String str, int i10, int i11, boolean z10) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(KEY_HAS_SET_DEFAULT_VALUES, 0);
        if (z10 || !sharedPreferences.getBoolean(KEY_HAS_SET_DEFAULT_VALUES, false)) {
            d dVar = new d(context);
            dVar.setSharedPreferencesName(str);
            dVar.setSharedPreferencesMode(i10);
            dVar.inflateFromResource(context, i11, null);
            sharedPreferences.edit().putBoolean(KEY_HAS_SET_DEFAULT_VALUES, true).apply();
        }
    }
}
