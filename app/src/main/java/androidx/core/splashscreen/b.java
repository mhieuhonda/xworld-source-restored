package androidx.core.splashscreen;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.window.SplashScreen;
import android.window.SplashScreenView;
import androidx.core.splashscreen.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0178b f12513a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b installSplashScreen(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "<this>");
            b bVar = new b(activity, null);
            bVar.a();
            return bVar;
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: androidx.core.splashscreen.b$b, reason: collision with other inner class name */
    public static class C0178b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Activity f12514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f12516c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f12517d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Drawable f12518e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f12519f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public d f12520g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public e f12521h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public SplashScreenViewProvider f12522i;

        /* JADX INFO: renamed from: androidx.core.splashscreen.b$b$a */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f12524b;

            public a(View view) {
                this.f12524b = view;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (C0178b.this.getSplashScreenWaitPredicate().shouldKeepOnScreen()) {
                    return false;
                }
                this.f12524b.getViewTreeObserver().removeOnPreDrawListener(this);
                SplashScreenViewProvider splashScreenViewProvider = C0178b.this.f12522i;
                if (splashScreenViewProvider == null) {
                    return true;
                }
                C0178b.this.dispatchOnExitAnimation(splashScreenViewProvider);
                return true;
            }
        }

        /* JADX INFO: renamed from: androidx.core.splashscreen.b$b$b, reason: collision with other inner class name */
        public static final class ViewOnLayoutChangeListenerC0179b implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SplashScreenViewProvider f12526b;

            public ViewOnLayoutChangeListenerC0179b(SplashScreenViewProvider splashScreenViewProvider) {
                this.f12526b = splashScreenViewProvider;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (view.isAttachedToWindow()) {
                    view.removeOnLayoutChangeListener(this);
                    if (!C0178b.this.getSplashScreenWaitPredicate().shouldKeepOnScreen()) {
                        C0178b.this.dispatchOnExitAnimation(this.f12526b);
                    } else {
                        C0178b.this.f12522i = this.f12526b;
                    }
                }
            }
        }

        public C0178b(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f12514a = activity;
            this.f12520g = new d() { // from class: androidx.core.splashscreen.c
                @Override // androidx.core.splashscreen.b.d
                public final boolean shouldKeepOnScreen() {
                    return b.C0178b.e();
                }
            };
        }

        public static final void c(SplashScreenViewProvider splashScreenViewProvider, e finalListener) {
            Intrinsics.checkNotNullParameter(splashScreenViewProvider, "$splashScreenViewProvider");
            Intrinsics.checkNotNullParameter(finalListener, "$finalListener");
            splashScreenViewProvider.getView().bringToFront();
            finalListener.onSplashScreenExit(splashScreenViewProvider);
        }

        public static final boolean e() {
            return false;
        }

        public final void d(View view, Drawable drawable) {
            float dimension;
            ImageView imageView = (ImageView) view.findViewById(R$id.splashscreen_icon_view);
            if (this.f12519f) {
                Drawable drawable2 = o1.a.getDrawable(imageView.getContext(), R$drawable.icon_background);
                dimension = imageView.getResources().getDimension(R$dimen.splashscreen_icon_size_with_background) * 0.6666667f;
                if (drawable2 != null) {
                    imageView.setBackground(new androidx.core.splashscreen.a(drawable2, dimension));
                }
            } else {
                dimension = imageView.getResources().getDimension(R$dimen.splashscreen_icon_size_no_background) * 0.6666667f;
            }
            imageView.setImageDrawable(new androidx.core.splashscreen.a(drawable, dimension));
        }

        public final void dispatchOnExitAnimation(@NotNull final SplashScreenViewProvider splashScreenViewProvider) {
            Intrinsics.checkNotNullParameter(splashScreenViewProvider, "splashScreenViewProvider");
            final e eVar = this.f12521h;
            if (eVar == null) {
                return;
            }
            this.f12521h = null;
            splashScreenViewProvider.getView().postOnAnimation(new Runnable() { // from class: androidx.core.splashscreen.d
                @Override // java.lang.Runnable
                public final void run() {
                    b.C0178b.c(splashScreenViewProvider, eVar);
                }
            });
        }

        @NotNull
        public final Activity getActivity() {
            return this.f12514a;
        }

        public final Integer getBackgroundColor() {
            return this.f12517d;
        }

        public final Integer getBackgroundResId() {
            return this.f12516c;
        }

        public final int getFinalThemeId() {
            return this.f12515b;
        }

        public final boolean getHasBackground() {
            return this.f12519f;
        }

        public final Drawable getIcon() {
            return this.f12518e;
        }

        @NotNull
        public final d getSplashScreenWaitPredicate() {
            return this.f12520g;
        }

        public void install() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme currentTheme = this.f12514a.getTheme();
            if (currentTheme.resolveAttribute(R$attr.windowSplashScreenBackground, typedValue, true)) {
                this.f12516c = Integer.valueOf(typedValue.resourceId);
                this.f12517d = Integer.valueOf(typedValue.data);
            }
            if (currentTheme.resolveAttribute(R$attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
                this.f12518e = o1.a.getDrawable(this.f12514a, typedValue.resourceId);
            }
            if (currentTheme.resolveAttribute(R$attr.splashScreenIconSize, typedValue, true)) {
                this.f12519f = typedValue.resourceId == R$dimen.splashscreen_icon_size_with_background;
            }
            Intrinsics.checkNotNullExpressionValue(currentTheme, "currentTheme");
            setPostSplashScreenTheme(currentTheme, typedValue);
        }

        public final void setBackgroundColor(Integer num) {
            this.f12517d = num;
        }

        public final void setBackgroundResId(Integer num) {
            this.f12516c = num;
        }

        public final void setFinalThemeId(int i10) {
            this.f12515b = i10;
        }

        public final void setHasBackground(boolean z10) {
            this.f12519f = z10;
        }

        public final void setIcon(Drawable drawable) {
            this.f12518e = drawable;
        }

        public void setKeepOnScreenCondition(@NotNull d keepOnScreenCondition) {
            Intrinsics.checkNotNullParameter(keepOnScreenCondition, "keepOnScreenCondition");
            this.f12520g = keepOnScreenCondition;
            View viewFindViewById = this.f12514a.findViewById(R.id.content);
            viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new a(viewFindViewById));
        }

        public void setOnExitAnimationListener(@NotNull e exitAnimationListener) {
            Intrinsics.checkNotNullParameter(exitAnimationListener, "exitAnimationListener");
            this.f12521h = exitAnimationListener;
            SplashScreenViewProvider splashScreenViewProvider = new SplashScreenViewProvider(this.f12514a);
            Integer num = this.f12516c;
            Integer num2 = this.f12517d;
            View view = splashScreenViewProvider.getView();
            if (num != null && num.intValue() != 0) {
                view.setBackgroundResource(num.intValue());
            } else if (num2 != null) {
                view.setBackgroundColor(num2.intValue());
            } else {
                view.setBackground(this.f12514a.getWindow().getDecorView().getBackground());
            }
            Drawable drawable = this.f12518e;
            if (drawable != null) {
                d(view, drawable);
            }
            view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0179b(splashScreenViewProvider));
        }

        public final void setPostSplashScreenTheme(@NotNull Resources.Theme currentTheme, @NotNull TypedValue typedValue) {
            Intrinsics.checkNotNullParameter(currentTheme, "currentTheme");
            Intrinsics.checkNotNullParameter(typedValue, "typedValue");
            if (currentTheme.resolveAttribute(R$attr.postSplashScreenTheme, typedValue, true)) {
                int i10 = typedValue.resourceId;
                this.f12515b = i10;
                if (i10 != 0) {
                    this.f12514a.setTheme(i10);
                }
            }
        }

        public final void setSplashScreenWaitPredicate(@NotNull d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "<set-?>");
            this.f12520g = dVar;
        }
    }

    public static final class c extends C0178b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public ViewTreeObserver.OnPreDrawListener f12527j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f12528k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final ViewGroup.OnHierarchyChangeListener f12529l;

        public static final class a implements ViewGroup.OnHierarchyChangeListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Activity f12531b;

            public a(Activity activity) {
                this.f12531b = activity;
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                if (l.a(view2)) {
                    c cVar = c.this;
                    cVar.setMDecorFitWindowInsets(cVar.computeDecorFitsWindow(m.a(view2)));
                    View decorView = this.f12531b.getWindow().getDecorView();
                    Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) decorView).setOnHierarchyChangeListener(null);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
            }
        }

        /* JADX INFO: renamed from: androidx.core.splashscreen.b$c$b, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC0180b implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f12533b;

            public ViewTreeObserverOnPreDrawListenerC0180b(View view) {
                this.f12533b = view;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (c.this.getSplashScreenWaitPredicate().shouldKeepOnScreen()) {
                    return false;
                }
                this.f12533b.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull Activity activity) {
            super(activity);
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f12528k = true;
            this.f12529l = new a(activity);
        }

        public static final void h(c this$0, e exitAnimationListener, SplashScreenView splashScreenView) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(exitAnimationListener, "$exitAnimationListener");
            Intrinsics.checkNotNullParameter(splashScreenView, "splashScreenView");
            if (Build.VERSION.SDK_INT < 33) {
                this$0.g();
            }
            exitAnimationListener.onSplashScreenExit(new SplashScreenViewProvider(splashScreenView, this$0.getActivity()));
        }

        public final boolean computeDecorFitsWindow(@NotNull SplashScreenView child) {
            Intrinsics.checkNotNullParameter(child, "child");
            WindowInsets windowInsetsBuild = androidx.core.splashscreen.e.a().build();
            Intrinsics.checkNotNullExpressionValue(windowInsetsBuild, "Builder().build()");
            Rect rect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
            return (windowInsetsBuild == child.getRootView().computeSystemWindowInsets(windowInsetsBuild, rect) && rect.isEmpty()) ? false : true;
        }

        public final void g() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = getActivity().getTheme();
            Window window = getActivity().getWindow();
            if (theme.resolveAttribute(R.attr.statusBarColor, typedValue, true)) {
                window.setStatusBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.navigationBarColor, typedValue, true)) {
                window.setNavigationBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.windowDrawsSystemBarBackgrounds, typedValue, true)) {
                if (typedValue.data != 0) {
                    window.addFlags(Integer.MIN_VALUE);
                } else {
                    window.clearFlags(Integer.MIN_VALUE);
                }
            }
            View decorView = window.getDecorView();
            Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) decorView;
            Intrinsics.checkNotNullExpressionValue(theme, "theme");
            s.applyThemesSystemBarAppearance(theme, viewGroup, typedValue);
            viewGroup.setOnHierarchyChangeListener(null);
            window.setDecorFitsSystemWindows(this.f12528k);
        }

        @NotNull
        public final ViewGroup.OnHierarchyChangeListener getHierarchyListener() {
            return this.f12529l;
        }

        public final boolean getMDecorFitWindowInsets() {
            return this.f12528k;
        }

        public final ViewTreeObserver.OnPreDrawListener getPreDrawListener() {
            return this.f12527j;
        }

        @Override // androidx.core.splashscreen.b.C0178b
        public void install() {
            Resources.Theme theme = getActivity().getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "activity.theme");
            setPostSplashScreenTheme(theme, new TypedValue());
            if (Build.VERSION.SDK_INT < 33) {
                View decorView = getActivity().getWindow().getDecorView();
                Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) decorView).setOnHierarchyChangeListener(this.f12529l);
            }
        }

        @Override // androidx.core.splashscreen.b.C0178b
        public void setKeepOnScreenCondition(@NotNull d keepOnScreenCondition) {
            Intrinsics.checkNotNullParameter(keepOnScreenCondition, "keepOnScreenCondition");
            setSplashScreenWaitPredicate(keepOnScreenCondition);
            View viewFindViewById = getActivity().findViewById(R.id.content);
            ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
            if (this.f12527j != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f12527j);
            }
            ViewTreeObserverOnPreDrawListenerC0180b viewTreeObserverOnPreDrawListenerC0180b = new ViewTreeObserverOnPreDrawListenerC0180b(viewFindViewById);
            this.f12527j = viewTreeObserverOnPreDrawListenerC0180b;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0180b);
        }

        public final void setMDecorFitWindowInsets(boolean z10) {
            this.f12528k = z10;
        }

        @Override // androidx.core.splashscreen.b.C0178b
        public void setOnExitAnimationListener(@NotNull final e exitAnimationListener) {
            Intrinsics.checkNotNullParameter(exitAnimationListener, "exitAnimationListener");
            getActivity().getSplashScreen().setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: androidx.core.splashscreen.k
                @Override // android.window.SplashScreen.OnExitAnimationListener
                public final void onSplashScreenExit(SplashScreenView splashScreenView) {
                    b.c.h(this.f12536a, exitAnimationListener, splashScreenView);
                }
            });
        }

        public final void setPreDrawListener(ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            this.f12527j = onPreDrawListener;
        }
    }

    public interface d {
        boolean shouldKeepOnScreen();
    }

    public interface e {
        void onSplashScreenExit(@NotNull SplashScreenViewProvider splashScreenViewProvider);
    }

    public /* synthetic */ b(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    @NotNull
    public static final b installSplashScreen(@NotNull Activity activity) {
        return Companion.installSplashScreen(activity);
    }

    public final void a() {
        this.f12513a.install();
    }

    public final void setKeepOnScreenCondition(@NotNull d condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.f12513a.setKeepOnScreenCondition(condition);
    }

    public final void setOnExitAnimationListener(@NotNull e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f12513a.setOnExitAnimationListener(listener);
    }

    public b(Activity activity) {
        this.f12513a = Build.VERSION.SDK_INT >= 31 ? new c(activity) : new C0178b(activity);
    }
}
