package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.b0;
import kotlin.reflect.jvm.internal.impl.types.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f32250a = new b0("KotlinTypeRefiner");

    @NotNull
    public static final b0 getREFINER_CAPABILITY() {
        return f32250a;
    }

    @NotNull
    public static final List<d0> refineTypes(@NotNull f fVar, @NotNull Iterable<? extends d0> types) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(types, "types");
        ArrayList arrayList = new ArrayList(g0.collectionSizeOrDefault(types, 10));
        Iterator<? extends d0> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(fVar.refineType((uc.g) it.next()));
        }
        return arrayList;
    }
}
