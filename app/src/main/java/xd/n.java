package xd;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;
import net.mikaelzero.mojito.view.sketch.core.uri.GetDataSourceException;
import od.c;

/* JADX INFO: loaded from: classes7.dex */
public class n extends p {
    public static final String SCHEME = "http://";

    @Override // xd.p
    @NonNull
    public qd.d getDataSource(@NonNull Context context, @NonNull String str, net.mikaelzero.mojito.view.sketch.core.request.l lVar) throws GetDataSourceException {
        if (lVar == null) {
            c.b bVar = Sketch.with(context).getConfiguration().getDiskCache().get(getDiskCacheKey(str));
            if (bVar != null) {
                return new qd.e(bVar, ImageFrom.DISK_CACHE);
            }
            String str2 = String.format("Not found disk cache. %s", str);
            nd.e.e("HttpUriModel", str2);
            throw new GetDataSourceException(str2);
        }
        c.b diskCacheEntry = lVar.getDiskCacheEntry();
        if (diskCacheEntry != null) {
            return new qd.e(diskCacheEntry, lVar.getImageFrom());
        }
        byte[] imageData = lVar.getImageData();
        if (imageData != null && imageData.length > 0) {
            return new qd.b(imageData, lVar.getImageFrom());
        }
        String str3 = String.format("Not found data from download result. %s", str);
        nd.e.e("HttpUriModel", str3);
        throw new GetDataSourceException(str3);
    }

    @Override // xd.p
    public boolean isFromNet() {
        return true;
    }

    @Override // xd.p
    public boolean match(@NonNull String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(SCHEME);
    }
}
