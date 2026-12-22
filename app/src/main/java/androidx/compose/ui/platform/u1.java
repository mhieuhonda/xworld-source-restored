package androidx.compose.ui.platform;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j2 f10082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f10083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10084c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.text.input.e0 f10085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10086e;

    public u1(@NotNull j2 j2Var, @NotNull Function0<Unit> function0) {
        this.f10082a = j2Var;
        this.f10083b = function0;
    }

    public final InputConnection createInputConnection(@NotNull EditorInfo editorInfo) {
        synchronized (this.f10084c) {
            try {
                if (this.f10086e) {
                    return null;
                }
                androidx.compose.ui.text.input.e0 e0Var = this.f10085d;
                if (e0Var != null) {
                    e0Var.disposeDelegate();
                }
                androidx.compose.ui.text.input.e0 e0VarNullableInputConnectionWrapper = androidx.compose.ui.text.input.m0.NullableInputConnectionWrapper(this.f10082a.createInputConnection(editorInfo), this.f10083b);
                this.f10085d = e0VarNullableInputConnectionWrapper;
                return e0VarNullableInputConnectionWrapper;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void dispose() {
        synchronized (this.f10084c) {
            try {
                this.f10086e = true;
                androidx.compose.ui.text.input.e0 e0Var = this.f10085d;
                if (e0Var != null) {
                    e0Var.disposeDelegate();
                }
                this.f10085d = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean isActive() {
        return !this.f10086e;
    }
}
