package j$.time.format;

/* JADX INFO: renamed from: j$.time.format.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1211c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f28807a;

    public C1211c(char c10) {
        this.f28807a = c10;
    }

    @Override // j$.time.format.e
    public final boolean e(w wVar, StringBuilder sb2) {
        sb2.append(this.f28807a);
        return true;
    }

    @Override // j$.time.format.e
    public final int f(u uVar, CharSequence charSequence, int i10) {
        if (i10 == charSequence.length()) {
            return ~i10;
        }
        char cCharAt = charSequence.charAt(i10);
        char c10 = this.f28807a;
        return (cCharAt == c10 || (!uVar.f28857b && (Character.toUpperCase(cCharAt) == Character.toUpperCase(c10) || Character.toLowerCase(cCharAt) == Character.toLowerCase(c10)))) ? i10 + 1 : ~i10;
    }

    public final String toString() {
        char c10 = this.f28807a;
        if (c10 == '\'') {
            return "''";
        }
        return "'" + c10 + "'";
    }
}
