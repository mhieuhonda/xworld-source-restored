package org.web3j.abi.datatypes;

import j$.util.Objects;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f37255a;
    protected final List<s> value;

    public c(Class cls, s... sVarArr) {
        this(cls, Arrays.asList(sVarArr));
    }

    public final void a(Class cls, List list) {
        Objects.requireNonNull(cls);
        Objects.requireNonNull(list);
    }

    @Override // org.web3j.abi.datatypes.s
    public int bytes32PaddedLength() {
        Iterator<s> it = this.value.iterator();
        int iBytes32PaddedLength = 0;
        while (it.hasNext()) {
            iBytes32PaddedLength += it.next().bytes32PaddedLength();
        }
        return iBytes32PaddedLength;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f37255a.equals(cVar.f37255a)) {
            return Objects.equals(this.value, cVar.value);
        }
        return false;
    }

    public Class<s> getComponentType() {
        return this.f37255a;
    }

    @Override // org.web3j.abi.datatypes.s
    public abstract String getTypeAsString();

    public int hashCode() {
        int iHashCode = this.f37255a.hashCode() * 31;
        List<s> list = this.value;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public c(Class cls, List list) {
        a(cls, list);
        this.f37255a = cls;
        this.value = list;
    }

    @Override // org.web3j.abi.datatypes.s
    public List<s> getValue() {
        return this.value;
    }
}
