package pro.xworld.app.views;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.nineoldandroids.animation.m;

/* JADX INFO: loaded from: classes8.dex */
public class DragLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f41838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f41841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f41842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f41846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f41848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f41849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f41850m;

    public class a implements m.g {
        public a() {
        }

        @Override // com.nineoldandroids.animation.m.g
        public void onAnimationUpdate(com.nineoldandroids.animation.m mVar) {
            int iIntValue = ((Integer) mVar.getAnimatedValue("x")).intValue();
            DragLayout dragLayout = DragLayout.this;
            dragLayout.layout(iIntValue, dragLayout.getTop(), DragLayout.this.getWidth() + iIntValue, DragLayout.this.getBottom());
            DragLayout.a(DragLayout.this);
        }
    }

    public class b extends com.nineoldandroids.animation.b {
        public b() {
        }

        @Override // com.nineoldandroids.animation.b, com.nineoldandroids.animation.a.InterfaceC0300a
        public void onAnimationEnd(com.nineoldandroids.animation.a aVar) {
            super.onAnimationEnd(aVar);
            DragLayout.a(DragLayout.this);
        }
    }

    public class c implements m.g {
        public c() {
        }

        @Override // com.nineoldandroids.animation.m.g
        public void onAnimationUpdate(com.nineoldandroids.animation.m mVar) {
            int iIntValue = ((Integer) mVar.getAnimatedValue("x")).intValue();
            DragLayout dragLayout = DragLayout.this;
            dragLayout.layout(iIntValue, dragLayout.getTop(), DragLayout.this.getWidth() + iIntValue, DragLayout.this.getBottom());
            DragLayout.a(DragLayout.this);
        }
    }

    public class d extends com.nineoldandroids.animation.b {
        public d() {
        }

        @Override // com.nineoldandroids.animation.b, com.nineoldandroids.animation.a.InterfaceC0300a
        public void onAnimationEnd(com.nineoldandroids.animation.a aVar) {
            super.onAnimationEnd(aVar);
            DragLayout.a(DragLayout.this);
        }
    }

    public interface e {
    }

    public DragLayout(Context context) {
        this(context, null);
        d();
    }

    public static /* synthetic */ e a(DragLayout dragLayout) {
        dragLayout.getClass();
        return null;
    }

    public final void b() {
        com.nineoldandroids.animation.m mVarOfPropertyValuesHolder = com.nineoldandroids.animation.m.ofPropertyValuesHolder(com.nineoldandroids.animation.k.ofInt("x", getLeft(), 0));
        mVarOfPropertyValuesHolder.addUpdateListener(new a());
        mVarOfPropertyValuesHolder.addListener(new b());
        mVarOfPropertyValuesHolder.setDuration(250L);
        mVarOfPropertyValuesHolder.start();
    }

    public final void c() {
        com.nineoldandroids.animation.m mVarOfPropertyValuesHolder = com.nineoldandroids.animation.m.ofPropertyValuesHolder(com.nineoldandroids.animation.k.ofInt("x", getLeft(), this.f41843f - getWidth()));
        mVarOfPropertyValuesHolder.addUpdateListener(new c());
        mVarOfPropertyValuesHolder.addListener(new d());
        mVarOfPropertyValuesHolder.setDuration(250L);
        mVarOfPropertyValuesHolder.start();
    }

    public final void d() {
        this.f41850m = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
    }

    public int getScreenHeight(Context context) {
        int height;
        Object parent = getParent();
        if ((parent instanceof View) && (height = ((View) parent).getHeight()) > 0) {
            return height;
        }
        if (context == null) {
            return 0;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public int getScreenWidth(Context context) {
        int width;
        Object parent = getParent();
        if ((parent instanceof View) && (width = ((View) parent).getWidth()) > 0) {
            return width;
        }
        if (context == null) {
            return 0;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public boolean hasMove() {
        return this.f41849l;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f41843f = getScreenWidth(getContext());
        this.f41844g = getScreenHeight(getContext());
        this.f41839b = i12 - i10;
        this.f41840c = i13 - i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x010b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.views.DragLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDragListener(e eVar) {
    }

    public DragLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41838a = getClass().getSimpleName();
        this.f41843f = 0;
        this.f41844g = 0;
        this.f41849l = false;
        d();
    }

    public DragLayout(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41838a = getClass().getSimpleName();
        this.f41843f = 0;
        this.f41844g = 0;
        this.f41849l = false;
        d();
    }
}
