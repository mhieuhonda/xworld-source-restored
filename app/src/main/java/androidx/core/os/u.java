package androidx.core.os;

import android.os.OutcomeReceiver;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u {
    @NotNull
    public static final <R, E extends Throwable> OutcomeReceiver asOutcomeReceiver(@NotNull kotlin.coroutines.e<? super R> eVar) {
        return t.a(new ContinuationOutcomeReceiver(eVar));
    }
}
