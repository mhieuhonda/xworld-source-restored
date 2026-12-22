package androidx.compose.ui.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    public static final Object getLayoutId(@NotNull j0 j0Var) {
        Object parentData = j0Var.getParentData();
        w wVar = parentData instanceof w ? (w) parentData : null;
        if (wVar != null) {
            return wVar.getLayoutId();
        }
        return null;
    }

    @NotNull
    public static final androidx.compose.ui.m layoutId(@NotNull androidx.compose.ui.m mVar, @NotNull Object obj) {
        return mVar.then(new LayoutIdElement(obj));
    }
}
