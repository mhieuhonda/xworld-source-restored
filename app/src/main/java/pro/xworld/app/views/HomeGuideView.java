package pro.xworld.app.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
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
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\u0018\u0000 R2\u00020\u0001:\u0001\"B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\fJ\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0014J7\u0010 \u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010\u0014J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010\u0014J\u0017\u0010$\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010\fJ\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\fR\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010'R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010.R\u0018\u00100\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010+R\u0018\u00101\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010.R\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u000103028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00104R\u0018\u00107\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00106R\u0018\u00108\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00106R\u0018\u00109\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00106R\u0016\u0010\u0015\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010;R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010;R\u0016\u0010?\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010;R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010'R\u0016\u0010C\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010'R\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\"\u0010\"\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010\u001b\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010J\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010N¨\u0006S"}, d2 = {"Lpro/xworld/app/views/HomeGuideView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onDetachedFromWindow", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "startDraw", "clear", "f", "g", "i", "k", "b", "lx", "ly", "wx", "hy", "d", "(Landroid/graphics/Canvas;IIII)V", "a", "e", "c", "h", "j", "I", "width", "height", "Landroid/graphics/Path;", "Landroid/graphics/Path;", bf.a.PATH_ATTR, "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "pathShadow", "paintShadow", "", "Landroid/graphics/Point;", "[Landroid/graphics/Point;", "points", "Landroid/graphics/Point;", "point", "pointDrawStart", "pointDrawEnd", "", "Z", "l", "isLastPoint", "m", "isClear", "n", "drawCount", "o", "subDrawCount", "Landroid/os/Handler;", "p", "Landroid/os/Handler;", "handler", "", "q", "F", "getA", "()F", "setA", "(F)V", "r", "getB", "setB", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeGuideView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeGuideView.kt\npro/xworld/app/views/HomeGuideView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
public final class HomeGuideView extends View {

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
    public Path pathShadow;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Paint paintShadow;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final Point[] points;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public Point point;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public Point pointDrawStart;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public Point pointDrawEnd;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public boolean startDraw;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public boolean isLastPoint;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public boolean isClear;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public int drawCount;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public int subDrawCount;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public float a;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public float b;

    /* JADX INFO: renamed from: pro.xworld.app.views.HomeGuideView$a, reason: from kotlin metadata */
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
                if (HomeGuideView.this.isLastPoint) {
                    HomeGuideView.this.j();
                } else {
                    HomeGuideView.this.invalidate();
                    sendEmptyMessageDelayed(1234, 20L);
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeGuideView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(Canvas canvas) {
        if (this.isLastPoint) {
            canvas.drawColor(0, PorterDuff.Mode.SRC_OVER);
            e(canvas);
            c(canvas);
        }
    }

    public final void b(Canvas canvas) {
        h();
        if (this.pathShadow == null) {
            this.pathShadow = new Path();
        }
        if (this.paintShadow == null) {
            i();
        }
        if (this.subDrawCount == 0) {
            Path path = this.path;
            Intrinsics.checkNotNull(path);
            Point point = this.pointDrawStart;
            Intrinsics.checkNotNull(point);
            float f10 = point.x;
            Intrinsics.checkNotNull(this.pointDrawStart);
            path.moveTo(f10, r2.y);
            Path path2 = this.pathShadow;
            Intrinsics.checkNotNull(path2);
            Point point2 = this.pointDrawStart;
            Intrinsics.checkNotNull(point2);
            float f11 = point2.x;
            Intrinsics.checkNotNull(this.pointDrawStart);
            path2.moveTo(f11, r2.y);
        }
        this.subDrawCount++;
        Point point3 = this.pointDrawEnd;
        Intrinsics.checkNotNull(point3);
        int i10 = point3.x;
        Point point4 = this.pointDrawStart;
        Intrinsics.checkNotNull(point4);
        int i11 = i10 - point4.x;
        Point point5 = this.pointDrawStart;
        Intrinsics.checkNotNull(point5);
        int i12 = point5.y;
        Point point6 = this.pointDrawEnd;
        Intrinsics.checkNotNull(point6);
        int i13 = (int) ((this.subDrawCount * i11) / 8.0f);
        Path path3 = this.path;
        Intrinsics.checkNotNull(path3);
        Point point7 = this.pointDrawStart;
        Intrinsics.checkNotNull(point7);
        float f12 = point7.x + i13;
        Intrinsics.checkNotNull(this.pointDrawStart);
        path3.lineTo(f12, r3.y - r8);
        Path path4 = this.path;
        Intrinsics.checkNotNull(path4);
        Paint paint = this.paint;
        Intrinsics.checkNotNull(paint);
        canvas.drawPath(path4, paint);
        d(canvas, i11, i12 - point6.y, i13, (int) ((i13 * r6) / i11));
        if (this.subDrawCount == 8) {
            Path path5 = this.path;
            Intrinsics.checkNotNull(path5);
            Point point8 = this.pointDrawEnd;
            Intrinsics.checkNotNull(point8);
            float f13 = point8.x;
            Intrinsics.checkNotNull(this.pointDrawEnd);
            path5.lineTo(f13, r2.y);
            Path path6 = this.pathShadow;
            Intrinsics.checkNotNull(path6);
            Point point9 = this.pointDrawEnd;
            Intrinsics.checkNotNull(point9);
            float f14 = point9.x;
            Intrinsics.checkNotNull(this.pointDrawEnd);
            path6.lineTo(f14, r2.y);
            this.subDrawCount = 0;
            int i14 = this.drawCount;
            int i15 = i14 + 1;
            this.drawCount = i15;
            Point[] pointArr = this.points;
            if (i15 < pointArr.length - 1) {
                this.pointDrawStart = pointArr[i15];
                this.pointDrawEnd = pointArr[i14 + 2];
            } else {
                this.drawCount = 0;
                this.isLastPoint = true;
            }
        }
    }

    public final void c(Canvas canvas) {
        h();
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

    public final void clear() {
        j();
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
        k();
        invalidate();
    }

    public final void d(Canvas canvas, int lx, int ly, int wx, int hy) {
        if (this.pathShadow == null) {
            this.pathShadow = new Path();
        }
        if (this.paintShadow == null) {
            i();
        }
        if (this.a == 0.0f) {
            int i10 = this.height;
            this.a = ((1.0f - i10) + ((i10 * 48.0f) / IjkMediaMeta.FF_PROFILE_H264_HIGH_10)) / (this.width - 8);
        }
        if (this.b == 0.0f) {
            int i11 = this.height;
            this.b = (i11 - ((i11 * 48.0f) / IjkMediaMeta.FF_PROFILE_H264_HIGH_10)) - (3 * this.a);
        }
        Point point = this.pointDrawStart;
        Intrinsics.checkNotNull(point);
        float f10 = point.x + wx;
        Path path = this.pathShadow;
        Intrinsics.checkNotNull(path);
        Intrinsics.checkNotNull(this.pointDrawStart);
        path.lineTo(f10, r1.y - hy);
        Path path2 = this.pathShadow;
        Intrinsics.checkNotNull(path2);
        path2.lineTo(f10, this.height - ((this.a * f10) + this.b));
        int i12 = (int) (((this.subDrawCount - 1) * lx) / 8.0f);
        int i13 = (int) ((ly * i12) / lx);
        Point point2 = this.pointDrawStart;
        Intrinsics.checkNotNull(point2);
        float f11 = point2.x + i12;
        Path path3 = this.pathShadow;
        Intrinsics.checkNotNull(path3);
        path3.lineTo(f11, this.height - ((this.a * f11) + this.b));
        Path path4 = this.pathShadow;
        Intrinsics.checkNotNull(path4);
        Intrinsics.checkNotNull(this.pointDrawStart);
        path4.lineTo(f11, r11.y - i13);
        Path path5 = this.pathShadow;
        Intrinsics.checkNotNull(path5);
        Paint paint = this.paintShadow;
        Intrinsics.checkNotNull(paint);
        canvas.drawPath(path5, paint);
    }

    public final void e(Canvas canvas) {
        this.pathShadow = new Path();
        if (this.paintShadow == null) {
            i();
        }
        if (this.points[0] == null) {
            k();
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
            path.lineTo(f11, r5.y);
        }
        path.lineTo(this.width - 5, this.height - 1);
        path.lineTo(3.0f, (this.height * 48.0f) / IjkMediaMeta.FF_PROFILE_H264_HIGH_10);
        Paint paint = this.paintShadow;
        Intrinsics.checkNotNull(paint);
        canvas.drawPath(path, paint);
    }

    public final void f() {
        g();
        i();
        this.path = new Path();
        this.pathShadow = new Path();
    }

    public final void g() {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#FF01050E"));
        paint.setFlags(1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(INSTANCE.dp2px(1.5f));
        this.paint = paint;
    }

    public final float getA() {
        return this.a;
    }

    public final float getB() {
        return this.b;
    }

    public final void h() {
        if (this.points[0] == null) {
            k();
        }
        Paint paint = this.paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(Color.parseColor("#FF01050E"));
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
        paint.setShader(new LinearGradient(f10, f11, f12, r1.y, new int[]{Color.parseColor("#FF01050E"), Color.parseColor("#FF01050E"), Color.parseColor("#FF01050E")}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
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

    public final void i() {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#FF01050E"));
        paint.setFlags(1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.height, new int[]{Color.parseColor("#FF239E66"), Color.parseColor("#00239E66")}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        this.paintShadow = paint;
    }

    public final void j() {
        this.handler.removeMessages(1234);
        this.handler.removeCallbacksAndMessages(null);
    }

    public final void k() {
        Point point = new Point(3, 0);
        this.point = point;
        this.points[0] = point;
        this.pointDrawStart = new Point(3, 0);
        float f10 = 113;
        float f11 = IjkMediaMeta.FF_PROFILE_H264_HIGH_10;
        Point point2 = new Point((int) ((this.width * 5.0f) / f10), (int) ((this.height * 21.0f) / f11));
        this.point = point2;
        this.points[1] = point2;
        this.pointDrawEnd = new Point((int) ((this.width * 5.0f) / f10), (int) ((this.height * 21.0f) / f11));
        Point point3 = new Point((int) ((this.width * 26.0f) / f10), (int) ((this.height * 3.0f) / f11));
        this.point = point3;
        this.points[2] = point3;
        Point point4 = new Point((int) ((this.width * 43.0f) / f10), (int) ((this.height * 31.0f) / f11));
        this.point = point4;
        this.points[3] = point4;
        Point point5 = new Point((int) ((this.width * 54.0f) / f10), (int) ((this.height * 24.0f) / f11));
        this.point = point5;
        this.points[4] = point5;
        Point point6 = new Point((int) ((this.width * 71.0f) / f10), (int) ((this.height * 39.0f) / f11));
        this.point = point6;
        this.points[5] = point6;
        Point point7 = new Point(this.width - 5, (int) ((this.height * 14.0f) / f11));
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
            b(canvas);
            a(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.width = View.getDefaultSize(getSuggestedMinimumWidth(), widthMeasureSpec);
        this.height = View.getDefaultSize(getSuggestedMinimumHeight(), heightMeasureSpec);
        k();
        setMeasuredDimension(this.width, this.height);
    }

    public final void setA(float f10) {
        this.a = f10;
    }

    public final void setB(float f10) {
        this.b = f10;
    }

    public final void startDraw() {
        this.startDraw = true;
        this.handler.sendEmptyMessageDelayed(1234, 20L);
        f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeGuideView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeGuideView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.points = new Point[7];
        f();
        this.handler = new b(Looper.getMainLooper());
    }

    public /* synthetic */ HomeGuideView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
