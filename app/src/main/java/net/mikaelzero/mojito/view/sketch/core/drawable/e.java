package net.mikaelzero.mojito.view.sketch.core.drawable;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileDescriptor;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import net.mikaelzero.mojito.view.sketch.core.drawable.d;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;
import pl.droidsonroids.gif.GifDrawable;

/* JADX INFO: loaded from: classes7.dex */
public class e extends GifDrawable implements d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f33600s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f33601t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public net.mikaelzero.mojito.view.sketch.core.decode.g f33602u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ImageFrom f33603v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public od.a f33604w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map f33605x;

    public class a implements pl.droidsonroids.gif.a {
        public a(d.a aVar) {
        }

        @Override // pl.droidsonroids.gif.a
        public void onAnimationCompleted(int i10) {
            throw null;
        }
    }

    public e(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, AssetFileDescriptor assetFileDescriptor) {
        super(assetFileDescriptor);
        this.f33600s = str;
        this.f33601t = str2;
        this.f33602u = gVar;
        this.f33603v = imageFrom;
        this.f33604w = aVar;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d
    public void addAnimationListener(@NonNull d.a aVar) {
        if (this.f33605x == null) {
            this.f33605x = new HashMap();
        }
        a aVar2 = new a(aVar);
        addAnimationListener(aVar2);
        this.f33605x.put(aVar, aVar2);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d
    public void followPageVisible(boolean z10, boolean z11) {
        if (z10) {
            start();
        } else if (!z11) {
            stop();
        } else {
            seekToFrame(0);
            stop();
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public Bitmap.Config getBitmapConfig() {
        Bitmap bitmap = this.mBuffer;
        if (bitmap != null) {
            return bitmap.getConfig();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getByteCount() {
        return (int) getAllocationByteCount();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getExifOrientation() {
        return this.f33602u.getExifOrientation();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public ImageFrom getImageFrom() {
        return this.f33603v;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getInfo() {
        return yd.f.makeImageInfo("SketchGifDrawableImpl", getOriginWidth(), getOriginHeight(), getMimeType(), getExifOrientation(), this.mBuffer, getAllocationByteCount(), null);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getKey() {
        return this.f33600s;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getMimeType() {
        return this.f33602u.getMimeType();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getOriginHeight() {
        return this.f33602u.getHeight();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getOriginWidth() {
        return this.f33602u.getWidth();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getUri() {
        return this.f33601t;
    }

    @Override // pl.droidsonroids.gif.GifDrawable
    public Bitmap makeBitmap(int i10, int i11, Bitmap.Config config) {
        od.a aVar = this.f33604w;
        return aVar != null ? aVar.getOrMake(i10, i11, config) : super.makeBitmap(i10, i11, config);
    }

    @Override // pl.droidsonroids.gif.GifDrawable
    public void recycleBitmap() {
        Bitmap bitmap = this.mBuffer;
        if (bitmap == null) {
            return;
        }
        od.a aVar = this.f33604w;
        if (aVar != null) {
            od.b.freeBitmapToPool(bitmap, aVar);
        } else {
            super.recycleBitmap();
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.d
    public boolean removeAnimationListener(d.a aVar) {
        pl.droidsonroids.gif.a aVar2;
        Map map = this.f33605x;
        return (map == null || map.isEmpty() || (aVar2 = (pl.droidsonroids.gif.a) this.f33605x.remove(aVar)) == null || !removeAnimationListener(aVar2)) ? false : true;
    }

    public e(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, AssetManager assetManager, String str3) {
        super(assetManager, str3);
        this.f33600s = str;
        this.f33601t = str2;
        this.f33602u = gVar;
        this.f33603v = imageFrom;
        this.f33604w = aVar;
    }

    public e(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, ByteBuffer byteBuffer) {
        super(byteBuffer);
        this.f33600s = str;
        this.f33601t = str2;
        this.f33602u = gVar;
        this.f33603v = imageFrom;
        this.f33604w = aVar;
    }

    public e(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, byte[] bArr) {
        super(bArr);
        this.f33600s = str;
        this.f33601t = str2;
        this.f33602u = gVar;
        this.f33603v = imageFrom;
        this.f33604w = aVar;
    }

    public e(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, FileDescriptor fileDescriptor) {
        super(fileDescriptor);
        this.f33600s = str;
        this.f33601t = str2;
        this.f33602u = gVar;
        this.f33603v = imageFrom;
        this.f33604w = aVar;
    }

    public e(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, File file) {
        super(file);
        this.f33600s = str;
        this.f33601t = str2;
        this.f33602u = gVar;
        this.f33603v = imageFrom;
        this.f33604w = aVar;
    }

    public e(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, String str3) {
        super(str3);
        this.f33600s = str;
        this.f33601t = str2;
        this.f33602u = gVar;
        this.f33603v = imageFrom;
        this.f33604w = aVar;
    }

    public e(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, Resources resources, int i10) {
        super(resources, i10);
        this.f33600s = str;
        this.f33601t = str2;
        this.f33602u = gVar;
        this.f33603v = imageFrom;
        this.f33604w = aVar;
    }

    public e(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
        this.f33600s = str;
        this.f33601t = str2;
        this.f33602u = gVar;
        this.f33603v = imageFrom;
        this.f33604w = aVar;
    }

    public e(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, InputStream inputStream) {
        super(inputStream);
        this.f33600s = str;
        this.f33601t = str2;
        this.f33602u = gVar;
        this.f33603v = imageFrom;
        this.f33604w = aVar;
    }
}
