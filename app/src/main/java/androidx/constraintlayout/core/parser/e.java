package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes3.dex */
public class e extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11222c;

    public e(char[] cArr) {
        super(cArr);
        this.f11222c = Float.NaN;
    }

    public static c allocate(char[] cArr) {
        return new e(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.c
    public float getFloat() {
        if (Float.isNaN(this.f11222c)) {
            this.f11222c = Float.parseFloat(content());
        }
        return this.f11222c;
    }

    @Override // androidx.constraintlayout.core.parser.c
    public int getInt() {
        if (Float.isNaN(this.f11222c)) {
            this.f11222c = Integer.parseInt(content());
        }
        return (int) this.f11222c;
    }

    public boolean isInt() {
        float f10 = getFloat();
        return ((float) ((int) f10)) == f10;
    }

    public void putValue(float f10) {
        this.f11222c = f10;
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toFormattedJSON(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        addIndent(sb2, i10);
        float f10 = getFloat();
        int i12 = (int) f10;
        if (i12 == f10) {
            sb2.append(i12);
        } else {
            sb2.append(f10);
        }
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.c
    public String toJSON() {
        float f10 = getFloat();
        int i10 = (int) f10;
        if (i10 == f10) {
            return "" + i10;
        }
        return "" + f10;
    }

    public e(float f10) {
        super(null);
        this.f11222c = f10;
    }
}
