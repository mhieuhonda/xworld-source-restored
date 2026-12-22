package androidx.compose.ui.focus;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f8537a;

    public j(@NotNull m mVar) {
        this.f8537a = mVar;
    }

    @NotNull
    public final FocusRequester getDown() {
        return this.f8537a.getDown();
    }

    @NotNull
    public final FocusRequester getEnd() {
        return this.f8537a.getEnd();
    }

    @NotNull
    public final FocusRequester getLeft() {
        return this.f8537a.getLeft();
    }

    @NotNull
    public final FocusRequester getNext() {
        return this.f8537a.getNext();
    }

    @NotNull
    public final FocusRequester getPrevious() {
        return this.f8537a.getPrevious();
    }

    @NotNull
    public final FocusRequester getRight() {
        return this.f8537a.getRight();
    }

    @NotNull
    public final FocusRequester getStart() {
        return this.f8537a.getStart();
    }

    @NotNull
    public final FocusRequester getUp() {
        return this.f8537a.getUp();
    }

    public final void setDown(@NotNull FocusRequester focusRequester) {
        this.f8537a.setDown(focusRequester);
    }

    public final void setEnd(@NotNull FocusRequester focusRequester) {
        this.f8537a.setEnd(focusRequester);
    }

    public final void setLeft(@NotNull FocusRequester focusRequester) {
        this.f8537a.setLeft(focusRequester);
    }

    public final void setNext(@NotNull FocusRequester focusRequester) {
        this.f8537a.setNext(focusRequester);
    }

    public final void setPrevious(@NotNull FocusRequester focusRequester) {
        this.f8537a.setPrevious(focusRequester);
    }

    public final void setRight(@NotNull FocusRequester focusRequester) {
        this.f8537a.setRight(focusRequester);
    }

    public final void setStart(@NotNull FocusRequester focusRequester) {
        this.f8537a.setStart(focusRequester);
    }

    public final void setUp(@NotNull FocusRequester focusRequester) {
        this.f8537a.setUp(focusRequester);
    }

    public j() {
        this(new FocusPropertiesImpl());
    }
}
