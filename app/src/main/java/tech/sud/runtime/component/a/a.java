package tech.sud.runtime.component.a;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import android.widget.TextView;
import tech.sud.runtime.core.JNIShell;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static int f46110a = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static float f46111b = 20.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f46112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f46113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f46114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f46115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FrameLayout f46116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f46117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f46118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f46119j;

    private a(Context context, FrameLayout frameLayout) {
        this.f46112c = false;
        this.f46116g = null;
        this.f46117h = 0;
        this.f46118i = 0;
        this.f46119j = "";
        this.f46113d = new TextView(context);
        this.f46114e = new TextView(context);
        frameLayout.addView(this.f46113d);
        frameLayout.addView(this.f46114e);
    }

    private void b() {
        FrameLayout frameLayout = this.f46116g;
        if (frameLayout != null) {
            frameLayout.removeView(this.f46113d);
            this.f46116g.removeView(this.f46114e);
            this.f46116g.removeView(this.f46115f);
        }
    }

    public void a(int i10, int i11, String str) {
        if (this.f46112c) {
            if (this.f46119j.compareTo(str) != 0 || this.f46117h != i10 || this.f46118i != i11) {
                this.f46117h = i10;
                this.f46118i = i11;
                this.f46119j = str;
                String str2 = "FPS: ";
                if (i10 >= 0) {
                    str2 = "FPS: " + this.f46117h + " / ";
                }
                String str3 = str2 + this.f46118i + "\nDraw: " + str;
                int i12 = this.f46117h;
                int i13 = i12 >= 58 ? -1 : i12 > this.f46118i ? -256 : -30720;
                this.f46113d.setText(str3);
                this.f46113d.setTextColor(i13);
            }
            this.f46113d.bringToFront();
            this.f46115f.a();
        }
    }

    public a(Context context, FrameLayout frameLayout, int i10, String str, boolean z10) {
        int i11;
        int i12;
        this(context, frameLayout);
        this.f46112c = z10;
        if (z10) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i13 = displayMetrics.heightPixels;
            if (750 > i13) {
                i12 = i13 / 30;
                i11 = i12 * 10;
                f46111b = i12 * 0.8f;
            } else {
                i11 = 250;
                i12 = 25;
            }
            String str2 = "[ " + JNIShell.version(0) + v8.a.JWT_DELIMITER + JNIShell.version(1) + " ]";
            if (str.length() > 0) {
                str2 = str2 + "[ " + str + " ]";
            }
            int i14 = i12 * 2;
            this.f46113d.setLayoutParams(new FrameLayout.LayoutParams(i11, i14));
            this.f46113d.setBackgroundColor(y4.a.CATEGORY_MASK);
            this.f46113d.getBackground().setAlpha(f46110a);
            this.f46113d.setText("FPS: 0\nDraw: 0");
            this.f46113d.setTextSize(0, f46111b);
            this.f46113d.setGravity(16);
            this.f46113d.setPadding(5, 0, 0, 0);
            this.f46114e.setLayoutParams(new FrameLayout.LayoutParams(i11, i12));
            this.f46114e.setY(i14);
            this.f46114e.setBackgroundColor(y4.a.CATEGORY_MASK);
            this.f46114e.getBackground().setAlpha(f46110a);
            this.f46114e.setText(str2);
            this.f46114e.setTextSize(0, f46111b);
            this.f46114e.setGravity(16);
            this.f46114e.setPadding(5, 0, 0, 0);
            this.f46113d.setTextColor(-1);
            this.f46114e.setTextColor(-1);
            this.f46115f = new b(context, i10);
            this.f46115f.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            this.f46115f.setY(i12 * 3);
            this.f46115f.setPadding(5, 0, 0, 0);
            this.f46116g = frameLayout;
            frameLayout.bringChildToFront(this.f46113d);
            this.f46116g.bringChildToFront(this.f46114e);
            this.f46116g.addView(this.f46115f);
            this.f46116g.bringChildToFront(this.f46115f);
        }
    }

    public void a() {
        b();
    }

    private void a(int i10) {
        this.f46113d.setBackgroundColor(i10);
        this.f46114e.setBackgroundColor(i10);
        this.f46113d.getBackground().setAlpha(f46110a);
        this.f46114e.getBackground().setAlpha(f46110a);
        this.f46113d.setTextColor(-1);
        this.f46114e.setTextColor(-1);
    }

    public void a(boolean z10) {
        if (this.f46112c) {
            if (z10) {
                a(-16711936);
            } else {
                a(y4.a.CATEGORY_MASK);
            }
        }
    }

    public void a(int i10, String str) {
        if (this.f46112c) {
            this.f46115f.a(i10, str);
        }
    }
}
