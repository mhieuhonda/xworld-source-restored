package ti;

/* JADX INFO: loaded from: classes7.dex */
public class d extends b {
    public Object fDelta;

    public d(double d10) {
        this.fDelta = Double.valueOf(d10);
    }

    @Override // ti.b
    public void assertElementsEqual(Object obj, Object obj2) {
        if (obj instanceof Double) {
            si.c.assertEquals(((Double) obj).doubleValue(), ((Double) obj2).doubleValue(), ((Double) this.fDelta).doubleValue());
        } else {
            si.c.assertEquals(((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Float) this.fDelta).floatValue());
        }
    }

    public d(float f10) {
        this.fDelta = Float.valueOf(f10);
    }
}
