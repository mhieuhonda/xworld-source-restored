package w1;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.support.customtabs.IEngagementSignalsCallback;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.concurrent.Executor;
import w1.o;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f47289a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ICustomTabsService f47290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ICustomTabsCallback f47291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ComponentName f47292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PendingIntent f47293e;

    public class a extends IEngagementSignalsCallback.Stub {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f47294a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f47295b;

        public a(q qVar) {
            this.f47295b = qVar;
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(final int i10, final Bundle bundle) {
            Handler handler = this.f47294a;
            final q qVar = this.f47295b;
            handler.post(new Runnable() { // from class: w1.i
                @Override // java.lang.Runnable
                public final void run() {
                    qVar.onGreatestScrollPercentageIncreased(i10, bundle);
                }
            });
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onSessionEnded(final boolean z10, final Bundle bundle) {
            Handler handler = this.f47294a;
            final q qVar = this.f47295b;
            handler.post(new Runnable() { // from class: w1.h
                @Override // java.lang.Runnable
                public final void run() {
                    qVar.onSessionEnded(z10, bundle);
                }
            });
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onVerticalScrollEvent(final boolean z10, final Bundle bundle) {
            Handler handler = this.f47294a;
            final q qVar = this.f47295b;
            handler.post(new Runnable() { // from class: w1.j
                @Override // java.lang.Runnable
                public final void run() {
                    qVar.onVerticalScrollEvent(z10, bundle);
                }
            });
        }
    }

    public class b extends IEngagementSignalsCallback.Stub {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f47297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Executor f47298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ q f47299c;

        public b(Executor executor, q qVar) {
            this.f47298b = executor;
            this.f47299c = qVar;
            this.f47297a = executor;
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(final int i10, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.f47297a;
                final q qVar = this.f47299c;
                executor.execute(new Runnable() { // from class: w1.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        qVar.onGreatestScrollPercentageIncreased(i10, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onSessionEnded(final boolean z10, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.f47297a;
                final q qVar = this.f47299c;
                executor.execute(new Runnable() { // from class: w1.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        qVar.onSessionEnded(z10, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onVerticalScrollEvent(final boolean z10, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.f47297a;
                final q qVar = this.f47299c;
                executor.execute(new Runnable() { // from class: w1.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        qVar.onVerticalScrollEvent(z10, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    public static class c extends ICustomTabsService.Stub {
        @Override // android.support.customtabs.ICustomTabsService
        public Bundle extraCommand(String str, Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean isEngagementSignalsApiAvailable(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean mayLaunchUrl(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List<Bundle> list) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSession(ICustomTabsCallback iCustomTabsCallback) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSessionWithExtras(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public int postMessage(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) throws RemoteException {
            return 0;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean receiveFile(ICustomTabsCallback iCustomTabsCallback, Uri uri, int i10, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannel(ICustomTabsCallback iCustomTabsCallback, Uri uri) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannelWithExtras(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean setEngagementSignalsCallback(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean updateVisuals(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean validateRelationship(ICustomTabsCallback iCustomTabsCallback, int i10, Uri uri, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean warmup(long j10) throws RemoteException {
            return false;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w1.c f47301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final PendingIntent f47302b;

        public d(w1.c cVar, PendingIntent pendingIntent) {
            this.f47301a = cVar;
            this.f47302b = pendingIntent;
        }

        public w1.c a() {
            return this.f47301a;
        }

        public PendingIntent b() {
            return this.f47302b;
        }
    }

    public k(ICustomTabsService iCustomTabsService, ICustomTabsCallback iCustomTabsCallback, ComponentName componentName, PendingIntent pendingIntent) {
        this.f47290b = iCustomTabsService;
        this.f47291c = iCustomTabsCallback;
        this.f47292d = componentName;
        this.f47293e = pendingIntent;
    }

    @NonNull
    public static k createMockSessionForTesting(@NonNull ComponentName componentName) {
        return new k(new c(), new o.b(), componentName, null);
    }

    public final void a(Bundle bundle) {
        PendingIntent pendingIntent = this.f47293e;
        if (pendingIntent != null) {
            bundle.putParcelable(e.EXTRA_SESSION_ID, pendingIntent);
        }
    }

    public final Bundle b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        a(bundle2);
        return bundle2;
    }

    public final IEngagementSignalsCallback.Stub c(q qVar) {
        return new a(qVar);
    }

    public final IEngagementSignalsCallback.Stub d(q qVar, Executor executor) {
        return new b(executor, qVar);
    }

    public final Bundle e(Uri uri) {
        Bundle bundle = new Bundle();
        if (uri != null) {
            bundle.putParcelable("target_origin", uri);
        }
        if (this.f47293e != null) {
            a(bundle);
        }
        if (bundle.isEmpty()) {
            return null;
        }
        return bundle;
    }

    public IBinder f() {
        return this.f47291c.asBinder();
    }

    public ComponentName g() {
        return this.f47292d;
    }

    public PendingIntent h() {
        return this.f47293e;
    }

    public boolean isEngagementSignalsApiAvailable(@NonNull Bundle bundle) throws RemoteException {
        try {
            return this.f47290b.isEngagementSignalsApiAvailable(this.f47291c, bundle);
        } catch (SecurityException e10) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e10);
        }
    }

    public boolean mayLaunchUrl(Uri uri, Bundle bundle, List<Bundle> list) {
        try {
            return this.f47290b.mayLaunchUrl(this.f47291c, uri, b(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public int postMessage(@NonNull String str, Bundle bundle) {
        int iPostMessage;
        Bundle bundleB = b(bundle);
        synchronized (this.f47289a) {
            try {
                try {
                    iPostMessage = this.f47290b.postMessage(this.f47291c, str, bundleB);
                } catch (RemoteException unused) {
                    return -2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iPostMessage;
    }

    public boolean receiveFile(@NonNull Uri uri, int i10, Bundle bundle) {
        try {
            return this.f47290b.receiveFile(this.f47291c, uri, i10, b(bundle));
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean requestPostMessageChannel(@NonNull Uri uri) {
        return requestPostMessageChannel(uri, null, new Bundle());
    }

    public boolean setActionButton(@NonNull Bitmap bitmap, @NonNull String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(e.KEY_ICON, bitmap);
        bundle.putString(e.KEY_DESCRIPTION, str);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(e.EXTRA_ACTION_BUTTON_BUNDLE, bundle);
        a(bundle);
        try {
            return this.f47290b.updateVisuals(this.f47291c, bundle2);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean setEngagementSignalsCallback(@NonNull q qVar, @NonNull Bundle bundle) throws RemoteException {
        try {
            return this.f47290b.setEngagementSignalsCallback(this.f47291c, c(qVar).asBinder(), bundle);
        } catch (SecurityException e10) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e10);
        }
    }

    public boolean setSecondaryToolbarSwipeUpGesture(PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(e.EXTRA_SECONDARY_TOOLBAR_SWIPE_UP_GESTURE, pendingIntent);
        a(bundle);
        try {
            return this.f47290b.updateVisuals(this.f47291c, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean setSecondaryToolbarViews(RemoteViews remoteViews, int[] iArr, PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(e.EXTRA_REMOTEVIEWS, remoteViews);
        bundle.putIntArray(e.EXTRA_REMOTEVIEWS_VIEW_IDS, iArr);
        bundle.putParcelable(e.EXTRA_REMOTEVIEWS_PENDINGINTENT, pendingIntent);
        a(bundle);
        try {
            return this.f47290b.updateVisuals(this.f47291c, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Deprecated
    public boolean setToolbarItem(int i10, @NonNull Bitmap bitmap, @NonNull String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(e.KEY_ID, i10);
        bundle.putParcelable(e.KEY_ICON, bitmap);
        bundle.putString(e.KEY_DESCRIPTION, str);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(e.EXTRA_ACTION_BUTTON_BUNDLE, bundle);
        a(bundle2);
        try {
            return this.f47290b.updateVisuals(this.f47291c, bundle2);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean validateRelationship(int i10, @NonNull Uri uri, Bundle bundle) {
        if (i10 >= 1 && i10 <= 2) {
            try {
                return this.f47290b.validateRelationship(this.f47291c, i10, uri, b(bundle));
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    public boolean requestPostMessageChannel(@NonNull Uri uri, Uri uri2, @NonNull Bundle bundle) {
        try {
            Bundle bundleE = e(uri2);
            if (bundleE == null) {
                return this.f47290b.requestPostMessageChannel(this.f47291c, uri);
            }
            bundle.putAll(bundleE);
            return this.f47290b.requestPostMessageChannelWithExtras(this.f47291c, uri, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean setEngagementSignalsCallback(@NonNull Executor executor, @NonNull q qVar, @NonNull Bundle bundle) throws RemoteException {
        try {
            return this.f47290b.setEngagementSignalsCallback(this.f47291c, d(qVar, executor).asBinder(), bundle);
        } catch (SecurityException e10) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e10);
        }
    }
}
