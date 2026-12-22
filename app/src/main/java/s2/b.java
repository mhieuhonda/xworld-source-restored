package s2;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    public interface a {
        void onRemove(Object obj);
    }

    Object dequeue();

    void enqueue(Object obj);

    int getMaxCapacity();

    boolean isEmpty();
}
