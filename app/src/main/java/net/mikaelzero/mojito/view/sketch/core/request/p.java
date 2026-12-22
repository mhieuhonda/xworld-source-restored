package net.mikaelzero.mojito.view.sketch.core.request;

import androidx.annotation.NonNull;
import com.facebook.internal.NativeProtocol;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33692a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33693b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f33694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f33695d;

    public interface a {
        void byDisplayFreeRide(a aVar);

        boolean canByDisplayFreeRide();

        @NonNull
        String getDisplayFreeRideKey();

        @NonNull
        String getDisplayFreeRideLog();

        Set<a> getDisplayFreeRideSet();

        boolean isCanceled();

        boolean processDisplayFreeRide();
    }

    public interface b {
        void byDownloadFreeRide(b bVar);

        boolean canByDownloadFreeRide();

        @NonNull
        String getDownloadFreeRideKey();

        @NonNull
        String getDownloadFreeRideLog();

        Set<b> getDownloadFreeRideSet();

        boolean isCanceled();

        boolean processDownloadFreeRide();
    }

    public boolean byDisplayFreeRide(@NonNull a aVar) {
        if (!aVar.canByDisplayFreeRide()) {
            return false;
        }
        synchronized (this.f33692a) {
            try {
                Map map = this.f33694c;
                a aVar2 = map != null ? (a) map.get(aVar.getDisplayFreeRideKey()) : null;
                if (aVar2 == null) {
                    return false;
                }
                aVar2.byDisplayFreeRide(aVar);
                if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                    nd.e.d("FreeRideManager", "display. by free ride. %s -> %s", aVar.getDisplayFreeRideLog(), aVar2.getDisplayFreeRideLog());
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean byDownloadFreeRide(@NonNull b bVar) {
        if (!bVar.canByDownloadFreeRide()) {
            return false;
        }
        synchronized (this.f33693b) {
            try {
                Map map = this.f33695d;
                b bVar2 = map != null ? (b) map.get(bVar.getDownloadFreeRideKey()) : null;
                if (bVar2 == null) {
                    return false;
                }
                bVar2.byDownloadFreeRide(bVar);
                if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                    nd.e.d("FreeRideManager", "download. by free ride. %s -> %s", bVar.getDownloadFreeRideLog(), bVar2.getDownloadFreeRideLog());
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void registerDisplayFreeRideProvider(@NonNull a aVar) {
        if (aVar.canByDisplayFreeRide()) {
            synchronized (this.f33692a) {
                try {
                    if (this.f33694c == null) {
                        synchronized (this) {
                            try {
                                if (this.f33694c == null) {
                                    this.f33694c = new WeakHashMap();
                                }
                            } finally {
                            }
                        }
                    }
                    this.f33694c.put(aVar.getDisplayFreeRideKey(), aVar);
                    if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                        nd.e.d("FreeRideManager", "display. register free ride provider. %s", aVar.getDisplayFreeRideLog());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void registerDownloadFreeRideProvider(@NonNull b bVar) {
        if (bVar.canByDownloadFreeRide()) {
            synchronized (this.f33693b) {
                try {
                    if (this.f33695d == null) {
                        synchronized (this) {
                            try {
                                if (this.f33695d == null) {
                                    this.f33695d = new WeakHashMap();
                                }
                            } finally {
                            }
                        }
                    }
                    this.f33695d.put(bVar.getDownloadFreeRideKey(), bVar);
                    if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                        nd.e.d("FreeRideManager", "download. register free ride provider. %s", bVar.getDownloadFreeRideLog());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @NonNull
    public String toString() {
        return "FreeRideManager";
    }

    public void unregisterDisplayFreeRideProvider(@NonNull a aVar) {
        a aVar2;
        Set<a> displayFreeRideSet;
        if (aVar.canByDisplayFreeRide()) {
            synchronized (this.f33692a) {
                try {
                    Map map = this.f33694c;
                    if (map != null) {
                        aVar2 = (a) map.remove(aVar.getDisplayFreeRideKey());
                        if (aVar2 != null && nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                            nd.e.d("FreeRideManager", "display. unregister free ride provider. %s", aVar2.getDisplayFreeRideLog());
                        }
                    } else {
                        aVar2 = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (aVar2 == null || (displayFreeRideSet = aVar2.getDisplayFreeRideSet()) == null || displayFreeRideSet.size() == 0) {
                return;
            }
            String displayFreeRideLog = aVar2.getDisplayFreeRideLog();
            for (a aVar3 : displayFreeRideSet) {
                if (aVar3.isCanceled()) {
                    nd.e.w("FreeRideManager", "display. callback free ride. %s. %s  <-  %s", "canceled", aVar3.getDisplayFreeRideLog(), displayFreeRideLog);
                } else {
                    boolean zProcessDisplayFreeRide = aVar3.processDisplayFreeRide();
                    if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                        nd.e.d("FreeRideManager", "display. callback free ride. %s. %s  <-  %s", zProcessDisplayFreeRide ? "success" : "failed", aVar3.getDisplayFreeRideLog(), displayFreeRideLog);
                    }
                }
            }
            displayFreeRideSet.clear();
        }
    }

    public void unregisterDownloadFreeRideProvider(@NonNull b bVar) {
        b bVar2;
        Set<b> downloadFreeRideSet;
        if (bVar.canByDownloadFreeRide()) {
            synchronized (this.f33693b) {
                try {
                    Map map = this.f33695d;
                    if (map != null) {
                        bVar2 = (b) map.remove(bVar.getDownloadFreeRideKey());
                        if (bVar2 != null && nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                            nd.e.d("FreeRideManager", "download. unregister free ride provider. %s", bVar2.getDownloadFreeRideLog());
                        }
                    } else {
                        bVar2 = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (bVar2 == null || (downloadFreeRideSet = bVar2.getDownloadFreeRideSet()) == null || downloadFreeRideSet.size() == 0) {
                return;
            }
            String downloadFreeRideLog = bVar2.getDownloadFreeRideLog();
            for (b bVar3 : downloadFreeRideSet) {
                if (bVar3.isCanceled()) {
                    nd.e.w("FreeRideManager", "download. callback free ride. %s. %s  <-  %s", "canceled", bVar3.getDownloadFreeRideLog(), downloadFreeRideLog);
                } else {
                    boolean zProcessDownloadFreeRide = bVar3.processDownloadFreeRide();
                    if (nd.e.isLoggable(NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST)) {
                        nd.e.d("FreeRideManager", "download. callback free ride. %s. %s  <-  %s", zProcessDownloadFreeRide ? "success" : "failed", bVar3.getDownloadFreeRideLog(), downloadFreeRideLog);
                    }
                }
            }
            downloadFreeRideSet.clear();
        }
    }
}
