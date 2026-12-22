package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class a implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f30622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f30623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.i f30624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.i f30625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f30626e;

    public a(Class cls, Map map, kotlin.i iVar, kotlin.i iVar2, List list) {
        this.f30622a = cls;
        this.f30623b = map;
        this.f30624c = iVar;
        this.f30625d = iVar2;
        this.f30626e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return AnnotationConstructorCallerKt.e(this.f30622a, this.f30623b, this.f30624c, this.f30625d, this.f30626e, obj, method, objArr);
    }
}
