package pro.xworld.usagewindow;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.TypedValue;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.nineoldandroids.animation.m;

/* JADX INFO: loaded from: classes8.dex */
public class FloatWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f43262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FrameLayout f43263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowManager f43264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WindowManager.LayoutParams f43265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f43266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f43267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f43268g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f43270i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f43269h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f43271j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f43272k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f43273l = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FloatWindow.this.f43271j || FloatWindow.this.f43270i == null) {
                return;
            }
            FloatWindow.this.f43270i.onClicked();
        }
    }

    public class b implements m.g {
        public b() {
        }

        @Override // com.nineoldandroids.animation.m.g
        public void onAnimationUpdate(com.nineoldandroids.animation.m mVar) {
            if (FloatWindow.this.f43265d == null) {
                return;
            }
            FloatWindow.this.f43265d.x = ((Integer) mVar.getAnimatedValue("x")).intValue();
            FloatWindow.this.f43264c.updateViewLayout(FloatWindow.this.f43263b, FloatWindow.this.f43265d);
            if (FloatWindow.this.f43270i != null) {
                FloatWindow.this.f43270i.onMove(FloatWindow.this.f43265d.x, FloatWindow.this.f43265d.y);
            }
        }
    }

    public class c extends com.nineoldandroids.animation.b {
        public c() {
        }

        @Override // com.nineoldandroids.animation.b, com.nineoldandroids.animation.a.InterfaceC0300a
        public void onAnimationEnd(com.nineoldandroids.animation.a aVar) {
            super.onAnimationEnd(aVar);
            if (FloatWindow.this.f43270i != null) {
                FloatWindow.this.f43270i.onMoveEnd();
            }
        }
    }

    public class d implements m.g {
        public d() {
        }

        @Override // com.nineoldandroids.animation.m.g
        public void onAnimationUpdate(com.nineoldandroids.animation.m mVar) {
            if (FloatWindow.this.f43265d == null) {
                return;
            }
            FloatWindow.this.f43265d.x = ((Integer) mVar.getAnimatedValue("x")).intValue();
            FloatWindow.this.f43264c.updateViewLayout(FloatWindow.this.f43263b, FloatWindow.this.f43265d);
            if (FloatWindow.this.f43270i != null) {
                FloatWindow.this.f43270i.onMove(FloatWindow.this.f43265d.x, FloatWindow.this.f43265d.y);
            }
        }
    }

    public class e extends com.nineoldandroids.animation.b {
        public e() {
        }

        @Override // com.nineoldandroids.animation.b, com.nineoldandroids.animation.a.InterfaceC0300a
        public void onAnimationEnd(com.nineoldandroids.animation.a aVar) {
            super.onAnimationEnd(aVar);
            if (FloatWindow.this.f43270i != null) {
                FloatWindow.this.f43270i.onMoveEnd();
            }
        }
    }

    public interface f {
        void onClicked();

        void onMove(int i10, int i11);

        void onMoveEnd();

        void onMoveStart();
    }

    public FloatWindow(Context context) {
        this.f43262a = context;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.f43264c = windowManager;
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        this.f43267f = point.x;
        this.f43268g = point.y;
    }

    public void dismiss() {
        WindowManager windowManager = this.f43264c;
        if (windowManager != null) {
            try {
                windowManager.removeViewImmediate(this.f43263b);
            } catch (IllegalArgumentException e10) {
                e10.printStackTrace();
            }
            this.f43265d = null;
            this.f43264c = null;
        }
    }

    public int getHeight() {
        return this.f43265d.height;
    }

    public int getWidth() {
        return this.f43265d.width;
    }

    public int getX() {
        return this.f43265d.x;
    }

    public int getY() {
        return this.f43265d.y;
    }

    public boolean isLeft() {
        return this.f43265d.x <= 0;
    }

    public final void n() {
        com.nineoldandroids.animation.m mVarOfPropertyValuesHolder = com.nineoldandroids.animation.m.ofPropertyValuesHolder(com.nineoldandroids.animation.k.ofInt("x", this.f43265d.x, 0));
        mVarOfPropertyValuesHolder.addUpdateListener(new b());
        mVarOfPropertyValuesHolder.addListener(new c());
        mVarOfPropertyValuesHolder.setDuration(250L);
        mVarOfPropertyValuesHolder.start();
    }

    public final void o() {
        WindowManager.LayoutParams layoutParams = this.f43265d;
        com.nineoldandroids.animation.m mVarOfPropertyValuesHolder = com.nineoldandroids.animation.m.ofPropertyValuesHolder(com.nineoldandroids.animation.k.ofInt("x", layoutParams.x, this.f43267f - layoutParams.width));
        mVarOfPropertyValuesHolder.addUpdateListener(new d());
        mVarOfPropertyValuesHolder.addListener(new e());
        mVarOfPropertyValuesHolder.setDuration(250L);
        mVarOfPropertyValuesHolder.start();
        f fVar = this.f43270i;
        if (fVar != null) {
            int i10 = this.f43267f;
            WindowManager.LayoutParams layoutParams2 = this.f43265d;
            fVar.onMove(i10 - layoutParams2.width, layoutParams2.y);
        }
    }

    public void setCanMove(boolean z10) {
        this.f43272k = z10;
        this.f43273l = z10;
    }

    public void setFloatWindowListener(f fVar) {
        this.f43270i = fVar;
    }

    public void setMaxWindowHeight(int i10) {
        this.f43268g = i10;
    }

    public void setMinWindowHeight(int i10) {
        this.f43269h = i10;
    }

    public void show(View view, int i10, int i11, int i12, int i13, boolean z10) {
        show(view, i10, i11, i12, i13, z10, true);
    }

    public void updateSize(int i10, int i11) {
        WindowManager.LayoutParams layoutParams = this.f43265d;
        layoutParams.width = i10;
        layoutParams.height = i11;
        this.f43264c.updateViewLayout(this.f43263b, layoutParams);
        WindowManager.LayoutParams layoutParams2 = this.f43265d;
        if (layoutParams2.x < (this.f43267f - layoutParams2.width) / 2) {
            n();
        } else {
            o();
        }
    }

    public void show(View view, int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f43265d = layoutParams;
        layoutParams.flags = 263176;
        if (z10) {
            layoutParams.gravity = 49;
        } else {
            layoutParams.gravity = 51;
        }
        layoutParams.x = i10;
        layoutParams.y = i11;
        layoutParams.width = i12;
        layoutParams.height = i13;
        layoutParams.format = -3;
        if (!z11) {
            layoutParams.type = 2;
        } else if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2003;
        }
        final int iApplyDimension = (int) TypedValue.applyDimension(1, 5.0f, this.f43262a.getResources().getDisplayMetrics());
        FrameLayout frameLayout = new FrameLayout(this.f43262a.getApplicationContext()) { // from class: pro.xworld.usagewindow.FloatWindow.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f43274a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f43275b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f43276c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f43277d = 0;

            @Override // android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                if (!FloatWindow.this.f43272k && !FloatWindow.this.f43273l) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    FloatWindow.this.f43271j = false;
                    this.f43274a = ((int) motionEvent.getRawX()) - FloatWindow.this.f43265d.x;
                    this.f43275b = ((int) motionEvent.getRawY()) - FloatWindow.this.f43265d.y;
                    this.f43276c = (int) motionEvent.getRawX();
                    this.f43277d = (int) motionEvent.getRawY();
                } else if (motionEvent.getAction() == 2) {
                    int rawX = (int) motionEvent.getRawX();
                    int rawY = (int) motionEvent.getRawY();
                    if (Math.abs(rawX - this.f43276c) >= iApplyDimension || Math.abs(rawY - this.f43277d) >= iApplyDimension) {
                        if (!FloatWindow.this.f43271j && FloatWindow.this.f43270i != null) {
                            FloatWindow.this.f43270i.onMoveStart();
                        }
                        FloatWindow.this.f43271j = true;
                        int i14 = rawX - this.f43274a;
                        int i15 = rawY - this.f43275b;
                        if (FloatWindow.this.f43272k) {
                            FloatWindow.this.f43265d.x = Math.max(0, Math.min(i14, FloatWindow.this.f43267f - FloatWindow.this.f43265d.width));
                        }
                        if (FloatWindow.this.f43273l) {
                            FloatWindow.this.f43265d.y = Math.max(FloatWindow.this.f43269h, Math.min(i15, FloatWindow.this.f43268g - FloatWindow.this.f43265d.height));
                        }
                        FloatWindow.this.f43264c.updateViewLayout(FloatWindow.this.f43263b, FloatWindow.this.f43265d);
                        if (FloatWindow.this.f43270i != null) {
                            FloatWindow.this.f43270i.onMove(FloatWindow.this.f43265d.x, FloatWindow.this.f43265d.y);
                        }
                        return true;
                    }
                } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                    if (FloatWindow.this.f43270i != null) {
                        FloatWindow.this.f43270i.onMoveEnd();
                    }
                    if (FloatWindow.this.f43272k) {
                        if (FloatWindow.this.f43265d.x < (FloatWindow.this.f43267f - FloatWindow.this.f43265d.width) / 2) {
                            FloatWindow.this.n();
                        } else {
                            FloatWindow.this.o();
                        }
                    }
                }
                return super.onTouchEvent(motionEvent);
            }
        };
        this.f43263b = frameLayout;
        frameLayout.setOnClickListener(new a());
        this.f43264c.addView(this.f43263b, this.f43265d);
        this.f43266e = view;
        this.f43263b.addView(this.f43266e, new FrameLayout.LayoutParams(-1, -1));
    }

    public void setCanMove(boolean z10, boolean z11) {
        this.f43272k = z10;
        this.f43273l = z11;
    }
}
