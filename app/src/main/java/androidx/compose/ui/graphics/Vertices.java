package androidx.compose.ui.graphics;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class Vertices {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f8579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f8580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f8581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final short[] f8582e;

    public /* synthetic */ Vertices(int i10, List list, List list2, List list3, List list4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, list, list2, list3, list4);
    }

    public final int[] a(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = d2.m2425toArgb8_81llA(((b2) list.get(i10)).m2323unboximpl());
        }
        return iArr;
    }

    public final float[] b(List list) {
        int size = list.size() * 2;
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            long jM6857unboximpl = ((z3.f) list.get(i10 / 2)).m6857unboximpl();
            fArr[i10] = i10 % 2 == 0 ? z3.f.m6847getXimpl(jM6857unboximpl) : z3.f.m6848getYimpl(jM6857unboximpl);
        }
        return fArr;
    }

    @NotNull
    public final int[] getColors() {
        return this.f8581d;
    }

    @NotNull
    public final short[] getIndices() {
        return this.f8582e;
    }

    @NotNull
    public final float[] getPositions() {
        return this.f8579b;
    }

    @NotNull
    public final float[] getTextureCoordinates() {
        return this.f8580c;
    }

    /* JADX INFO: renamed from: getVertexMode-c2xauaI, reason: not valid java name */
    public final int m2278getVertexModec2xauaI() {
        return this.f8578a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Vertices(int i10, final List list, List list2, List list3, List list4) {
        this.f8578a = i10;
        Function1<Integer, Boolean> function1 = new Function1<Integer, Boolean>() { // from class: androidx.compose.ui.graphics.Vertices$outOfBounds$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @NotNull
            public final Boolean invoke(int i11) {
                return Boolean.valueOf(i11 < 0 || i11 >= list.size());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return invoke(num.intValue());
            }
        };
        if (list2.size() != list.size()) {
            throw new IllegalArgumentException("positions and textureCoordinates lengths must match.");
        }
        if (list3.size() != list.size()) {
            throw new IllegalArgumentException("positions and colors lengths must match.");
        }
        int size = list4.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((Boolean) function1.invoke(list4.get(i11))).booleanValue()) {
                throw new IllegalArgumentException("indices values must be valid indices in the positions list.");
            }
        }
        this.f8579b = b(list);
        this.f8580c = b(list2);
        this.f8581d = a(list3);
        int size2 = list4.size();
        short[] sArr = new short[size2];
        for (int i12 = 0; i12 < size2; i12++) {
            sArr[i12] = (short) ((Number) list4.get(i12)).intValue();
        }
        this.f8582e = sArr;
    }
}
