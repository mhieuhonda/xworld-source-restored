package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    @NotNull
    public static final mc.e jvmMetadataVersionOrDefault(@NotNull i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        kc.a binaryVersion = iVar.getBinaryVersion();
        mc.e eVar = binaryVersion instanceof mc.e ? (mc.e) binaryVersion : null;
        return eVar == null ? mc.e.INSTANCE : eVar;
    }
}
