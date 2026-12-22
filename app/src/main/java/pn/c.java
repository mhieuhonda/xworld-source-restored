package pn;

import androidx.recyclerview.widget.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface c {
    void addFragment(Object obj, int i10, Runnable runnable);

    @NotNull
    String fragmentTag(int i10);

    @NotNull
    h.f genDiffItemCall();

    void removeFragment(int i10, Runnable runnable);

    void removeFragment(Object obj, Runnable runnable);

    void setFragmentListener(Function1<Object, Unit> function1);
}
