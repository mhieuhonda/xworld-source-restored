package s1;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.appcompat.R$style;

/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Configuration f45393f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f45395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f45396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f45397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f45398e;

    public d() {
        super(null);
    }

    public static boolean c(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f45393f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f45393f = configuration2;
        }
        return configuration.equals(f45393f);
    }

    public final Resources a() {
        if (this.f45398e == null) {
            Configuration configuration = this.f45397d;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && c(configuration))) {
                this.f45398e = super.getResources();
            } else {
                this.f45398e = createConfigurationContext(this.f45397d).getResources();
            }
        }
        return this.f45398e;
    }

    public void applyOverrideConfiguration(Configuration configuration) {
        if (this.f45398e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f45397d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f45397d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        boolean z10 = this.f45395b == null;
        if (z10) {
            this.f45395b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f45395b.setTo(theme);
            }
        }
        onApplyThemeResource(this.f45395b, this.f45394a, z10);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return a();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f45396c == null) {
            this.f45396c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f45396c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f45395b;
        if (theme != null) {
            return theme;
        }
        if (this.f45394a == 0) {
            this.f45394a = R$style.Theme_AppCompat_Light;
        }
        b();
        return this.f45395b;
    }

    public int getThemeResId() {
        return this.f45394a;
    }

    public void onApplyThemeResource(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f45394a != i10) {
            this.f45394a = i10;
            b();
        }
    }

    public d(Context context, int i10) {
        super(context);
        this.f45394a = i10;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f45395b = theme;
    }
}
