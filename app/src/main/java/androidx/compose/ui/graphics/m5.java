package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.x4;
import androidx.compose.ui.unit.LayoutDirection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z5 f8822a = new a();

    public static final class a implements z5 {
        @NotNull
        public String toString() {
            return "RectangleShape";
        }

        @Override // androidx.compose.ui.graphics.z5
        @NotNull
        /* JADX INFO: renamed from: createOutline-Pq9zytI */
        public x4.b mo803createOutlinePq9zytI(long j10, @NotNull LayoutDirection layoutDirection, @NotNull o4.e eVar) {
            return new x4.b(z3.m.m6937toRectuvyYCjk(j10));
        }
    }

    @NotNull
    public static final z5 getRectangleShape() {
        return f8822a;
    }

    public static /* synthetic */ void getRectangleShape$annotations() {
    }
}
