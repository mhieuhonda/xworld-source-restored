package androidx.compose.ui.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class AlignmentLineKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f9276a = new k(AlignmentLineKt$FirstBaseline$1.INSTANCE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f9277b = new k(AlignmentLineKt$LastBaseline$1.INSTANCE);

    @NotNull
    public static final k getFirstBaseline() {
        return f9276a;
    }

    @NotNull
    public static final k getLastBaseline() {
        return f9277b;
    }

    public static final int merge(@NotNull a aVar, int i10, int i11) {
        return aVar.getMerger$ui_release().invoke(Integer.valueOf(i10), Integer.valueOf(i11)).intValue();
    }
}
