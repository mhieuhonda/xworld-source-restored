package l5;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.e;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f32869a;

    public b(@NotNull Function1<? super CorruptionException, Object> produceNewData) {
        Intrinsics.checkNotNullParameter(produceNewData, "produceNewData");
        this.f32869a = produceNewData;
    }

    @Override // androidx.datastore.core.e
    public Object handleCorruption(@NotNull CorruptionException corruptionException, @NotNull kotlin.coroutines.e<Object> eVar) throws IOException {
        return this.f32869a.invoke(corruptionException);
    }
}
