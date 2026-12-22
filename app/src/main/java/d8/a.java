package d8;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends c {
    public a(String str) {
        super(Float.class, str);
    }

    public abstract void setValue(Object obj, float f10);

    @Override // d8.c
    public final void set(Object obj, Float f10) {
        setValue(obj, f10.floatValue());
    }
}
