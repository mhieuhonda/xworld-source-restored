package androidx.compose.ui.text.font;

import androidx.compose.runtime.r3;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f10451b = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f10452c = new d0("sans-serif", "FontFamily.SansSerif");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d0 f10453d = new d0("serif", "FontFamily.Serif");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d0 f10454e = new d0("monospace", "FontFamily.Monospace");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d0 f10455f = new d0("cursive", "FontFamily.Cursive");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10456a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d0 getCursive() {
            return m.f10455f;
        }

        @NotNull
        public final p0 getDefault() {
            return m.f10451b;
        }

        @NotNull
        public final d0 getMonospace() {
            return m.f10454e;
        }

        @NotNull
        public final d0 getSansSerif() {
            return m.f10452c;
        }

        @NotNull
        public final d0 getSerif() {
            return m.f10453d;
        }

        public a() {
        }
    }

    public interface b {
        Object preload(@NotNull m mVar, @NotNull kotlin.coroutines.e<? super Unit> eVar);

        @NotNull
        /* JADX INFO: renamed from: resolve-DPcqOEQ */
        r3 mo3391resolveDPcqOEQ(m mVar, @NotNull b0 b0Var, int i10, int i11);
    }

    public /* synthetic */ m(boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10);
    }

    public static /* synthetic */ void getCanLoadSynchronously$annotations() {
    }

    public final boolean getCanLoadSynchronously() {
        return this.f10456a;
    }

    public m(boolean z10) {
        this.f10456a = z10;
    }
}
