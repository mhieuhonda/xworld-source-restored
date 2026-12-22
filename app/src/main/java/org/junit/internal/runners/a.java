package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.h;
import org.junit.runner.notification.Failure;

/* JADX INFO: loaded from: classes7.dex */
public class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f36349b;

    public a(Class<?> cls, Throwable th2) {
        if (cls == null) {
            throw new NullPointerException("Test class cannot be null");
        }
        this.f36349b = cls;
        this.f36348a = b(th2);
    }

    public final Description a(Throwable th2) {
        return Description.createTestDescription(this.f36349b, "initializationError");
    }

    public final List b(Throwable th2) {
        return th2 instanceof InvocationTargetException ? b(th2.getCause()) : th2 instanceof org.junit.runners.model.InitializationError ? ((org.junit.runners.model.InitializationError) th2).getCauses() : th2 instanceof InitializationError ? ((InitializationError) th2).getCauses() : Arrays.asList(th2);
    }

    public final void c(Throwable th2, aj.b bVar) {
        Description descriptionA = a(th2);
        bVar.fireTestStarted(descriptionA);
        bVar.fireTestFailure(new Failure(descriptionA, th2));
        bVar.fireTestFinished(descriptionA);
    }

    @Override // org.junit.runner.h, org.junit.runner.b
    public Description getDescription() {
        Description descriptionCreateSuiteDescription = Description.createSuiteDescription(this.f36349b);
        Iterator it = this.f36348a.iterator();
        while (it.hasNext()) {
            descriptionCreateSuiteDescription.addChild(a((Throwable) it.next()));
        }
        return descriptionCreateSuiteDescription;
    }

    @Override // org.junit.runner.h
    public void run(aj.b bVar) {
        Iterator it = this.f36348a.iterator();
        while (it.hasNext()) {
            c((Throwable) it.next(), bVar);
        }
    }
}
