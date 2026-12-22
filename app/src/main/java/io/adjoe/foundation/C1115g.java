package io.adjoe.foundation;

import android.graphics.Bitmap;
import android.util.LruCache;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.adjoe.foundation.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1115g extends LruCache {
    public C1115g() {
        super(MediaHttpUploader.DEFAULT_CHUNK_SIZE);
    }

    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        String key = (String) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return bitmap.getByteCount() / 1024;
    }
}
