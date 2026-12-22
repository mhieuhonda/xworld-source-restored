package j$.util;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f29055a;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f29055a = obj;
    }
}
