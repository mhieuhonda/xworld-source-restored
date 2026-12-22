package androidx.media;

import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bundle f14388b;

        public a(String str, Bundle bundle) {
            this.f14387a = str;
            this.f14388b = bundle;
        }
    }

    public static class b extends MediaBrowserService {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC0209d f14389a;

        public b(Context context, InterfaceC0209d interfaceC0209d) {
            attachBaseContext(context);
            this.f14389a = interfaceC0209d;
        }

        @Override // android.service.media.MediaBrowserService
        public MediaBrowserService.BrowserRoot onGetRoot(String str, int i10, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            a aVarOnGetRoot = this.f14389a.onGetRoot(str, i10, bundle == null ? null : new Bundle(bundle));
            if (aVarOnGetRoot == null) {
                return null;
            }
            return new MediaBrowserService.BrowserRoot(aVarOnGetRoot.f14387a, aVarOnGetRoot.f14388b);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
            this.f14389a.onLoadChildren(str, new c(result));
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaBrowserService.Result f14390a;

        public c(MediaBrowserService.Result result) {
            this.f14390a = result;
        }

        public List a(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Parcel parcel = (Parcel) it.next();
                parcel.setDataPosition(0);
                arrayList.add(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        public void detach() {
            this.f14390a.detach();
        }

        public void sendResult(Object obj) {
            if (obj instanceof List) {
                this.f14390a.sendResult(a((List) obj));
                return;
            }
            if (!(obj instanceof Parcel)) {
                this.f14390a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) obj;
            parcel.setDataPosition(0);
            this.f14390a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.media.d$d, reason: collision with other inner class name */
    public interface InterfaceC0209d {
        a onGetRoot(String str, int i10, Bundle bundle);

        void onLoadChildren(String str, c cVar);
    }

    public static Object createService(Context context, InterfaceC0209d interfaceC0209d) {
        return new b(context, interfaceC0209d);
    }

    public static void notifyChildrenChanged(Object obj, String str) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str);
    }

    public static IBinder onBind(Object obj, Intent intent) {
        return ((MediaBrowserService) obj).onBind(intent);
    }

    public static void onCreate(Object obj) {
        ((MediaBrowserService) obj).onCreate();
    }

    public static void setSessionToken(Object obj, Object obj2) {
        ((MediaBrowserService) obj).setSessionToken((MediaSession.Token) obj2);
    }
}
