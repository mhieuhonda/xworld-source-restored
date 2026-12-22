package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;

/* JADX INFO: loaded from: classes.dex */
public class u3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Size f2280e = new Size(1920, 1080);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Size f2281f = new Size(kh.a.DilithiumPolyT1PackedBytes, 240);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Size f2282g = new Size(640, 480);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f2283h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile u3 f2284i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayManager f2285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Size f2286b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c2.l f2287c = new c2.l();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c2.d f2288d = new c2.d();

    public u3(Context context) {
        this.f2285a = (DisplayManager) context.getSystemService("display");
    }

    public static u3 getInstance(Context context) {
        if (f2284i == null) {
            synchronized (f2283h) {
                try {
                    if (f2284i == null) {
                        f2284i = new u3(context);
                    }
                } finally {
                }
            }
        }
        return f2284i;
    }

    public final Size a() {
        Size sizeB = b();
        int width = sizeB.getWidth() * sizeB.getHeight();
        Size size = f2280e;
        if (width > size.getWidth() * size.getHeight()) {
            sizeB = size;
        }
        return this.f2287c.getMaxPreviewResolution(sizeB);
    }

    public final Size b() {
        Point point = new Point();
        getMaxSizeDisplay(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (s2.c.isSmallerByArea(size, f2281f) && (size = this.f2288d.getDisplaySize()) == null) {
            size = f2282g;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public final Display c(Display[] displayArr, boolean z10) {
        Display display = null;
        int i10 = -1;
        for (Display display2 : displayArr) {
            if (!z10 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i11 = point.x;
                int i12 = point.y;
                if (i11 * i12 > i10) {
                    display = display2;
                    i10 = i11 * i12;
                }
            }
        }
        return display;
    }

    public Size d() {
        if (this.f2286b != null) {
            return this.f2286b;
        }
        this.f2286b = a();
        return this.f2286b;
    }

    public void e() {
        this.f2286b = a();
    }

    public Display getMaxSizeDisplay(boolean z10) {
        Display[] displays = this.f2285a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display displayC = c(displays, z10);
        if (displayC == null && z10) {
            displayC = c(displays, false);
        }
        if (displayC != null) {
            return displayC;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }
}
