package androidx.compose.foundation.lazy.layout;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class z {
    public static float a(a0 a0Var) {
        return a0Var.getCanScrollForward() ? a0Var.pseudoScrollOffset() + 100 : a0Var.pseudoScrollOffset();
    }

    public static float b(a0 a0Var) {
        return a0Var.getFirstVisibleItemScrollOffset() + (a0Var.getFirstVisibleItemIndex() * 500);
    }
}
