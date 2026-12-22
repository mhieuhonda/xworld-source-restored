package n1;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: n1.a$a, reason: collision with other inner class name */
    public static final class C0479a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f33326a;

        public C0479a(Object obj) {
            this.f33326a = obj;
        }

        public final Object getValue() {
            return this.f33326a;
        }
    }

    @NotNull
    public abstract Intent createIntent(@NotNull Context context, Object obj);

    public C0479a getSynchronousResult(@NotNull Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public abstract Object parseResult(int i10, Intent intent);
}
