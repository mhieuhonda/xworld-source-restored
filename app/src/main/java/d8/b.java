package d8;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends c {
    public b(String str) {
        super(Integer.class, str);
    }

    public abstract void setValue(Object obj, int i10);

    @Override // d8.c
    public final void set(Object obj, Integer num) {
        num.intValue();
        set(obj, num);
    }
}
