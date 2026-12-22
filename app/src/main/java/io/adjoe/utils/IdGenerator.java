package io.adjoe.utils;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/utils/IdGenerator;", "", "", "generateRandomId", "()Ljava/lang/String;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IdGenerator {

    @NotNull
    public static final IdGenerator INSTANCE = new IdGenerator();

    @NotNull
    public final String generateRandomId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
