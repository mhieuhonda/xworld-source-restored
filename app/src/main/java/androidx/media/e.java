package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import androidx.media.d;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    public static class a extends d.b {
        public a(Context context, b bVar) {
            super(context, bVar);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
            ((b) this.f14389a).onLoadItem(str, new d.c(result));
        }
    }

    public interface b extends d.InterfaceC0209d {
        @Override // androidx.media.d.InterfaceC0209d
        /* synthetic */ d.a onGetRoot(String str, int i10, Bundle bundle);

        @Override // androidx.media.d.InterfaceC0209d
        /* synthetic */ void onLoadChildren(String str, d.c cVar);

        void onLoadItem(String str, d.c cVar);
    }

    public static Object createService(Context context, b bVar) {
        return new a(context, bVar);
    }
}
