package jc;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    @NotNull
    public static final Pair<ProtoBuf$PackageFragment, a> readBuiltinsPackageFragment(@NotNull InputStream inputStream) throws IllegalAccessException, IOException, InvocationTargetException {
        ProtoBuf$PackageFragment from;
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        try {
            a from2 = a.Companion.readFrom(inputStream);
            if (from2.isCompatibleWithCurrentCompilerVersion()) {
                f fVarNewInstance = f.newInstance();
                b.registerAllExtensions(fVarNewInstance);
                from = ProtoBuf$PackageFragment.parseFrom(inputStream, fVarNewInstance);
            } else {
                from = null;
            }
            Pair<ProtoBuf$PackageFragment, a> pair = m.to(from, from2);
            kotlin.io.b.closeFinally(inputStream, null);
            return pair;
        } finally {
        }
    }
}
