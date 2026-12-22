package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.n0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f6071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6073c;

    public d0(@NotNull n0 n0Var, int i10, int i11) {
        this.f6071a = n0Var;
        this.f6072b = i10;
        this.f6073c = i11;
    }

    @Override // androidx.compose.ui.text.input.n0
    public int originalToTransformed(int i10) {
        int iOriginalToTransformed = this.f6071a.originalToTransformed(i10);
        if (iOriginalToTransformed >= 0 && iOriginalToTransformed <= this.f6073c) {
            return iOriginalToTransformed;
        }
        throw new IllegalStateException(("OffsetMapping.originalToTransformed returned invalid mapping: " + i10 + " -> " + iOriginalToTransformed + " is not in range of transformed text [0, " + this.f6073c + kotlinx.serialization.json.internal.b.END_LIST).toString());
    }

    @Override // androidx.compose.ui.text.input.n0
    public int transformedToOriginal(int i10) {
        int iTransformedToOriginal = this.f6071a.transformedToOriginal(i10);
        if (iTransformedToOriginal >= 0 && iTransformedToOriginal <= this.f6072b) {
            return iTransformedToOriginal;
        }
        throw new IllegalStateException(("OffsetMapping.transformedToOriginal returned invalid mapping: " + i10 + " -> " + iTransformedToOriginal + " is not in range of original text [0, " + this.f6072b + kotlinx.serialization.json.internal.b.END_LIST).toString());
    }
}
