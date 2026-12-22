package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class c extends r {
    public c() {
        u();
    }

    public final void u() {
        setOrdering(1);
        addTransition(new e(2)).addTransition(new d()).addTransition(new e(1));
    }

    public c(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        u();
    }
}
