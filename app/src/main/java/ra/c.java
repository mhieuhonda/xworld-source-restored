package ra;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.apache.http.HttpHost;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public static final int $stable;

    @NotNull
    public static final c INSTANCE = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ta.a f45177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f45178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Intent f45179c;

    static {
        com.vk.id.internal.log.d dVar = com.vk.id.internal.log.d.INSTANCE;
        String simpleName = c.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f45177a = dVar.createLoggerForTag$vkid_release(simpleName);
        String str = "android.support.customtabs.action.CustomTabsService";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        f45178b = str;
        Intent intentAddCategory = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com")).addCategory("android.intent.category.BROWSABLE");
        Intrinsics.checkNotNullExpressionValue(intentAddCategory, "addCategory(...)");
        f45179c = intentAddCategory;
        $stable = 8;
    }

    public final boolean a(PackageManager packageManager, String str) {
        Intent intent = new Intent();
        intent.setAction(f45178b);
        intent.setPackage(str);
        return packageManager.resolveService(intent, 0) != null;
    }

    public final boolean b(ResolveInfo resolveInfo) {
        if (!resolveInfo.filter.hasAction("android.intent.action.VIEW") || !resolveInfo.filter.hasCategory("android.intent.category.BROWSABLE") || resolveInfo.filter.schemesIterator() == null || resolveInfo.filter.authoritiesIterator() != null) {
            return false;
        }
        Iterator<String> itSchemesIterator = resolveInfo.filter.schemesIterator();
        boolean zAreEqual = false;
        boolean zAreEqual2 = false;
        while (itSchemesIterator.hasNext()) {
            String next = itSchemesIterator.next();
            zAreEqual |= Intrinsics.areEqual(HttpHost.DEFAULT_SCHEME_NAME, next);
            zAreEqual2 |= Intrinsics.areEqual("https", next);
            if (zAreEqual && zAreEqual2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e A[SYNTHETIC] */
    @android.annotation.SuppressLint({"PackageManagerGetSignatures"})
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<ra.a> getAllBrowsers(@org.jetbrains.annotations.NotNull android.content.Context r10) {
        /*
            r9 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            android.content.pm.PackageManager r10 = r10.getPackageManager()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.content.Intent r1 = ra.c.f45179c
            r2 = 0
            android.content.pm.ResolveInfo r3 = r10.resolveActivity(r1, r2)
            if (r3 == 0) goto L1c
            android.content.pm.ActivityInfo r3 = r3.activityInfo
            java.lang.String r3 = r3.packageName
            goto L1d
        L1c:
            r3 = 0
        L1d:
            r4 = 131136(0x20040, float:1.8376E-40)
            java.util.List r1 = r10.queryIntentActivities(r1, r4)
            java.lang.String r4 = "queryIntentActivities(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.util.Iterator r1 = r1.iterator()
        L2d:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L9e
            java.lang.Object r4 = r1.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            boolean r5 = r9.b(r4)
            if (r5 != 0) goto L43
            goto L2d
        L43:
            android.content.pm.ActivityInfo r5 = r4.activityInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            java.lang.String r5 = r5.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            r6 = 64
            android.content.pm.PackageInfo r5 = r10.getPackageInfo(r5, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            android.content.pm.ActivityInfo r6 = r4.activityInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            java.lang.String r6 = r6.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            java.lang.String r7 = "packageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            boolean r6 = r9.a(r10, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            if (r6 == 0) goto L7b
            ra.a r6 = new ra.a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            r7 = 1
            r6.<init>(r5, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            android.content.pm.ActivityInfo r8 = r4.activityInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            java.lang.String r8 = r8.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            if (r8 == 0) goto L78
            r0.add(r2, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            goto L7c
        L76:
            r4 = move-exception
            goto L96
        L78:
            r0.add(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
        L7b:
            r7 = r2
        L7c:
            ra.a r6 = new ra.a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            r6.<init>(r5, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            android.content.pm.ActivityInfo r4 = r4.activityInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            java.lang.String r4 = r4.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            if (r4 == 0) goto L92
            r0.add(r7, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            goto L2d
        L92:
            r0.add(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L76
            goto L2d
        L96:
            ta.a r5 = ra.c.f45177a
            java.lang.String r6 = "Can't generate browser descriptor without the package info"
            r5.error(r6, r4)
            goto L2d
        L9e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ra.c.getAllBrowsers(android.content.Context):java.util.List");
    }

    @NotNull
    public final Intent getBROWSER_INTENT() {
        return f45179c;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    public final a select(@NotNull Context context, @NotNull b browserMatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(browserMatcher, "browserMatcher");
        a aVar = null;
        for (a aVar2 : getAllBrowsers(context)) {
            if (browserMatcher.matches(aVar2)) {
                if (aVar2.getUseCustomTab()) {
                    return aVar2;
                }
                if (aVar == null) {
                    aVar = aVar2;
                }
            }
        }
        return aVar;
    }

    public static /* synthetic */ void getBROWSER_INTENT$annotations() {
    }
}
