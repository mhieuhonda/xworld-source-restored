package y3;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final int $stable = 0;

    @NotNull
    public static final u INSTANCE = new u();

    public final AutofillId getAutofillId(@NotNull ViewStructure viewStructure) {
        return viewStructure.getAutofillId();
    }

    public final boolean isDate(@NotNull AutofillValue autofillValue) {
        return autofillValue.isDate();
    }

    public final boolean isList(@NotNull AutofillValue autofillValue) {
        return autofillValue.isList();
    }

    public final boolean isText(@NotNull AutofillValue autofillValue) {
        return autofillValue.isText();
    }

    public final boolean isToggle(@NotNull AutofillValue autofillValue) {
        return autofillValue.isToggle();
    }

    public final void setAutofillHints(@NotNull ViewStructure viewStructure, @NotNull String[] strArr) {
        viewStructure.setAutofillHints(strArr);
    }

    public final void setAutofillId(@NotNull ViewStructure viewStructure, @NotNull AutofillId autofillId, int i10) {
        viewStructure.setAutofillId(autofillId, i10);
    }

    public final void setAutofillType(@NotNull ViewStructure viewStructure, int i10) {
        viewStructure.setAutofillType(i10);
    }

    @NotNull
    public final CharSequence textValue(@NotNull AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }
}
