package org.apache.http.protocol;

import java.io.IOException;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.s;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.p[] f34952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s[] f34953b;

    public m(org.apache.http.p[] pVarArr, s[] sVarArr) {
        if (pVarArr != null) {
            int length = pVarArr.length;
            org.apache.http.p[] pVarArr2 = new org.apache.http.p[length];
            this.f34952a = pVarArr2;
            System.arraycopy(pVarArr, 0, pVarArr2, 0, length);
        } else {
            this.f34952a = new org.apache.http.p[0];
        }
        if (sVarArr == null) {
            this.f34953b = new s[0];
            return;
        }
        int length2 = sVarArr.length;
        s[] sVarArr2 = new s[length2];
        this.f34953b = sVarArr2;
        System.arraycopy(sVarArr, 0, sVarArr2, 0, length2);
    }

    @Override // org.apache.http.protocol.h, org.apache.http.p
    public void process(org.apache.http.o oVar, f fVar) throws HttpException, IOException {
        for (org.apache.http.p pVar : this.f34952a) {
            pVar.process(oVar, fVar);
        }
    }

    @Override // org.apache.http.protocol.h, org.apache.http.s
    public void process(org.apache.http.q qVar, f fVar) throws HttpException, IOException {
        for (s sVar : this.f34953b) {
            sVar.process(qVar, fVar);
        }
    }

    public m(List<org.apache.http.p> list, List<s> list2) {
        if (list != null) {
            this.f34952a = (org.apache.http.p[]) list.toArray(new org.apache.http.p[list.size()]);
        } else {
            this.f34952a = new org.apache.http.p[0];
        }
        if (list2 != null) {
            this.f34953b = (s[]) list2.toArray(new s[list2.size()]);
        } else {
            this.f34953b = new s[0];
        }
    }

    @Deprecated
    public m(k kVar, l lVar) {
        if (kVar != null) {
            int requestInterceptorCount = kVar.getRequestInterceptorCount();
            this.f34952a = new org.apache.http.p[requestInterceptorCount];
            for (int i10 = 0; i10 < requestInterceptorCount; i10++) {
                this.f34952a[i10] = kVar.getRequestInterceptor(i10);
            }
        } else {
            this.f34952a = new org.apache.http.p[0];
        }
        if (lVar != null) {
            int responseInterceptorCount = lVar.getResponseInterceptorCount();
            this.f34953b = new s[responseInterceptorCount];
            for (int i11 = 0; i11 < responseInterceptorCount; i11++) {
                this.f34953b[i11] = lVar.getResponseInterceptor(i11);
            }
            return;
        }
        this.f34953b = new s[0];
    }

    public m(org.apache.http.p... pVarArr) {
        this(pVarArr, (s[]) null);
    }

    public m(s... sVarArr) {
        this((org.apache.http.p[]) null, sVarArr);
    }
}
