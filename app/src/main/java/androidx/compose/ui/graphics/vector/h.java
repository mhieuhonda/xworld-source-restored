package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.a1;
import androidx.compose.ui.graphics.c5;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9053a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f9054b = new float[64];

    public static /* synthetic */ c5 toPath$default(h hVar, c5 c5Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c5Var = a1.Path();
        }
        return hVar.toPath(c5Var);
    }

    @NotNull
    public final h addPathNodes(@NotNull List<? extends f> list) {
        this.f9053a.addAll(list);
        return this;
    }

    public final void clear() {
        this.f9053a.clear();
    }

    @NotNull
    public final h parsePathString(@NotNull String str) {
        int i10;
        char cCharAt;
        int i11;
        this.f9053a.clear();
        int length = str.length();
        int i12 = 0;
        while (i12 < length && Intrinsics.compare((int) str.charAt(i12), 32) <= 0) {
            i12++;
        }
        while (length > i12 && Intrinsics.compare((int) str.charAt(length - 1), 32) <= 0) {
            length--;
        }
        int i13 = 0;
        while (i12 < length) {
            while (true) {
                i10 = i12 + 1;
                cCharAt = str.charAt(i12);
                int i14 = cCharAt | org.apache.http.message.r.SP;
                if ((i14 - 97) * (i14 - 122) <= 0 && i14 != 101) {
                    break;
                }
                if (i10 >= length) {
                    cCharAt = 0;
                    break;
                }
                i12 = i10;
            }
            if (cCharAt != 0) {
                if ((cCharAt | org.apache.http.message.r.SP) != 122) {
                    i13 = 0;
                    while (true) {
                        if (i10 >= length || Intrinsics.compare((int) str.charAt(i10), 32) > 0) {
                            long jNextFloat = b.nextFloat(str, i10, length);
                            i11 = (int) (jNextFloat >>> 32);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jNextFloat & 4294967295L));
                            if (!Float.isNaN(fIntBitsToFloat)) {
                                float[] fArr = this.f9054b;
                                int i15 = i13 + 1;
                                fArr[i13] = fIntBitsToFloat;
                                if (i15 >= fArr.length) {
                                    float[] fArr2 = new float[i15 * 2];
                                    this.f9054b = fArr2;
                                    kotlin.collections.p.copyInto(fArr, fArr2, 0, 0, fArr.length);
                                }
                                i13 = i15;
                            }
                            while (i11 < length && str.charAt(i11) == ',') {
                                i11++;
                            }
                            if (i11 >= length || Float.isNaN(fIntBitsToFloat)) {
                                break;
                            }
                            i10 = i11;
                        } else {
                            i10++;
                        }
                    }
                    i10 = i11;
                }
                g.addPathNodes(cCharAt, this.f9053a, this.f9054b, i13);
            }
            i12 = i10;
        }
        return this;
    }

    @NotNull
    public final List<f> toNodes() {
        return this.f9053a;
    }

    @NotNull
    public final c5 toPath(@NotNull c5 c5Var) {
        return i.toPath(this.f9053a, c5Var);
    }
}
