package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public interface f {
    void clear();

    void down(Object obj);

    Object getCurrent();

    void insertBottomUp(int i10, Object obj);

    void insertTopDown(int i10, Object obj);

    void move(int i10, int i11, int i12);

    void onBeginChanges();

    void onEndChanges();

    void remove(int i10, int i11);

    void up();
}
