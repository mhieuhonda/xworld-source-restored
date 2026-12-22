package androidx.compose.material3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SheetState f7701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SnackbarHostState f7702b;

    public t(@NotNull SheetState sheetState, @NotNull SnackbarHostState snackbarHostState) {
        this.f7701a = sheetState;
        this.f7702b = snackbarHostState;
    }

    @NotNull
    public final SheetState getBottomSheetState() {
        return this.f7701a;
    }

    @NotNull
    public final SnackbarHostState getSnackbarHostState() {
        return this.f7702b;
    }
}
