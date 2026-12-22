package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.kotlin.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class o {
    public static final p findKotlinClass(@NotNull n nVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b classId, @NotNull mc.e jvmMetadataVersion) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        n.a aVarFindKotlinClassOrContent = nVar.findKotlinClassOrContent(classId, jvmMetadataVersion);
        if (aVarFindKotlinClassOrContent != null) {
            return aVarFindKotlinClassOrContent.toKotlinJvmBinaryClass();
        }
        return null;
    }

    public static final p findKotlinClass(@NotNull n nVar, @NotNull hc.g javaClass, @NotNull mc.e jvmMetadataVersion) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        n.a aVarFindKotlinClassOrContent = nVar.findKotlinClassOrContent(javaClass, jvmMetadataVersion);
        if (aVarFindKotlinClassOrContent != null) {
            return aVarFindKotlinClassOrContent.toKotlinJvmBinaryClass();
        }
        return null;
    }
}
