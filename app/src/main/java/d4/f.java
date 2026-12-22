package d4;

import android.view.KeyEvent;
import androidx.compose.ui.m;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f extends m.c implements e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f24025n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function1 f24026o;

    public f(Function1<? super b, Boolean> function1, Function1<? super b, Boolean> function12) {
        this.f24025n = function1;
        this.f24026o = function12;
    }

    public final Function1<b, Boolean> getOnEvent() {
        return this.f24025n;
    }

    public final Function1<b, Boolean> getOnPreEvent() {
        return this.f24026o;
    }

    @Override // d4.e
    /* JADX INFO: renamed from: onKeyEvent-ZmokQxo */
    public boolean mo308onKeyEventZmokQxo(@NotNull KeyEvent keyEvent) {
        Function1 function1 = this.f24025n;
        if (function1 != null) {
            return ((Boolean) function1.invoke(b.m4668boximpl(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // d4.e
    /* JADX INFO: renamed from: onPreKeyEvent-ZmokQxo */
    public boolean mo310onPreKeyEventZmokQxo(@NotNull KeyEvent keyEvent) {
        Function1 function1 = this.f24026o;
        if (function1 != null) {
            return ((Boolean) function1.invoke(b.m4668boximpl(keyEvent))).booleanValue();
        }
        return false;
    }

    public final void setOnEvent(Function1<? super b, Boolean> function1) {
        this.f24025n = function1;
    }

    public final void setOnPreEvent(Function1<? super b, Boolean> function1) {
        this.f24026o = function1;
    }
}
