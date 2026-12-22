package td;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f46040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f46041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public nd.a f46042c;

    public static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f46043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference f46044b;

        public a(@NonNull Context context, @NonNull c cVar) {
            this.f46043a = context.getApplicationContext();
            this.f46044b = new WeakReference(cVar);
        }

        public final void d() {
            try {
                this.f46043a.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } catch (IllegalArgumentException e10) {
                e10.printStackTrace();
            }
        }

        public final void e() {
            try {
                this.f46043a.unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                e10.printStackTrace();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NonNull Context context, @NonNull Intent intent) {
            c cVar;
            PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
            if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || (cVar = (c) this.f46044b.get()) == null) {
                return;
            }
            cVar.b(context);
        }
    }

    public c(@NonNull nd.a aVar) {
        this.f46040a = new a(aVar.getContext(), this);
        this.f46042c = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.String r0 = "connectivity"
            java.lang.Object r4 = r4.getSystemService(r0)
            android.net.ConnectivityManager r4 = (android.net.ConnectivityManager) r4
            if (r4 == 0) goto Lf
            android.net.NetworkInfo r0 = r4.getActiveNetworkInfo()
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L2d
            boolean r1 = r0.isAvailable()
            if (r1 == 0) goto L2d
            int r1 = r0.getType()
            r2 = 1
            if (r1 != 0) goto L20
            goto L2e
        L20:
            int r0 = r0.getType()
            if (r0 != r2) goto L2d
            boolean r4 = r4.isActiveNetworkMetered()
            if (r4 == 0) goto L2d
            goto L2e
        L2d:
            r2 = 0
        L2e:
            nd.a r4 = r3.f46042c
            r4.setPauseDownloadEnabled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: td.c.b(android.content.Context):void");
    }

    public boolean isOpened() {
        return this.f46041b;
    }

    public void setOpened(boolean z10) {
        if (this.f46041b == z10) {
            return;
        }
        this.f46041b = z10;
        if (z10) {
            b(this.f46040a.f46043a);
            this.f46040a.d();
        } else {
            this.f46042c.setPauseDownloadEnabled(false);
            this.f46040a.e();
        }
    }
}
