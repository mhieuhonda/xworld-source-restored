package pro.xworld.app.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 F2\u00020\u0001:\u0001\u001bB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\fJ\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u0014J\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u0014J\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010\u0014J\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010\u0014J\u0017\u0010$\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010\fR\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010&R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010*R\u0018\u00101\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010-R\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u000103028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00104R\u0018\u00107\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00106R\u0018\u00108\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00106R\u0018\u00109\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00106R\u0016\u0010\u0015\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010;R\u0016\u0010<\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010;R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010;R\u0016\u0010?\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010&R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010&R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006G"}, d2 = {"Lpro/xworld/app/views/FirstGuideView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onDetachedFromWindow", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "startDraw", "clear", "h", "i", "k", "l", "a", "n", "g", "j", "e", "f", "b", "(Landroid/graphics/Canvas;I)V", "c", "d", "m", "I", "width", "height", "Landroid/graphics/Path;", "Landroid/graphics/Path;", bf.a.PATH_ATTR, "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "paintDotted", "pathShadow", "paintShadow", "", "Landroid/graphics/Point;", "[Landroid/graphics/Point;", "points", "Landroid/graphics/Point;", "point", "pointDrawStart", "pointDrawEnd", "", "Z", "isLastPoint", "isClear", "o", "drawCount", "p", "subDrawCount", "Landroid/os/Handler;", "q", "Landroid/os/Handler;", "handler", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFirstGuideView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirstGuideView.kt\npro/xworld/app/views/FirstGuideView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,449:1\n1#2:450\n*E\n"})
public final class FirstGuideView extends View {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int width;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int height;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public Path path;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public Paint paint;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Paint paintDotted;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Path pathShadow;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Paint paintShadow;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Point[] points;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public Point point;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public Point pointDrawStart;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public Point pointDrawEnd;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public boolean startDraw;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public boolean isLastPoint;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public boolean isClear;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public int drawCount;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public int subDrawCount;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: pro.xworld.app.views.FirstGuideView$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int dp2px(float f10) {
            return (int) ((f10 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
        }

        public Companion() {
        }
    }

    public static final class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            if (msg.what == 1234) {
                if (FirstGuideView.this.isLastPoint) {
                    FirstGuideView.this.m();
                } else {
                    FirstGuideView.this.invalidate();
                    sendEmptyMessageDelayed(1234, 20L);
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FirstGuideView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(Canvas canvas) {
        if (this.isLastPoint) {
            canvas.drawColor(0, PorterDuff.Mode.SRC_OVER);
            f(canvas);
            b(canvas, 1);
            b(canvas, 2);
            b(canvas, 3);
            d(canvas);
            c(canvas);
            b(canvas, 5);
            g(canvas);
        }
    }

    public final void b(Canvas canvas, int i10) {
        if (this.paint == null) {
            i();
        }
        if (this.points[0] == null) {
            n();
        }
        this.point = this.points[i10];
        Paint paint = this.paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(Color.parseColor("#FF0A0D12"));
        paint.setShader(null);
        paint.setStyle(Paint.Style.FILL);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_OVER;
        paint.setXfermode(new PorterDuffXfermode(mode));
        Point point = this.point;
        Intrinsics.checkNotNull(point);
        float f10 = point.x;
        Point point2 = this.point;
        Intrinsics.checkNotNull(point2);
        float f11 = point2.y;
        Companion companion = INSTANCE;
        canvas.drawCircle(f10, f11, companion.dp2px(6.0f), paint);
        paint.setColor(Color.parseColor("#38E3BD"));
        paint.setXfermode(new PorterDuffXfermode(mode));
        Point point3 = this.point;
        Intrinsics.checkNotNull(point3);
        float f12 = point3.x;
        Intrinsics.checkNotNull(this.point);
        canvas.drawCircle(f12, r1.y, companion.dp2px(4.0f), paint);
    }

    public final void c(Canvas canvas) {
        if (this.paint == null) {
            i();
        }
        if (this.points[0] == null) {
            n();
        }
        this.point = this.points[4];
        Paint paint = this.paint;
        Intrinsics.checkNotNull(paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor("#2138E3BD"));
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_OVER;
        paint.setXfermode(new PorterDuffXfermode(mode));
        Point point = this.point;
        Intrinsics.checkNotNull(point);
        float f10 = point.x;
        Point point2 = this.point;
        Intrinsics.checkNotNull(point2);
        float f11 = point2.y;
        Companion companion = INSTANCE;
        canvas.drawCircle(f10, f11, companion.dp2px(15.0f), paint);
        paint.setColor(Color.parseColor("#FFFFFF"));
        paint.setXfermode(new PorterDuffXfermode(mode));
        Point point3 = this.point;
        Intrinsics.checkNotNull(point3);
        float f12 = point3.x;
        Intrinsics.checkNotNull(this.point);
        canvas.drawCircle(f12, r3.y, companion.dp2px(7.0f), paint);
        paint.setColor(Color.parseColor("#38E3BD"));
        paint.setXfermode(new PorterDuffXfermode(mode));
        Point point4 = this.point;
        Intrinsics.checkNotNull(point4);
        float f13 = point4.x;
        Intrinsics.checkNotNull(this.point);
        canvas.drawCircle(f13, r2.y, companion.dp2px(4.0f), paint);
    }

    public final void clear() {
        m();
        this.isClear = true;
        this.startDraw = false;
        this.isLastPoint = false;
        this.drawCount = 0;
        this.subDrawCount = 0;
        Paint paint = this.paint;
        if (paint != null) {
            paint.reset();
        }
        Paint paint2 = this.paint;
        if (paint2 != null) {
            paint2.setColor(0);
        }
        Path path = this.path;
        if (path != null) {
            path.reset();
        }
        n();
        invalidate();
    }

    public final void d(Canvas canvas) {
        if (this.paintDotted == null) {
            k();
        }
        if (this.points[0] == null) {
            n();
        }
        this.point = this.points[4];
        int[] iArr = {Color.parseColor("#85FFFFFF"), Color.parseColor("#00FFFFFF")};
        float[] fArr = {0.0f, 1.0f};
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        Paint paint = this.paintDotted;
        Intrinsics.checkNotNull(paint);
        Point point = this.point;
        Intrinsics.checkNotNull(point);
        float f10 = point.x;
        Point point2 = this.point;
        Intrinsics.checkNotNull(point2);
        float f11 = point2.y;
        Intrinsics.checkNotNull(this.point);
        paint.setShader(new LinearGradient(f10, f11, 0.0f, r1.y, iArr, fArr, tileMode));
        Point point3 = this.point;
        Intrinsics.checkNotNull(point3);
        float f12 = point3.x;
        Point point4 = this.point;
        Intrinsics.checkNotNull(point4);
        float f13 = point4.y;
        Intrinsics.checkNotNull(this.point);
        canvas.drawLine(f12, f13, 0.0f, r3.y, paint);
        Point point5 = this.point;
        Intrinsics.checkNotNull(point5);
        float f14 = point5.x;
        Point point6 = this.point;
        Intrinsics.checkNotNull(point6);
        float f15 = point6.y;
        float f16 = this.width;
        Intrinsics.checkNotNull(this.point);
        paint.setShader(new LinearGradient(f14, f15, f16, r1.y, iArr, fArr, tileMode));
        Point point7 = this.point;
        Intrinsics.checkNotNull(point7);
        float f17 = point7.x;
        Point point8 = this.point;
        Intrinsics.checkNotNull(point8);
        float f18 = point8.y;
        float f19 = this.width;
        Intrinsics.checkNotNull(this.point);
        canvas.drawLine(f17, f18, f19, r4.y, paint);
        Point point9 = this.point;
        Intrinsics.checkNotNull(point9);
        float f20 = point9.x;
        Point point10 = this.point;
        Intrinsics.checkNotNull(point10);
        float f21 = point10.y;
        Intrinsics.checkNotNull(this.point);
        paint.setShader(new LinearGradient(f20, f21, r1.x, 0.0f, iArr, fArr, tileMode));
        Point point11 = this.point;
        Intrinsics.checkNotNull(point11);
        float f22 = point11.x;
        Point point12 = this.point;
        Intrinsics.checkNotNull(point12);
        float f23 = point12.y;
        Intrinsics.checkNotNull(this.point);
        canvas.drawLine(f22, f23, r3.x, 0.0f, paint);
        Point point13 = this.point;
        Intrinsics.checkNotNull(point13);
        float f24 = point13.x;
        Point point14 = this.point;
        Intrinsics.checkNotNull(point14);
        float f25 = point14.y;
        Intrinsics.checkNotNull(this.point);
        paint.setShader(new LinearGradient(f24, f25, r1.x, this.height, iArr, fArr, tileMode));
        Point point15 = this.point;
        Intrinsics.checkNotNull(point15);
        float f26 = point15.x;
        Point point16 = this.point;
        Intrinsics.checkNotNull(point16);
        float f27 = point16.y;
        Intrinsics.checkNotNull(this.point);
        canvas.drawLine(f26, f27, r3.x, this.height, paint);
    }

    public final void e(Canvas canvas) {
        j();
        if (this.subDrawCount == 0) {
            Path path = this.path;
            Intrinsics.checkNotNull(path);
            Point point = this.pointDrawStart;
            Intrinsics.checkNotNull(point);
            float f10 = point.x;
            Intrinsics.checkNotNull(this.pointDrawStart);
            path.moveTo(f10, r2.y);
        }
        this.subDrawCount++;
        Point point2 = this.pointDrawEnd;
        Intrinsics.checkNotNull(point2);
        int i10 = point2.x;
        Point point3 = this.pointDrawStart;
        Intrinsics.checkNotNull(point3);
        int i11 = i10 - point3.x;
        Point point4 = this.pointDrawStart;
        Intrinsics.checkNotNull(point4);
        int i12 = point4.y;
        Point point5 = this.pointDrawEnd;
        Intrinsics.checkNotNull(point5);
        int i13 = i12 - point5.y;
        int i14 = (int) ((this.subDrawCount * i11) / 8.0f);
        int i15 = (int) ((i13 * i14) / i11);
        Path path2 = this.path;
        Intrinsics.checkNotNull(path2);
        Point point6 = this.pointDrawStart;
        Intrinsics.checkNotNull(point6);
        float f11 = point6.x + i14;
        Intrinsics.checkNotNull(this.pointDrawStart);
        path2.lineTo(f11, r4.y - i15);
        Path path3 = this.path;
        Intrinsics.checkNotNull(path3);
        Paint paint = this.paint;
        Intrinsics.checkNotNull(paint);
        canvas.drawPath(path3, paint);
        if (this.subDrawCount == 8) {
            Path path4 = this.path;
            Intrinsics.checkNotNull(path4);
            Point point7 = this.pointDrawEnd;
            Intrinsics.checkNotNull(point7);
            float f12 = point7.x;
            Intrinsics.checkNotNull(this.pointDrawEnd);
            path4.lineTo(f12, r2.y);
            this.subDrawCount = 0;
            int i16 = this.drawCount;
            int i17 = i16 + 1;
            this.drawCount = i17;
            Point[] pointArr = this.points;
            if (i17 < pointArr.length - 1) {
                this.pointDrawStart = pointArr[i17];
                this.pointDrawEnd = pointArr[i16 + 2];
            } else {
                this.drawCount = 0;
                this.isLastPoint = true;
            }
        }
    }

    public final void f(Canvas canvas) {
        j();
        this.point = this.points[0];
        Path path = this.path;
        Intrinsics.checkNotNull(path);
        Point point = this.point;
        Intrinsics.checkNotNull(point);
        float f10 = point.x;
        Intrinsics.checkNotNull(this.point);
        path.moveTo(f10, r2.y);
        int length = this.points.length;
        for (int i10 = 1; i10 < length; i10++) {
            this.point = this.points[i10];
            Path path2 = this.path;
            Intrinsics.checkNotNull(path2);
            Point point2 = this.point;
            Intrinsics.checkNotNull(point2);
            float f11 = point2.x;
            Intrinsics.checkNotNull(this.point);
            path2.lineTo(f11, r4.y);
        }
        Path path3 = this.path;
        Intrinsics.checkNotNull(path3);
        Paint paint = this.paint;
        Intrinsics.checkNotNull(paint);
        canvas.drawPath(path3, paint);
    }

    public final void g(Canvas canvas) {
        if (this.pathShadow == null) {
            this.pathShadow = new Path();
        }
        if (this.paintShadow == null) {
            l();
        }
        if (this.points[0] == null) {
            n();
        }
        Path path = this.pathShadow;
        Intrinsics.checkNotNull(path);
        Point point = this.points[0];
        this.point = point;
        Intrinsics.checkNotNull(point);
        float f10 = point.x;
        Intrinsics.checkNotNull(this.point);
        path.moveTo(f10, r2.y);
        int length = this.points.length;
        for (int i10 = 1; i10 < length; i10++) {
            Point point2 = this.points[i10];
            this.point = point2;
            Intrinsics.checkNotNull(point2);
            float f11 = point2.x;
            Intrinsics.checkNotNull(this.point);
            path.lineTo(f11, r4.y);
        }
        path.lineTo(this.width, this.height);
        path.lineTo(0.0f, this.height);
        Paint paint = this.paintShadow;
        Intrinsics.checkNotNull(paint);
        canvas.drawPath(path, paint);
    }

    public final void h() {
        i();
        k();
        l();
        this.path = new Path();
        this.pathShadow = new Path();
    }

    public final void i() {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#38E3BD"));
        paint.setFlags(1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(INSTANCE.dp2px(2.0f));
        this.paint = paint;
    }

    public final void j() {
        if (this.points[0] == null) {
            n();
        }
        Paint paint = this.paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(Color.parseColor("#38E3BD"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setXfermode(null);
        Point point = this.points[0];
        Intrinsics.checkNotNull(point);
        float f10 = point.x;
        Point point2 = this.points[0];
        Intrinsics.checkNotNull(point2);
        float f11 = point2.y;
        Point point3 = this.points[6];
        Intrinsics.checkNotNull(point3);
        float f12 = point3.x;
        Intrinsics.checkNotNull(this.points[6]);
        paint.setShader(new LinearGradient(f10, f11, f12, r1.y, new int[]{Color.parseColor("#3B38E3BD"), Color.parseColor("#FF38E3BD"), Color.parseColor("#3B38E3BD")}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        if (this.path == null) {
            Path path = new Path();
            Point point4 = this.pointDrawStart;
            if (point4 != null) {
                float f13 = point4.x;
                if (point4 != null) {
                    path.moveTo(f13, point4.y);
                }
            }
            this.path = path;
        }
    }

    public final void k() {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#FFFFFF"));
        paint.setFlags(1);
        paint.setAntiAlias(true);
        paint.setPathEffect(new DashPathEffect(new float[]{8.0f, 4.0f}, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(INSTANCE.dp2px(1.0f));
        this.paintDotted = paint;
    }

    public final void l() {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#38E3BD"));
        paint.setFlags(1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.height, new int[]{Color.parseColor("#4D38E3BD"), Color.parseColor("#0D38E3BD")}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        this.paintShadow = paint;
    }

    public final void m() {
        this.handler.removeMessages(1234);
        this.handler.removeCallbacksAndMessages(null);
    }

    public final void n() {
        int i10 = this.height;
        float f10 = 271;
        Point point = new Point(0, i10 - ((int) ((i10 * 19.0f) / f10)));
        this.point = point;
        this.points[0] = point;
        int i11 = this.height;
        this.pointDrawStart = new Point(0, i11 - ((int) ((i11 * 19.0f) / f10)));
        float f11 = 375;
        int i12 = this.height;
        Point point2 = new Point((int) ((this.width * 72.0f) / f11), i12 - ((int) ((i12 * 28.0f) / f10)));
        this.point = point2;
        this.points[1] = point2;
        int i13 = this.height;
        this.pointDrawEnd = new Point((int) ((this.width * 72.0f) / f11), i13 - ((int) ((i13 * 28.0f) / f10)));
        int i14 = this.height;
        Point point3 = new Point((int) ((this.width * 131.0f) / f11), i14 - ((int) ((i14 * 106.0f) / f10)));
        this.point = point3;
        this.points[2] = point3;
        int i15 = this.height;
        Point point4 = new Point((int) ((this.width * 193.0f) / f11), i15 - ((int) ((i15 * 72.0f) / f10)));
        this.point = point4;
        this.points[3] = point4;
        int i16 = this.height;
        Point point5 = new Point((int) ((this.width * 269.0f) / f11), i16 - ((int) ((i16 * 160.0f) / f10)));
        this.point = point5;
        this.points[4] = point5;
        int i17 = this.height;
        Point point6 = new Point((int) ((this.width * 314.0f) / f11), i17 - ((int) ((i17 * 178.0f) / f10)));
        this.point = point6;
        this.points[5] = point6;
        Point point7 = new Point(this.width, 0);
        this.point = point7;
        this.points[6] = point7;
        this.drawCount = 0;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clear();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.isClear) {
            this.isClear = false;
            canvas.drawColor(0, PorterDuff.Mode.SRC_OVER);
        }
        if (this.startDraw) {
            e(canvas);
            if (this.drawCount >= 1) {
                b(canvas, 1);
            }
            if (this.drawCount >= 2) {
                b(canvas, 2);
            }
            if (this.drawCount >= 3) {
                b(canvas, 3);
            }
            if (this.drawCount >= 4) {
                d(canvas);
                c(canvas);
            }
            if (this.drawCount >= 5) {
                b(canvas, 5);
            }
            a(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.width = View.getDefaultSize(getSuggestedMinimumWidth(), widthMeasureSpec);
        this.height = View.getDefaultSize(getSuggestedMinimumHeight(), heightMeasureSpec);
        n();
        setMeasuredDimension(this.width, this.height);
    }

    public final void startDraw() {
        this.startDraw = true;
        this.handler.sendEmptyMessageDelayed(1234, 20L);
        h();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FirstGuideView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirstGuideView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.points = new Point[7];
        h();
        this.handler = new b(Looper.getMainLooper());
    }

    public /* synthetic */ FirstGuideView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
