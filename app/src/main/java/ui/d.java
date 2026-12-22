package ui;

import org.junit.runner.Description;

/* JADX INFO: loaded from: classes7.dex */
public class d extends org.junit.runner.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f46713a;

    public d(Class<?> cls) {
        this.f46713a = cls;
    }

    @Override // org.junit.runner.h, org.junit.runner.b
    public Description getDescription() {
        return Description.createSuiteDescription(this.f46713a);
    }

    @Override // org.junit.runner.h
    public void run(aj.b bVar) {
        bVar.fireTestIgnored(getDescription());
    }
}
