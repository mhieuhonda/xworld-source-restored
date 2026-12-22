package e5;

import android.view.autofill.AutofillId;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24323a;

    public a(AutofillId autofillId) {
        this.f24323a = autofillId;
    }

    @NonNull
    public static a toAutofillIdCompat(@NonNull AutofillId autofillId) {
        return new a(autofillId);
    }

    @NonNull
    public AutofillId toAutofillId() {
        return h4.a.a(this.f24323a);
    }
}
