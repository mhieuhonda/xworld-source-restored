package rj;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.koin.core.error.InstanceCreationException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public static final String ERROR_SEPARATOR = "\n\t";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pj.b f45266a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public b(@NotNull pj.b beanDefinition) {
        Intrinsics.checkNotNullParameter(beanDefinition, "beanDefinition");
        this.f45266a = beanDefinition;
    }

    public static /* synthetic */ void drop$default(b bVar, yj.b bVar2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drop");
        }
        if ((i10 & 1) != 0) {
            bVar2 = null;
        }
        bVar.drop(bVar2);
    }

    public static /* synthetic */ boolean isCreated$default(b bVar, d dVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isCreated");
        }
        if ((i10 & 1) != 0) {
            dVar = null;
        }
        return bVar.isCreated(dVar);
    }

    public Object create(@NotNull d context) throws InstanceCreationException {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getLogger().debug("| (+) '" + this.f45266a + '\'');
        try {
            uj.a parameters = context.getParameters();
            if (parameters == null) {
                parameters = uj.b.emptyParametersHolder();
            }
            return this.f45266a.getDefinition().invoke(context.getScope(), parameters);
        } catch (Exception e10) {
            String stackTrace = ck.a.INSTANCE.getStackTrace(e10);
            context.getLogger().error("* Instance creation error : could not create instance for '" + this.f45266a + "': " + stackTrace);
            throw new InstanceCreationException("Could not create instance for '" + this.f45266a + '\'', e10);
        }
    }

    public abstract void drop(yj.b bVar);

    public abstract void dropAll();

    public abstract Object get(@NotNull d dVar);

    @NotNull
    public final pj.b getBeanDefinition() {
        return this.f45266a;
    }

    public abstract boolean isCreated(d dVar);
}
