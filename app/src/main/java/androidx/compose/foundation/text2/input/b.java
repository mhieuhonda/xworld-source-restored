package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text2.input.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    @NotNull
    public static final a mask(@NotNull a.C0093a c0093a, char c10) {
        return new j(c10);
    }

    @NotNull
    public static final CharSequence toVisualText(@NotNull n nVar, @NotNull a aVar, @NotNull androidx.compose.foundation.text2.input.internal.p pVar) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        boolean z10 = false;
        int i11 = 0;
        while (i10 < nVar.length()) {
            int iCodePointAt = androidx.compose.foundation.text2.input.internal.e.codePointAt(nVar, i10);
            int iTransform = aVar.transform(i11, iCodePointAt);
            int iCharCount = androidx.compose.foundation.text2.input.internal.e.charCount(iCodePointAt);
            if (iTransform != iCodePointAt) {
                pVar.recordEditOperation(sb2.length(), sb2.length() + iCharCount, androidx.compose.foundation.text2.input.internal.e.charCount(iTransform));
                z10 = true;
            }
            androidx.compose.foundation.text.o.appendCodePointX(sb2, iTransform);
            i10 += iCharCount;
            i11++;
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return z10 ? string : nVar;
    }
}
