package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.i;
import androidx.emoji2.text.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.emoji2.text.a$a, reason: collision with other inner class name */
    public static class C0201a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f13687a;

        public C0201a(b bVar) {
            this.f13687a = bVar == null ? d() : bVar;
        }

        public static b d() {
            return Build.VERSION.SDK_INT >= 28 ? new d() : new c();
        }

        public final c.AbstractC0203c a(Context context, b5.f fVar) {
            if (fVar == null) {
                return null;
            }
            return new e(context, fVar);
        }

        public final List b(Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        public final b5.f c(ProviderInfo providerInfo, PackageManager packageManager) {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new b5.f(str, str2, "emojicompat-emoji-font", (List<List<byte[]>>) b(this.f13687a.getSigningSignatures(packageManager, str2)));
        }

        public c.AbstractC0203c create(@NonNull Context context) {
            return a(context, g(context));
        }

        public final boolean e(ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        public final ProviderInfo f(PackageManager packageManager) {
            Iterator<ResolveInfo> it = this.f13687a.queryIntentContentProviders(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
            while (it.hasNext()) {
                ProviderInfo providerInfo = this.f13687a.getProviderInfo(it.next());
                if (e(providerInfo)) {
                    return providerInfo;
                }
            }
            return null;
        }

        public b5.f g(Context context) {
            PackageManager packageManager = context.getPackageManager();
            i.checkNotNull(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo providerInfoF = f(packageManager);
            if (providerInfoF == null) {
                return null;
            }
            try {
                return c(providerInfoF, packageManager);
            } catch (PackageManager.NameNotFoundException e10) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e10);
                return null;
            }
        }
    }

    public static class b {
        public ProviderInfo getProviderInfo(@NonNull ResolveInfo resolveInfo) {
            throw new IllegalStateException("Unable to get provider info prior to API 19");
        }

        @NonNull
        public Signature[] getSigningSignatures(@NonNull PackageManager packageManager, @NonNull String str) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        @NonNull
        public List<ResolveInfo> queryIntentContentProviders(@NonNull PackageManager packageManager, @NonNull Intent intent, int i10) {
            return Collections.EMPTY_LIST;
        }
    }

    public static class c extends b {
        @Override // androidx.emoji2.text.a.b
        public ProviderInfo getProviderInfo(@NonNull ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.a.b
        @NonNull
        public List<ResolveInfo> queryIntentContentProviders(@NonNull PackageManager packageManager, @NonNull Intent intent, int i10) {
            return packageManager.queryIntentContentProviders(intent, i10);
        }
    }

    public static class d extends c {
        @Override // androidx.emoji2.text.a.b
        @NonNull
        public Signature[] getSigningSignatures(@NonNull PackageManager packageManager, @NonNull String str) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    public static e create(@NonNull Context context) {
        return (e) new C0201a(null).create(context);
    }
}
