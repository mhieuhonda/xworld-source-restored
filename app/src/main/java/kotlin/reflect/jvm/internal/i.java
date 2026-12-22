package kotlin.reflect.jvm.internal;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public class i implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f30661a;

    public i(Function2 function2) {
        this.f30661a = function2;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return KDeclarationContainerImpl.c(this.f30661a, obj, obj2);
    }
}
