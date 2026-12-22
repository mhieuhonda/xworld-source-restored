package org.komputing.kbase58;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0015\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
final class Base58Kt$alphabetIndices$2 extends Lambda implements Function0<int[]> {
    public static final Base58Kt$alphabetIndices$2 INSTANCE = new Base58Kt$alphabetIndices$2();

    public Base58Kt$alphabetIndices$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final int[] invoke() {
        int[] iArr = new int[128];
        for (int i10 = 0; i10 < 128; i10++) {
            iArr[i10] = e0.indexOf$default((CharSequence) "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz", (char) i10, 0, false, 6, (Object) null);
        }
        return iArr;
    }
}
