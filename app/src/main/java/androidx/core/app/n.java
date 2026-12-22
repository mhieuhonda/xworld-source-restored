package androidx.core.app;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {

    public static class a {
        public static String a(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    public static class b {
        public static androidx.core.os.k a(Configuration configuration) {
            return androidx.core.os.k.forLanguageTags(configuration.getLocales().toLanguageTags());
        }
    }

    public static class c {
        public static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        public static LocaleList b(Object obj) {
            return ((LocaleManager) obj).getSystemLocales();
        }
    }

    public static androidx.core.os.k a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? b.a(configuration) : androidx.core.os.k.forLanguageTags(a.a(configuration.locale));
    }

    public static Object b(Context context) {
        return context.getSystemService("locale");
    }

    @NonNull
    public static androidx.core.os.k getApplicationLocales(@NonNull Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            return androidx.core.os.k.forLanguageTags(e.readLocales(context));
        }
        Object objB = b(context);
        return objB != null ? androidx.core.os.k.wrap(c.a(objB)) : androidx.core.os.k.getEmptyLocaleList();
    }

    @NonNull
    public static androidx.core.os.k getSystemLocales(@NonNull Context context) {
        androidx.core.os.k emptyLocaleList = androidx.core.os.k.getEmptyLocaleList();
        if (Build.VERSION.SDK_INT < 33) {
            return a(Resources.getSystem().getConfiguration());
        }
        Object objB = b(context);
        return objB != null ? androidx.core.os.k.wrap(c.b(objB)) : emptyLocaleList;
    }
}
