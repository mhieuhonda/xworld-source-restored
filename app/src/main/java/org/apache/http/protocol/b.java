package org.apache.http.protocol;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.s;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements h, k, l, Cloneable {
    protected final List<org.apache.http.p> requestInterceptors = new ArrayList();
    protected final List<s> responseInterceptors = new ArrayList();

    public void addInterceptor(org.apache.http.p pVar) {
        addRequestInterceptor(pVar);
    }

    @Override // org.apache.http.protocol.k
    public void addRequestInterceptor(org.apache.http.p pVar) {
        if (pVar == null) {
            return;
        }
        this.requestInterceptors.add(pVar);
    }

    @Override // org.apache.http.protocol.l
    public void addResponseInterceptor(s sVar, int i10) {
        if (sVar == null) {
            return;
        }
        this.responseInterceptors.add(i10, sVar);
    }

    public void clearInterceptors() {
        clearRequestInterceptors();
        clearResponseInterceptors();
    }

    @Override // org.apache.http.protocol.k
    public void clearRequestInterceptors() {
        this.requestInterceptors.clear();
    }

    @Override // org.apache.http.protocol.l
    public void clearResponseInterceptors() {
        this.responseInterceptors.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        b bVar = (b) super.clone();
        copyInterceptors(bVar);
        return bVar;
    }

    public b copy() {
        b bVar = new b();
        copyInterceptors(bVar);
        return bVar;
    }

    public void copyInterceptors(b bVar) {
        bVar.requestInterceptors.clear();
        bVar.requestInterceptors.addAll(this.requestInterceptors);
        bVar.responseInterceptors.clear();
        bVar.responseInterceptors.addAll(this.responseInterceptors);
    }

    @Override // org.apache.http.protocol.k
    public org.apache.http.p getRequestInterceptor(int i10) {
        if (i10 < 0 || i10 >= this.requestInterceptors.size()) {
            return null;
        }
        return this.requestInterceptors.get(i10);
    }

    @Override // org.apache.http.protocol.k
    public int getRequestInterceptorCount() {
        return this.requestInterceptors.size();
    }

    @Override // org.apache.http.protocol.l
    public s getResponseInterceptor(int i10) {
        if (i10 < 0 || i10 >= this.responseInterceptors.size()) {
            return null;
        }
        return this.responseInterceptors.get(i10);
    }

    @Override // org.apache.http.protocol.l
    public int getResponseInterceptorCount() {
        return this.responseInterceptors.size();
    }

    @Override // org.apache.http.protocol.h, org.apache.http.p
    public void process(org.apache.http.o oVar, f fVar) throws HttpException, IOException {
        Iterator<org.apache.http.p> it = this.requestInterceptors.iterator();
        while (it.hasNext()) {
            it.next().process(oVar, fVar);
        }
    }

    @Override // org.apache.http.protocol.k
    public void removeRequestInterceptorByClass(Class<? extends org.apache.http.p> cls) {
        Iterator<org.apache.http.p> it = this.requestInterceptors.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(cls)) {
                it.remove();
            }
        }
    }

    @Override // org.apache.http.protocol.l
    public void removeResponseInterceptorByClass(Class<? extends s> cls) {
        Iterator<s> it = this.responseInterceptors.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(cls)) {
                it.remove();
            }
        }
    }

    @Override // org.apache.http.protocol.k, org.apache.http.protocol.l
    public void setInterceptors(List<?> list) {
        jf.a.notNull(list, "Inteceptor list");
        this.requestInterceptors.clear();
        this.responseInterceptors.clear();
        for (Object obj : list) {
            if (obj instanceof org.apache.http.p) {
                addInterceptor((org.apache.http.p) obj);
            }
            if (obj instanceof s) {
                addInterceptor((s) obj);
            }
        }
    }

    public void addInterceptor(org.apache.http.p pVar, int i10) {
        addRequestInterceptor(pVar, i10);
    }

    @Override // org.apache.http.protocol.k
    public void addRequestInterceptor(org.apache.http.p pVar, int i10) {
        if (pVar == null) {
            return;
        }
        this.requestInterceptors.add(i10, pVar);
    }

    @Override // org.apache.http.protocol.l
    public void addResponseInterceptor(s sVar) {
        if (sVar == null) {
            return;
        }
        this.responseInterceptors.add(sVar);
    }

    public void addInterceptor(s sVar) {
        addResponseInterceptor(sVar);
    }

    @Override // org.apache.http.protocol.h, org.apache.http.s
    public void process(org.apache.http.q qVar, f fVar) throws HttpException, IOException {
        Iterator<s> it = this.responseInterceptors.iterator();
        while (it.hasNext()) {
            it.next().process(qVar, fVar);
        }
    }

    public void addInterceptor(s sVar, int i10) {
        addResponseInterceptor(sVar, i10);
    }
}
