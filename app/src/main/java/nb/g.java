package nb;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n*L\n1#1,328:1\n*E\n"})
public final class g<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f33459a;

    public g(Function1<? super T, ? extends Comparable<?>> function1) {
        this.f33459a = function1;
    }

    @Override // java.util.Comparator
    public final int compare(T t10, T t11) {
        Function1 function1 = this.f33459a;
        return h.compareValues((Comparable) function1.invoke(t11), (Comparable) function1.invoke(t10));
    }
}
