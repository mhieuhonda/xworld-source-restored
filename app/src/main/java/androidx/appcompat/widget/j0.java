package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class j0 extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f1453c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ArrayList f1454d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f1455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f1456b;

    public j0(Context context) {
        super(context);
        if (!w0.shouldBeUsed()) {
            this.f1455a = new l0(this, context.getResources());
            this.f1456b = null;
            return;
        }
        w0 w0Var = new w0(this, context.getResources());
        this.f1455a = w0Var;
        Resources.Theme themeNewTheme = w0Var.newTheme();
        this.f1456b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    public static boolean a(Context context) {
        return ((context instanceof j0) || (context.getResources() instanceof l0) || (context.getResources() instanceof w0) || !w0.shouldBeUsed()) ? false : true;
    }

    public static Context wrap(@NonNull Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f1453c) {
            try {
                ArrayList arrayList = f1454d;
                if (arrayList == null) {
                    f1454d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f1454d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f1454d.remove(size);
                        }
                    }
                    for (int size2 = f1454d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f1454d.get(size2);
                        j0 j0Var = weakReference2 != null ? (j0) weakReference2.get() : null;
                        if (j0Var != null && j0Var.getBaseContext() == context) {
                            return j0Var;
                        }
                    }
                }
                j0 j0Var2 = new j0(context);
                f1454d.add(new WeakReference(j0Var2));
                return j0Var2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1455a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1455a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1456b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.f1456b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
