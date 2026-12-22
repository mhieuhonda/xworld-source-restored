package j$.util.concurrent;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends a implements Iterator, Enumeration {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f29085k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(k[] kVarArr, int i10, int i11, ConcurrentHashMap concurrentHashMap, int i12) {
        super(kVarArr, i10, i11, concurrentHashMap);
        this.f29085k = i12;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f29085k) {
            case 0:
                k kVar = this.f29100b;
                if (kVar == null) {
                    throw new NoSuchElementException();
                }
                Object obj = kVar.f29092b;
                this.f29080j = kVar;
                a();
                return obj;
            default:
                k kVar2 = this.f29100b;
                if (kVar2 == null) {
                    throw new NoSuchElementException();
                }
                Object obj2 = kVar2.f29093c;
                this.f29080j = kVar2;
                a();
                return obj2;
        }
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        switch (this.f29085k) {
        }
        return next();
    }
}
