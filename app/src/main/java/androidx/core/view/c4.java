package androidx.core.view;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.core.view.c4;

/* JADX INFO: loaded from: classes3.dex */
public final class c4 {
    public static final int BEHAVIOR_DEFAULT = 1;

    @Deprecated
    public static final int BEHAVIOR_SHOW_BARS_BY_SWIPE = 1;

    @Deprecated
    public static final int BEHAVIOR_SHOW_BARS_BY_TOUCH = 0;
    public static final int BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f12628a;

    public static class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d1 f12629a;

        @NonNull
        protected final Window mWindow;

        public a(Window window, d1 d1Var) {
            this.mWindow = window;
            this.f12629a = d1Var;
        }

        @Override // androidx.core.view.c4.e
        public void a(f fVar) {
        }

        @Override // androidx.core.view.c4.e
        public void b(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, t2 t2Var) {
        }

        @Override // androidx.core.view.c4.e
        public int c() {
            return 0;
        }

        @Override // androidx.core.view.c4.e
        public void d(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    h(i11);
                }
            }
        }

        @Override // androidx.core.view.c4.e
        public void e(f fVar) {
        }

        @Override // androidx.core.view.c4.e
        public void f(int i10) {
            if (i10 == 0) {
                unsetSystemUiFlag(6144);
                return;
            }
            if (i10 == 1) {
                unsetSystemUiFlag(4096);
                setSystemUiFlag(2048);
            } else {
                if (i10 != 2) {
                    return;
                }
                unsetSystemUiFlag(2048);
                setSystemUiFlag(4096);
            }
        }

        @Override // androidx.core.view.c4.e
        public void g(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    i(i11);
                }
            }
        }

        public final void h(int i10) {
            if (i10 == 1) {
                setSystemUiFlag(4);
            } else if (i10 == 2) {
                setSystemUiFlag(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f12629a.hide();
            }
        }

        public final void i(int i10) {
            if (i10 == 1) {
                unsetSystemUiFlag(4);
                unsetWindowFlag(1024);
            } else if (i10 == 2) {
                unsetSystemUiFlag(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f12629a.show();
            }
        }

        public void setSystemUiFlag(int i10) {
            View decorView = this.mWindow.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        public void setWindowFlag(int i10) {
            this.mWindow.addFlags(i10);
        }

        public void unsetSystemUiFlag(int i10) {
            View decorView = this.mWindow.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        public void unsetWindowFlag(int i10) {
            this.mWindow.clearFlags(i10);
        }
    }

    public static class b extends a {
        public b(Window window, d1 d1Var) {
            super(window, d1Var);
        }

        @Override // androidx.core.view.c4.e
        public boolean isAppearanceLightStatusBars() {
            return (this.mWindow.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // androidx.core.view.c4.e
        public void setAppearanceLightStatusBars(boolean z10) {
            if (!z10) {
                unsetSystemUiFlag(8192);
                return;
            }
            unsetWindowFlag(androidx.core.view.accessibility.b.TYPE_VIEW_TARGETED_BY_SCROLL);
            setWindowFlag(Integer.MIN_VALUE);
            setSystemUiFlag(8192);
        }
    }

    public static class c extends b {
        public c(Window window, d1 d1Var) {
            super(window, d1Var);
        }

        @Override // androidx.core.view.c4.e
        public boolean isAppearanceLightNavigationBars() {
            return (this.mWindow.getDecorView().getSystemUiVisibility() & 16) != 0;
        }

        @Override // androidx.core.view.c4.e
        public void setAppearanceLightNavigationBars(boolean z10) {
            if (!z10) {
                unsetSystemUiFlag(16);
                return;
            }
            unsetWindowFlag(134217728);
            setWindowFlag(Integer.MIN_VALUE);
            setSystemUiFlag(16);
        }
    }

    public static class e {
        public abstract void a(f fVar);

        public abstract void b(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, t2 t2Var);

        public abstract int c();

        public abstract void d(int i10);

        public abstract void e(f fVar);

        public abstract void f(int i10);

        public abstract void g(int i10);

        public boolean isAppearanceLightNavigationBars() {
            return false;
        }

        public boolean isAppearanceLightStatusBars() {
            return false;
        }

        public void setAppearanceLightNavigationBars(boolean z10) {
        }

        public void setAppearanceLightStatusBars(boolean z10) {
        }
    }

    public interface f {
        void a(c4 c4Var, int i10);
    }

    public c4(WindowInsetsController windowInsetsController) {
        this.f12628a = new d(windowInsetsController, this, new d1(windowInsetsController));
    }

    @NonNull
    @Deprecated
    public static c4 toWindowInsetsControllerCompat(@NonNull WindowInsetsController windowInsetsController) {
        return new c4(windowInsetsController);
    }

    public void addOnControllableInsetsChangedListener(@NonNull f fVar) {
        this.f12628a.a(fVar);
    }

    public void controlWindowInsetsAnimation(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, @NonNull t2 t2Var) {
        this.f12628a.b(i10, j10, interpolator, cancellationSignal, t2Var);
    }

    @SuppressLint({"WrongConstant"})
    public int getSystemBarsBehavior() {
        return this.f12628a.c();
    }

    public void hide(int i10) {
        this.f12628a.d(i10);
    }

    public boolean isAppearanceLightNavigationBars() {
        return this.f12628a.isAppearanceLightNavigationBars();
    }

    public boolean isAppearanceLightStatusBars() {
        return this.f12628a.isAppearanceLightStatusBars();
    }

    public void removeOnControllableInsetsChangedListener(@NonNull f fVar) {
        this.f12628a.e(fVar);
    }

    public void setAppearanceLightNavigationBars(boolean z10) {
        this.f12628a.setAppearanceLightNavigationBars(z10);
    }

    public void setAppearanceLightStatusBars(boolean z10) {
        this.f12628a.setAppearanceLightStatusBars(z10);
    }

    public void setSystemBarsBehavior(int i10) {
        this.f12628a.f(i10);
    }

    public void show(int i10) {
        this.f12628a.g(i10);
    }

    public static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c4 f12630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WindowInsetsController f12631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d1 f12632c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.collection.l0 f12633d;
        protected Window mWindow;

        public class a implements WindowInsetsAnimationControlListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public z2 f12634a = null;

            public a(t2 t2Var) {
            }

            public void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
                throw null;
            }

            public void onFinished(@NonNull WindowInsetsAnimationController windowInsetsAnimationController) {
                throw null;
            }

            public void onReady(@NonNull WindowInsetsAnimationController windowInsetsAnimationController, int i10) {
                this.f12634a = new z2(windowInsetsAnimationController);
                throw null;
            }
        }

        public d(Window window, c4 c4Var, d1 d1Var) {
            this(window.getInsetsController(), c4Var, d1Var);
            this.mWindow = window;
        }

        public static /* synthetic */ void h(d dVar, f fVar, WindowInsetsController windowInsetsController, int i10) {
            if (dVar.f12631b == windowInsetsController) {
                fVar.a(dVar.f12630a, i10);
            }
        }

        @Override // androidx.core.view.c4.e
        public void a(final f fVar) {
            if (this.f12633d.containsKey(fVar)) {
                return;
            }
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener(fVar) { // from class: androidx.core.view.i4
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i10) {
                    c4.d.h(this.f12693a, null, windowInsetsController, i10);
                }
            };
            this.f12633d.put(fVar, onControllableInsetsChangedListener);
            this.f12631b.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
        }

        @Override // androidx.core.view.c4.e
        public void b(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, t2 t2Var) {
            this.f12631b.controlWindowInsetsAnimation(i10, j10, interpolator, cancellationSignal, new a(t2Var));
        }

        @Override // androidx.core.view.c4.e
        public int c() {
            return this.f12631b.getSystemBarsBehavior();
        }

        @Override // androidx.core.view.c4.e
        public void d(int i10) {
            if ((i10 & 8) != 0) {
                this.f12632c.hide();
            }
            this.f12631b.hide(i10 & (-9));
        }

        @Override // androidx.core.view.c4.e
        public void e(f fVar) {
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListenerA = g4.a(this.f12633d.remove(fVar));
            if (onControllableInsetsChangedListenerA != null) {
                this.f12631b.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListenerA);
            }
        }

        @Override // androidx.core.view.c4.e
        public void f(int i10) {
            this.f12631b.setSystemBarsBehavior(i10);
        }

        @Override // androidx.core.view.c4.e
        public void g(int i10) {
            if ((i10 & 8) != 0) {
                this.f12632c.show();
            }
            this.f12631b.show(i10 & (-9));
        }

        @Override // androidx.core.view.c4.e
        public boolean isAppearanceLightNavigationBars() {
            this.f12631b.setSystemBarsAppearance(0, 0);
            return (this.f12631b.getSystemBarsAppearance() & 16) != 0;
        }

        @Override // androidx.core.view.c4.e
        public boolean isAppearanceLightStatusBars() {
            this.f12631b.setSystemBarsAppearance(0, 0);
            return (this.f12631b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // androidx.core.view.c4.e
        public void setAppearanceLightNavigationBars(boolean z10) {
            if (z10) {
                if (this.mWindow != null) {
                    setSystemUiFlag(16);
                }
                this.f12631b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.mWindow != null) {
                    unsetSystemUiFlag(16);
                }
                this.f12631b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.c4.e
        public void setAppearanceLightStatusBars(boolean z10) {
            if (z10) {
                if (this.mWindow != null) {
                    setSystemUiFlag(8192);
                }
                this.f12631b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.mWindow != null) {
                    unsetSystemUiFlag(8192);
                }
                this.f12631b.setSystemBarsAppearance(0, 8);
            }
        }

        public void setSystemUiFlag(int i10) {
            View decorView = this.mWindow.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        public void unsetSystemUiFlag(int i10) {
            View decorView = this.mWindow.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        public d(WindowInsetsController windowInsetsController, c4 c4Var, d1 d1Var) {
            this.f12633d = new androidx.collection.l0();
            this.f12631b = windowInsetsController;
            this.f12630a = c4Var;
            this.f12632c = d1Var;
        }
    }

    public c4(@NonNull Window window, @NonNull View view) {
        d1 d1Var = new d1(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f12628a = new d(window, this, d1Var);
        } else if (i10 >= 26) {
            this.f12628a = new c(window, d1Var);
        } else {
            this.f12628a = new b(window, d1Var);
        }
    }
}
