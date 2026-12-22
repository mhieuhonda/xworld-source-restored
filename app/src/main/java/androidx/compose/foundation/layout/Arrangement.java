package androidx.compose.foundation.layout;

import androidx.compose.ui.c;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class Arrangement {
    public static final int $stable = 0;

    @NotNull
    public static final Arrangement INSTANCE = new Arrangement();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f5052a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f5053b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f5054c = new k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f5055d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f5056e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f5057f = new h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f5058g = new g();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f5059h = new f();

    public static final class Absolute {
        public static final int $stable = 0;

        @NotNull
        public static final Absolute INSTANCE = new Absolute();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f5060a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f5061b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f5062c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f5063d = new e();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f5064e = new f();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final d f5065f = new d();

        public static final class a implements d {
            @Override // androidx.compose.foundation.layout.Arrangement.d
            public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
                Arrangement.INSTANCE.placeCenter$foundation_layout_release(i10, iArr, iArr2, false);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.d
            /* JADX INFO: renamed from: getSpacing-D9Ej5fM, reason: not valid java name */
            public /* bridge */ /* synthetic */ float mo506getSpacingD9Ej5fM() {
                return androidx.compose.foundation.layout.g.a(this);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#Center";
            }
        }

        public static final class b implements d {
            @Override // androidx.compose.foundation.layout.Arrangement.d
            public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
                Arrangement.INSTANCE.placeLeftOrTop$foundation_layout_release(iArr, iArr2, false);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.d
            /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
            public /* bridge */ /* synthetic */ float mo506getSpacingD9Ej5fM() {
                return androidx.compose.foundation.layout.g.a(this);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#Left";
            }
        }

        public static final class c implements d {
            @Override // androidx.compose.foundation.layout.Arrangement.d
            public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
                Arrangement.INSTANCE.placeRightOrBottom$foundation_layout_release(i10, iArr, iArr2, false);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.d
            /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
            public /* bridge */ /* synthetic */ float mo506getSpacingD9Ej5fM() {
                return androidx.compose.foundation.layout.g.a(this);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#Right";
            }
        }

        public static final class d implements d {
            @Override // androidx.compose.foundation.layout.Arrangement.d
            public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
                Arrangement.INSTANCE.placeSpaceAround$foundation_layout_release(i10, iArr, iArr2, false);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.d
            /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
            public /* bridge */ /* synthetic */ float mo506getSpacingD9Ej5fM() {
                return androidx.compose.foundation.layout.g.a(this);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#SpaceAround";
            }
        }

        public static final class e implements d {
            @Override // androidx.compose.foundation.layout.Arrangement.d
            public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
                Arrangement.INSTANCE.placeSpaceBetween$foundation_layout_release(i10, iArr, iArr2, false);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.d
            /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
            public /* bridge */ /* synthetic */ float mo506getSpacingD9Ej5fM() {
                return androidx.compose.foundation.layout.g.a(this);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#SpaceBetween";
            }
        }

        public static final class f implements d {
            @Override // androidx.compose.foundation.layout.Arrangement.d
            public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
                Arrangement.INSTANCE.placeSpaceEvenly$foundation_layout_release(i10, iArr, iArr2, false);
            }

            @Override // androidx.compose.foundation.layout.Arrangement.d
            /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
            public /* bridge */ /* synthetic */ float mo506getSpacingD9Ej5fM() {
                return androidx.compose.foundation.layout.g.a(this);
            }

            @NotNull
            public String toString() {
                return "AbsoluteArrangement#SpaceEvenly";
            }
        }

        public static /* synthetic */ void getCenter$annotations() {
        }

        public static /* synthetic */ void getLeft$annotations() {
        }

        public static /* synthetic */ void getRight$annotations() {
        }

        public static /* synthetic */ void getSpaceAround$annotations() {
        }

        public static /* synthetic */ void getSpaceBetween$annotations() {
        }

        public static /* synthetic */ void getSpaceEvenly$annotations() {
        }

        @NotNull
        public final d aligned(@NotNull final c.b bVar) {
            return new i(o4.i.m5602constructorimpl(0), false, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$aligned$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
                    return invoke(num.intValue(), layoutDirection);
                }

                @NotNull
                public final Integer invoke(int i10, @NotNull LayoutDirection layoutDirection) {
                    return Integer.valueOf(bVar.align(0, i10, layoutDirection));
                }
            }, null);
        }

        @NotNull
        public final d getCenter() {
            return f5061b;
        }

        @NotNull
        public final d getLeft() {
            return f5060a;
        }

        @NotNull
        public final d getRight() {
            return f5062c;
        }

        @NotNull
        public final d getSpaceAround() {
            return f5065f;
        }

        @NotNull
        public final d getSpaceBetween() {
            return f5063d;
        }

        @NotNull
        public final d getSpaceEvenly() {
            return f5064e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* JADX INFO: renamed from: spacedBy-0680j_4, reason: not valid java name */
        public final e m503spacedBy0680j_4(float f10) {
            return new i(f10, false, null, 0 == true ? 1 : 0);
        }

        @NotNull
        /* JADX INFO: renamed from: spacedBy-D5KLDUw, reason: not valid java name */
        public final d m504spacedByD5KLDUw(float f10, @NotNull final c.b bVar) {
            return new i(f10, false, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$spacedBy$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
                    return invoke(num.intValue(), layoutDirection);
                }

                @NotNull
                public final Integer invoke(int i10, @NotNull LayoutDirection layoutDirection) {
                    return Integer.valueOf(bVar.align(0, i10, layoutDirection));
                }
            }, null);
        }

        @NotNull
        /* JADX INFO: renamed from: spacedBy-D5KLDUw, reason: not valid java name */
        public final l m505spacedByD5KLDUw(float f10, @NotNull final c.InterfaceC0137c interfaceC0137c) {
            return new i(f10, false, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$spacedBy$2
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(int i10, @NotNull LayoutDirection layoutDirection) {
                    return Integer.valueOf(interfaceC0137c.align(0, i10));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
                    return invoke(num.intValue(), layoutDirection);
                }
            }, null);
        }
    }

    public static final class a implements l {
        @Override // androidx.compose.foundation.layout.Arrangement.l
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull int[] iArr2) {
            Arrangement.INSTANCE.placeRightOrBottom$foundation_layout_release(i10, iArr, iArr2, false);
        }

        @Override // androidx.compose.foundation.layout.Arrangement.l
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM, reason: not valid java name */
        public /* bridge */ /* synthetic */ float mo507getSpacingD9Ej5fM() {
            return androidx.compose.foundation.layout.i.a(this);
        }

        @NotNull
        public String toString() {
            return "Arrangement#Bottom";
        }
    }

    public static final class c implements d {
        @Override // androidx.compose.foundation.layout.Arrangement.d
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.INSTANCE.placeRightOrBottom$foundation_layout_release(i10, iArr, iArr2, false);
            } else {
                Arrangement.INSTANCE.placeLeftOrTop$foundation_layout_release(iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.d
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public /* bridge */ /* synthetic */ float mo506getSpacingD9Ej5fM() {
            return androidx.compose.foundation.layout.g.a(this);
        }

        @NotNull
        public String toString() {
            return "Arrangement#End";
        }
    }

    public interface d {
        void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2);

        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        float mo506getSpacingD9Ej5fM();
    }

    public interface e extends d, l {
        @Override // androidx.compose.foundation.layout.Arrangement.d
        /* synthetic */ void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2);

        /* synthetic */ void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull int[] iArr2);

        @Override // androidx.compose.foundation.layout.Arrangement.d
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        float mo506getSpacingD9Ej5fM();
    }

    public static final class i implements e {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f5070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f5071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Function2 f5072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f5073d;

        public /* synthetic */ i(float f10, boolean z10, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, z10, function2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: copy-8Feqmps$default, reason: not valid java name */
        public static /* synthetic */ i m508copy8Feqmps$default(i iVar, float f10, boolean z10, Function2 function2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = iVar.f5070a;
            }
            if ((i10 & 2) != 0) {
                z10 = iVar.f5071b;
            }
            if ((i10 & 4) != 0) {
                function2 = iVar.f5072c;
            }
            return iVar.m510copy8Feqmps(f10, z10, function2);
        }

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.d
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
            int i11;
            int iMin;
            if (iArr.length == 0) {
                return;
            }
            int iMo23roundToPx0680j_4 = eVar.mo23roundToPx0680j_4(this.f5070a);
            boolean z10 = this.f5071b && layoutDirection == LayoutDirection.Rtl;
            Arrangement arrangement = Arrangement.INSTANCE;
            if (z10) {
                i11 = 0;
                iMin = 0;
                for (int length = iArr.length - 1; -1 < length; length--) {
                    int i12 = iArr[length];
                    int iMin2 = Math.min(i11, i10 - i12);
                    iArr2[length] = iMin2;
                    iMin = Math.min(iMo23roundToPx0680j_4, (i10 - iMin2) - i12);
                    i11 = iArr2[length] + i12 + iMin;
                }
            } else {
                int length2 = iArr.length;
                int i13 = 0;
                i11 = 0;
                iMin = 0;
                int i14 = 0;
                while (i13 < length2) {
                    int i15 = iArr[i13];
                    int iMin3 = Math.min(i11, i10 - i15);
                    iArr2[i14] = iMin3;
                    int iMin4 = Math.min(iMo23roundToPx0680j_4, (i10 - iMin3) - i15);
                    int i16 = iArr2[i14] + i15 + iMin4;
                    i13++;
                    iMin = iMin4;
                    i11 = i16;
                    i14++;
                }
            }
            int i17 = i11 - iMin;
            Function2 function2 = this.f5072c;
            if (function2 == null || i17 >= i10) {
                return;
            }
            int iIntValue = ((Number) function2.invoke(Integer.valueOf(i10 - i17), layoutDirection)).intValue();
            int length3 = iArr2.length;
            for (int i18 = 0; i18 < length3; i18++) {
                iArr2[i18] = iArr2[i18] + iIntValue;
            }
        }

        /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
        public final float m509component1D9Ej5fM() {
            return this.f5070a;
        }

        public final boolean component2() {
            return this.f5071b;
        }

        public final Function2<Integer, LayoutDirection, Integer> component3() {
            return this.f5072c;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-8Feqmps, reason: not valid java name */
        public final i m510copy8Feqmps(float f10, boolean z10, Function2<? super Integer, ? super LayoutDirection, Integer> function2) {
            return new i(f10, z10, function2, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return o4.i.m5607equalsimpl0(this.f5070a, iVar.f5070a) && this.f5071b == iVar.f5071b && Intrinsics.areEqual(this.f5072c, iVar.f5072c);
        }

        public final Function2<Integer, LayoutDirection, Integer> getAlignment() {
            return this.f5072c;
        }

        public final boolean getRtlMirror() {
            return this.f5071b;
        }

        /* JADX INFO: renamed from: getSpace-D9Ej5fM, reason: not valid java name */
        public final float m511getSpaceD9Ej5fM() {
            return this.f5070a;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.d
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public float mo506getSpacingD9Ej5fM() {
            return this.f5073d;
        }

        public int hashCode() {
            int iM5608hashCodeimpl = ((o4.i.m5608hashCodeimpl(this.f5070a) * 31) + androidx.compose.animation.f.a(this.f5071b)) * 31;
            Function2 function2 = this.f5072c;
            return iM5608hashCodeimpl + (function2 == null ? 0 : function2.hashCode());
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f5071b ? "" : "Absolute");
            sb2.append("Arrangement#spacedAligned(");
            sb2.append((Object) o4.i.m5613toStringimpl(this.f5070a));
            sb2.append(", ");
            sb2.append(this.f5072c);
            sb2.append(')');
            return sb2.toString();
        }

        public i(float f10, boolean z10, Function2 function2) {
            this.f5070a = f10;
            this.f5071b = z10;
            this.f5072c = function2;
            this.f5073d = f10;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.l
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull int[] iArr2) {
            arrange(eVar, i10, iArr, LayoutDirection.Ltr, iArr2);
        }
    }

    public static final class j implements d {
        @Override // androidx.compose.foundation.layout.Arrangement.d
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.INSTANCE.placeLeftOrTop$foundation_layout_release(iArr, iArr2, false);
            } else {
                Arrangement.INSTANCE.placeRightOrBottom$foundation_layout_release(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.d
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public /* bridge */ /* synthetic */ float mo506getSpacingD9Ej5fM() {
            return androidx.compose.foundation.layout.g.a(this);
        }

        @NotNull
        public String toString() {
            return "Arrangement#Start";
        }
    }

    public static final class k implements l {
        @Override // androidx.compose.foundation.layout.Arrangement.l
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull int[] iArr2) {
            Arrangement.INSTANCE.placeLeftOrTop$foundation_layout_release(iArr, iArr2, false);
        }

        @Override // androidx.compose.foundation.layout.Arrangement.l
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public /* bridge */ /* synthetic */ float mo507getSpacingD9Ej5fM() {
            return androidx.compose.foundation.layout.i.a(this);
        }

        @NotNull
        public String toString() {
            return "Arrangement#Top";
        }
    }

    public interface l {
        void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull int[] iArr2);

        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        float mo507getSpacingD9Ej5fM();
    }

    public static /* synthetic */ void getBottom$annotations() {
    }

    public static /* synthetic */ void getCenter$annotations() {
    }

    public static /* synthetic */ void getEnd$annotations() {
    }

    public static /* synthetic */ void getSpaceAround$annotations() {
    }

    public static /* synthetic */ void getSpaceBetween$annotations() {
    }

    public static /* synthetic */ void getSpaceEvenly$annotations() {
    }

    public static /* synthetic */ void getStart$annotations() {
    }

    public static /* synthetic */ void getTop$annotations() {
    }

    @NotNull
    public final d aligned(@NotNull final c.b bVar) {
        return new i(o4.i.m5602constructorimpl(0), true, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement.aligned.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
                return invoke(num.intValue(), layoutDirection);
            }

            @NotNull
            public final Integer invoke(int i10, @NotNull LayoutDirection layoutDirection) {
                return Integer.valueOf(bVar.align(0, i10, layoutDirection));
            }
        }, null);
    }

    @NotNull
    public final l getBottom() {
        return f5055d;
    }

    @NotNull
    public final e getCenter() {
        return f5056e;
    }

    @NotNull
    public final d getEnd() {
        return f5053b;
    }

    @NotNull
    public final e getSpaceAround() {
        return f5059h;
    }

    @NotNull
    public final e getSpaceBetween() {
        return f5058g;
    }

    @NotNull
    public final e getSpaceEvenly() {
        return f5057f;
    }

    @NotNull
    public final d getStart() {
        return f5052a;
    }

    @NotNull
    public final l getTop() {
        return f5054c;
    }

    public final void placeCenter$foundation_layout_release(int i10, @NotNull int[] iArr, @NotNull int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float f10 = (i10 - i12) / 2;
        if (!z10) {
            int length = iArr.length;
            int i14 = 0;
            while (i11 < length) {
                int i15 = iArr[i11];
                iArr2[i14] = vb.d.roundToInt(f10);
                f10 += i15;
                i11++;
                i14++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i16 = iArr[length2];
            iArr2[length2] = vb.d.roundToInt(f10);
            f10 += i16;
        }
    }

    public final void placeLeftOrTop$foundation_layout_release(@NotNull int[] iArr, @NotNull int[] iArr2, boolean z10) {
        int i10 = 0;
        if (!z10) {
            int length = iArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i10 < length) {
                int i13 = iArr[i10];
                iArr2[i11] = i12;
                i12 += i13;
                i10++;
                i11++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i14 = iArr[length2];
            iArr2[length2] = i10;
            i10 += i14;
        }
    }

    public final void placeRightOrBottom$foundation_layout_release(int i10, @NotNull int[] iArr, @NotNull int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        int i14 = i10 - i12;
        if (!z10) {
            int length = iArr.length;
            int i15 = 0;
            while (i11 < length) {
                int i16 = iArr[i11];
                iArr2[i15] = i14;
                i14 += i16;
                i11++;
                i15++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i17 = iArr[length2];
            iArr2[length2] = i14;
            i14 += i17;
        }
    }

    public final void placeSpaceAround$foundation_layout_release(int i10, @NotNull int[] iArr, @NotNull int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = !(iArr.length == 0) ? (i10 - i12) / iArr.length : 0.0f;
        float f10 = length / 2;
        if (z10) {
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i14 = iArr[length2];
                iArr2[length2] = vb.d.roundToInt(f10);
                f10 += i14 + length;
            }
            return;
        }
        int length3 = iArr.length;
        int i15 = 0;
        while (i11 < length3) {
            int i16 = iArr[i11];
            iArr2[i15] = vb.d.roundToInt(f10);
            f10 += i16 + length;
            i11++;
            i15++;
        }
    }

    public final void placeSpaceBetween$foundation_layout_release(int i10, @NotNull int[] iArr, @NotNull int[] iArr2, boolean z10) {
        if (iArr.length == 0) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float fMax = (i10 - i12) / Math.max(kotlin.collections.z.getLastIndex(iArr), 1);
        float f10 = (z10 && iArr.length == 1) ? fMax : 0.0f;
        if (z10) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i14 = iArr[length];
                iArr2[length] = vb.d.roundToInt(f10);
                f10 += i14 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i15 = 0;
        while (i11 < length2) {
            int i16 = iArr[i11];
            iArr2[i15] = vb.d.roundToInt(f10);
            f10 += i16 + fMax;
            i11++;
            i15++;
        }
    }

    public final void placeSpaceEvenly$foundation_layout_release(int i10, @NotNull int[] iArr, @NotNull int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = (i10 - i12) / (iArr.length + 1);
        if (z10) {
            float f10 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i14 = iArr[length2];
                iArr2[length2] = vb.d.roundToInt(f10);
                f10 += i14 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f11 = length;
        int i15 = 0;
        while (i11 < length3) {
            int i16 = iArr[i11];
            iArr2[i15] = vb.d.roundToInt(f11);
            f11 += i16 + length;
            i11++;
            i15++;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: spacedBy-0680j_4, reason: not valid java name */
    public final e m500spacedBy0680j_4(float f10) {
        return new i(f10, true, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement$spacedBy$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
                return invoke(num.intValue(), layoutDirection);
            }

            @NotNull
            public final Integer invoke(int i10, @NotNull LayoutDirection layoutDirection) {
                return Integer.valueOf(androidx.compose.ui.c.Companion.getStart().align(0, i10, layoutDirection));
            }
        }, null);
    }

    @NotNull
    /* JADX INFO: renamed from: spacedBy-D5KLDUw, reason: not valid java name */
    public final d m501spacedByD5KLDUw(float f10, @NotNull final c.b bVar) {
        return new i(f10, true, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement$spacedBy$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
                return invoke(num.intValue(), layoutDirection);
            }

            @NotNull
            public final Integer invoke(int i10, @NotNull LayoutDirection layoutDirection) {
                return Integer.valueOf(bVar.align(0, i10, layoutDirection));
            }
        }, null);
    }

    @NotNull
    /* JADX INFO: renamed from: spacedBy-D5KLDUw, reason: not valid java name */
    public final l m502spacedByD5KLDUw(float f10, @NotNull final c.InterfaceC0137c interfaceC0137c) {
        return new i(f10, false, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement$spacedBy$3
            {
                super(2);
            }

            @NotNull
            public final Integer invoke(int i10, @NotNull LayoutDirection layoutDirection) {
                return Integer.valueOf(interfaceC0137c.align(0, i10));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
                return invoke(num.intValue(), layoutDirection);
            }
        }, null);
    }

    public static final class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f5066a = o4.i.m5602constructorimpl(0);

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.d
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.INSTANCE.placeCenter$foundation_layout_release(i10, iArr, iArr2, false);
            } else {
                Arrangement.INSTANCE.placeCenter$foundation_layout_release(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.d
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public float mo506getSpacingD9Ej5fM() {
            return this.f5066a;
        }

        @NotNull
        public String toString() {
            return "Arrangement#Center";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.l
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull int[] iArr2) {
            Arrangement.INSTANCE.placeCenter$foundation_layout_release(i10, iArr, iArr2, false);
        }
    }

    public static final class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f5067a = o4.i.m5602constructorimpl(0);

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.d
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.INSTANCE.placeSpaceAround$foundation_layout_release(i10, iArr, iArr2, false);
            } else {
                Arrangement.INSTANCE.placeSpaceAround$foundation_layout_release(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.d
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public float mo506getSpacingD9Ej5fM() {
            return this.f5067a;
        }

        @NotNull
        public String toString() {
            return "Arrangement#SpaceAround";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.l
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull int[] iArr2) {
            Arrangement.INSTANCE.placeSpaceAround$foundation_layout_release(i10, iArr, iArr2, false);
        }
    }

    public static final class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f5068a = o4.i.m5602constructorimpl(0);

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.d
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.INSTANCE.placeSpaceBetween$foundation_layout_release(i10, iArr, iArr2, false);
            } else {
                Arrangement.INSTANCE.placeSpaceBetween$foundation_layout_release(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.d
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public float mo506getSpacingD9Ej5fM() {
            return this.f5068a;
        }

        @NotNull
        public String toString() {
            return "Arrangement#SpaceBetween";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.l
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull int[] iArr2) {
            Arrangement.INSTANCE.placeSpaceBetween$foundation_layout_release(i10, iArr, iArr2, false);
        }
    }

    public static final class h implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f5069a = o4.i.m5602constructorimpl(0);

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.d
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement.INSTANCE.placeSpaceEvenly$foundation_layout_release(i10, iArr, iArr2, false);
            } else {
                Arrangement.INSTANCE.placeSpaceEvenly$foundation_layout_release(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.d
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public float mo506getSpacingD9Ej5fM() {
            return this.f5069a;
        }

        @NotNull
        public String toString() {
            return "Arrangement#SpaceEvenly";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.e, androidx.compose.foundation.layout.Arrangement.l
        public void arrange(@NotNull o4.e eVar, int i10, @NotNull int[] iArr, @NotNull int[] iArr2) {
            Arrangement.INSTANCE.placeSpaceEvenly$foundation_layout_release(i10, iArr, iArr2, false);
        }
    }

    @NotNull
    public final l aligned(@NotNull final c.InterfaceC0137c interfaceC0137c) {
        return new i(o4.i.m5602constructorimpl(0), false, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement.aligned.2
            {
                super(2);
            }

            @NotNull
            public final Integer invoke(int i10, @NotNull LayoutDirection layoutDirection) {
                return Integer.valueOf(interfaceC0137c.align(0, i10));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
                return invoke(num.intValue(), layoutDirection);
            }
        }, null);
    }
}
