package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes3.dex */
public class a extends b {
    public a(char[] cArr) {
        super(cArr);
    }

    public static c allocate(char[] cArr) {
        return new a(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toFormattedJSON(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        String json = toJSON();
        if (i11 > 0 || json.length() + i10 >= c.MAX_LINE) {
            sb2.append("[\n");
            boolean z10 = true;
            for (c cVar : this.f11218c) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append(",\n");
                }
                addIndent(sb2, c.BASE_INDENT + i10);
                sb2.append(cVar.toFormattedJSON(c.BASE_INDENT + i10, i11 - 1));
            }
            sb2.append(he.f.LINE_SEPARATOR_UNIX);
            addIndent(sb2, i10);
            sb2.append("]");
        } else {
            sb2.append(json);
        }
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toJSON() {
        StringBuilder sb2 = new StringBuilder(getDebugName() + "[");
        boolean z10 = true;
        for (int i10 = 0; i10 < this.f11218c.size(); i10++) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(((c) this.f11218c.get(i10)).toJSON());
        }
        return ((Object) sb2) + "]";
    }
}
