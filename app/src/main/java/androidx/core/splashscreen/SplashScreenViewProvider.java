package androidx.core.splashscreen;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.window.SplashScreenView;
import j$.time.Duration;
import j$.time.Instant;
import j$.time.TimeConversions;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SplashScreenViewProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewImpl f12507a;

    public static class ViewImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Activity f12508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final kotlin.i f12509b;

        public ViewImpl(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f12508a = activity;
            this.f12509b = kotlin.j.lazy(new Function0<ViewGroup>() { // from class: androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl$_splashScreenView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final ViewGroup invoke() {
                    View viewInflate = View.inflate(this.this$0.getActivity(), R$layout.splash_screen_view, null);
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                    return (ViewGroup) viewInflate;
                }
            });
        }

        public final ViewGroup a() {
            return (ViewGroup) this.f12509b.getValue();
        }

        public void createSplashScreenView() {
            View rootView = ((ViewGroup) this.f12508a.findViewById(R.id.content)).getRootView();
            ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
            if (viewGroup != null) {
                viewGroup.addView(a());
            }
        }

        @NotNull
        public final Activity getActivity() {
            return this.f12508a;
        }

        public long getIconAnimationDurationMillis() {
            return 0L;
        }

        public long getIconAnimationStartMillis() {
            return 0L;
        }

        @NotNull
        public View getIconView() {
            View viewFindViewById = getSplashScreenView().findViewById(R$id.splashscreen_icon_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "splashScreenView.findVie…d.splashscreen_icon_view)");
            return viewFindViewById;
        }

        @NotNull
        public ViewGroup getSplashScreenView() {
            return a();
        }

        public void remove() {
            ViewParent parent = getSplashScreenView().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(getSplashScreenView());
            }
        }
    }

    public static final class a extends ViewImpl {
        public SplashScreenView platformView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Activity activity) {
            super(activity);
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl
        public void createSplashScreenView() {
        }

        @Override // androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl
        public long getIconAnimationDurationMillis() {
            Duration durationConvert = TimeConversions.convert(getPlatformView().getIconAnimationDuration());
            if (durationConvert != null) {
                return durationConvert.toMillis();
            }
            return 0L;
        }

        @Override // androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl
        public long getIconAnimationStartMillis() {
            Instant instantConvert = TimeConversions.convert(getPlatformView().getIconAnimationStart());
            if (instantConvert != null) {
                return instantConvert.toEpochMilli();
            }
            return 0L;
        }

        @Override // androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl
        @NotNull
        public View getIconView() {
            if (getPlatformView().getIconView() == null) {
                return new View(getActivity());
            }
            View iconView = getPlatformView().getIconView();
            Intrinsics.checkNotNull(iconView);
            return iconView;
        }

        @NotNull
        public final SplashScreenView getPlatformView() {
            SplashScreenView splashScreenView = this.platformView;
            if (splashScreenView != null) {
                return splashScreenView;
            }
            Intrinsics.throwUninitializedPropertyAccessException("platformView");
            return null;
        }

        @Override // androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl
        public void remove() {
            getPlatformView().remove();
            if (Build.VERSION.SDK_INT < 33) {
                Resources.Theme theme = getActivity().getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "activity.theme");
                View decorView = getActivity().getWindow().getDecorView();
                Intrinsics.checkNotNullExpressionValue(decorView, "activity.window.decorView");
                s.applyThemesSystemBarAppearance$default(theme, decorView, null, 4, null);
            }
        }

        public final void setPlatformView(@NotNull SplashScreenView splashScreenView) {
            Intrinsics.checkNotNullParameter(splashScreenView, "<set-?>");
            this.platformView = splashScreenView;
        }

        @Override // androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl
        @NotNull
        public SplashScreenView getSplashScreenView() {
            return getPlatformView();
        }
    }

    public SplashScreenViewProvider(@NotNull Activity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ViewImpl aVar = Build.VERSION.SDK_INT >= 31 ? new a(ctx) : new ViewImpl(ctx);
        aVar.createSplashScreenView();
        this.f12507a = aVar;
    }

    public final long getIconAnimationDurationMillis() {
        return this.f12507a.getIconAnimationDurationMillis();
    }

    public final long getIconAnimationStartMillis() {
        return this.f12507a.getIconAnimationStartMillis();
    }

    @NotNull
    public final View getIconView() {
        return this.f12507a.getIconView();
    }

    @NotNull
    public final View getView() {
        return this.f12507a.getSplashScreenView();
    }

    public final void remove() {
        this.f12507a.remove();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplashScreenViewProvider(@NotNull SplashScreenView platformView, @NotNull Activity ctx) {
        this(ctx);
        Intrinsics.checkNotNullParameter(platformView, "platformView");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ViewImpl viewImpl = this.f12507a;
        Intrinsics.checkNotNull(viewImpl, "null cannot be cast to non-null type androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl31");
        ((a) viewImpl).setPlatformView(platformView);
    }
}
