package y3;

import android.view.View;
import android.view.autofill.AutofillManager$AutofillCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class y extends AutofillManager$AutofillCallback {
    public static final int $stable = 0;

    @NotNull
    public static final y INSTANCE = new y();

    public void onAutofillEvent(@NotNull View view, int i10, int i11) {
        super.onAutofillEvent(view, i10, i11);
    }

    public final void register(@NotNull f fVar) {
        fVar.getAutofillManager().registerCallback(v.a(this));
    }

    public final void unregister(@NotNull f fVar) {
        fVar.getAutofillManager().unregisterCallback(v.a(this));
    }
}
