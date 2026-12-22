package h4;

import android.view.autofill.AutofillId;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25430a;

    public b(AutofillId autofillId) {
        this.f25430a = autofillId;
    }

    @NonNull
    public static b toAutofillIdCompat(@NonNull AutofillId autofillId) {
        return new b(autofillId);
    }

    @NonNull
    public AutofillId toAutofillId() {
        return a.a(this.f25430a);
    }
}
