package kotlin.sequences;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface e extends Sequence {
    @NotNull
    Sequence<Object> drop(int i10);

    @Override // kotlin.sequences.Sequence
    @NotNull
    /* synthetic */ Iterator iterator();

    @NotNull
    Sequence<Object> take(int i10);
}
