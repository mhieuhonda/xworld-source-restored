package com.gyf.immersionbar;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.a0;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.gyf.immersionbar.g;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f19376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Fragment f19377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.app.Fragment f19378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Dialog f19379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Window f19380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewGroup f19381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewGroup f19382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i f19383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f19385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19386k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.gyf.immersionbar.b f19387l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.gyf.immersionbar.a f19388m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f19389n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f19390o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f19391p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f f19392q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Map f19393r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f19394s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f19395t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f19396u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f19397v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f19398w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f19399x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f19400y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f19401z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ViewGroup.LayoutParams f19402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f19403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f19404c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Integer f19405d;

        public a(ViewGroup.LayoutParams layoutParams, View view, int i10, Integer num) {
            this.f19402a = layoutParams;
            this.f19403b = view;
            this.f19404c = i10;
            this.f19405d = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19402a.height = (this.f19403b.getHeight() + this.f19404c) - this.f19405d.intValue();
            View view = this.f19403b;
            view.setPadding(view.getPaddingLeft(), (this.f19403b.getPaddingTop() + this.f19404c) - this.f19405d.intValue(), this.f19403b.getPaddingRight(), this.f19403b.getPaddingBottom());
            this.f19403b.setLayoutParams(this.f19402a);
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19406a;

        static {
            int[] iArr = new int[BarHide.values().length];
            f19406a = iArr;
            try {
                iArr[BarHide.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19406a[BarHide.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19406a[BarHide.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19406a[BarHide.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public i(Activity activity) {
        this.f19384i = false;
        this.f19385j = false;
        this.f19386k = false;
        this.f19389n = 0;
        this.f19390o = 0;
        this.f19391p = 0;
        this.f19392q = null;
        this.f19393r = new HashMap();
        this.f19394s = 0;
        this.f19395t = false;
        this.f19396u = false;
        this.f19397v = false;
        this.f19398w = 0;
        this.f19399x = 0;
        this.f19400y = 0;
        this.f19401z = 0;
        this.f19376a = activity;
        B(activity.getWindow());
    }

    public static boolean E(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static void L(View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (!(view instanceof ViewGroup)) {
            view.setFitsSystemWindows(z10);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup instanceof DrawerLayout) {
            L(viewGroup.getChildAt(0), z10);
        } else {
            viewGroup.setFitsSystemWindows(z10);
            viewGroup.setClipToPadding(true);
        }
    }

    public static boolean checkFitsSystemWindows(View view) {
        if (view == null) {
            return false;
        }
        if (view.getFitsSystemWindows()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (((childAt instanceof DrawerLayout) && checkFitsSystemWindows(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void destroy(@NonNull Fragment fragment) {
        u().destroy(fragment, false);
    }

    @TargetApi(14)
    public static int getActionBarHeight(@NonNull Activity activity) {
        return new com.gyf.immersionbar.a(activity).a();
    }

    @TargetApi(14)
    public static int getNavigationBarHeight(@NonNull Activity activity) {
        return new com.gyf.immersionbar.a(activity).d();
    }

    @TargetApi(14)
    public static int getNavigationBarWidth(@NonNull Activity activity) {
        return new com.gyf.immersionbar.a(activity).g();
    }

    public static int getNotchHeight(@NonNull Activity activity) {
        return NotchUtils.getNotchHeight(activity);
    }

    @TargetApi(14)
    public static int getStatusBarHeight(@NonNull Activity activity) {
        return new com.gyf.immersionbar.a(activity).k();
    }

    @TargetApi(14)
    public static boolean hasNavigationBar(@NonNull Activity activity) {
        return new com.gyf.immersionbar.a(activity).m();
    }

    public static boolean hasNotchScreen(@NonNull Activity activity) {
        return NotchUtils.hasNotchScreen(activity);
    }

    public static void hideStatusBar(@NonNull Window window) {
        window.setFlags(1024, 1024);
    }

    public static boolean isGesture(Context context) {
        return g.getGestureBean(context).isGesture;
    }

    @TargetApi(14)
    public static boolean isNavigationAtBottom(@NonNull Activity activity) {
        return new com.gyf.immersionbar.a(activity).n();
    }

    public static boolean isSupportNavigationIconDark() {
        return OSUtils.isMIUI6Later() || Build.VERSION.SDK_INT >= 26;
    }

    public static boolean isSupportStatusBarDarkFont() {
        if (OSUtils.isMIUI6Later()) {
            return true;
        }
        OSUtils.isFlymeOS4Later();
        return true;
    }

    public static void setFitsSystemWindows(Activity activity, boolean z10) {
        if (activity == null) {
            return;
        }
        L(((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0), z10);
    }

    public static void setStatusBarView(Activity activity, int i10, View... viewArr) {
        if (activity == null) {
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                Integer num = (Integer) view.getTag(R$id.immersion_fits_layout_overlap);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i10) {
                    view.setTag(R$id.immersion_fits_layout_overlap, Integer.valueOf(i10));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, 0);
                    }
                    layoutParams.height = i10;
                    view.setLayoutParams(layoutParams);
                }
            }
        }
    }

    public static void setTitleBar(Activity activity, int i10, View... viewArr) {
        if (activity == null) {
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                Integer num = (Integer) view.getTag(R$id.immersion_fits_layout_overlap);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i10) {
                    view.setTag(R$id.immersion_fits_layout_overlap, Integer.valueOf(i10));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, -2);
                    }
                    int i11 = layoutParams.height;
                    if (i11 == -2 || i11 == -1) {
                        view.post(new a(layoutParams, view, i10, num));
                    } else {
                        layoutParams.height = i11 + (i10 - num.intValue());
                        view.setPadding(view.getPaddingLeft(), (view.getPaddingTop() + i10) - num.intValue(), view.getPaddingRight(), view.getPaddingBottom());
                        view.setLayoutParams(layoutParams);
                    }
                }
            }
        }
    }

    public static void setTitleBarMarginTop(Activity activity, int i10, View... viewArr) {
        if (activity == null) {
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                Integer num = (Integer) view.getTag(R$id.immersion_fits_layout_overlap);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i10) {
                    view.setTag(R$id.immersion_fits_layout_overlap, Integer.valueOf(i10));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, (marginLayoutParams.topMargin + i10) - num.intValue(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    view.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public static void showStatusBar(@NonNull Window window) {
        window.clearFlags(1024);
    }

    public static r u() {
        return r.d();
    }

    public static i with(@NonNull Activity activity) {
        return u().get(activity, false);
    }

    public final void A() {
        this.f19380e.addFlags(androidx.core.view.accessibility.b.TYPE_VIEW_TARGETED_BY_SCROLL);
        T();
        if (this.f19388m.m() || OSUtils.isEMUI3_x()) {
            com.gyf.immersionbar.b bVar = this.f19387l;
            if (bVar.navigationBarEnable && bVar.navigationBarWithKitkatEnable) {
                this.f19380e.addFlags(134217728);
            } else {
                this.f19380e.clearFlags(134217728);
            }
            if (this.f19389n == 0) {
                this.f19389n = this.f19388m.d();
            }
            if (this.f19390o == 0) {
                this.f19390o = this.f19388m.g();
            }
            S();
        }
    }

    public final void B(Window window) {
        this.f19380e = window;
        this.f19387l = new com.gyf.immersionbar.b();
        ViewGroup viewGroup = (ViewGroup) this.f19380e.getDecorView();
        this.f19381f = viewGroup;
        this.f19382g = (ViewGroup) viewGroup.findViewById(R.id.content);
    }

    public boolean C() {
        return this.f19395t;
    }

    public boolean D() {
        return this.f19385j;
    }

    public void F(Configuration configuration) {
        V();
        if (!OSUtils.isEMUI3_x()) {
            h();
        } else if (this.f19395t && !this.f19384i && this.f19387l.navigationBarWithKitkatEnable) {
            init();
        } else {
            h();
        }
    }

    public void G() {
        i iVar;
        b();
        if (this.f19386k && (iVar = this.f19383h) != null) {
            com.gyf.immersionbar.b bVar = iVar.f19387l;
            bVar.keyboardEnable = iVar.f19397v;
            if (bVar.barHide != BarHide.FLAG_SHOW_BAR) {
                iVar.J();
            }
        }
        this.f19395t = false;
    }

    public void H() {
        V();
        if (this.f19384i || !this.f19395t || this.f19387l == null) {
            return;
        }
        if (OSUtils.isEMUI3_x() && this.f19387l.navigationBarWithEMUI3Enable) {
            init();
        } else if (this.f19387l.barHide != BarHide.FLAG_SHOW_BAR) {
            J();
        }
    }

    public final void I() {
        l();
        if (this.f19384i || !OSUtils.isEMUI3_x()) {
            return;
        }
        k();
    }

    public void J() {
        int iM = 256;
        if (OSUtils.isEMUI3_x()) {
            A();
        } else {
            f();
            iM = M(Q(z(256)));
            K();
        }
        this.f19381f.setSystemUiVisibility(y(iM));
        P();
        x();
        if (this.f19387l.f19348b != null) {
            l.b().c(this.f19376a.getApplication());
        }
    }

    public final void K() {
        if (Build.VERSION.SDK_INT >= 30) {
            R();
            N();
        }
    }

    public final int M(int i10) {
        return (Build.VERSION.SDK_INT < 26 || !this.f19387l.navigationBarDarkIcon) ? i10 : i10 | 16;
    }

    public final void N() {
        WindowInsetsController windowInsetsController = this.f19382g.getWindowInsetsController();
        if (this.f19387l.navigationBarDarkIcon) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    public final void O(int i10, int i11, int i12, int i13) {
        ViewGroup viewGroup = this.f19382g;
        if (viewGroup != null) {
            viewGroup.setPadding(i10, i11, i12, i13);
        }
        this.f19398w = i10;
        this.f19399x = i11;
        this.f19400y = i12;
        this.f19401z = i13;
    }

    public final void P() {
        if (OSUtils.isMIUI6Later()) {
            SpecialBarFontUtils.setMIUIBarDark(this.f19380e, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.f19387l.statusBarDarkFont);
            com.gyf.immersionbar.b bVar = this.f19387l;
            if (bVar.navigationBarEnable) {
                SpecialBarFontUtils.setMIUIBarDark(this.f19380e, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", bVar.navigationBarDarkIcon);
            }
        }
        if (OSUtils.isFlymeOS4Later()) {
            com.gyf.immersionbar.b bVar2 = this.f19387l;
            int i10 = bVar2.flymeOSStatusBarFontColor;
            if (i10 != 0) {
                SpecialBarFontUtils.setStatusBarDarkIcon(this.f19376a, i10);
            } else {
                SpecialBarFontUtils.setStatusBarDarkIcon(this.f19376a, bVar2.statusBarDarkFont);
            }
        }
    }

    public final int Q(int i10) {
        return this.f19387l.statusBarDarkFont ? i10 | 8192 : i10;
    }

    public final void R() {
        WindowInsetsController windowInsetsController = this.f19382g.getWindowInsetsController();
        if (!this.f19387l.statusBarDarkFont) {
            windowInsetsController.setSystemBarsAppearance(0, 8);
            return;
        }
        if (this.f19380e != null) {
            unsetSystemUiFlag(8192);
        }
        windowInsetsController.setSystemBarsAppearance(8, 8);
    }

    public final void S() {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup viewGroup = this.f19381f;
        int i10 = d.f19360b;
        View viewFindViewById = viewGroup.findViewById(i10);
        if (viewFindViewById == null) {
            viewFindViewById = new View(this.f19376a);
            viewFindViewById.setId(i10);
            this.f19381f.addView(viewFindViewById);
        }
        if (this.f19388m.n()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f19388m.d());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f19388m.g(), -1);
            layoutParams.gravity = a0.END;
        }
        viewFindViewById.setLayoutParams(layoutParams);
        com.gyf.immersionbar.b bVar = this.f19387l;
        viewFindViewById.setBackgroundColor(androidx.core.graphics.c.blendARGB(bVar.navigationBarColor, bVar.navigationBarColorTransform, bVar.navigationBarAlpha));
        com.gyf.immersionbar.b bVar2 = this.f19387l;
        if (bVar2.navigationBarEnable && bVar2.navigationBarWithKitkatEnable && !bVar2.hideNavigationBar) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public final void T() {
        ViewGroup viewGroup = this.f19381f;
        int i10 = d.f19359a;
        View viewFindViewById = viewGroup.findViewById(i10);
        if (viewFindViewById == null) {
            viewFindViewById = new View(this.f19376a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f19388m.k());
            layoutParams.gravity = 48;
            viewFindViewById.setLayoutParams(layoutParams);
            viewFindViewById.setVisibility(0);
            viewFindViewById.setId(i10);
            this.f19381f.addView(viewFindViewById);
        }
        com.gyf.immersionbar.b bVar = this.f19387l;
        if (bVar.statusBarColorEnabled) {
            viewFindViewById.setBackgroundColor(androidx.core.graphics.c.blendARGB(bVar.statusBarColor, bVar.statusBarColorTransform, bVar.statusBarAlpha));
        } else {
            viewFindViewById.setBackgroundColor(androidx.core.graphics.c.blendARGB(bVar.statusBarColor, 0, bVar.statusBarAlpha));
        }
    }

    public final void U() {
        if (this.f19387l.f19347a.size() != 0) {
            for (Map.Entry entry : this.f19387l.f19347a.entrySet()) {
                View view = (View) entry.getKey();
                Map map = (Map) entry.getValue();
                Integer numValueOf = Integer.valueOf(this.f19387l.statusBarColor);
                Integer numValueOf2 = Integer.valueOf(this.f19387l.statusBarColorTransform);
                for (Map.Entry entry2 : map.entrySet()) {
                    Integer num = (Integer) entry2.getKey();
                    numValueOf2 = (Integer) entry2.getValue();
                    numValueOf = num;
                }
                if (view != null) {
                    if (Math.abs(this.f19387l.viewAlpha - 0.0f) == 0.0f) {
                        view.setBackgroundColor(androidx.core.graphics.c.blendARGB(numValueOf.intValue(), numValueOf2.intValue(), this.f19387l.statusBarAlpha));
                    } else {
                        view.setBackgroundColor(androidx.core.graphics.c.blendARGB(numValueOf.intValue(), numValueOf2.intValue(), this.f19387l.viewAlpha));
                    }
                }
            }
        }
    }

    public final void V() {
        com.gyf.immersionbar.a aVar = new com.gyf.immersionbar.a(this.f19376a);
        this.f19388m = aVar;
        if (!this.f19395t || this.f19396u) {
            this.f19391p = aVar.a();
        }
    }

    public final void W() {
        a();
        if (!this.f19395t || this.f19384i) {
            V();
        }
        i iVar = this.f19383h;
        if (iVar != null) {
            if (this.f19384i) {
                iVar.f19387l = this.f19387l;
            }
            if (this.f19386k && iVar.f19397v) {
                iVar.f19387l.keyboardEnable = false;
            }
        }
    }

    public final void a() {
        com.gyf.immersionbar.b bVar = this.f19387l;
        int iBlendARGB = androidx.core.graphics.c.blendARGB(bVar.statusBarColor, bVar.statusBarColorTransform, bVar.statusBarAlpha);
        com.gyf.immersionbar.b bVar2 = this.f19387l;
        if (bVar2.autoStatusBarDarkModeEnable && iBlendARGB != 0) {
            statusBarDarkFont(iBlendARGB > -4539718, bVar2.autoStatusBarDarkModeAlpha);
        }
        com.gyf.immersionbar.b bVar3 = this.f19387l;
        int iBlendARGB2 = androidx.core.graphics.c.blendARGB(bVar3.navigationBarColor, bVar3.navigationBarColorTransform, bVar3.navigationBarAlpha);
        com.gyf.immersionbar.b bVar4 = this.f19387l;
        if (!bVar4.autoNavigationBarDarkModeEnable || iBlendARGB2 == 0) {
            return;
        }
        navigationBarDarkIcon(iBlendARGB2 > -4539718, bVar4.autoNavigationBarDarkModeAlpha);
    }

    public i addTag(String str) {
        if (E(str)) {
            throw new IllegalArgumentException("tag不能为空");
        }
        this.f19393r.put(str, this.f19387l.m4079clone());
        return this;
    }

    public i addViewSupportTransformColor(View view) {
        return addViewSupportTransformColorInt(view, this.f19387l.statusBarColorTransform);
    }

    public i addViewSupportTransformColorInt(View view, int i10) {
        if (view == null) {
            throw new IllegalArgumentException("View参数不能为空");
        }
        HashMap map = new HashMap();
        map.put(Integer.valueOf(this.f19387l.statusBarColor), Integer.valueOf(i10));
        this.f19387l.f19347a.put(view, map);
        return this;
    }

    public i applySystemFits(boolean z10) {
        this.f19387l.fitsLayoutOverlapEnable = !z10;
        setFitsSystemWindows(this.f19376a, z10);
        return this;
    }

    public i autoDarkModeEnable(boolean z10) {
        return autoDarkModeEnable(z10, 0.2f);
    }

    public i autoNavigationBarDarkModeEnable(boolean z10) {
        return autoNavigationBarDarkModeEnable(z10, 0.2f);
    }

    public i autoStatusBarDarkModeEnable(boolean z10) {
        return autoStatusBarDarkModeEnable(z10, 0.2f);
    }

    public final void b() {
        if (this.f19376a != null) {
            f fVar = this.f19392q;
            if (fVar != null) {
                fVar.a();
                this.f19392q = null;
            }
            e.b().d(this);
            l.b().d(this.f19387l.f19348b);
        }
    }

    public i barAlpha(float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.statusBarAlpha = f10;
        bVar.statusBarTempAlpha = f10;
        bVar.navigationBarAlpha = f10;
        bVar.navigationBarTempAlpha = f10;
        return this;
    }

    public i barColor(int i10) {
        return barColorInt(ContextCompat.getColor(this.f19376a, i10));
    }

    public i barColorInt(int i10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.statusBarColor = i10;
        bVar.navigationBarColor = i10;
        return this;
    }

    public i barColorTransform(int i10) {
        return barColorTransformInt(ContextCompat.getColor(this.f19376a, i10));
    }

    public i barColorTransformInt(int i10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.statusBarColorTransform = i10;
        bVar.navigationBarColorTransform = i10;
        return this;
    }

    public i barEnable(boolean z10) {
        this.f19387l.barEnable = z10;
        return this;
    }

    public final void c() {
        if (this.f19383h == null) {
            this.f19383h = with(this.f19376a);
        }
        i iVar = this.f19383h;
        if (iVar == null || iVar.f19395t) {
            return;
        }
        iVar.init();
    }

    public final void d() {
        if (!this.f19384i) {
            if (this.f19387l.keyboardEnable) {
                if (this.f19392q == null) {
                    this.f19392q = new f(this);
                }
                this.f19392q.c(this.f19387l.keyboardMode);
                return;
            } else {
                f fVar = this.f19392q;
                if (fVar != null) {
                    fVar.b();
                    return;
                }
                return;
            }
        }
        i iVar = this.f19383h;
        if (iVar != null) {
            if (iVar.f19387l.keyboardEnable) {
                if (iVar.f19392q == null) {
                    iVar.f19392q = new f(iVar);
                }
                i iVar2 = this.f19383h;
                iVar2.f19392q.c(iVar2.f19387l.keyboardMode);
                return;
            }
            f fVar2 = iVar.f19392q;
            if (fVar2 != null) {
                fVar2.b();
            }
        }
    }

    public final void e() {
        int iK = this.f19387l.fitsLayoutOverlapEnable ? this.f19388m.k() : 0;
        int i10 = this.f19394s;
        if (i10 == 1) {
            setTitleBar(this.f19376a, iK, this.f19387l.titleBarView);
        } else if (i10 == 2) {
            setTitleBarMarginTop(this.f19376a, iK, this.f19387l.titleBarView);
        } else {
            if (i10 != 3) {
                return;
            }
            setStatusBarView(this.f19376a, iK, this.f19387l.statusBarView);
        }
    }

    public final void f() {
        if (Build.VERSION.SDK_INT < 28 || this.f19395t) {
            return;
        }
        try {
            WindowManager.LayoutParams attributes = this.f19380e.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            this.f19380e.setAttributes(attributes);
        } catch (Exception unused) {
        }
    }

    public i fitsLayoutOverlapEnable(boolean z10) {
        this.f19387l.fitsLayoutOverlapEnable = z10;
        return this;
    }

    public i fitsSystemWindows(boolean z10) {
        this.f19387l.fits = z10;
        if (!z10) {
            this.f19394s = 0;
            return this;
        }
        if (this.f19394s == 0) {
            this.f19394s = 4;
        }
        return this;
    }

    public i fitsSystemWindowsInt(boolean z10, int i10) {
        return fitsSystemWindowsInt(z10, i10, -16777216, 0.0f);
    }

    public i flymeOSStatusBarFontColor(int i10) {
        this.f19387l.flymeOSStatusBarFontColor = ContextCompat.getColor(this.f19376a, i10);
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.flymeOSStatusBarFontTempColor = bVar.flymeOSStatusBarFontColor;
        return this;
    }

    public i flymeOSStatusBarFontColorInt(int i10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.flymeOSStatusBarFontColor = i10;
        bVar.flymeOSStatusBarFontTempColor = i10;
        return this;
    }

    public i fullScreen(boolean z10) {
        this.f19387l.fullScreen = z10;
        return this;
    }

    public void g() {
        f fVar;
        i iVar = this.f19383h;
        if (iVar == null || (fVar = iVar.f19392q) == null) {
            return;
        }
        fVar.b();
        this.f19383h.f19392q.d();
    }

    public com.gyf.immersionbar.b getBarParams() {
        return this.f19387l;
    }

    public i getTag(String str) {
        if (E(str)) {
            throw new IllegalArgumentException("tag不能为空");
        }
        com.gyf.immersionbar.b bVar = (com.gyf.immersionbar.b) this.f19393r.get(str);
        if (bVar != null) {
            this.f19387l = bVar.m4079clone();
        }
        return this;
    }

    public final void h() {
        if (OSUtils.isEMUI3_x()) {
            j();
        } else {
            i();
        }
        e();
    }

    public i hideBar(BarHide barHide) {
        this.f19387l.barHide = barHide;
        if (OSUtils.isEMUI3_x()) {
            com.gyf.immersionbar.b bVar = this.f19387l;
            BarHide barHide2 = bVar.barHide;
            bVar.hideNavigationBar = barHide2 == BarHide.FLAG_HIDE_NAVIGATION_BAR || barHide2 == BarHide.FLAG_HIDE_BAR;
        }
        return this;
    }

    public final void i() {
        if (checkFitsSystemWindows(this.f19381f.findViewById(R.id.content))) {
            O(0, 0, 0, 0);
            return;
        }
        int iK = (this.f19387l.fits && this.f19394s == 4) ? this.f19388m.k() : 0;
        if (this.f19387l.isSupportActionBar) {
            iK = this.f19388m.k() + this.f19391p;
        }
        O(0, iK, 0, 0);
    }

    public void init() {
        if (this.f19387l.barEnable) {
            W();
            J();
            h();
            d();
            U();
            this.f19395t = true;
        }
    }

    public final void j() {
        if (this.f19387l.isSupportActionBar) {
            this.f19396u = true;
            this.f19382g.post(this);
        } else {
            this.f19396u = false;
            I();
        }
    }

    public final void k() {
        View viewFindViewById = this.f19381f.findViewById(d.f19360b);
        com.gyf.immersionbar.b bVar = this.f19387l;
        if (!bVar.navigationBarEnable || !bVar.navigationBarWithKitkatEnable) {
            e.b().d(this);
            viewFindViewById.setVisibility(8);
        } else if (viewFindViewById != null) {
            e.b().a(this);
            e.b().c(this.f19376a.getApplication());
        }
    }

    public i keyboardEnable(boolean z10) {
        return keyboardEnable(z10, this.f19387l.keyboardMode);
    }

    public i keyboardMode(int i10) {
        this.f19387l.keyboardMode = i10;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l() {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.f19381f
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r0 = checkFitsSystemWindows(r0)
            r1 = 0
            if (r0 == 0) goto L14
            r5.O(r1, r1, r1, r1)
            return
        L14:
            com.gyf.immersionbar.b r0 = r5.f19387l
            boolean r0 = r0.fits
            if (r0 == 0) goto L26
            int r0 = r5.f19394s
            r2 = 4
            if (r0 != r2) goto L26
            com.gyf.immersionbar.a r0 = r5.f19388m
            int r0 = r0.k()
            goto L27
        L26:
            r0 = r1
        L27:
            com.gyf.immersionbar.b r2 = r5.f19387l
            boolean r2 = r2.isSupportActionBar
            if (r2 == 0) goto L36
            com.gyf.immersionbar.a r0 = r5.f19388m
            int r0 = r0.k()
            int r2 = r5.f19391p
            int r0 = r0 + r2
        L36:
            com.gyf.immersionbar.a r2 = r5.f19388m
            boolean r2 = r2.m()
            if (r2 == 0) goto L88
            com.gyf.immersionbar.b r2 = r5.f19387l
            boolean r3 = r2.navigationBarEnable
            if (r3 == 0) goto L88
            boolean r3 = r2.navigationBarWithKitkatEnable
            if (r3 == 0) goto L88
            boolean r2 = r2.fullScreen
            if (r2 != 0) goto L65
            com.gyf.immersionbar.a r2 = r5.f19388m
            boolean r2 = r2.n()
            if (r2 == 0) goto L5d
            com.gyf.immersionbar.a r2 = r5.f19388m
            int r2 = r2.d()
            r3 = r2
            r2 = r1
            goto L67
        L5d:
            com.gyf.immersionbar.a r2 = r5.f19388m
            int r2 = r2.g()
            r3 = r1
            goto L67
        L65:
            r2 = r1
            r3 = r2
        L67:
            com.gyf.immersionbar.b r4 = r5.f19387l
            boolean r4 = r4.hideNavigationBar
            if (r4 == 0) goto L79
            com.gyf.immersionbar.a r4 = r5.f19388m
            boolean r4 = r4.n()
            if (r4 == 0) goto L77
            r3 = r1
            goto L8a
        L77:
            r2 = r1
            goto L8a
        L79:
            com.gyf.immersionbar.a r4 = r5.f19388m
            boolean r4 = r4.n()
            if (r4 != 0) goto L8a
            com.gyf.immersionbar.a r2 = r5.f19388m
            int r2 = r2.g()
            goto L8a
        L88:
            r2 = r1
            r3 = r2
        L8a:
            r5.O(r1, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gyf.immersionbar.i.l():void");
    }

    public int m() {
        return this.f19391p;
    }

    public Activity n() {
        return this.f19376a;
    }

    public i navigationBarAlpha(float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.navigationBarAlpha = f10;
        bVar.navigationBarTempAlpha = f10;
        return this;
    }

    public i navigationBarColor(int i10) {
        return navigationBarColorInt(ContextCompat.getColor(this.f19376a, i10));
    }

    public i navigationBarColorInt(int i10) {
        this.f19387l.navigationBarColor = i10;
        return this;
    }

    public i navigationBarColorTransform(int i10) {
        return navigationBarColorTransformInt(ContextCompat.getColor(this.f19376a, i10));
    }

    public i navigationBarColorTransformInt(int i10) {
        this.f19387l.navigationBarColorTransform = i10;
        return this;
    }

    public i navigationBarDarkIcon(boolean z10) {
        return navigationBarDarkIcon(z10, 0.2f);
    }

    public i navigationBarEnable(boolean z10) {
        this.f19387l.navigationBarEnable = z10;
        return this;
    }

    public i navigationBarWithEMUI3Enable(boolean z10) {
        if (OSUtils.isEMUI3_x()) {
            com.gyf.immersionbar.b bVar = this.f19387l;
            bVar.navigationBarWithEMUI3Enable = z10;
            bVar.navigationBarWithKitkatEnable = z10;
        }
        return this;
    }

    public i navigationBarWithKitkatEnable(boolean z10) {
        this.f19387l.navigationBarWithKitkatEnable = z10;
        return this;
    }

    public com.gyf.immersionbar.a o() {
        if (this.f19388m == null) {
            this.f19388m = new com.gyf.immersionbar.a(this.f19376a);
        }
        return this.f19388m;
    }

    @Override // com.gyf.immersionbar.j, com.gyf.immersionbar.p
    public void onNavigationBarChange(boolean z10, NavigationBarType navigationBarType) {
        View viewFindViewById = this.f19381f.findViewById(d.f19360b);
        if (viewFindViewById != null) {
            this.f19388m = new com.gyf.immersionbar.a(this.f19376a);
            int paddingBottom = this.f19382g.getPaddingBottom();
            int paddingRight = this.f19382g.getPaddingRight();
            if (z10) {
                viewFindViewById.setVisibility(0);
                if (!checkFitsSystemWindows(this.f19381f.findViewById(R.id.content))) {
                    if (this.f19389n == 0) {
                        this.f19389n = this.f19388m.d();
                    }
                    if (this.f19390o == 0) {
                        this.f19390o = this.f19388m.g();
                    }
                    if (!this.f19387l.hideNavigationBar) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                        if (this.f19388m.n()) {
                            layoutParams.gravity = 80;
                            paddingBottom = this.f19389n;
                            layoutParams.height = paddingBottom;
                            if (this.f19387l.fullScreen) {
                                paddingBottom = 0;
                            }
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = a0.END;
                            int i10 = this.f19390o;
                            layoutParams.width = i10;
                            if (this.f19387l.fullScreen) {
                                i10 = 0;
                            }
                            paddingRight = i10;
                            paddingBottom = 0;
                        }
                        viewFindViewById.setLayoutParams(layoutParams);
                    }
                }
                O(0, this.f19382g.getPaddingTop(), paddingRight, paddingBottom);
            }
            viewFindViewById.setVisibility(8);
            paddingBottom = 0;
            paddingRight = 0;
            O(0, this.f19382g.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    public android.app.Fragment p() {
        return this.f19378c;
    }

    public int q() {
        return this.f19401z;
    }

    public int r() {
        return this.f19398w;
    }

    public i removeSupportAllView() {
        if (this.f19387l.f19347a.size() != 0) {
            this.f19387l.f19347a.clear();
        }
        return this;
    }

    public i removeSupportView(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View参数不能为空");
        }
        Map map = (Map) this.f19387l.f19347a.get(view);
        if (map != null && map.size() != 0) {
            this.f19387l.f19347a.remove(view);
        }
        return this;
    }

    public i reset() {
        this.f19387l = new com.gyf.immersionbar.b();
        this.f19394s = 0;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        I();
    }

    public int s() {
        return this.f19400y;
    }

    public i setOnBarListener(n nVar) {
        if (nVar == null) {
            this.f19387l.getClass();
            return this;
        }
        this.f19387l.getClass();
        this.f19387l.getClass();
        return this;
    }

    public i setOnKeyboardListener(o oVar) {
        this.f19387l.getClass();
        this.f19387l.getClass();
        return this;
    }

    public i setOnNavigationBarListener(p pVar) {
        if (pVar != null) {
            com.gyf.immersionbar.b bVar = this.f19387l;
            if (bVar.f19348b == null) {
                bVar.f19348b = pVar;
                l.b().a(this.f19387l.f19348b);
                return this;
            }
        } else if (this.f19387l.f19348b != null) {
            l.b().d(this.f19387l.f19348b);
            this.f19387l.f19348b = null;
        }
        return this;
    }

    public i statusBarAlpha(float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.statusBarAlpha = f10;
        bVar.statusBarTempAlpha = f10;
        return this;
    }

    public i statusBarColor(int i10) {
        return statusBarColorInt(ContextCompat.getColor(this.f19376a, i10));
    }

    public i statusBarColorInt(int i10) {
        this.f19387l.statusBarColor = i10;
        return this;
    }

    public i statusBarColorTransform(int i10) {
        return statusBarColorTransformInt(ContextCompat.getColor(this.f19376a, i10));
    }

    public i statusBarColorTransformEnable(boolean z10) {
        this.f19387l.statusBarColorEnabled = z10;
        return this;
    }

    public i statusBarColorTransformInt(int i10) {
        this.f19387l.statusBarColorTransform = i10;
        return this;
    }

    public i statusBarDarkFont(boolean z10) {
        return statusBarDarkFont(z10, 0.2f);
    }

    public i statusBarView(View view) {
        if (view != null) {
            this.f19387l.statusBarView = view;
            if (this.f19394s == 0) {
                this.f19394s = 3;
            }
        }
        return this;
    }

    public i supportActionBar(boolean z10) {
        this.f19387l.isSupportActionBar = z10;
        return this;
    }

    public int t() {
        return this.f19399x;
    }

    public i titleBar(View view) {
        return view == null ? this : titleBar(view, true);
    }

    public i titleBarMarginTop(int i10) {
        Fragment fragment = this.f19377b;
        if (fragment != null && fragment.getView() != null) {
            return titleBarMarginTop(this.f19377b.getView().findViewById(i10));
        }
        android.app.Fragment fragment2 = this.f19378c;
        return (fragment2 == null || fragment2.getView() == null) ? titleBarMarginTop(this.f19376a.findViewById(i10)) : titleBarMarginTop(this.f19378c.getView().findViewById(i10));
    }

    public i transparentBar() {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.statusBarColor = 0;
        bVar.navigationBarColor = 0;
        bVar.fullScreen = true;
        return this;
    }

    public i transparentNavigationBar() {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.navigationBarColor = 0;
        bVar.fullScreen = true;
        return this;
    }

    public i transparentStatusBar() {
        this.f19387l.statusBarColor = 0;
        return this;
    }

    public void unsetSystemUiFlag(int i10) {
        View decorView = this.f19380e.getDecorView();
        decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
    }

    public Fragment v() {
        return this.f19377b;
    }

    public i viewAlpha(float f10) {
        this.f19387l.viewAlpha = f10;
        return this;
    }

    public Window w() {
        return this.f19380e;
    }

    public final void x() {
        WindowInsetsController windowInsetsController;
        if (Build.VERSION.SDK_INT < 30 || (windowInsetsController = this.f19382g.getWindowInsetsController()) == null) {
            return;
        }
        int i10 = b.f19406a[this.f19387l.barHide.ordinal()];
        if (i10 == 1) {
            windowInsetsController.hide(WindowInsets.Type.statusBars());
            windowInsetsController.hide(WindowInsets.Type.navigationBars());
        } else if (i10 == 2) {
            windowInsetsController.hide(WindowInsets.Type.statusBars());
        } else if (i10 == 3) {
            windowInsetsController.hide(WindowInsets.Type.navigationBars());
        } else if (i10 == 4) {
            windowInsetsController.show(WindowInsets.Type.statusBars());
            windowInsetsController.show(WindowInsets.Type.navigationBars());
        }
        windowInsetsController.setSystemBarsBehavior(2);
    }

    public final int y(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            return i10;
        }
        int i11 = b.f19406a[this.f19387l.barHide.ordinal()];
        if (i11 == 1) {
            i10 |= 518;
        } else if (i11 == 2) {
            i10 |= 1028;
        } else if (i11 == 3) {
            i10 |= 514;
        }
        return i10 | 4096;
    }

    public final int z(int i10) {
        if (!this.f19395t) {
            this.f19387l.defaultNavigationBarColor = this.f19380e.getNavigationBarColor();
        }
        int i11 = i10 | 1024;
        com.gyf.immersionbar.b bVar = this.f19387l;
        if (bVar.fullScreen && bVar.navigationBarEnable) {
            i11 = i10 | 1536;
        }
        this.f19380e.clearFlags(androidx.core.view.accessibility.b.TYPE_VIEW_TARGETED_BY_SCROLL);
        if (this.f19388m.m()) {
            this.f19380e.clearFlags(134217728);
        }
        this.f19380e.addFlags(Integer.MIN_VALUE);
        com.gyf.immersionbar.b bVar2 = this.f19387l;
        if (bVar2.statusBarColorEnabled) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f19380e.setStatusBarContrastEnforced(false);
            }
            Window window = this.f19380e;
            com.gyf.immersionbar.b bVar3 = this.f19387l;
            window.setStatusBarColor(androidx.core.graphics.c.blendARGB(bVar3.statusBarColor, bVar3.statusBarColorTransform, bVar3.statusBarAlpha));
        } else {
            this.f19380e.setStatusBarColor(androidx.core.graphics.c.blendARGB(bVar2.statusBarColor, 0, bVar2.statusBarAlpha));
        }
        com.gyf.immersionbar.b bVar4 = this.f19387l;
        if (!bVar4.navigationBarEnable) {
            this.f19380e.setNavigationBarColor(bVar4.defaultNavigationBarColor);
            return i11;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f19380e.setNavigationBarContrastEnforced(false);
        }
        Window window2 = this.f19380e;
        com.gyf.immersionbar.b bVar5 = this.f19387l;
        window2.setNavigationBarColor(androidx.core.graphics.c.blendARGB(bVar5.navigationBarColor, bVar5.navigationBarColorTransform, bVar5.navigationBarAlpha));
        return i11;
    }

    public static void destroy(@NonNull Fragment fragment, boolean z10) {
        u().destroy(fragment, z10);
    }

    public static int getNotchHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNotchHeight(fragment.getActivity());
    }

    public static boolean hasNotchScreen(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNotchScreen(fragment.getActivity());
    }

    public static boolean isGesture(Fragment fragment) {
        Context context = fragment.getContext();
        if (context == null) {
            return false;
        }
        return isGesture(context);
    }

    public static void setFitsSystemWindows(Activity activity) {
        setFitsSystemWindows(activity, true);
    }

    public static i with(@NonNull Activity activity, boolean z10) {
        return u().get(activity, z10);
    }

    public i addViewSupportTransformColor(View view, int i10) {
        return addViewSupportTransformColorInt(view, ContextCompat.getColor(this.f19376a, i10));
    }

    public i autoDarkModeEnable(boolean z10, float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.autoStatusBarDarkModeEnable = z10;
        bVar.autoStatusBarDarkModeAlpha = f10;
        bVar.autoNavigationBarDarkModeEnable = z10;
        bVar.autoNavigationBarDarkModeAlpha = f10;
        return this;
    }

    public i autoNavigationBarDarkModeEnable(boolean z10, float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.autoNavigationBarDarkModeEnable = z10;
        bVar.autoNavigationBarDarkModeAlpha = f10;
        return this;
    }

    public i autoStatusBarDarkModeEnable(boolean z10, float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.autoStatusBarDarkModeEnable = z10;
        bVar.autoStatusBarDarkModeAlpha = f10;
        return this;
    }

    public i barColor(int i10, float f10) {
        return barColorInt(ContextCompat.getColor(this.f19376a, i10), i10);
    }

    public i barColorTransform(String str) {
        return barColorTransformInt(Color.parseColor(str));
    }

    public i fitsSystemWindowsInt(boolean z10, int i10, int i11, float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.fits = z10;
        bVar.contentColor = i10;
        bVar.contentColorTransform = i11;
        bVar.contentAlpha = f10;
        if (!z10) {
            this.f19394s = 0;
        } else if (this.f19394s == 0) {
            this.f19394s = 4;
        }
        this.f19382g.setBackgroundColor(androidx.core.graphics.c.blendARGB(i10, i11, f10));
        return this;
    }

    public i keyboardEnable(boolean z10, int i10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.keyboardEnable = z10;
        bVar.keyboardMode = i10;
        this.f19397v = z10;
        return this;
    }

    public i navigationBarColor(int i10, float f10) {
        return navigationBarColorInt(ContextCompat.getColor(this.f19376a, i10), f10);
    }

    public i navigationBarColorInt(int i10, float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.navigationBarColor = i10;
        bVar.navigationBarAlpha = f10;
        return this;
    }

    public i navigationBarColorTransform(String str) {
        return navigationBarColorTransformInt(Color.parseColor(str));
    }

    public i navigationBarDarkIcon(boolean z10, float f10) {
        this.f19387l.navigationBarDarkIcon = z10;
        if (z10 && !isSupportNavigationIconDark()) {
            this.f19387l.navigationBarAlpha = f10;
            return this;
        }
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.navigationBarAlpha = bVar.navigationBarTempAlpha;
        return this;
    }

    public i statusBarColor(int i10, float f10) {
        return statusBarColorInt(ContextCompat.getColor(this.f19376a, i10), f10);
    }

    public i statusBarColorInt(int i10, float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.statusBarColor = i10;
        bVar.statusBarAlpha = f10;
        return this;
    }

    public i statusBarColorTransform(String str) {
        return statusBarColorTransformInt(Color.parseColor(str));
    }

    public i statusBarDarkFont(boolean z10, float f10) {
        this.f19387l.statusBarDarkFont = z10;
        if (z10 && !isSupportStatusBarDarkFont()) {
            this.f19387l.statusBarAlpha = f10;
            return this;
        }
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.flymeOSStatusBarFontColor = bVar.flymeOSStatusBarFontTempColor;
        bVar.statusBarAlpha = bVar.statusBarTempAlpha;
        return this;
    }

    public i titleBar(View view, boolean z10) {
        if (view == null) {
            return this;
        }
        if (this.f19394s == 0) {
            this.f19394s = 1;
        }
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.titleBarView = view;
        bVar.statusBarColorEnabled = z10;
        return this;
    }

    public static void destroy(@NonNull android.app.Fragment fragment) {
        u().destroy(fragment, false);
    }

    @TargetApi(14)
    public static int getActionBarHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getActionBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getNavigationBarHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarHeight((Activity) fragment.getActivity());
    }

    @TargetApi(14)
    public static int getNavigationBarWidth(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarWidth((Activity) fragment.getActivity());
    }

    @TargetApi(14)
    public static int getStatusBarHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getStatusBarHeight((Activity) fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean hasNavigationBar(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNavigationBar((Activity) fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean isNavigationAtBottom(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return isNavigationAtBottom(fragment.getActivity());
    }

    public static void setFitsSystemWindows(Fragment fragment, boolean z10) {
        if (fragment == null) {
            return;
        }
        setFitsSystemWindows(fragment.getActivity(), z10);
    }

    public static i with(@NonNull Fragment fragment) {
        return u().get(fragment, false);
    }

    public i addViewSupportTransformColor(View view, int i10, int i11) {
        return addViewSupportTransformColorInt(view, ContextCompat.getColor(this.f19376a, i10), ContextCompat.getColor(this.f19376a, i11));
    }

    public i barColor(int i10, int i11, float f10) {
        return barColorInt(ContextCompat.getColor(this.f19376a, i10), ContextCompat.getColor(this.f19376a, i11), f10);
    }

    public i barColorInt(int i10, float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.statusBarColor = i10;
        bVar.navigationBarColor = i10;
        bVar.statusBarAlpha = f10;
        bVar.navigationBarAlpha = f10;
        return this;
    }

    public i flymeOSStatusBarFontColor(String str) {
        this.f19387l.flymeOSStatusBarFontColor = Color.parseColor(str);
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.flymeOSStatusBarFontTempColor = bVar.flymeOSStatusBarFontColor;
        return this;
    }

    public i navigationBarColor(int i10, int i11, float f10) {
        return navigationBarColorInt(ContextCompat.getColor(this.f19376a, i10), ContextCompat.getColor(this.f19376a, i11), f10);
    }

    public i statusBarColor(int i10, int i11, float f10) {
        return statusBarColorInt(ContextCompat.getColor(this.f19376a, i10), ContextCompat.getColor(this.f19376a, i11), f10);
    }

    public static void destroy(@NonNull android.app.Fragment fragment, boolean z10) {
        u().destroy(fragment, z10);
    }

    public static int getNotchHeight(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNotchHeight(fragment.getActivity());
    }

    public static boolean hasNotchScreen(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNotchScreen(fragment.getActivity());
    }

    public static boolean isGesture(android.app.Fragment fragment) {
        Context context = fragment.getContext();
        if (context == null) {
            return false;
        }
        return isGesture(context);
    }

    public static void setFitsSystemWindows(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        setFitsSystemWindows(fragment.getActivity());
    }

    public static i with(@NonNull Fragment fragment, boolean z10) {
        return u().get(fragment, z10);
    }

    public i navigationBarColorInt(int i10, int i11, float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.navigationBarColor = i10;
        bVar.navigationBarColorTransform = i11;
        bVar.navigationBarAlpha = f10;
        return this;
    }

    public i statusBarColorInt(int i10, int i11, float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.statusBarColor = i10;
        bVar.statusBarColorTransform = i11;
        bVar.statusBarAlpha = f10;
        return this;
    }

    public i statusBarView(int i10) {
        return statusBarView(this.f19376a.findViewById(i10));
    }

    public static void destroy(@NonNull Activity activity, @NonNull Dialog dialog) {
        u().destroy(activity, dialog, false);
    }

    @TargetApi(14)
    public static int getActionBarHeight(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getActionBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getNavigationBarHeight(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getNavigationBarWidth(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarWidth(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getStatusBarHeight(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getStatusBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean hasNavigationBar(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNavigationBar(fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean isNavigationAtBottom(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return isNavigationAtBottom(fragment.getActivity());
    }

    public static void setFitsSystemWindows(android.app.Fragment fragment, boolean z10) {
        if (fragment == null) {
            return;
        }
        setFitsSystemWindows(fragment.getActivity(), z10);
    }

    public static i with(@NonNull android.app.Fragment fragment) {
        return u().get(fragment, false);
    }

    public i addViewSupportTransformColorInt(View view, int i10, int i11) {
        if (view != null) {
            HashMap map = new HashMap();
            map.put(Integer.valueOf(i10), Integer.valueOf(i11));
            this.f19387l.f19347a.put(view, map);
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    public i fitsSystemWindows(boolean z10, int i10) {
        return fitsSystemWindowsInt(z10, ContextCompat.getColor(this.f19376a, i10));
    }

    public i statusBarView(int i10, View view) {
        return statusBarView(view.findViewById(i10));
    }

    public static void destroy(@NonNull Activity activity, @NonNull Dialog dialog, boolean z10) {
        u().destroy(activity, dialog, z10);
    }

    public static void getNotchHeight(@NonNull Activity activity, m mVar) {
        NotchUtils.getNotchHeight(activity, mVar);
    }

    public static boolean hasNotchScreen(@NonNull View view) {
        return NotchUtils.hasNotchScreen(view);
    }

    public static void setFitsSystemWindows(android.app.Fragment fragment) {
        if (fragment == null) {
            return;
        }
        setFitsSystemWindows(fragment.getActivity());
    }

    public static i with(@NonNull android.app.Fragment fragment, boolean z10) {
        return u().get(fragment, z10);
    }

    public i barColor(String str) {
        return barColorInt(Color.parseColor(str));
    }

    public i fitsSystemWindows(boolean z10, int i10, int i11, float f10) {
        return fitsSystemWindowsInt(z10, ContextCompat.getColor(this.f19376a, i10), ContextCompat.getColor(this.f19376a, i11), f10);
    }

    public i navigationBarColor(String str) {
        return navigationBarColorInt(Color.parseColor(str));
    }

    public i statusBarColor(String str) {
        return statusBarColorInt(Color.parseColor(str));
    }

    public i titleBar(int i10) {
        return titleBar(i10, true);
    }

    public i titleBarMarginTop(int i10, View view) {
        return titleBarMarginTop(view.findViewById(i10));
    }

    @TargetApi(14)
    public static int getNavigationBarHeight(@NonNull Context context) {
        g.a gestureBean = g.getGestureBean(context);
        if (!gestureBean.isGesture || gestureBean.checkNavigation) {
            return com.gyf.immersionbar.a.f(context);
        }
        return 0;
    }

    @TargetApi(14)
    public static int getNavigationBarWidth(@NonNull Context context) {
        g.a gestureBean = g.getGestureBean(context);
        if (!gestureBean.isGesture || gestureBean.checkNavigation) {
            return com.gyf.immersionbar.a.i(context);
        }
        return 0;
    }

    public static void getNotchHeight(@NonNull Fragment fragment, m mVar) {
        if (fragment.getActivity() == null) {
            return;
        }
        getNotchHeight(fragment.getActivity(), mVar);
    }

    @TargetApi(14)
    public static int getStatusBarHeight(@NonNull Context context) {
        return com.gyf.immersionbar.a.c(context, "status_bar_height");
    }

    @TargetApi(14)
    public static boolean hasNavigationBar(@NonNull Context context) {
        return getNavigationBarHeight(context) > 0;
    }

    public static i with(@NonNull DialogFragment dialogFragment) {
        return u().get((Fragment) dialogFragment, false);
    }

    public i addViewSupportTransformColor(View view, String str) {
        return addViewSupportTransformColorInt(view, Color.parseColor(str));
    }

    public i barColor(String str, float f10) {
        return barColorInt(Color.parseColor(str), f10);
    }

    public i barColorInt(int i10, int i11, float f10) {
        com.gyf.immersionbar.b bVar = this.f19387l;
        bVar.statusBarColor = i10;
        bVar.navigationBarColor = i10;
        bVar.statusBarColorTransform = i11;
        bVar.navigationBarColorTransform = i11;
        bVar.statusBarAlpha = f10;
        bVar.navigationBarAlpha = f10;
        return this;
    }

    public i navigationBarColor(String str, float f10) {
        return navigationBarColorInt(Color.parseColor(str), f10);
    }

    public i statusBarColor(String str, float f10) {
        return statusBarColorInt(Color.parseColor(str), f10);
    }

    public i titleBar(int i10, boolean z10) {
        Fragment fragment = this.f19377b;
        if (fragment != null && fragment.getView() != null) {
            return titleBar(this.f19377b.getView().findViewById(i10), z10);
        }
        android.app.Fragment fragment2 = this.f19378c;
        if (fragment2 != null && fragment2.getView() != null) {
            return titleBar(this.f19378c.getView().findViewById(i10), z10);
        }
        return titleBar(this.f19376a.findViewById(i10), z10);
    }

    public i titleBarMarginTop(View view) {
        if (view == null) {
            return this;
        }
        if (this.f19394s == 0) {
            this.f19394s = 2;
        }
        this.f19387l.titleBarView = view;
        return this;
    }

    public static i with(@NonNull DialogFragment dialogFragment, boolean z10) {
        return u().get(dialogFragment, z10);
    }

    public i addViewSupportTransformColor(View view, String str, String str2) {
        return addViewSupportTransformColorInt(view, Color.parseColor(str), Color.parseColor(str2));
    }

    public i barColor(String str, String str2, float f10) {
        return barColorInt(Color.parseColor(str), Color.parseColor(str2), f10);
    }

    public i navigationBarColor(String str, String str2, float f10) {
        return navigationBarColorInt(Color.parseColor(str), Color.parseColor(str2), f10);
    }

    public i statusBarColor(String str, String str2, float f10) {
        return statusBarColorInt(Color.parseColor(str), Color.parseColor(str2), f10);
    }

    public static void getNotchHeight(@NonNull android.app.Fragment fragment, m mVar) {
        if (fragment.getActivity() == null) {
            return;
        }
        getNotchHeight(fragment.getActivity(), mVar);
    }

    public static i with(@NonNull android.app.DialogFragment dialogFragment) {
        return u().get((android.app.Fragment) dialogFragment, false);
    }

    public static void setStatusBarView(Activity activity, View... viewArr) {
        setStatusBarView(activity, getStatusBarHeight(activity), viewArr);
    }

    public static i with(@NonNull android.app.DialogFragment dialogFragment, boolean z10) {
        return u().get(dialogFragment, z10);
    }

    public static void setStatusBarView(Fragment fragment, int i10, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setStatusBarView(fragment.getActivity(), i10, viewArr);
    }

    public static i with(@NonNull Activity activity, @NonNull Dialog dialog) {
        return u().get(activity, dialog, false);
    }

    public static void setStatusBarView(Fragment fragment, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setStatusBarView(fragment.getActivity(), viewArr);
    }

    public static i with(@NonNull Activity activity, @NonNull Dialog dialog, boolean z10) {
        return u().get(activity, dialog, z10);
    }

    public i titleBar(int i10, View view) {
        return titleBar(view.findViewById(i10), true);
    }

    public static void setStatusBarView(android.app.Fragment fragment, int i10, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setStatusBarView(fragment.getActivity(), i10, viewArr);
    }

    public static void setTitleBarMarginTop(Activity activity, View... viewArr) {
        setTitleBarMarginTop(activity, getStatusBarHeight(activity), viewArr);
    }

    public i titleBar(int i10, View view, boolean z10) {
        return titleBar(view.findViewById(i10), z10);
    }

    public static void setStatusBarView(android.app.Fragment fragment, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setStatusBarView(fragment.getActivity(), viewArr);
    }

    public static void setTitleBarMarginTop(Fragment fragment, int i10, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setTitleBarMarginTop(fragment.getActivity(), i10, viewArr);
    }

    public static void setTitleBar(Activity activity, View... viewArr) {
        setTitleBar(activity, getStatusBarHeight(activity), viewArr);
    }

    public static void setTitleBarMarginTop(Fragment fragment, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setTitleBarMarginTop(fragment.getActivity(), viewArr);
    }

    public static void setTitleBar(Fragment fragment, int i10, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setTitleBar(fragment.getActivity(), i10, viewArr);
    }

    public static void setTitleBarMarginTop(android.app.Fragment fragment, int i10, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setTitleBarMarginTop(fragment.getActivity(), i10, viewArr);
    }

    public i(Fragment fragment) {
        this.f19384i = false;
        this.f19385j = false;
        this.f19386k = false;
        this.f19389n = 0;
        this.f19390o = 0;
        this.f19391p = 0;
        this.f19392q = null;
        this.f19393r = new HashMap();
        this.f19394s = 0;
        this.f19395t = false;
        this.f19396u = false;
        this.f19397v = false;
        this.f19398w = 0;
        this.f19399x = 0;
        this.f19400y = 0;
        this.f19401z = 0;
        this.f19384i = true;
        FragmentActivity activity = fragment.getActivity();
        this.f19376a = activity;
        this.f19377b = fragment;
        c();
        B(activity.getWindow());
    }

    public static void setTitleBar(Fragment fragment, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setTitleBar(fragment.getActivity(), viewArr);
    }

    public static void setTitleBarMarginTop(android.app.Fragment fragment, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setTitleBarMarginTop(fragment.getActivity(), viewArr);
    }

    public static void setTitleBar(android.app.Fragment fragment, int i10, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setTitleBar(fragment.getActivity(), i10, viewArr);
    }

    public static void setTitleBar(android.app.Fragment fragment, View... viewArr) {
        if (fragment == null) {
            return;
        }
        setTitleBar(fragment.getActivity(), viewArr);
    }

    public i(android.app.Fragment fragment) {
        this.f19384i = false;
        this.f19385j = false;
        this.f19386k = false;
        this.f19389n = 0;
        this.f19390o = 0;
        this.f19391p = 0;
        this.f19392q = null;
        this.f19393r = new HashMap();
        this.f19394s = 0;
        this.f19395t = false;
        this.f19396u = false;
        this.f19397v = false;
        this.f19398w = 0;
        this.f19399x = 0;
        this.f19400y = 0;
        this.f19401z = 0;
        this.f19384i = true;
        Activity activity = fragment.getActivity();
        this.f19376a = activity;
        this.f19378c = fragment;
        c();
        B(activity.getWindow());
    }

    public i(DialogFragment dialogFragment) {
        this.f19384i = false;
        this.f19385j = false;
        this.f19386k = false;
        this.f19389n = 0;
        this.f19390o = 0;
        this.f19391p = 0;
        this.f19392q = null;
        this.f19393r = new HashMap();
        this.f19394s = 0;
        this.f19395t = false;
        this.f19396u = false;
        this.f19397v = false;
        this.f19398w = 0;
        this.f19399x = 0;
        this.f19400y = 0;
        this.f19401z = 0;
        this.f19386k = true;
        this.f19385j = true;
        this.f19376a = dialogFragment.getActivity();
        this.f19377b = dialogFragment;
        this.f19379d = dialogFragment.getDialog();
        c();
        B(this.f19379d.getWindow());
    }

    public i(android.app.DialogFragment dialogFragment) {
        this.f19384i = false;
        this.f19385j = false;
        this.f19386k = false;
        this.f19389n = 0;
        this.f19390o = 0;
        this.f19391p = 0;
        this.f19392q = null;
        this.f19393r = new HashMap();
        this.f19394s = 0;
        this.f19395t = false;
        this.f19396u = false;
        this.f19397v = false;
        this.f19398w = 0;
        this.f19399x = 0;
        this.f19400y = 0;
        this.f19401z = 0;
        this.f19386k = true;
        this.f19385j = true;
        this.f19376a = dialogFragment.getActivity();
        this.f19378c = dialogFragment;
        this.f19379d = dialogFragment.getDialog();
        c();
        B(this.f19379d.getWindow());
    }

    public i(Activity activity, Dialog dialog) {
        this.f19384i = false;
        this.f19385j = false;
        this.f19386k = false;
        this.f19389n = 0;
        this.f19390o = 0;
        this.f19391p = 0;
        this.f19392q = null;
        this.f19393r = new HashMap();
        this.f19394s = 0;
        this.f19395t = false;
        this.f19396u = false;
        this.f19397v = false;
        this.f19398w = 0;
        this.f19399x = 0;
        this.f19400y = 0;
        this.f19401z = 0;
        this.f19386k = true;
        this.f19376a = activity;
        this.f19379d = dialog;
        c();
        B(this.f19379d.getWindow());
    }
}
