package p6;

import android.content.Context;
import androidx.annotation.NonNull;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public class h extends c {
    public h(@NonNull Context context, @NonNull t6.a aVar) {
        super(androidx.work.impl.constraints.trackers.g.getInstance(context, aVar).getStorageNotLowTracker());
    }

    @Override // p6.c
    public boolean a(r rVar) {
        return rVar.constraints.requiresStorageNotLow();
    }

    @Override // p6.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Boolean bool) {
        return !bool.booleanValue();
    }
}
