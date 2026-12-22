package androidx.constraintlayout.core.parser;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class f extends b implements Iterable {

    public class a implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f11223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11224b = 0;

        public a(f fVar) {
            this.f11223a = fVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11224b < this.f11223a.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            d dVar = (d) this.f11223a.f11218c.get(this.f11224b);
            this.f11224b++;
            return dVar;
        }
    }

    public f(char[] cArr) {
        super(cArr);
    }

    public static f allocate(char[] cArr) {
        return new f(cArr);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new a(this);
    }

    public String toFormattedJSON() {
        return toFormattedJSON(0, 0);
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toJSON() {
        StringBuilder sb2 = new StringBuilder(getDebugName() + "{ ");
        boolean z10 = true;
        for (c cVar : this.f11218c) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(cVar.toJSON());
        }
        sb2.append(" }");
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toFormattedJSON(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder(getDebugName());
        sb2.append("{\n");
        boolean z10 = true;
        for (c cVar : this.f11218c) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(",\n");
            }
            sb2.append(cVar.toFormattedJSON(c.BASE_INDENT + i10, i11 - 1));
        }
        sb2.append(he.f.LINE_SEPARATOR_UNIX);
        addIndent(sb2, i10);
        sb2.append("}");
        return sb2.toString();
    }
}
