package w1;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.CustomTabsService;
import java.util.ArrayList;
import java.util.List;
import w1.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICustomTabsService f47240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ComponentName f47241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f47242c;

    public class b extends ICustomTabsCallback.Stub {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Handler f47244a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ w1.c f47245b;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f47247a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Bundle f47248b;

            public a(int i10, Bundle bundle) {
                this.f47247a = i10;
                this.f47248b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f47245b.onNavigationEvent(this.f47247a, this.f47248b);
            }
        }

        /* JADX INFO: renamed from: w1.d$b$b, reason: collision with other inner class name */
        public class RunnableC0697b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f47250a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Bundle f47251b;

            public RunnableC0697b(String str, Bundle bundle) {
                this.f47250a = str;
                this.f47251b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f47245b.extraCallback(this.f47250a, this.f47251b);
            }
        }

        public class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Bundle f47253a;

            public c(Bundle bundle) {
                this.f47253a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f47245b.onMessageChannelReady(this.f47253a);
            }
        }

        /* JADX INFO: renamed from: w1.d$b$d, reason: collision with other inner class name */
        public class RunnableC0698d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f47255a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Bundle f47256b;

            public RunnableC0698d(String str, Bundle bundle) {
                this.f47255a = str;
                this.f47256b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f47245b.onPostMessage(this.f47255a, this.f47256b);
            }
        }

        public class e implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f47258a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Uri f47259b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ boolean f47260c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Bundle f47261d;

            public e(int i10, Uri uri, boolean z10, Bundle bundle) {
                this.f47258a = i10;
                this.f47259b = uri;
                this.f47260c = z10;
                this.f47261d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f47245b.onRelationshipValidationResult(this.f47258a, this.f47259b, this.f47260c, this.f47261d);
            }
        }

        public class f implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f47263a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f47264b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Bundle f47265c;

            public f(int i10, int i11, Bundle bundle) {
                this.f47263a = i10;
                this.f47264b = i11;
                this.f47265c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f47245b.onActivityResized(this.f47263a, this.f47264b, this.f47265c);
            }
        }

        public b(w1.c cVar) {
            this.f47245b = cVar;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void extraCallback(String str, Bundle bundle) throws RemoteException {
            if (this.f47245b == null) {
                return;
            }
            this.f47244a.post(new RunnableC0697b(str, bundle));
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public Bundle extraCallbackWithResult(@NonNull String str, Bundle bundle) throws RemoteException {
            w1.c cVar = this.f47245b;
            if (cVar == null) {
                return null;
            }
            return cVar.extraCallbackWithResult(str, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onActivityResized(int i10, int i11, Bundle bundle) throws RemoteException {
            if (this.f47245b == null) {
                return;
            }
            this.f47244a.post(new f(i10, i11, bundle));
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onMessageChannelReady(Bundle bundle) throws RemoteException {
            if (this.f47245b == null) {
                return;
            }
            this.f47244a.post(new c(bundle));
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onNavigationEvent(int i10, Bundle bundle) {
            if (this.f47245b == null) {
                return;
            }
            this.f47244a.post(new a(i10, bundle));
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onPostMessage(String str, Bundle bundle) throws RemoteException {
            if (this.f47245b == null) {
                return;
            }
            this.f47244a.post(new RunnableC0698d(str, bundle));
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onRelationshipValidationResult(int i10, Uri uri, boolean z10, Bundle bundle) throws RemoteException {
            if (this.f47245b == null) {
                return;
            }
            this.f47244a.post(new e(i10, uri, z10, bundle));
        }
    }

    public d(ICustomTabsService iCustomTabsService, ComponentName componentName, Context context) {
        this.f47240a = iCustomTabsService;
        this.f47241b = componentName;
        this.f47242c = context;
    }

    public static PendingIntent b(Context context, int i10) {
        return PendingIntent.getActivity(context, i10, new Intent(), androidx.core.view.accessibility.b.TYPE_VIEW_TARGETED_BY_SCROLL);
    }

    public static boolean bindCustomTabsService(@NonNull Context context, String str, @NonNull g gVar) {
        gVar.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION);
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, gVar, 33);
    }

    public static boolean bindCustomTabsServicePreservePriority(@NonNull Context context, String str, @NonNull g gVar) {
        gVar.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION);
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, gVar, 1);
    }

    public static boolean connectAndInitialize(@NonNull Context context, @NonNull String str) {
        if (str == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            return bindCustomTabsService(applicationContext, str, new a(applicationContext));
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static String getPackageName(@NonNull Context context, List<String> list) {
        return getPackageName(context, list, false);
    }

    @NonNull
    public static k.d newPendingSession(@NonNull Context context, c cVar, int i10) {
        return new k.d(cVar, b(context, i10));
    }

    public final ICustomTabsCallback.Stub a(c cVar) {
        return new b(cVar);
    }

    public k attachSession(@NonNull k.d dVar) {
        return c(dVar.a(), dVar.b());
    }

    public final k c(c cVar, PendingIntent pendingIntent) {
        boolean zNewSession;
        ICustomTabsCallback.Stub stubA = a(cVar);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable(e.EXTRA_SESSION_ID, pendingIntent);
                zNewSession = this.f47240a.newSessionWithExtras(stubA, bundle);
            } else {
                zNewSession = this.f47240a.newSession(stubA);
            }
            if (zNewSession) {
                return new k(this.f47240a, stubA, this.f47241b, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    public Bundle extraCommand(@NonNull String str, Bundle bundle) {
        try {
            return this.f47240a.extraCommand(str, bundle);
        } catch (RemoteException unused) {
            return null;
        }
    }

    public k newSession(c cVar) {
        return c(cVar, null);
    }

    public boolean warmup(long j10) {
        try {
            return this.f47240a.warmup(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public static String getPackageName(@NonNull Context context, List<String> list, boolean z10) {
        ResolveInfo resolveInfoResolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList<>() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(xd.n.SCHEME));
        if (!z10 && (resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION);
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    public k newSession(c cVar, int i10) {
        return c(cVar, b(this.f47242c, i10));
    }

    public class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f47243a;

        public a(Context context) {
            this.f47243a = context;
        }

        @Override // w1.g
        public final void onCustomTabsServiceConnected(@NonNull ComponentName componentName, @NonNull d dVar) {
            dVar.warmup(0L);
            this.f47243a.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
