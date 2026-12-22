package org.spongycastle.asn1;

import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vector f36600a = new Vector();

    public void add(f fVar) {
        this.f36600a.addElement(fVar);
    }

    public void addAll(g gVar) {
        Enumeration enumerationElements = gVar.f36600a.elements();
        while (enumerationElements.hasMoreElements()) {
            this.f36600a.addElement(enumerationElements.nextElement());
        }
    }

    public f get(int i10) {
        return (f) this.f36600a.elementAt(i10);
    }

    public int size() {
        return this.f36600a.size();
    }
}
