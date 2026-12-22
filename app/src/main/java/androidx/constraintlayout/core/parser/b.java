package androidx.constraintlayout.core.parser;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class b extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f11218c;

    public b(char[] cArr) {
        super(cArr);
        this.f11218c = new ArrayList();
    }

    public static c allocate(char[] cArr) {
        return new b(cArr);
    }

    public void add(c cVar) {
        this.f11218c.add(cVar);
        if (CLParser.f11207d) {
            System.out.println("added element " + cVar + " to " + this);
        }
    }

    public c get(String str) throws CLParsingException {
        Iterator it = this.f11218c.iterator();
        while (it.hasNext()) {
            d dVar = (d) ((c) it.next());
            if (dVar.content().equals(str)) {
                return dVar.getValue();
            }
        }
        throw new CLParsingException("no element for key <" + str + ">", this);
    }

    public a getArray(String str) throws CLParsingException {
        c cVar = get(str);
        if (cVar instanceof a) {
            return (a) cVar;
        }
        throw new CLParsingException("no array found for key <" + str + ">, found [" + cVar.getStrClass() + "] : " + cVar, this);
    }

    public a getArrayOrNull(String str) {
        c orNull = getOrNull(str);
        if (orNull instanceof a) {
            return (a) orNull;
        }
        return null;
    }

    public boolean getBoolean(String str) throws CLParsingException {
        c cVar = get(str);
        if (cVar instanceof CLToken) {
            return ((CLToken) cVar).getBoolean();
        }
        throw new CLParsingException("no boolean found for key <" + str + ">, found [" + cVar.getStrClass() + "] : " + cVar, this);
    }

    public float getFloat(String str) throws CLParsingException {
        c cVar = get(str);
        if (cVar != null) {
            return cVar.getFloat();
        }
        throw new CLParsingException("no float found for key <" + str + ">, found [" + cVar.getStrClass() + "] : " + cVar, this);
    }

    public float getFloatOrNaN(String str) {
        c orNull = getOrNull(str);
        if (orNull instanceof e) {
            return orNull.getFloat();
        }
        return Float.NaN;
    }

    public int getInt(String str) throws CLParsingException {
        c cVar = get(str);
        if (cVar != null) {
            return cVar.getInt();
        }
        throw new CLParsingException("no int found for key <" + str + ">, found [" + cVar.getStrClass() + "] : " + cVar, this);
    }

    public f getObject(String str) throws CLParsingException {
        c cVar = get(str);
        if (cVar instanceof f) {
            return (f) cVar;
        }
        throw new CLParsingException("no object found for key <" + str + ">, found [" + cVar.getStrClass() + "] : " + cVar, this);
    }

    public f getObjectOrNull(String str) {
        c orNull = getOrNull(str);
        if (orNull instanceof f) {
            return (f) orNull;
        }
        return null;
    }

    public c getOrNull(String str) {
        Iterator it = this.f11218c.iterator();
        while (it.hasNext()) {
            d dVar = (d) ((c) it.next());
            if (dVar.content().equals(str)) {
                return dVar.getValue();
            }
        }
        return null;
    }

    public String getString(String str) throws CLParsingException {
        c cVar = get(str);
        if (cVar instanceof g) {
            return cVar.content();
        }
        throw new CLParsingException("no string found for key <" + str + ">, found [" + (cVar != null ? cVar.getStrClass() : null) + "] : " + cVar, this);
    }

    public String getStringOrNull(String str) {
        c orNull = getOrNull(str);
        if (orNull instanceof g) {
            return orNull.content();
        }
        return null;
    }

    public boolean has(String str) {
        for (c cVar : this.f11218c) {
            if ((cVar instanceof d) && ((d) cVar).content().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<String> names() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (c cVar : this.f11218c) {
            if (cVar instanceof d) {
                arrayList.add(((d) cVar).content());
            }
        }
        return arrayList;
    }

    public void put(String str, c cVar) {
        Iterator it = this.f11218c.iterator();
        while (it.hasNext()) {
            d dVar = (d) ((c) it.next());
            if (dVar.content().equals(str)) {
                dVar.set(cVar);
                return;
            }
        }
        this.f11218c.add((d) d.allocate(str, cVar));
    }

    public void putNumber(String str, float f10) {
        put(str, new e(f10));
    }

    public void remove(String str) {
        ArrayList arrayList = new ArrayList();
        for (c cVar : this.f11218c) {
            if (((d) cVar).content().equals(str)) {
                arrayList.add(cVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f11218c.remove((c) it.next());
        }
    }

    public int size() {
        return this.f11218c.size();
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (c cVar : this.f11218c) {
            if (sb2.length() > 0) {
                sb2.append("; ");
            }
            sb2.append(cVar);
        }
        return super.toString() + " = <" + ((Object) sb2) + " >";
    }

    public String getStringOrNull(int i10) {
        c orNull = getOrNull(i10);
        if (orNull instanceof g) {
            return orNull.content();
        }
        return null;
    }

    public float getFloat(int i10) throws CLParsingException {
        c cVar = get(i10);
        if (cVar != null) {
            return cVar.getFloat();
        }
        throw new CLParsingException("no float at index " + i10, this);
    }

    public int getInt(int i10) throws CLParsingException {
        c cVar = get(i10);
        if (cVar != null) {
            return cVar.getInt();
        }
        throw new CLParsingException("no int at index " + i10, this);
    }

    public c getOrNull(int i10) {
        if (i10 < 0 || i10 >= this.f11218c.size()) {
            return null;
        }
        return (c) this.f11218c.get(i10);
    }

    public c get(int i10) throws CLParsingException {
        if (i10 >= 0 && i10 < this.f11218c.size()) {
            return (c) this.f11218c.get(i10);
        }
        throw new CLParsingException("no element at index " + i10, this);
    }

    public a getArray(int i10) throws CLParsingException {
        c cVar = get(i10);
        if (cVar instanceof a) {
            return (a) cVar;
        }
        throw new CLParsingException("no array at index " + i10, this);
    }

    public boolean getBoolean(int i10) throws CLParsingException {
        c cVar = get(i10);
        if (cVar instanceof CLToken) {
            return ((CLToken) cVar).getBoolean();
        }
        throw new CLParsingException("no boolean at index " + i10, this);
    }

    public f getObject(int i10) throws CLParsingException {
        c cVar = get(i10);
        if (cVar instanceof f) {
            return (f) cVar;
        }
        throw new CLParsingException("no object at index " + i10, this);
    }

    public String getString(int i10) throws CLParsingException {
        c cVar = get(i10);
        if (cVar instanceof g) {
            return cVar.content();
        }
        throw new CLParsingException("no string at index " + i10, this);
    }
}
