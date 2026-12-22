package net.mikaelzero.mojito.view.sketch.core.request;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class u extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Resize f33704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f33705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f33708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ud.a f33710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Bitmap.Config f33711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f33712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f33713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f33714m;

    public u() {
        reset();
    }

    public void copy(u uVar) {
        if (uVar == null) {
            return;
        }
        super.copy((i) uVar);
        this.f33705d = uVar.f33705d;
        this.f33704c = uVar.f33704c;
        this.f33707f = uVar.f33707f;
        this.f33710i = uVar.f33710i;
        this.f33706e = uVar.f33706e;
        this.f33711j = uVar.f33711j;
        this.f33708g = uVar.f33708g;
        this.f33709h = uVar.f33709h;
        this.f33712k = uVar.f33712k;
        this.f33713l = uVar.f33713l;
        this.f33714m = uVar.f33714m;
    }

    public Bitmap.Config getBitmapConfig() {
        return this.f33711j;
    }

    public x getMaxSize() {
        return this.f33705d;
    }

    public ud.a getProcessor() {
        return this.f33710i;
    }

    public Resize getResize() {
        return this.f33704c;
    }

    public boolean isBitmapPoolDisabled() {
        return this.f33713l;
    }

    public boolean isCacheProcessedImageInDisk() {
        return this.f33712k;
    }

    public boolean isCorrectImageOrientationDisabled() {
        return this.f33714m;
    }

    public boolean isDecodeGifImage() {
        return this.f33706e;
    }

    public boolean isInPreferQualityOverSpeed() {
        return this.f33708g;
    }

    public boolean isLowQualityImage() {
        return this.f33707f;
    }

    public boolean isThumbnailMode() {
        return this.f33709h;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.i
    @NonNull
    public String makeKey() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f33705d != null) {
            if (sb2.length() > 0) {
                sb2.append('-');
            }
            sb2.append(this.f33705d.getKey());
        }
        if (this.f33704c != null) {
            if (sb2.length() > 0) {
                sb2.append('-');
            }
            sb2.append(this.f33704c.getKey());
            if (this.f33709h) {
                if (sb2.length() > 0) {
                    sb2.append('-');
                }
                sb2.append("thumbnailMode");
            }
        }
        if (this.f33714m) {
            if (sb2.length() > 0) {
                sb2.append('-');
            }
            sb2.append("ignoreOrientation");
        }
        if (this.f33707f) {
            if (sb2.length() > 0) {
                sb2.append('-');
            }
            sb2.append("lowQuality");
        }
        if (this.f33708g) {
            if (sb2.length() > 0) {
                sb2.append('-');
            }
            sb2.append("preferQuality");
        }
        if (this.f33711j != null) {
            if (sb2.length() > 0) {
                sb2.append('-');
            }
            sb2.append(this.f33711j.name());
        }
        ud.a aVar = this.f33710i;
        if (aVar != null) {
            String key = aVar.getKey();
            if (!TextUtils.isEmpty(key)) {
                if (sb2.length() > 0) {
                    sb2.append('-');
                }
                sb2.append(key);
            }
        }
        return sb2.toString();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.i
    @NonNull
    public String makeStateImageKey() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f33704c != null) {
            if (sb2.length() > 0) {
                sb2.append('-');
            }
            sb2.append(this.f33704c.getKey());
        }
        if (this.f33707f) {
            if (sb2.length() > 0) {
                sb2.append('-');
            }
            sb2.append("lowQuality");
        }
        ud.a aVar = this.f33710i;
        if (aVar != null) {
            String key = aVar.getKey();
            if (!TextUtils.isEmpty(key)) {
                if (sb2.length() > 0) {
                    sb2.append('-');
                }
                sb2.append(key);
            }
        }
        return sb2.toString();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.i
    public void reset() {
        super.reset();
        this.f33705d = null;
        this.f33704c = null;
        this.f33707f = false;
        this.f33710i = null;
        this.f33706e = false;
        this.f33711j = null;
        this.f33708g = false;
        this.f33709h = false;
        this.f33712k = false;
        this.f33713l = false;
        this.f33714m = false;
    }

    @NonNull
    public u setBitmapConfig(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_4444 && yd.f.isDisabledARGB4444()) {
            config = Bitmap.Config.ARGB_8888;
        }
        this.f33711j = config;
        return this;
    }

    @NonNull
    public u setBitmapPoolDisabled(boolean z10) {
        this.f33713l = z10;
        return this;
    }

    @NonNull
    public u setCacheProcessedImageInDisk(boolean z10) {
        this.f33712k = z10;
        return this;
    }

    @NonNull
    public u setCorrectImageOrientationDisabled(boolean z10) {
        this.f33714m = z10;
        return this;
    }

    @NonNull
    public u setDecodeGifImage(boolean z10) {
        this.f33706e = z10;
        return this;
    }

    @NonNull
    public u setInPreferQualityOverSpeed(boolean z10) {
        this.f33708g = z10;
        return this;
    }

    @NonNull
    public u setLowQualityImage(boolean z10) {
        this.f33707f = z10;
        return this;
    }

    @NonNull
    public u setMaxSize(x xVar) {
        this.f33705d = xVar;
        return this;
    }

    @NonNull
    public u setProcessor(ud.a aVar) {
        this.f33710i = aVar;
        return this;
    }

    @NonNull
    public u setResize(Resize resize) {
        this.f33704c = resize;
        return this;
    }

    @NonNull
    public u setThumbnailMode(boolean z10) {
        this.f33709h = z10;
        return this;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.i
    @NonNull
    public u setCacheInDiskDisabled(boolean z10) {
        return (u) super.setCacheInDiskDisabled(z10);
    }

    @NonNull
    public u setMaxSize(int i10, int i11) {
        this.f33705d = new x(i10, i11);
        return this;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.i
    @NonNull
    public u setRequestLevel(RequestLevel requestLevel) {
        return (u) super.setRequestLevel(requestLevel);
    }

    @NonNull
    public u setResize(int i10, int i11) {
        this.f33704c = new Resize(i10, i11);
        return this;
    }

    public u(@NonNull u uVar) {
        copy(uVar);
    }

    @NonNull
    public u setResize(int i10, int i11, ImageView.ScaleType scaleType) {
        this.f33704c = new Resize(i10, i11, scaleType);
        return this;
    }
}
