package yd;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AtomicInteger f47913a = new AtomicInteger();

    public int getKey() {
        return this.f47913a.get();
    }

    public void refresh() {
        if (this.f47913a.get() == Integer.MAX_VALUE) {
            this.f47913a.set(0);
        } else {
            this.f47913a.addAndGet(1);
        }
    }
}
