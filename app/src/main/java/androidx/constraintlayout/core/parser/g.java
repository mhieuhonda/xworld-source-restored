package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes3.dex */
public class g extends c {
    public g(char[] cArr) {
        super(cArr);
    }

    public static c allocate(char[] cArr) {
        return new g(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toFormattedJSON(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        addIndent(sb2, i10);
        sb2.append("'");
        sb2.append(content());
        sb2.append("'");
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toJSON() {
        return "'" + content() + "'";
    }
}
