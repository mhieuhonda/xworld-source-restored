package com.tinder.scarlet.internal.servicemethod;

import com.tinder.scarlet.internal.connection.Connection;
import com.tinder.scarlet.internal.servicemethod.ServiceMethod;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.c1;
import kotlin.collections.g0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f23569a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ia.a f23570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ServiceMethod.c.a f23571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ServiceMethod.Receive.a f23572c;

        public a(@NotNull ia.a runtimePlatform, @NotNull ServiceMethod.c.a sendServiceMethodFactory, @NotNull ServiceMethod.Receive.a receiveServiceMethodFactory) {
            Intrinsics.checkNotNullParameter(runtimePlatform, "runtimePlatform");
            Intrinsics.checkNotNullParameter(sendServiceMethodFactory, "sendServiceMethodFactory");
            Intrinsics.checkNotNullParameter(receiveServiceMethodFactory, "receiveServiceMethodFactory");
            this.f23570a = runtimePlatform;
            this.f23571b = sendServiceMethodFactory;
            this.f23572c = receiveServiceMethodFactory;
        }

        public final ServiceMethod.b a(Annotation annotation) {
            if (annotation instanceof oa.b) {
                return this.f23571b;
            }
            if (annotation instanceof oa.a) {
                return this.f23572c;
            }
            return null;
        }

        public final Map b(Class cls, Connection connection) {
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "declaredMethods");
            ArrayList<Method> arrayList = new ArrayList();
            for (Method it : declaredMethods) {
                ia.a aVar = this.f23570a;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (!aVar.isDefaultMethod(it)) {
                    arrayList.add(it);
                }
            }
            ArrayList arrayList2 = new ArrayList(g0.collectionSizeOrDefault(arrayList, 10));
            for (Method it2 : arrayList) {
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                arrayList2.add(c(it2, connection));
            }
            return c1.toMap(p0.zip(arrayList, arrayList2));
        }

        public final ServiceMethod c(Method method, Connection connection) {
            Annotation[] annotations = method.getAnnotations();
            Intrinsics.checkNotNullExpressionValue(annotations, "annotations");
            ArrayList arrayList = new ArrayList();
            for (Annotation it : annotations) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                ServiceMethod.b bVarA = a(it);
                if (bVarA != null) {
                    arrayList.add(bVarA);
                }
            }
            if (arrayList.size() == 1) {
                return ((ServiceMethod.b) p0.first((List) arrayList)).create(connection, method);
            }
            throw new IllegalArgumentException(("A method must have one and only one service method annotation: " + method).toString());
        }

        @NotNull
        public final k create(@NotNull Class<?> serviceInterface, @NotNull Connection connection) {
            Intrinsics.checkNotNullParameter(serviceInterface, "serviceInterface");
            Intrinsics.checkNotNullParameter(connection, "connection");
            return new k(b(serviceInterface, connection));
        }
    }

    public k(@NotNull Map<Method, ? extends ServiceMethod> serviceMethods) {
        Intrinsics.checkNotNullParameter(serviceMethods, "serviceMethods");
        this.f23569a = serviceMethods;
    }

    @NotNull
    public final Object execute(@NotNull Method method, @NotNull Object[] args) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(args, "args");
        Object obj = this.f23569a.get(method);
        if (obj == null) {
            throw new IllegalStateException("Service method not found");
        }
        ServiceMethod serviceMethod = (ServiceMethod) obj;
        if (serviceMethod instanceof ServiceMethod.c) {
            return ((ServiceMethod.c) serviceMethod).execute(args[0]);
        }
        if (serviceMethod instanceof ServiceMethod.Receive) {
            return ((ServiceMethod.Receive) serviceMethod).execute();
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final Map<Method, ServiceMethod> getServiceMethods$scarlet() {
        return this.f23569a;
    }
}
