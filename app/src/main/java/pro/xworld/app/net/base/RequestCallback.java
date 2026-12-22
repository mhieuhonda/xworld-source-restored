package pro.xworld.app.net.base;

/* JADX INFO: loaded from: classes7.dex */
public interface RequestCallback<T> {
    void onError();

    void onFailed(int i10, String str, String str2);

    void onSuccessed(T t10);
}
