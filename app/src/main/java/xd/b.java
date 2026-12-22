package xd;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.locks.ReentrantLock;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;
import net.mikaelzero.mojito.view.sketch.core.uri.GetDataSourceException;
import net.mikaelzero.mojito.view.sketch.core.util.DiskLruCache;
import od.c;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends p {
    public final qd.d a(Context context, String str, String str2) throws GetDataSourceException {
        OutputStream bufferedOutputStream;
        Object content = getContent(context, str);
        od.c diskCache = Sketch.with(context).getConfiguration().getDiskCache();
        c.a aVarEdit = diskCache.edit(str2);
        if (aVarEdit != null) {
            try {
                bufferedOutputStream = new BufferedOutputStream(aVarEdit.newOutputStream(), 8192);
            } catch (IOException e10) {
                aVarEdit.abort();
                closeContent(content, context);
                String str3 = String.format("Open output stream exception. %s", str);
                nd.e.e("AbsDiskCacheUriModel", e10, str3);
                throw new GetDataSourceException(str3, e10);
            }
        } else {
            bufferedOutputStream = new ByteArrayOutputStream();
        }
        try {
            outContent(content, bufferedOutputStream);
            yd.f.close(bufferedOutputStream);
            closeContent(content, context);
            if (aVarEdit != null) {
                try {
                    aVarEdit.commit();
                } catch (IOException | DiskLruCache.ClosedException | DiskLruCache.EditorChangedException | DiskLruCache.FileNotExistException e11) {
                    aVarEdit.abort();
                    String str4 = String.format("Commit disk cache exception. %s", str);
                    nd.e.e("AbsDiskCacheUriModel", e11, str4);
                    throw new GetDataSourceException(str4, e11);
                }
            }
            if (aVarEdit == null) {
                return new qd.b(((ByteArrayOutputStream) bufferedOutputStream).toByteArray(), ImageFrom.LOCAL);
            }
            c.b bVar = diskCache.get(str2);
            if (bVar != null) {
                return new qd.e(bVar, ImageFrom.LOCAL);
            }
            String str5 = String.format("Not found disk cache after save. %s", str);
            nd.e.e("AbsDiskCacheUriModel", str5);
            throw new GetDataSourceException(str5);
        } finally {
        }
    }

    public abstract void closeContent(@NonNull Object obj, @NonNull Context context);

    @NonNull
    public abstract Object getContent(@NonNull Context context, @NonNull String str) throws GetDataSourceException;

    @Override // xd.p
    @NonNull
    public final qd.d getDataSource(@NonNull Context context, @NonNull String str, net.mikaelzero.mojito.view.sketch.core.request.l lVar) throws GetDataSourceException {
        od.c diskCache = Sketch.with(context).getConfiguration().getDiskCache();
        String diskCacheKey = getDiskCacheKey(str);
        c.b bVar = diskCache.get(diskCacheKey);
        if (bVar != null) {
            return new qd.e(bVar, ImageFrom.DISK_CACHE);
        }
        ReentrantLock editLock = diskCache.getEditLock(diskCacheKey);
        editLock.lock();
        try {
            c.b bVar2 = diskCache.get(diskCacheKey);
            return bVar2 != null ? new qd.e(bVar2, ImageFrom.DISK_CACHE) : a(context, str, diskCacheKey);
        } finally {
            editLock.unlock();
        }
    }

    public abstract void outContent(@NonNull Object obj, @NonNull OutputStream outputStream) throws Exception;
}
