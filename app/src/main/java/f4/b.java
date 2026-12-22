package f4;

import androidx.compose.ui.m;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends m.c implements a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f24662n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function1 f24663o;

    public b(Function1<? super c, Boolean> function1, Function1<? super c, Boolean> function12) {
        this.f24662n = function1;
        this.f24663o = function12;
    }

    public final Function1<c, Boolean> getOnEvent() {
        return this.f24662n;
    }

    public final Function1<c, Boolean> getOnPreEvent() {
        return this.f24663o;
    }

    @Override // f4.a
    public boolean onPreRotaryScrollEvent(@NotNull c cVar) {
        Function1 function1 = this.f24663o;
        if (function1 != null) {
            return ((Boolean) function1.invoke(cVar)).booleanValue();
        }
        return false;
    }

    @Override // f4.a
    public boolean onRotaryScrollEvent(@NotNull c cVar) {
        Function1 function1 = this.f24662n;
        if (function1 != null) {
            return ((Boolean) function1.invoke(cVar)).booleanValue();
        }
        return false;
    }

    public final void setOnEvent(Function1<? super c, Boolean> function1) {
        this.f24662n = function1;
    }

    public final void setOnPreEvent(Function1<? super c, Boolean> function1) {
        this.f24663o = function1;
    }
}
