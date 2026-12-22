package androidx.browser.trusted;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import androidx.annotation.NonNull;
import androidx.browser.trusted.a;
import androidx.core.app.d0;
import java.util.Locale;
import org.apache.http.message.r;
import x1.h;
import x1.i;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class TrustedWebActivityService extends Service {

    @SuppressLint({"ActionValue", "ServiceName"})
    public static final String ACTION_TRUSTED_WEB_ACTIVITY_SERVICE = "android.support.customtabs.trusted.TRUSTED_WEB_ACTIVITY_SERVICE";
    public static final String KEY_SMALL_ICON_BITMAP = "android.support.customtabs.trusted.SMALL_ICON_BITMAP";
    public static final String KEY_SUCCESS = "androidx.browser.trusted.SUCCESS";
    public static final String META_DATA_NAME_SMALL_ICON = "android.support.customtabs.trusted.SMALL_ICON";
    public static final int SMALL_ICON_NOT_SET = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NotificationManager f1588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1589b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ITrustedWebActivityService.Stub f1590c = new a();

    public class a extends ITrustedWebActivityService.Stub {
        public a() {
        }

        public final void a() {
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            int i10 = trustedWebActivityService.f1589b;
            if (i10 != -1) {
                if (i10 != Binder.getCallingUid()) {
                    throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
                }
            } else {
                trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
                TrustedWebActivityService.this.getTokenStore();
                throw null;
            }
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle areNotificationsEnabled(Bundle bundle) {
            a();
            return new a.e(TrustedWebActivityService.this.onAreNotificationsEnabled(a.c.fromBundle(bundle).channelName)).toBundle();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public void cancelNotification(Bundle bundle) {
            a();
            a.b bVarFromBundle = a.b.fromBundle(bundle);
            TrustedWebActivityService.this.onCancelNotification(bVarFromBundle.platformTag, bVarFromBundle.platformId);
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle extraCommand(String str, Bundle bundle, IBinder iBinder) {
            a();
            return TrustedWebActivityService.this.onExtraCommand(str, bundle, j.a(iBinder));
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle getActiveNotifications() {
            a();
            return new a.C0014a(TrustedWebActivityService.this.onGetActiveNotifications()).toBundle();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle getSmallIconBitmap() {
            a();
            return TrustedWebActivityService.this.onGetSmallIconBitmap();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public int getSmallIconId() {
            a();
            return TrustedWebActivityService.this.onGetSmallIconId();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle notifyNotificationWithChannel(Bundle bundle) {
            a();
            a.d dVarFromBundle = a.d.fromBundle(bundle);
            return new a.e(TrustedWebActivityService.this.onNotifyNotificationWithChannel(dVarFromBundle.platformTag, dVarFromBundle.platformId, dVarFromBundle.notification, dVarFromBundle.channelName)).toBundle();
        }
    }

    public static String a(String str) {
        return str.toLowerCase(Locale.ROOT).replace(r.SP, '_') + "_channel_id";
    }

    public final void b() {
        if (this.f1588a == null) {
            throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }
    }

    @NonNull
    public abstract i getTokenStore();

    public boolean onAreNotificationsEnabled(@NonNull String str) {
        b();
        if (!d0.from(this).areNotificationsEnabled()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        return h.b(this.f1588a, a(str));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f1590c;
    }

    public void onCancelNotification(@NonNull String str, int i10) {
        b();
        this.f1588a.cancel(str, i10);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f1588a = (NotificationManager) getSystemService("notification");
    }

    public Bundle onExtraCommand(@NonNull String str, @NonNull Bundle bundle, j jVar) {
        return null;
    }

    @NonNull
    public Parcelable[] onGetActiveNotifications() {
        b();
        return x1.a.a(this.f1588a);
    }

    @NonNull
    public Bundle onGetSmallIconBitmap() {
        int iOnGetSmallIconId = onGetSmallIconId();
        Bundle bundle = new Bundle();
        if (iOnGetSmallIconId == -1) {
            return bundle;
        }
        bundle.putParcelable(KEY_SMALL_ICON_BITMAP, BitmapFactory.decodeResource(getResources(), iOnGetSmallIconId));
        return bundle;
    }

    public int onGetSmallIconId() {
        try {
            Bundle bundle = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128).metaData;
            if (bundle == null) {
                return -1;
            }
            return bundle.getInt(META_DATA_NAME_SMALL_ICON, -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    public boolean onNotifyNotificationWithChannel(@NonNull String str, int i10, @NonNull Notification notification, @NonNull String str2) {
        b();
        if (!d0.from(this).areNotificationsEnabled()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String strA = a(str2);
            notification = h.a(this, this.f1588a, notification, strA, str2);
            if (!h.b(this.f1588a, strA)) {
                return false;
            }
        }
        this.f1588a.notify(str, i10, notification);
        return true;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.f1589b = -1;
        return super.onUnbind(intent);
    }
}
