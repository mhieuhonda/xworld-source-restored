package t3;

/* JADX INFO: loaded from: classes.dex */
public final class w extends u {
    public static final int $stable = 0;

    @Override // java.util.Iterator
    public Object next() {
        x3.a.m6811assert(hasNextKey());
        setIndex(getIndex() + 2);
        return getBuffer()[getIndex() - 2];
    }
}
