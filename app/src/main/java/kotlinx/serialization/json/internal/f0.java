package kotlinx.serialization.json.internal;

import ad.o;
import com.alphawallet.app.C;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f32711a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f32712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32713c;

    public static final class a {

        @NotNull
        public static final a INSTANCE = new a();
    }

    public f0() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.f32712b = iArr;
        this.f32713c = -1;
    }

    public final void a() {
        int i10 = this.f32713c * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.f32711a, i10);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        this.f32711a = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.f32712b, i10);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.f32712b = iArrCopyOf;
    }

    @NotNull
    public final String getPath() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C.USD_SYMBOL);
        int i10 = this.f32713c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f32711a[i11];
            if (obj instanceof ad.f) {
                ad.f fVar = (ad.f) obj;
                if (!Intrinsics.areEqual(fVar.getKind(), o.b.INSTANCE)) {
                    int i12 = this.f32712b[i11];
                    if (i12 >= 0) {
                        sb2.append(v8.a.JWT_DELIMITER);
                        sb2.append(fVar.getElementName(i12));
                    }
                } else if (this.f32712b[i11] != -1) {
                    sb2.append("[");
                    sb2.append(this.f32712b[i11]);
                    sb2.append("]");
                }
            } else if (obj != a.INSTANCE) {
                sb2.append("[");
                sb2.append("'");
                sb2.append(obj);
                sb2.append("'");
                sb2.append("]");
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void popDescriptor() {
        int i10 = this.f32713c;
        int[] iArr = this.f32712b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            this.f32713c = i10 - 1;
        }
        int i11 = this.f32713c;
        if (i11 != -1) {
            this.f32713c = i11 - 1;
        }
    }

    public final void pushDescriptor(@NotNull ad.f sd2) {
        Intrinsics.checkNotNullParameter(sd2, "sd");
        int i10 = this.f32713c + 1;
        this.f32713c = i10;
        if (i10 == this.f32711a.length) {
            a();
        }
        this.f32711a[i10] = sd2;
    }

    public final void resetCurrentMapKey() {
        int[] iArr = this.f32712b;
        int i10 = this.f32713c;
        if (iArr[i10] == -2) {
            this.f32711a[i10] = a.INSTANCE;
        }
    }

    @NotNull
    public String toString() {
        return getPath();
    }

    public final void updateCurrentMapKey(Object obj) {
        int[] iArr = this.f32712b;
        int i10 = this.f32713c;
        if (iArr[i10] != -2) {
            int i11 = i10 + 1;
            this.f32713c = i11;
            if (i11 == this.f32711a.length) {
                a();
            }
        }
        Object[] objArr = this.f32711a;
        int i12 = this.f32713c;
        objArr[i12] = obj;
        this.f32712b[i12] = -2;
    }

    public final void updateDescriptorIndex(int i10) {
        this.f32712b[this.f32713c] = i10;
    }
}
