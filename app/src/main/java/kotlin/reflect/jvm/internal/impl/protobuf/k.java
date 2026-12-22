package kotlin.reflect.jvm.internal.impl.protobuf;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes6.dex */
public class k extends AbstractList implements RandomAccess, l {
    public static final l EMPTY = new k().getUnmodifiableView();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f31806a;

    public k() {
        this.f31806a = new ArrayList();
    }

    public static d b(Object obj) {
        return obj instanceof d ? (d) obj : obj instanceof String ? d.copyFromUtf8((String) obj) : d.copyFrom((byte[]) obj);
    }

    public static String c(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof d ? ((d) obj).toStringUtf8() : h.toStringUtf8((byte[]) obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f31806a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.l
    public d getByteString(int i10) {
        Object obj = this.f31806a.get(i10);
        d dVarB = b(obj);
        if (dVarB != obj) {
            this.f31806a.set(i10, dVarB);
        }
        return dVarB;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.l
    public List<?> getUnderlyingElements() {
        return DesugarCollections.unmodifiableList(this.f31806a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.l
    public l getUnmodifiableView() {
        return new t(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f31806a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, String str) {
        this.f31806a.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends String> collection) {
        if (collection instanceof l) {
            collection = ((l) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f31806a.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i10) {
        Object obj = this.f31806a.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String stringUtf8 = dVar.toStringUtf8();
            if (dVar.isValidUtf8()) {
                this.f31806a.set(i10, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String stringUtf82 = h.toStringUtf8(bArr);
        if (h.isValidUtf8(bArr)) {
            this.f31806a.set(i10, stringUtf82);
        }
        return stringUtf82;
    }

    @Override // java.util.AbstractList, java.util.List
    public String remove(int i10) {
        Object objRemove = this.f31806a.remove(i10);
        ((AbstractList) this).modCount++;
        return c(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public String set(int i10, String str) {
        return c(this.f31806a.set(i10, str));
    }

    public k(l lVar) {
        this.f31806a = new ArrayList(lVar.size());
        addAll(lVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.l
    public void add(d dVar) {
        this.f31806a.add(dVar);
        ((AbstractList) this).modCount++;
    }
}
