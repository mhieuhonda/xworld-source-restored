package ga;

import com.tinder.scarlet.internal.connection.Connection;
import com.tinder.scarlet.internal.servicemethod.k;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Connection f25171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f25172b;

    /* JADX INFO: renamed from: ga.a$a, reason: collision with other inner class name */
    public static final class C0379a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Connection.Factory f25173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final k.a f25174b;

        public C0379a(@NotNull Connection.Factory connectionFactory, @NotNull k.a serviceMethodExecutorFactory) {
            Intrinsics.checkNotNullParameter(connectionFactory, "connectionFactory");
            Intrinsics.checkNotNullParameter(serviceMethodExecutorFactory, "serviceMethodExecutorFactory");
            this.f25173a = connectionFactory;
            this.f25174b = serviceMethodExecutorFactory;
        }

        public final void a(Class cls) {
            if (!cls.isInterface()) {
                throw new IllegalArgumentException("Service declarations must be interfaces.");
            }
            Class<?>[] interfaces = cls.getInterfaces();
            Intrinsics.checkNotNullExpressionValue(interfaces, "service.interfaces");
            if (interfaces.length != 0) {
                throw new IllegalArgumentException("Service interfaces must not extend other interfaces.");
            }
        }

        @NotNull
        public final a create(@NotNull Class<?> serviceInterface) {
            Intrinsics.checkNotNullParameter(serviceInterface, "serviceInterface");
            a(serviceInterface);
            Connection connectionCreate = this.f25173a.create();
            return new a(connectionCreate, this.f25174b.create(serviceInterface, connectionCreate));
        }
    }

    public a(@NotNull Connection connection, @NotNull k serviceMethodExecutor) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(serviceMethodExecutor, "serviceMethodExecutor");
        this.f25171a = connection;
        this.f25172b = serviceMethodExecutor;
    }

    @NotNull
    public final Object execute(@NotNull Method method, @NotNull Object[] args) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(args, "args");
        return this.f25172b.execute(method, args);
    }

    public final void startForever() {
        this.f25171a.startForever();
    }
}
