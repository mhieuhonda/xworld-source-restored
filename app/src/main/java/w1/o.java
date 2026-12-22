package w1;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICustomTabsCallback f47312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PendingIntent f47313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f47314c;

    public class a extends c {
        public a() {
        }

        @Override // w1.c
        public void extraCallback(@NonNull String str, Bundle bundle) {
            try {
                o.this.f47312a.extraCallback(str, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // w1.c
        @NonNull
        public Bundle extraCallbackWithResult(@NonNull String str, Bundle bundle) {
            try {
                return o.this.f47312a.extraCallbackWithResult(str, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                return null;
            }
        }

        @Override // w1.c
        public void onActivityResized(int i10, int i11, @NonNull Bundle bundle) {
            try {
                o.this.f47312a.onActivityResized(i10, i11, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // w1.c
        public void onMessageChannelReady(Bundle bundle) {
            try {
                o.this.f47312a.onMessageChannelReady(bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // w1.c
        public void onNavigationEvent(int i10, Bundle bundle) {
            try {
                o.this.f47312a.onNavigationEvent(i10, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // w1.c
        public void onPostMessage(@NonNull String str, Bundle bundle) {
            try {
                o.this.f47312a.onPostMessage(str, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // w1.c
        public void onRelationshipValidationResult(int i10, @NonNull Uri uri, boolean z10, Bundle bundle) {
            try {
                o.this.f47312a.onRelationshipValidationResult(i10, uri, z10, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }
    }

    public o(ICustomTabsCallback iCustomTabsCallback, PendingIntent pendingIntent) {
        if (iCustomTabsCallback == null && pendingIntent == null) {
            throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
        }
        this.f47312a = iCustomTabsCallback;
        this.f47313b = pendingIntent;
        this.f47314c = iCustomTabsCallback == null ? null : new a();
    }

    @NonNull
    public static o createMockSessionTokenForTesting() {
        return new o(new b(), null);
    }

    public static o getSessionTokenFromIntent(@NonNull Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return null;
        }
        IBinder binder = androidx.core.app.g.getBinder(extras, e.EXTRA_SESSION);
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra(e.EXTRA_SESSION_ID);
        if (binder == null && pendingIntent == null) {
            return null;
        }
        return new o(binder != null ? ICustomTabsCallback.Stub.asInterface(binder) : null, pendingIntent);
    }

    public IBinder a() {
        ICustomTabsCallback iCustomTabsCallback = this.f47312a;
        if (iCustomTabsCallback == null) {
            return null;
        }
        return iCustomTabsCallback.asBinder();
    }

    public final IBinder b() {
        ICustomTabsCallback iCustomTabsCallback = this.f47312a;
        if (iCustomTabsCallback != null) {
            return iCustomTabsCallback.asBinder();
        }
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    public PendingIntent c() {
        return this.f47313b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        PendingIntent pendingIntentC = oVar.c();
        PendingIntent pendingIntent = this.f47313b;
        if ((pendingIntent == null) != (pendingIntentC == null)) {
            return false;
        }
        return pendingIntent != null ? pendingIntent.equals(pendingIntentC) : b().equals(oVar.b());
    }

    public c getCallback() {
        return this.f47314c;
    }

    public boolean hasCallback() {
        return this.f47312a != null;
    }

    public boolean hasId() {
        return this.f47313b != null;
    }

    public int hashCode() {
        PendingIntent pendingIntent = this.f47313b;
        return pendingIntent != null ? pendingIntent.hashCode() : b().hashCode();
    }

    public boolean isAssociatedWith(@NonNull k kVar) {
        return kVar.f().equals(this.f47312a);
    }

    public static class b extends ICustomTabsCallback.Stub {
        @Override // android.support.customtabs.ICustomTabsCallback
        public Bundle extraCallbackWithResult(String str, Bundle bundle) {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsCallback.Stub, android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onMessageChannelReady(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void extraCallback(String str, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onNavigationEvent(int i10, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onPostMessage(String str, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onActivityResized(int i10, int i11, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onRelationshipValidationResult(int i10, Uri uri, boolean z10, Bundle bundle) {
        }
    }
}
