package net.mikaelzero.mojito.view.sketch.core.request;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class e extends u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f33669n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public rd.b f33670o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public wd.b f33671p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public wd.b f33672q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public wd.b f33673r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c0 f33674s;

    public e() {
        reset();
    }

    public void copy(e eVar) {
        if (eVar == null) {
            return;
        }
        super.copy((u) eVar);
        this.f33669n = eVar.f33669n;
        this.f33670o = eVar.f33670o;
        this.f33671p = eVar.f33671p;
        this.f33672q = eVar.f33672q;
        this.f33673r = eVar.f33673r;
        this.f33674s = eVar.f33674s;
    }

    public rd.b getDisplayer() {
        return this.f33670o;
    }

    public wd.b getErrorImage() {
        return this.f33672q;
    }

    public wd.b getLoadingImage() {
        return this.f33671p;
    }

    public wd.b getPauseDownloadImage() {
        return this.f33673r;
    }

    public c0 getShapeSize() {
        return this.f33674s;
    }

    public vd.a getShaper() {
        return null;
    }

    public boolean isCacheInMemoryDisabled() {
        return this.f33669n;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u, net.mikaelzero.mojito.view.sketch.core.request.i
    public void reset() {
        super.reset();
        this.f33669n = false;
        this.f33670o = null;
        this.f33671p = null;
        this.f33672q = null;
        this.f33673r = null;
        this.f33674s = null;
    }

    @NonNull
    public e setCacheInMemoryDisabled(boolean z10) {
        this.f33669n = z10;
        return this;
    }

    @NonNull
    public e setDisplayer(rd.b bVar) {
        this.f33670o = bVar;
        return this;
    }

    @NonNull
    public e setErrorImage(wd.b bVar) {
        this.f33672q = bVar;
        return this;
    }

    @NonNull
    public e setLoadingImage(wd.b bVar) {
        this.f33671p = bVar;
        return this;
    }

    @NonNull
    public e setPauseDownloadImage(wd.b bVar) {
        this.f33673r = bVar;
        return this;
    }

    @NonNull
    public e setShapeSize(c0 c0Var) {
        this.f33674s = c0Var;
        return this;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setBitmapConfig(Bitmap.Config config) {
        return (e) super.setBitmapConfig(config);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setBitmapPoolDisabled(boolean z10) {
        return (e) super.setBitmapPoolDisabled(z10);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setCacheProcessedImageInDisk(boolean z10) {
        return (e) super.setCacheProcessedImageInDisk(z10);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setCorrectImageOrientationDisabled(boolean z10) {
        return (e) super.setCorrectImageOrientationDisabled(z10);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setDecodeGifImage(boolean z10) {
        return (e) super.setDecodeGifImage(z10);
    }

    @NonNull
    public e setErrorImage(int i10) {
        setErrorImage(new wd.a(i10));
        return this;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setInPreferQualityOverSpeed(boolean z10) {
        return (e) super.setInPreferQualityOverSpeed(z10);
    }

    @NonNull
    public e setLoadingImage(int i10) {
        setLoadingImage(new wd.a(i10));
        return this;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setLowQualityImage(boolean z10) {
        return (e) super.setLowQualityImage(z10);
    }

    @NonNull
    public e setPauseDownloadImage(int i10) {
        setPauseDownloadImage(new wd.a(i10));
        return this;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setProcessor(ud.a aVar) {
        return (e) super.setProcessor(aVar);
    }

    @NonNull
    public e setShapeSize(int i10, int i11) {
        return setShapeSize(new c0(i10, i11));
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setThumbnailMode(boolean z10) {
        return (e) super.setThumbnailMode(z10);
    }

    public e(@NonNull e eVar) {
        copy(eVar);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u, net.mikaelzero.mojito.view.sketch.core.request.i
    @NonNull
    public e setCacheInDiskDisabled(boolean z10) {
        return (e) super.setCacheInDiskDisabled(z10);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setMaxSize(x xVar) {
        return (e) super.setMaxSize(xVar);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u, net.mikaelzero.mojito.view.sketch.core.request.i
    @NonNull
    public e setRequestLevel(RequestLevel requestLevel) {
        return (e) super.setRequestLevel(requestLevel);
    }

    @NonNull
    public e setShapeSize(int i10, int i11, ImageView.ScaleType scaleType) {
        return setShapeSize(new c0(i10, i11, scaleType));
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setMaxSize(int i10, int i11) {
        return (e) super.setMaxSize(i10, i11);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setResize(Resize resize) {
        return (e) super.setResize(resize);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setResize(int i10, int i11) {
        return (e) super.setResize(i10, i11);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.request.u
    @NonNull
    public e setResize(int i10, int i11, ImageView.ScaleType scaleType) {
        return (e) super.setResize(i10, i11, scaleType);
    }

    @NonNull
    public e setShaper(vd.a aVar) {
        return this;
    }
}
