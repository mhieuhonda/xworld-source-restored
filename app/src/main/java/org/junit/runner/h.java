package org.junit.runner;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h implements b {
    @Override // org.junit.runner.b
    public abstract Description getDescription();

    public abstract void run(aj.b bVar);

    public int testCount() {
        return getDescription().testCount();
    }
}
