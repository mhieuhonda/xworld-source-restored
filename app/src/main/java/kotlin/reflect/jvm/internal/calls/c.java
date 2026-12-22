package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface c {

    public static final class a {
        public static <M extends Member> void checkArguments(@NotNull c cVar, @NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            if (e.getArity(cVar) == args.length) {
                return;
            }
            throw new IllegalArgumentException("Callable expects " + e.getArity(cVar) + " arguments, but " + args.length + " were provided.");
        }
    }

    Object call(@NotNull Object[] objArr);

    /* JADX INFO: renamed from: getMember */
    Member mo5006getMember();

    @NotNull
    List<Type> getParameterTypes();

    @NotNull
    Type getReturnType();
}
