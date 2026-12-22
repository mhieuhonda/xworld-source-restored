package androidx.compose.foundation.text2.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f6657a;

    public v(@NotNull r rVar) {
        this.f6657a = rVar;
    }

    public static /* synthetic */ void getCanRedo$annotations() {
    }

    public static /* synthetic */ void getCanUndo$annotations() {
    }

    public final void clearHistory() {
        this.f6657a.getTextUndoManager$foundation_release().clearHistory();
    }

    public final boolean getCanRedo() {
        return this.f6657a.getTextUndoManager$foundation_release().getCanRedo();
    }

    public final boolean getCanUndo() {
        return this.f6657a.getTextUndoManager$foundation_release().getCanUndo();
    }

    public final void redo() {
        this.f6657a.getTextUndoManager$foundation_release().redo(this.f6657a);
    }

    public final void undo() {
        this.f6657a.getTextUndoManager$foundation_release().undo(this.f6657a);
    }
}
