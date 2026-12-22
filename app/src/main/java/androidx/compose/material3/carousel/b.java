package androidx.compose.material3.carousel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    @NotNull
    public static final c keylineListOf(float f10, @NotNull CarouselAlignment carouselAlignment, @NotNull Function1<? super e, Unit> function1) {
        f fVar = new f();
        function1.invoke(fVar);
        return fVar.createWithAlignment(f10, carouselAlignment);
    }

    @NotNull
    public static final c keylineListOf(float f10, int i10, float f11, @NotNull Function1<? super e, Unit> function1) {
        f fVar = new f();
        function1.invoke(fVar);
        return fVar.createWithPivot(f10, i10, f11);
    }
}
