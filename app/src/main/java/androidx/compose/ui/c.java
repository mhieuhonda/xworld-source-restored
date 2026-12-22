package androidx.compose.ui;

import androidx.compose.ui.e;
import androidx.compose.ui.unit.LayoutDirection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface c {

    @NotNull
    public static final a Companion = a.f8426a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f8426a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f8427b = new e(-1.0f, -1.0f);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f8428c = new e(0.0f, -1.0f);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f8429d = new e(1.0f, -1.0f);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f8430e = new e(-1.0f, 0.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f8431f = new e(0.0f, 0.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final c f8432g = new e(1.0f, 0.0f);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final c f8433h = new e(-1.0f, 1.0f);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final c f8434i = new e(0.0f, 1.0f);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final c f8435j = new e(1.0f, 1.0f);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final InterfaceC0137c f8436k = new e.b(-1.0f);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final InterfaceC0137c f8437l = new e.b(0.0f);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final InterfaceC0137c f8438m = new e.b(1.0f);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final b f8439n = new e.a(-1.0f);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final b f8440o = new e.a(0.0f);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f8441p = new e.a(1.0f);

        public static /* synthetic */ void getBottom$annotations() {
        }

        public static /* synthetic */ void getBottomCenter$annotations() {
        }

        public static /* synthetic */ void getBottomEnd$annotations() {
        }

        public static /* synthetic */ void getBottomStart$annotations() {
        }

        public static /* synthetic */ void getCenter$annotations() {
        }

        public static /* synthetic */ void getCenterEnd$annotations() {
        }

        public static /* synthetic */ void getCenterHorizontally$annotations() {
        }

        public static /* synthetic */ void getCenterStart$annotations() {
        }

        public static /* synthetic */ void getCenterVertically$annotations() {
        }

        public static /* synthetic */ void getEnd$annotations() {
        }

        public static /* synthetic */ void getStart$annotations() {
        }

        public static /* synthetic */ void getTop$annotations() {
        }

        public static /* synthetic */ void getTopCenter$annotations() {
        }

        public static /* synthetic */ void getTopEnd$annotations() {
        }

        public static /* synthetic */ void getTopStart$annotations() {
        }

        @NotNull
        public final InterfaceC0137c getBottom() {
            return f8438m;
        }

        @NotNull
        public final c getBottomCenter() {
            return f8434i;
        }

        @NotNull
        public final c getBottomEnd() {
            return f8435j;
        }

        @NotNull
        public final c getBottomStart() {
            return f8433h;
        }

        @NotNull
        public final c getCenter() {
            return f8431f;
        }

        @NotNull
        public final c getCenterEnd() {
            return f8432g;
        }

        @NotNull
        public final b getCenterHorizontally() {
            return f8440o;
        }

        @NotNull
        public final c getCenterStart() {
            return f8430e;
        }

        @NotNull
        public final InterfaceC0137c getCenterVertically() {
            return f8437l;
        }

        @NotNull
        public final b getEnd() {
            return f8441p;
        }

        @NotNull
        public final b getStart() {
            return f8439n;
        }

        @NotNull
        public final InterfaceC0137c getTop() {
            return f8436k;
        }

        @NotNull
        public final c getTopCenter() {
            return f8428c;
        }

        @NotNull
        public final c getTopEnd() {
            return f8429d;
        }

        @NotNull
        public final c getTopStart() {
            return f8427b;
        }
    }

    public interface b {
        int align(int i10, int i11, @NotNull LayoutDirection layoutDirection);
    }

    /* JADX INFO: renamed from: androidx.compose.ui.c$c, reason: collision with other inner class name */
    public interface InterfaceC0137c {
        int align(int i10, int i11);
    }

    /* JADX INFO: renamed from: align-KFBX0sM, reason: not valid java name */
    long mo2212alignKFBX0sM(long j10, long j11, @NotNull LayoutDirection layoutDirection);
}
