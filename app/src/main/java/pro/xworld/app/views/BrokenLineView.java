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
import android.util.AttributeSet;
import android.view.View;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000 N2\u00020\u0001:\u0001 B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u0013J\u000f\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u0013J\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010\u001bJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\u001bR\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\"R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\"R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u0018\u0010)\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010(R\u0018\u00101\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010,R\u001c\u00105\u001a\b\u0012\u0004\u0012\u0002020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u0016\u0010G\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010BR\u001e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lpro/xworld/app/views/BrokenLineView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "pointData", "", "isUp", "", "drawLine", "([Ljava/lang/Double;Z)V", "onDetachedFromWindow", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "clear", "c", "d", "e", "a", "b", "I", "width", "height", "size", "intervalW", "Landroid/graphics/Path;", "Landroid/graphics/Path;", bf.a.PATH_ATTR, "Landroid/graphics/Paint;", "f", "Landroid/graphics/Paint;", "paint", "g", "pathShadow", "h", "paintShadow", "Landroid/graphics/Point;", "i", "[Landroid/graphics/Point;", "points", "j", "Landroid/graphics/Point;", "point", "", "k", "Ljava/lang/Float;", "pointLastY", "l", "Z", "startDraw", "", "m", "Ljava/lang/String;", "paintColor", "n", "paintStartColor", "o", "paintEndColor", "p", "[Ljava/lang/Double;", "lastPointData", "q", "Ljava/lang/Boolean;", "lastUp", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BrokenLineView extends View {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int width;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int height;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int size;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int intervalW;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Path path;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Paint paint;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Path pathShadow;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public Paint paintShadow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public Point[] points;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public Point point;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public Float pointLastY;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public boolean startDraw;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public String paintColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public String paintStartColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public String paintEndColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public Double[] lastPointData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public Boolean lastUp;

    /* JADX INFO: renamed from: pro.xworld.app.views.BrokenLineView$a, reason: from kotlin metadata */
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BrokenLineView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(Canvas canvas) {
        d();
        this.path = new Path();
        Point point = this.points[0];
        this.point = point;
        Intrinsics.checkNotNull(point);
        this.pointLastY = Float.valueOf(point.y);
        Path path = this.path;
        Intrinsics.checkNotNull(path);
        Point point2 = this.point;
        Intrinsics.checkNotNull(point2);
        float f10 = point2.x;
        Float f11 = this.pointLastY;
        Intrinsics.checkNotNull(f11);
        path.moveTo(f10, f11.floatValue());
        int length = this.points.length;
        for (int i10 = 1; i10 < length; i10++) {
            Point point3 = this.points[i10];
            this.point = point3;
            Intrinsics.checkNotNull(point3);
            float f12 = point3.y;
            Path path2 = this.path;
            Intrinsics.checkNotNull(path2);
            Intrinsics.checkNotNull(this.point);
            path2.lineTo(r4.x, f12);
        }
        Path path3 = this.path;
        Intrinsics.checkNotNull(path3);
        Paint paint = this.paint;
        Intrinsics.checkNotNull(paint);
        canvas.drawPath(path3, paint);
    }

    public final void b(Canvas canvas) {
        e();
        Path path = new Path();
        this.pathShadow = path;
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

    public final void c() {
        d();
        e();
        this.path = new Path();
        this.pathShadow = new Path();
    }

    public final void clear() {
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
        this.startDraw = false;
        this.lastPointData = null;
        this.lastUp = null;
        invalidate();
    }

    public final void d() {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor(this.paintColor));
        paint.setFlags(1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(INSTANCE.dp2px(1.4f));
        this.paint = paint;
    }

    public final void drawLine(Double[] pointData, boolean isUp) {
        if (pointData == null || pointData.length == 0) {
            return;
        }
        if (Arrays.equals(pointData, this.lastPointData) && Intrinsics.areEqual(this.lastUp, Boolean.valueOf(isUp))) {
            return;
        }
        this.lastUp = Boolean.valueOf(isUp);
        this.lastPointData = pointData;
        int i10 = 1;
        this.startDraw = true;
        if (isUp) {
            this.paintColor = "#FF2DCE6D";
            this.paintStartColor = "#592DCE6D";
            this.paintEndColor = "#002DCE6D";
        } else {
            this.paintColor = "#FFFF5C52";
            this.paintStartColor = "#59FF5C52";
            this.paintEndColor = "#00FF5C52";
        }
        this.size = pointData.length;
        this.intervalW = (int) (this.width / (r3 - 1));
        int i11 = 0;
        double dDoubleValue = pointData[0].doubleValue();
        int i12 = this.size;
        double d10 = dDoubleValue;
        for (int i13 = 1; i13 < i12; i13++) {
            double dDoubleValue2 = pointData[i13].doubleValue();
            if (dDoubleValue2 > dDoubleValue) {
                dDoubleValue = dDoubleValue2;
            }
            if (dDoubleValue2 < d10) {
                d10 = dDoubleValue2;
            }
        }
        double dAbs = Math.abs(dDoubleValue - d10);
        int i14 = this.size;
        Point[] pointArr = new Point[i14];
        while (i11 < i14) {
            double dDoubleValue3 = pointData[i11].doubleValue() - d10;
            int i15 = i11 < this.size - i10 ? this.intervalW * i11 : this.width;
            int i16 = this.height;
            int i17 = i11;
            Point point = new Point(i15, (int) (((double) i16) - ((((double) i16) * dDoubleValue3) / dAbs)));
            this.point = point;
            pointArr[i17] = point;
            i11 = i17 + 1;
            i10 = 1;
        }
        this.points = (Point[]) kotlin.collections.z.requireNoNulls(pointArr);
        invalidate();
    }

    public final void e() {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor(this.paintColor));
        paint.setFlags(1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.height, new int[]{Color.parseColor(this.paintStartColor), Color.parseColor(this.paintEndColor)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        this.paintShadow = paint;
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
        if (this.startDraw) {
            canvas.drawColor(0, PorterDuff.Mode.SRC_OVER);
            a(canvas);
            b(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.width = View.getDefaultSize(getSuggestedMinimumWidth(), widthMeasureSpec);
        int defaultSize = View.getDefaultSize(getSuggestedMinimumHeight(), heightMeasureSpec);
        this.height = defaultSize;
        setMeasuredDimension(this.width, defaultSize);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BrokenLineView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrokenLineView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.size = 6;
        this.points = new Point[0];
        this.pointLastY = Float.valueOf(0.0f);
        this.paintColor = "#FF2DCE6D";
        this.paintStartColor = "#452DCE6D";
        this.paintEndColor = "#002DCE6D";
        c();
    }

    public /* synthetic */ BrokenLineView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
