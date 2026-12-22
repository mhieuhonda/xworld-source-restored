package androidx.core.os;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    public static class a {
        public static LocaleList a(Configuration configuration) {
            return configuration.getLocales();
        }

        public static void b(@NonNull Configuration configuration, @NonNull k kVar) {
            configuration.setLocales((LocaleList) kVar.unwrap());
        }
    }

    @NonNull
    public static k getLocales(@NonNull Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? k.wrap(a.a(configuration)) : k.create(configuration.locale);
    }

    public static void setLocales(@NonNull Configuration configuration, @NonNull k kVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            a.b(configuration, kVar);
        } else {
            if (kVar.isEmpty()) {
                return;
            }
            configuration.setLocale(kVar.get(0));
        }
    }
}
