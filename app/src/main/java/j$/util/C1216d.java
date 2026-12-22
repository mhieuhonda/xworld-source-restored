package j$.util;

import java.io.Serializable;
import java.util.function.Function;

/* JADX INFO: renamed from: j$.util.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1216d implements java.util.Comparator, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Comparator f29133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29134c;

    public /* synthetic */ C1216d(java.util.Comparator comparator, Object obj, int i10) {
        this.f29132a = i10;
        this.f29133b = comparator;
        this.f29134c = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f29132a) {
            case 0:
                java.util.Comparator comparator = this.f29133b;
                java.util.Comparator comparator2 = (java.util.Comparator) this.f29134c;
                int iCompare = comparator.compare(obj, obj2);
                return iCompare != 0 ? iCompare : comparator2.compare(obj, obj2);
            default:
                java.util.Comparator comparator3 = this.f29133b;
                Function function = (Function) this.f29134c;
                return comparator3.compare(function.apply(obj), function.apply(obj2));
        }
    }
}
