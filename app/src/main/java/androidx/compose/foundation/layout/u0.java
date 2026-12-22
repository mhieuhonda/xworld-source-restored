package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.d;
import androidx.compose.ui.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class u0 extends m.c implements androidx.compose.ui.node.h1 {
    public static final int $stable = 0;

    public static final class a extends u0 {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Function1 f5310n;

        public a(@NotNull Function1<? super androidx.compose.ui.layout.q0, Integer> function1) {
            super(null);
            this.f5310n = function1;
        }

        @NotNull
        public final Function1<androidx.compose.ui.layout.q0, Integer> getBlock() {
            return this.f5310n;
        }

        @Override // androidx.compose.foundation.layout.u0, androidx.compose.ui.node.h1
        @NotNull
        public Object modifyParentData(@NotNull o4.e eVar, Object obj) {
            p0 p0Var = obj instanceof p0 ? (p0) obj : null;
            if (p0Var == null) {
                p0Var = new p0(0.0f, false, null, 7, null);
            }
            p0Var.setCrossAxisAlignment(s.Companion.Relative$foundation_layout_release(new d.a(this.f5310n)));
            return p0Var;
        }

        public final void setBlock(@NotNull Function1<? super androidx.compose.ui.layout.q0, Integer> function1) {
            this.f5310n = function1;
        }
    }

    public static final class b extends u0 {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public androidx.compose.ui.layout.a f5311n;

        public b(@NotNull androidx.compose.ui.layout.a aVar) {
            super(null);
            this.f5311n = aVar;
        }

        @NotNull
        public final androidx.compose.ui.layout.a getAlignmentLine() {
            return this.f5311n;
        }

        @Override // androidx.compose.foundation.layout.u0, androidx.compose.ui.node.h1
        @NotNull
        public Object modifyParentData(@NotNull o4.e eVar, Object obj) {
            p0 p0Var = obj instanceof p0 ? (p0) obj : null;
            if (p0Var == null) {
                p0Var = new p0(0.0f, false, null, 7, null);
            }
            p0Var.setCrossAxisAlignment(s.Companion.Relative$foundation_layout_release(new d.b(this.f5311n)));
            return p0Var;
        }

        public final void setAlignmentLine(@NotNull androidx.compose.ui.layout.a aVar) {
            this.f5311n = aVar;
        }
    }

    public /* synthetic */ u0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // androidx.compose.ui.node.h1
    public abstract Object modifyParentData(@NotNull o4.e eVar, Object obj);

    public u0() {
    }
}
