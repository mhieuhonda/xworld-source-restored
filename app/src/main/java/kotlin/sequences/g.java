package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lkotlin/sequences/g;", "Lkotlin/sequences/Sequence;", "", "Lkotlin/sequences/e;", "<init>", "()V", "", "iterator", "()Ljava/util/Iterator;", "", "n", "drop", "(I)Lkotlin/sequences/g;", "take", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class g implements Sequence, e {

    @NotNull
    public static final g INSTANCE = new g();

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator iterator() {
        return r0.INSTANCE;
    }

    @Override // kotlin.sequences.e
    @NotNull
    public g drop(int n10) {
        return INSTANCE;
    }

    @Override // kotlin.sequences.e
    @NotNull
    public g take(int n10) {
        return INSTANCE;
    }
}
