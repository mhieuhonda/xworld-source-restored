package qe;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f extends n implements org.apache.http.l {
    private org.apache.http.k entity;

    @Override // qe.b
    public Object clone() throws CloneNotSupportedException {
        f fVar = (f) super.clone();
        org.apache.http.k kVar = this.entity;
        if (kVar != null) {
            fVar.entity = (org.apache.http.k) te.a.cloneObject(kVar);
        }
        return fVar;
    }

    @Override // org.apache.http.l
    public boolean expectContinue() {
        org.apache.http.d firstHeader = getFirstHeader("Expect");
        return firstHeader != null && org.apache.http.protocol.e.EXPECT_CONTINUE.equalsIgnoreCase(firstHeader.getValue());
    }

    @Override // org.apache.http.l
    public org.apache.http.k getEntity() {
        return this.entity;
    }

    @Override // org.apache.http.l
    public void setEntity(org.apache.http.k kVar) {
        this.entity = kVar;
    }
}
