package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.types.j0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface q {

    public static final class a implements q {

        @NotNull
        public static final a INSTANCE = new a();

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.q
        public j0 getReplacementTypeForLocalClassifiers() {
            return null;
        }
    }

    j0 getReplacementTypeForLocalClassifiers();
}
