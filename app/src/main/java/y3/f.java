package y3;

import android.graphics.Rect;
import android.view.View;
import android.view.autofill.AutofillManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f implements j {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f47831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f47832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f47833c;

    public f(@NotNull View view, @NotNull a0 a0Var) {
        this.f47831a = view;
        this.f47832b = a0Var;
        AutofillManager autofillManagerA = d.a(view.getContext().getSystemService(c.a()));
        if (autofillManagerA == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f47833c = autofillManagerA;
        view.setImportantForAutofill(1);
    }

    @Override // y3.j
    public void cancelAutofillForNode(@NotNull z zVar) {
        this.f47833c.notifyViewExited(this.f47831a, zVar.getId());
    }

    @NotNull
    public final AutofillManager getAutofillManager() {
        return this.f47833c;
    }

    @NotNull
    public final a0 getAutofillTree() {
        return this.f47832b;
    }

    @NotNull
    public final View getView() {
        return this.f47831a;
    }

    @Override // y3.j
    public void requestAutofillForNode(@NotNull z zVar) {
        z3.h boundingBox = zVar.getBoundingBox();
        if (boundingBox == null) {
            throw new IllegalStateException("requestAutofill called before onChildPositioned()");
        }
        this.f47833c.notifyViewEntered(this.f47831a, zVar.getId(), new Rect(vb.d.roundToInt(boundingBox.getLeft()), vb.d.roundToInt(boundingBox.getTop()), vb.d.roundToInt(boundingBox.getRight()), vb.d.roundToInt(boundingBox.getBottom())));
    }
}
