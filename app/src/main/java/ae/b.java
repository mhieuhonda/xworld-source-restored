package ae;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.List;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.decode.ImageType;
import net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionPropertyView;
import net.mikaelzero.mojito.view.sketch.core.zoom.block.DecodeHandler;
import net.mikaelzero.mojito.view.sketch.core.zoom.block.a;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rect f249d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public net.mikaelzero.mojito.view.sketch.core.zoom.block.b f252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f254i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Paint f256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f257l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f259n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f260o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f261p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f262q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public net.mikaelzero.mojito.view.sketch.core.zoom.block.a f250e = new net.mikaelzero.mojito.view.sketch.core.zoom.block.a(new C0005b());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public be.b f251f = new be.b(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Matrix f258m = new Matrix();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Paint f255j = new Paint();

    /* JADX INFO: renamed from: ae.b$b, reason: collision with other inner class name */
    public class C0005b implements a.InterfaceC0487a {
        public C0005b() {
        }

        @Override // net.mikaelzero.mojito.view.sketch.core.zoom.block.a.InterfaceC0487a
        @NonNull
        public Context getContext() {
            return b.this.f246a;
        }

        @Override // net.mikaelzero.mojito.view.sketch.core.zoom.block.a.InterfaceC0487a
        public void onDecodeCompleted(@NonNull be.a aVar, @NonNull Bitmap bitmap, int i10) {
            if (b.this.f259n) {
                b.this.f252g.decodeCompleted(aVar, bitmap, i10);
            } else {
                nd.e.w("BlockDisplayer", "stop running. decodeCompleted. block=%s", aVar.getInfo());
                od.b.freeBitmapToPoolForRegionDecoder(bitmap, Sketch.with(b.this.f246a).getConfiguration().getBitmapPool());
            }
        }

        @Override // net.mikaelzero.mojito.view.sketch.core.zoom.block.a.InterfaceC0487a
        public void onDecodeError(@NonNull be.a aVar, @NonNull DecodeHandler.DecodeErrorException decodeErrorException) {
            if (b.this.f259n) {
                b.this.f252g.decodeError(aVar, decodeErrorException);
            } else {
                nd.e.w("BlockDisplayer", "stop running. decodeError. block=%s", aVar.getInfo());
            }
        }

        @Override // net.mikaelzero.mojito.view.sketch.core.zoom.block.a.InterfaceC0487a
        public void onInitCompleted(@NonNull String str, @NonNull be.c cVar) {
            if (!b.this.f259n) {
                nd.e.w("BlockDisplayer", "stop running. initCompleted. %s", str);
            } else {
                b.this.f251f.initCompleted(str, cVar);
                b.this.onMatrixChanged();
            }
        }

        @Override // net.mikaelzero.mojito.view.sketch.core.zoom.block.a.InterfaceC0487a
        public void onInitError(@NonNull String str, @NonNull Exception exc) {
            if (b.this.f259n) {
                b.this.f251f.initError(str, exc);
            } else {
                nd.e.w("BlockDisplayer", "stop running. initError. %s", str);
            }
        }
    }

    public interface c {
    }

    public b(@NonNull Context context, @NonNull d dVar) {
        this.f246a = context.getApplicationContext();
        this.f247b = dVar;
        this.f252g = new net.mikaelzero.mojito.view.sketch.core.zoom.block.b(context, this);
    }

    public final void e(String str) {
        this.f250e.cleanDecode(str);
        this.f258m.reset();
        this.f254i = 0.0f;
        this.f253h = 0.0f;
        this.f252g.clean(str);
        invalidateView();
    }

    public long getAllocationByteCount() {
        return this.f252g.getAllocationByteCount();
    }

    public int getBlockBaseNumber() {
        return this.f252g.blockBaseNumber;
    }

    public be.a getBlockByDrawablePoint(int i10, int i11) {
        for (be.a aVar : this.f252g.blockList) {
            if (aVar.drawRect.contains(i10, i11)) {
                return aVar;
            }
        }
        return null;
    }

    public be.a getBlockByImagePoint(int i10, int i11) {
        for (be.a aVar : this.f252g.blockList) {
            if (aVar.srcRect.contains(i10, i11)) {
                return aVar;
            }
        }
        return null;
    }

    @NonNull
    public be.b getBlockDecoder() {
        return this.f251f;
    }

    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.zoom.block.a getBlockExecutor() {
        return this.f250e;
    }

    public List<be.a> getBlockList() {
        return this.f252g.blockList;
    }

    public int getBlockSize() {
        return this.f252g.blockList.size();
    }

    public Rect getDecodeRect() {
        return this.f252g.decodeRect;
    }

    public Rect getDecodeSrcRect() {
        return this.f252g.decodeSrcRect;
    }

    public Rect getDrawRect() {
        return this.f252g.drawRect;
    }

    public Rect getDrawSrcRect() {
        return this.f252g.drawSrcRect;
    }

    public Point getImageSize() {
        if (this.f251f.isReady()) {
            return this.f251f.getDecoder().getImageSize();
        }
        return null;
    }

    public ImageType getImageType() {
        if (this.f251f.isReady()) {
            return this.f251f.getDecoder().getImageType();
        }
        return null;
    }

    public String getImageUri() {
        return this.f261p;
    }

    public float getLastZoomScale() {
        return this.f254i;
    }

    public c getOnBlockChangedListener() {
        return null;
    }

    public float getZoomScale() {
        return this.f253h;
    }

    public void invalidateView() {
        this.f247b.getImageView().invalidate();
    }

    public boolean isInitializing() {
        return this.f259n && this.f251f.isInitializing();
    }

    public boolean isPaused() {
        return this.f260o;
    }

    public boolean isReady() {
        return this.f259n && this.f251f.isReady();
    }

    public boolean isShowBlockBounds() {
        return this.f262q;
    }

    public boolean isWorking() {
        return !TextUtils.isEmpty(this.f261p);
    }

    public void onDraw(Canvas canvas) {
        Bitmap bitmap;
        if (this.f252g.blockList.size() > 0) {
            int iSave = canvas.save();
            canvas.concat(this.f258m);
            for (be.a aVar : this.f252g.blockList) {
                if (!aVar.isEmpty() && (bitmap = aVar.bitmap) != null) {
                    canvas.drawBitmap(bitmap, aVar.bitmapDrawSrcRect, aVar.drawRect, this.f255j);
                    if (this.f262q) {
                        if (this.f256k == null) {
                            Paint paint = new Paint();
                            this.f256k = paint;
                            paint.setColor(Color.parseColor("#88FF0000"));
                        }
                        canvas.drawRect(aVar.drawRect, this.f256k);
                    }
                } else if (!aVar.isDecodeParamEmpty() && this.f262q) {
                    if (this.f257l == null) {
                        Paint paint2 = new Paint();
                        this.f257l = paint2;
                        paint2.setColor(Color.parseColor("#880000FF"));
                    }
                    canvas.drawRect(aVar.drawRect, this.f257l);
                }
            }
            canvas.restoreToCount(iSave);
        }
    }

    public void onMatrixChanged() {
        if (!isReady() && !isInitializing()) {
            if (nd.e.isLoggable(1048578)) {
                nd.e.d("BlockDisplayer", "BlockDisplayer not available. onMatrixChanged. %s", this.f261p);
                return;
            }
            return;
        }
        if (this.f247b.getRotateDegrees() % 90 != 0) {
            nd.e.w("BlockDisplayer", "rotate degrees must be in multiples of 90. %s", this.f261p);
            return;
        }
        if (this.f248c == null) {
            this.f248c = new Matrix();
            this.f249d = new Rect();
        }
        this.f248c.reset();
        this.f249d.setEmpty();
        this.f247b.getDrawMatrix(this.f248c);
        this.f247b.getVisibleRect(this.f249d);
        Matrix matrix = this.f248c;
        Rect rect = this.f249d;
        h drawableSize = this.f247b.getDrawableSize();
        h viewSize = this.f247b.getViewSize();
        boolean zIsZooming = this.f247b.isZooming();
        if (!isReady()) {
            if (nd.e.isLoggable(1048578)) {
                nd.e.d("BlockDisplayer", "not ready. %s", this.f261p);
                return;
            }
            return;
        }
        if (this.f260o) {
            if (nd.e.isLoggable(1048578)) {
                nd.e.d("BlockDisplayer", "paused. %s", this.f261p);
                return;
            }
            return;
        }
        if (rect.isEmpty() || drawableSize.isEmpty() || viewSize.isEmpty()) {
            nd.e.w("BlockDisplayer", "update params is empty. update. newVisibleRect=%s, drawableSize=%s, viewSize=%s. %s", rect.toShortString(), drawableSize.toString(), viewSize.toString(), this.f261p);
            e("update param is empty");
            return;
        }
        if (rect.width() == drawableSize.getWidth() && rect.height() == drawableSize.getHeight()) {
            if (nd.e.isLoggable(1048578)) {
                nd.e.d("BlockDisplayer", "full display. update. newVisibleRect=%s. %s", rect.toShortString(), this.f261p);
            }
            e("full display");
        } else {
            this.f254i = this.f253h;
            this.f258m.set(matrix);
            this.f253h = yd.f.formatFloat(yd.f.getMatrixScale(this.f258m), 2);
            invalidateView();
            this.f252g.update(rect, drawableSize, viewSize, getImageSize(), zIsZooming);
        }
    }

    public void recycle(@NonNull String str) {
        this.f259n = false;
        e(str);
        this.f250e.recycle(str);
        this.f252g.recycle(str);
        this.f251f.recycle(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void reset() {
        boolean z10;
        net.mikaelzero.mojito.view.sketch.core.drawable.c cVar;
        boolean supportBitmapRegionDecoder;
        ImageView imageView = this.f247b.getImageView();
        Drawable lastDrawable = yd.f.getLastDrawable(this.f247b.getImageView().getDrawable());
        if (!(lastDrawable instanceof net.mikaelzero.mojito.view.sketch.core.drawable.c) || (lastDrawable instanceof net.mikaelzero.mojito.view.sketch.core.drawable.g)) {
            z10 = true;
            cVar = null;
            supportBitmapRegionDecoder = false;
        } else {
            cVar = (net.mikaelzero.mojito.view.sketch.core.drawable.c) lastDrawable;
            int intrinsicWidth = lastDrawable.getIntrinsicWidth();
            int intrinsicHeight = lastDrawable.getIntrinsicHeight();
            int originWidth = cVar.getOriginWidth();
            int originHeight = cVar.getOriginHeight();
            supportBitmapRegionDecoder = (intrinsicWidth < originWidth || intrinsicHeight < originHeight) & yd.f.formatSupportBitmapRegionDecoder(ImageType.valueOfMimeType(cVar.getMimeType()));
            z10 = true;
            if (supportBitmapRegionDecoder) {
                if (nd.e.isLoggable(1048578)) {
                    nd.e.d("BlockDisplayer", "Use BlockDisplayer. previewDrawableSize: %dx%d, imageSize: %dx%d, mimeType: %s. %s", Integer.valueOf(intrinsicWidth), Integer.valueOf(intrinsicHeight), Integer.valueOf(originWidth), Integer.valueOf(originHeight), cVar.getMimeType(), cVar.getKey());
                }
            } else if (nd.e.isLoggable(1048578)) {
                nd.e.d("BlockDisplayer", "Don't need to use BlockDisplayer. previewDrawableSize: %dx%d, imageSize: %dx%d, mimeType: %s. %s", Integer.valueOf(intrinsicWidth), Integer.valueOf(intrinsicHeight), Integer.valueOf(originWidth), Integer.valueOf(originHeight), cVar.getMimeType(), cVar.getKey());
            }
        }
        boolean z11 = (!(imageView instanceof FunctionPropertyView) || ((FunctionPropertyView) imageView).getOptions().isCorrectImageOrientationDisabled()) ? z10 : false;
        if (!supportBitmapRegionDecoder) {
            e("setImage");
            this.f261p = null;
            this.f259n = false;
            this.f251f.setImage(null, z11);
            return;
        }
        e("setImage");
        this.f261p = cVar.getUri();
        this.f259n = !TextUtils.isEmpty(r2);
        this.f251f.setImage(this.f261p, z11);
    }

    public void setPause(boolean z10) {
        if (z10 == this.f260o) {
            return;
        }
        this.f260o = z10;
        if (z10) {
            if (nd.e.isLoggable(1048578)) {
                nd.e.d("BlockDisplayer", "pause. %s", this.f261p);
            }
            if (this.f259n) {
                e("pause");
                return;
            }
            return;
        }
        if (nd.e.isLoggable(1048578)) {
            nd.e.d("BlockDisplayer", "resume. %s", this.f261p);
        }
        if (this.f259n) {
            onMatrixChanged();
        }
    }

    public void setShowBlockBounds(boolean z10) {
        this.f262q = z10;
        invalidateView();
    }

    public void setOnBlockChangedListener(c cVar) {
    }
}
