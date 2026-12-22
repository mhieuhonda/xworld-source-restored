package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.d;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14962a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f14963b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RemoteCallbackList f14964c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d.a f14965d = new b();

    public class a extends RemoteCallbackList {
        public a() {
        }

        @Override // android.os.RemoteCallbackList
        public void onCallbackDied(c cVar, Object obj) {
            HashMap map = MultiInstanceInvalidationService.this.f14963b;
            Integer num = (Integer) obj;
            num.intValue();
            map.remove(num);
        }
    }

    public class b extends d.a {
        public b() {
        }

        @Override // androidx.room.d.a, androidx.room.d
        public void broadcastInvalidation(int i10, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.f14964c) {
                try {
                    String str = (String) MultiInstanceInvalidationService.this.f14963b.get(Integer.valueOf(i10));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return;
                    }
                    int iBeginBroadcast = MultiInstanceInvalidationService.this.f14964c.beginBroadcast();
                    for (int i11 = 0; i11 < iBeginBroadcast; i11++) {
                        try {
                            Integer num = (Integer) MultiInstanceInvalidationService.this.f14964c.getBroadcastCookie(i11);
                            int iIntValue = num.intValue();
                            String str2 = (String) MultiInstanceInvalidationService.this.f14963b.get(num);
                            if (i10 != iIntValue && str.equals(str2)) {
                                try {
                                    ((c) MultiInstanceInvalidationService.this.f14964c.getBroadcastItem(i11)).onInvalidation(strArr);
                                } catch (RemoteException e10) {
                                    Log.w("ROOM", "Error invoking a remote callback", e10);
                                }
                            }
                        } finally {
                            MultiInstanceInvalidationService.this.f14964c.finishBroadcast();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.room.d.a, androidx.room.d
        public int registerCallback(c cVar, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f14964c) {
                try {
                    MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                    int i10 = multiInstanceInvalidationService.f14962a + 1;
                    multiInstanceInvalidationService.f14962a = i10;
                    if (multiInstanceInvalidationService.f14964c.register(cVar, Integer.valueOf(i10))) {
                        MultiInstanceInvalidationService.this.f14963b.put(Integer.valueOf(i10), str);
                        return i10;
                    }
                    MultiInstanceInvalidationService multiInstanceInvalidationService2 = MultiInstanceInvalidationService.this;
                    multiInstanceInvalidationService2.f14962a--;
                    return 0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.room.d.a, androidx.room.d
        public void unregisterCallback(c cVar, int i10) {
            synchronized (MultiInstanceInvalidationService.this.f14964c) {
                MultiInstanceInvalidationService.this.f14964c.unregister(cVar);
                MultiInstanceInvalidationService.this.f14963b.remove(Integer.valueOf(i10));
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f14965d;
    }
}
