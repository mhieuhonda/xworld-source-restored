package pro.xworld.app.views.qrview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.zxing.ResultPoint;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.u;
import java.util.ArrayList;
import java.util.List;
import pro.xworld.app.R$mipmap;
import pro.xworld.app.R$string;
import pro.xworld.app.views.qrview.CameraPreview;

/* JADX INFO: loaded from: classes8.dex */
public class ViewfinderView extends View {
    protected static final long ANIMATION_DELAY = 20;
    protected static final int CURRENT_POINT_OPACITY = 160;
    protected static final int MAX_RESULT_POINTS = 20;
    protected static final int POINT_SIZE = 6;
    protected static final int[] SCANNER_ALPHA = {0, 64, 128, 192, 255, 192, 128, 64};
    protected static final String TAG = "ViewfinderView";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f42364n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f42365o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f42366p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Resources f42367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f42368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextPaint f42369c;
    protected CameraPreview cameraPreview;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rect f42370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f42371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f42372f;
    protected Rect framingRect;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f42373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f42374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f42375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f42376j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f42377k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f42378l;
    protected final int laserColor;
    protected boolean laserVisibility;
    protected List<ResultPoint> lastPossibleResultPoints;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f42379m;
    protected int maskColor;
    protected final Paint paint;
    protected List<ResultPoint> possibleResultPoints;
    protected u previewSize;
    protected Bitmap resultBitmap;
    protected final int resultColor;
    protected final int resultPointColor;
    protected int scannerAlpha;

    public class a implements CameraPreview.f {
        public a() {
        }

        @Override // pro.xworld.app.views.qrview.CameraPreview.f
        public void cameraClosed() {
            ViewfinderView.this.setNeedDraw(false);
        }

        @Override // pro.xworld.app.views.qrview.CameraPreview.f
        public void cameraError(Exception exc) {
            ViewfinderView.this.setNeedDraw(false);
        }

        @Override // pro.xworld.app.views.qrview.CameraPreview.f
        public void previewSized() {
            ViewfinderView.this.refreshSizes();
            ViewfinderView.this.invalidate();
        }

        @Override // pro.xworld.app.views.qrview.CameraPreview.f
        public void previewStarted() {
            ViewfinderView.this.setNeedDraw(true);
        }

        @Override // pro.xworld.app.views.qrview.CameraPreview.f
        public void previewStopped() {
            ViewfinderView.this.setNeedDraw(false);
        }
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f42376j = true;
        this.paint = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.zxing_finder);
        this.maskColor = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_viewfinder_mask, resources.getColor(R.color.zxing_viewfinder_mask, null));
        this.resultColor = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_result_view, resources.getColor(R.color.zxing_result_view, null));
        this.laserColor = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_viewfinder_laser, resources.getColor(R.color.zxing_viewfinder_laser, null));
        this.resultPointColor = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_possible_result_points, resources.getColor(R.color.zxing_possible_result_points, null));
        this.laserVisibility = typedArrayObtainStyledAttributes.getBoolean(R.styleable.zxing_finder_zxing_viewfinder_laser_visibility, true);
        typedArrayObtainStyledAttributes.recycle();
        this.scannerAlpha = 0;
        this.possibleResultPoints = new ArrayList(20);
        this.lastPossibleResultPoints = new ArrayList(20);
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNeedDraw(boolean z10) {
        this.f42379m = z10;
        if (z10) {
            return;
        }
        Bitmap bitmap = this.f42371e;
        if (bitmap != null) {
            bitmap.recycle();
            this.f42371e = null;
        }
        Bitmap bitmap2 = this.f42372f;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f42372f = null;
        }
        Bitmap bitmap3 = this.f42373g;
        if (bitmap3 != null) {
            bitmap3.recycle();
            this.f42373g = null;
        }
        Bitmap bitmap4 = this.f42374h;
        if (bitmap4 != null) {
            bitmap4.recycle();
            this.f42374h = null;
        }
        Bitmap bitmap5 = this.f42375i;
        if (bitmap5 != null) {
            bitmap5.recycle();
            this.f42375i = null;
        }
    }

    public void addPossibleResultPoint(ResultPoint resultPoint) {
        if (this.possibleResultPoints.size() < 20) {
            this.possibleResultPoints.add(resultPoint);
        }
    }

    public final int b(float f10) {
        return (int) ((f10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void c(Canvas canvas, Rect rect) {
        this.paint.setColor(-1);
        this.paint.setAlpha(255);
        f();
        Bitmap bitmap = this.f42371e;
        int i10 = rect.left;
        int i11 = f42364n;
        canvas.drawBitmap(bitmap, i10 + i11, rect.top + i11, this.paint);
        Bitmap bitmap2 = this.f42372f;
        int width = rect.right - bitmap2.getWidth();
        int i12 = f42364n;
        canvas.drawBitmap(bitmap2, width - i12, rect.top + i12, this.paint);
        canvas.drawBitmap(this.f42373g, rect.left + f42364n, (rect.bottom - r0.getHeight()) - f42364n, this.paint);
        canvas.drawBitmap(this.f42374h, (rect.right - r0.getWidth()) - f42364n, (rect.bottom - this.f42374h.getHeight()) - f42364n, this.paint);
    }

    public final void d(Canvas canvas, Rect rect) {
        if (this.f42376j) {
            this.f42376j = false;
            this.f42377k = rect.top;
            this.f42378l = rect.bottom;
        }
        int i10 = this.f42377k + 8;
        this.f42377k = i10;
        if (i10 >= this.f42378l) {
            this.f42377k = rect.top;
        }
        Rect rect2 = this.f42370d;
        if (rect2 == null) {
            this.f42370d = new Rect();
        } else {
            rect2.setEmpty();
        }
        Rect rect3 = this.f42370d;
        int i11 = rect.left;
        int i12 = f42365o;
        rect3.left = i11 + i12;
        rect3.right = rect.right - i12;
        int i13 = this.f42377k;
        rect3.top = i13;
        rect3.bottom = i13 + f42366p;
        g();
        canvas.drawBitmap(this.f42375i, (Rect) null, this.f42370d, this.paint);
    }

    public void drawResultBitmap(Bitmap bitmap) {
        this.resultBitmap = bitmap;
        invalidate();
    }

    public void drawViewfinder() {
        Bitmap bitmap = this.resultBitmap;
        this.resultBitmap = null;
        if (bitmap != null) {
            bitmap.recycle();
        }
        invalidate();
    }

    public final void e(Canvas canvas, Rect rect) {
        i();
        float fMeasureText = (rect.left + ((rect.right - r0) / 2.0f)) - (this.f42369c.measureText(this.f42368b) / 2.0f);
        float fB = rect.bottom + b(26.0f);
        String str = this.f42368b;
        canvas.drawText(str, 0, str.length(), fMeasureText, fB, (Paint) this.f42369c);
    }

    public final void f() {
        if (this.f42367a == null) {
            this.f42367a = getResources();
        }
        Bitmap bitmap = this.f42371e;
        if (bitmap == null || bitmap.isRecycled()) {
            this.f42371e = BitmapFactory.decodeResource(this.f42367a, R$mipmap.scan_corner_top_left);
        }
        Bitmap bitmap2 = this.f42372f;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            this.f42372f = BitmapFactory.decodeResource(this.f42367a, R$mipmap.scan_corner_top_right);
        }
        Bitmap bitmap3 = this.f42373g;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            this.f42373g = BitmapFactory.decodeResource(this.f42367a, R$mipmap.scan_corner_bottom_left);
        }
        Bitmap bitmap4 = this.f42374h;
        if (bitmap4 == null || bitmap4.isRecycled()) {
            this.f42374h = BitmapFactory.decodeResource(this.f42367a, R$mipmap.scan_corner_bottom_right);
        }
    }

    public final void g() {
        if (this.f42367a == null) {
            this.f42367a = getResources();
        }
        Bitmap bitmap = this.f42375i;
        if (bitmap == null || bitmap.isRecycled()) {
            this.f42375i = BitmapFactory.decodeResource(this.f42367a, R$mipmap.scan_laser);
        }
    }

    public final void h() {
        int iB = b(0.0f);
        f42365o = iB;
        f42364n = iB;
        f42366p = b(1.0f);
        this.f42367a = getResources();
        this.f42370d = new Rect();
        f();
        g();
        i();
        this.f42379m = true;
    }

    public final void i() {
        if (this.f42368b == null) {
            if (this.f42367a == null) {
                this.f42367a = getResources();
            }
            this.f42368b = this.f42367a.getString(R$string.scan_qr);
        }
        if (this.f42369c == null) {
            TextPaint textPaint = new TextPaint(1);
            this.f42369c = textPaint;
            textPaint.setColor(Color.parseColor("#99FFFFFF"));
            this.f42369c.setTextSize(b(14.0f));
            this.f42369c.setDither(true);
            this.f42369c.setFilterBitmap(true);
            this.f42369c.setAntiAlias(true);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setNeedDraw(false);
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        u uVar;
        refreshSizes();
        Rect rect = this.framingRect;
        if (rect == null || (uVar = this.previewSize) == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        this.paint.setColor(this.resultBitmap != null ? this.resultColor : this.maskColor);
        float f10 = width;
        canvas.drawRect(0.0f, 0.0f, f10, rect.top, this.paint);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.paint);
        canvas.drawRect(rect.right + 1, rect.top, f10, rect.bottom + 1, this.paint);
        canvas.drawRect(0.0f, rect.bottom + 1, f10, height, this.paint);
        if (this.resultBitmap != null) {
            this.paint.setAlpha(160);
            canvas.drawBitmap(this.resultBitmap, (Rect) null, rect, this.paint);
            return;
        }
        if (this.laserVisibility) {
            this.paint.setColor(this.laserColor);
            Paint paint = this.paint;
            int[] iArr = SCANNER_ALPHA;
            paint.setAlpha(iArr[this.scannerAlpha]);
            this.scannerAlpha = (this.scannerAlpha + 1) % iArr.length;
            int iHeight = (rect.height() / 2) + rect.top;
            canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, this.paint);
            float width2 = getWidth() / uVar.width;
            float height2 = getHeight() / uVar.height;
            if (!this.lastPossibleResultPoints.isEmpty()) {
                this.paint.setAlpha(80);
                this.paint.setColor(this.resultPointColor);
                for (ResultPoint resultPoint : this.lastPossibleResultPoints) {
                    canvas.drawCircle((int) (resultPoint.getX() * width2), (int) (resultPoint.getY() * height2), 3.0f, this.paint);
                }
                this.lastPossibleResultPoints.clear();
            }
            if (!this.possibleResultPoints.isEmpty()) {
                this.paint.setAlpha(160);
                this.paint.setColor(this.resultPointColor);
                for (ResultPoint resultPoint2 : this.possibleResultPoints) {
                    canvas.drawCircle((int) (resultPoint2.getX() * width2), (int) (resultPoint2.getY() * height2), 6.0f, this.paint);
                }
                List<ResultPoint> list = this.possibleResultPoints;
                List<ResultPoint> list2 = this.lastPossibleResultPoints;
                this.possibleResultPoints = list2;
                this.lastPossibleResultPoints = list;
                list2.clear();
            }
        } else {
            c(canvas, rect);
            d(canvas, rect);
            e(canvas, rect);
        }
        if (this.f42379m) {
            postInvalidateDelayed(ANIMATION_DELAY, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
        }
    }

    public void refreshSizes() {
        CameraPreview cameraPreview = this.cameraPreview;
        if (cameraPreview == null) {
            return;
        }
        Rect framingRect = cameraPreview.getFramingRect();
        u previewSize = this.cameraPreview.getPreviewSize();
        if (framingRect == null || previewSize == null) {
            return;
        }
        this.framingRect = framingRect;
        this.previewSize = previewSize;
    }

    public void setCameraPreview(CameraPreview cameraPreview) {
        this.cameraPreview = cameraPreview;
        cameraPreview.addStateListener(new a());
    }

    public void setLaserVisibility(boolean z10) {
        this.laserVisibility = z10;
    }

    public void setMaskColor(int i10) {
        this.maskColor = i10;
    }
}
