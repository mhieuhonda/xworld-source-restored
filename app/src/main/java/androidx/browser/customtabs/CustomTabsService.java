package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.CustomTabsService;
import androidx.collection.l0;
import java.util.List;
import java.util.NoSuchElementException;
import w1.e;
import w1.o;
import w1.q;
import w1.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class CustomTabsService extends Service {
    public static final String ACTION_CUSTOM_TABS_CONNECTION = "android.support.customtabs.action.CustomTabsService";
    public static final String CATEGORY_COLOR_SCHEME_CUSTOMIZATION = "androidx.browser.customtabs.category.ColorSchemeCustomization";
    public static final String CATEGORY_NAVBAR_COLOR_CUSTOMIZATION = "androidx.browser.customtabs.category.NavBarColorCustomization";
    public static final String CATEGORY_TRUSTED_WEB_ACTIVITY_IMMERSIVE_MODE = "androidx.browser.trusted.category.ImmersiveMode";
    public static final String CATEGORY_WEB_SHARE_TARGET_V2 = "androidx.browser.trusted.category.WebShareTargetV2";
    public static final int FILE_PURPOSE_TRUSTED_WEB_ACTIVITY_SPLASH_IMAGE = 1;
    public static final String KEY_SUCCESS = "androidx.browser.customtabs.SUCCESS";
    public static final String KEY_URL = "android.support.customtabs.otherurls.URL";
    public static final int RELATION_HANDLE_ALL_URLS = 2;
    public static final int RELATION_USE_AS_ORIGIN = 1;
    public static final int RESULT_FAILURE_DISALLOWED = -1;
    public static final int RESULT_FAILURE_MESSAGING_ERROR = -3;
    public static final int RESULT_FAILURE_REMOTE_ERROR = -2;
    public static final int RESULT_SUCCESS = 0;
    public static final String TRUSTED_WEB_ACTIVITY_CATEGORY = "androidx.browser.trusted.category.TrustedWebActivities";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f1583a = new l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ICustomTabsService.Stub f1584b = new a();

    public class a extends ICustomTabsService.Stub {
        public a() {
        }

        @Override // android.support.customtabs.ICustomTabsService
        public Bundle extraCommand(@NonNull String str, Bundle bundle) {
            return CustomTabsService.this.extraCommand(str, bundle);
        }

        public final PendingIntent f(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(e.EXTRA_SESSION_ID);
            bundle.remove(e.EXTRA_SESSION_ID);
            return pendingIntent;
        }

        public final Uri g(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            return Build.VERSION.SDK_INT >= 33 ? (Uri) w1.a.a(bundle, "target_origin", Uri.class) : (Uri) bundle.getParcelable("target_origin");
        }

        public final boolean h(ICustomTabsCallback iCustomTabsCallback, PendingIntent pendingIntent) {
            final o oVar = new o(iCustomTabsCallback, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: w1.f
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        CustomTabsService.this.cleanUpSession(oVar);
                    }
                };
                synchronized (CustomTabsService.this.f1583a) {
                    iCustomTabsCallback.asBinder().linkToDeath(deathRecipient, 0);
                    CustomTabsService.this.f1583a.put(iCustomTabsCallback.asBinder(), deathRecipient);
                }
                return CustomTabsService.this.newSession(oVar);
            } catch (RemoteException unused) {
                return false;
            }
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean isEngagementSignalsApiAvailable(ICustomTabsCallback iCustomTabsCallback, @NonNull Bundle bundle) {
            return CustomTabsService.this.isEngagementSignalsApiAvailable(new o(iCustomTabsCallback, f(bundle)), bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean mayLaunchUrl(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List<Bundle> list) {
            return CustomTabsService.this.mayLaunchUrl(new o(iCustomTabsCallback, f(bundle)), uri, bundle, list);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSession(@NonNull ICustomTabsCallback iCustomTabsCallback) {
            return h(iCustomTabsCallback, null);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSessionWithExtras(@NonNull ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            return h(iCustomTabsCallback, f(bundle));
        }

        @Override // android.support.customtabs.ICustomTabsService
        public int postMessage(@NonNull ICustomTabsCallback iCustomTabsCallback, @NonNull String str, Bundle bundle) {
            return CustomTabsService.this.postMessage(new o(iCustomTabsCallback, f(bundle)), str, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean receiveFile(@NonNull ICustomTabsCallback iCustomTabsCallback, @NonNull Uri uri, int i10, Bundle bundle) {
            return CustomTabsService.this.receiveFile(new o(iCustomTabsCallback, f(bundle)), uri, i10, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannel(@NonNull ICustomTabsCallback iCustomTabsCallback, @NonNull Uri uri) {
            return CustomTabsService.this.requestPostMessageChannel(new o(iCustomTabsCallback, null), uri, null, new Bundle());
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannelWithExtras(@NonNull ICustomTabsCallback iCustomTabsCallback, @NonNull Uri uri, @NonNull Bundle bundle) {
            return CustomTabsService.this.requestPostMessageChannel(new o(iCustomTabsCallback, f(bundle)), uri, g(bundle), bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean setEngagementSignalsCallback(@NonNull ICustomTabsCallback iCustomTabsCallback, @NonNull IBinder iBinder, @NonNull Bundle bundle) {
            return CustomTabsService.this.setEngagementSignalsCallback(new o(iCustomTabsCallback, f(bundle)), r.a(iBinder), bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean updateVisuals(@NonNull ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            return CustomTabsService.this.updateVisuals(new o(iCustomTabsCallback, f(bundle)), bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean validateRelationship(@NonNull ICustomTabsCallback iCustomTabsCallback, int i10, @NonNull Uri uri, Bundle bundle) {
            return CustomTabsService.this.validateRelationship(new o(iCustomTabsCallback, f(bundle)), i10, uri, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean warmup(long j10) {
            return CustomTabsService.this.warmup(j10);
        }
    }

    public boolean cleanUpSession(@NonNull o oVar) {
        try {
            synchronized (this.f1583a) {
                try {
                    IBinder iBinderA = oVar.a();
                    if (iBinderA == null) {
                        return false;
                    }
                    iBinderA.unlinkToDeath((IBinder.DeathRecipient) this.f1583a.get(iBinderA), 0);
                    this.f1583a.remove(iBinderA);
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    public abstract Bundle extraCommand(@NonNull String str, Bundle bundle);

    public boolean isEngagementSignalsApiAvailable(@NonNull o oVar, @NonNull Bundle bundle) {
        return false;
    }

    public abstract boolean mayLaunchUrl(@NonNull o oVar, Uri uri, Bundle bundle, List<Bundle> list);

    public abstract boolean newSession(@NonNull o oVar);

    @Override // android.app.Service
    @NonNull
    public IBinder onBind(Intent intent) {
        return this.f1584b;
    }

    public abstract int postMessage(@NonNull o oVar, @NonNull String str, Bundle bundle);

    public abstract boolean receiveFile(@NonNull o oVar, @NonNull Uri uri, int i10, Bundle bundle);

    public abstract boolean requestPostMessageChannel(@NonNull o oVar, @NonNull Uri uri);

    public boolean requestPostMessageChannel(@NonNull o oVar, @NonNull Uri uri, Uri uri2, @NonNull Bundle bundle) {
        return requestPostMessageChannel(oVar, uri);
    }

    public boolean setEngagementSignalsCallback(@NonNull o oVar, @NonNull q qVar, @NonNull Bundle bundle) {
        return false;
    }

    public abstract boolean updateVisuals(@NonNull o oVar, Bundle bundle);

    public abstract boolean validateRelationship(@NonNull o oVar, int i10, @NonNull Uri uri, Bundle bundle);

    public abstract boolean warmup(long j10);
}
