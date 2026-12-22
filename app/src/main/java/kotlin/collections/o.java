package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class o extends n {
    public static final void a(Object[] objArr, StringBuilder sb2, List list) {
        if (list.contains(objArr)) {
            sb2.append("[...]");
            return;
        }
        list.add(objArr);
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        int length = objArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 != 0) {
                sb2.append(", ");
            }
            Object obj = objArr[i10];
            if (obj == null) {
                sb2.append(kotlinx.serialization.json.internal.b.NULL);
            } else if (obj instanceof Object[]) {
                a((Object[]) obj, sb2, list);
                Unit unit = Unit.INSTANCE;
            } else if (obj instanceof byte[]) {
                String string = Arrays.toString((byte[]) obj);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
            } else if (obj instanceof short[]) {
                String string2 = Arrays.toString((short[]) obj);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                sb2.append(string2);
            } else if (obj instanceof int[]) {
                String string3 = Arrays.toString((int[]) obj);
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                sb2.append(string3);
            } else if (obj instanceof long[]) {
                String string4 = Arrays.toString((long[]) obj);
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                sb2.append(string4);
            } else if (obj instanceof float[]) {
                String string5 = Arrays.toString((float[]) obj);
                Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                sb2.append(string5);
            } else if (obj instanceof double[]) {
                String string6 = Arrays.toString((double[]) obj);
                Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                sb2.append(string6);
            } else if (obj instanceof char[]) {
                String string7 = Arrays.toString((char[]) obj);
                Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                sb2.append(string7);
            } else if (obj instanceof boolean[]) {
                String string8 = Arrays.toString((boolean[]) obj);
                Intrinsics.checkNotNullExpressionValue(string8, "toString(...)");
                sb2.append(string8);
            } else if (obj instanceof kotlin.o) {
                sb2.append(mb.f.m5344contentToString2csIQuQ(((kotlin.o) obj).m4969unboximpl()));
            } else if (obj instanceof kotlin.v) {
                sb2.append(mb.f.m5346contentToStringd6D3K8(((kotlin.v) obj).m5189unboximpl()));
            } else if (obj instanceof kotlin.q) {
                sb2.append(mb.f.m5345contentToStringXUkPCBk(((kotlin.q) obj).m4994unboximpl()));
            } else if (obj instanceof kotlin.s) {
                sb2.append(mb.f.m5347contentToStringuLth9ew(((kotlin.s) obj).m5034unboximpl()));
            } else {
                sb2.append(obj.toString());
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
        list.remove(f0.getLastIndex(list));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> boolean contentDeepEquals(T[] tArr, T[] tArr2) {
        if (tArr == tArr2) {
            return true;
        }
        if (tArr == 0 || tArr2 == 0 || tArr.length != tArr2.length) {
            return false;
        }
        int length = tArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Object[] objArr = tArr[i10];
            Object[] objArr2 = tArr2[i10];
            if (objArr != objArr2) {
                if (objArr == 0 || objArr2 == 0) {
                    return false;
                }
                if ((objArr instanceof Object[]) && (objArr2 instanceof Object[])) {
                    if (!contentDeepEquals(objArr, objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof byte[]) && (objArr2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) objArr, (byte[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof short[]) && (objArr2 instanceof short[])) {
                    if (!Arrays.equals((short[]) objArr, (short[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof int[]) && (objArr2 instanceof int[])) {
                    if (!Arrays.equals((int[]) objArr, (int[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof long[]) && (objArr2 instanceof long[])) {
                    if (!Arrays.equals((long[]) objArr, (long[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof float[]) && (objArr2 instanceof float[])) {
                    if (!Arrays.equals((float[]) objArr, (float[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof double[]) && (objArr2 instanceof double[])) {
                    if (!Arrays.equals((double[]) objArr, (double[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof char[]) && (objArr2 instanceof char[])) {
                    if (!Arrays.equals((char[]) objArr, (char[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof boolean[]) && (objArr2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) objArr, (boolean[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof kotlin.o) && (objArr2 instanceof kotlin.o)) {
                    if (!mb.f.m5338contentEqualskV0jMPg(((kotlin.o) objArr).m4969unboximpl(), ((kotlin.o) objArr2).m4969unboximpl())) {
                        return false;
                    }
                } else if ((objArr instanceof kotlin.v) && (objArr2 instanceof kotlin.v)) {
                    if (!mb.f.m5336contentEqualsFGO6Aew(((kotlin.v) objArr).m5189unboximpl(), ((kotlin.v) objArr2).m5189unboximpl())) {
                        return false;
                    }
                } else if ((objArr instanceof kotlin.q) && (objArr2 instanceof kotlin.q)) {
                    if (!mb.f.m5337contentEqualsKJPZfPQ(((kotlin.q) objArr).m4994unboximpl(), ((kotlin.q) objArr2).m4994unboximpl())) {
                        return false;
                    }
                } else if ((objArr instanceof kotlin.s) && (objArr2 instanceof kotlin.s)) {
                    if (!mb.f.m5339contentEqualslec5QzE(((kotlin.s) objArr).m5034unboximpl(), ((kotlin.s) objArr2).m5034unboximpl())) {
                        return false;
                    }
                } else if (!Intrinsics.areEqual(objArr, objArr2)) {
                    return false;
                }
            }
        }
        return true;
    }

    @NotNull
    public static <T> String contentDeepToString(T[] tArr) {
        if (tArr == null) {
            return kotlinx.serialization.json.internal.b.NULL;
        }
        StringBuilder sb2 = new StringBuilder((kotlin.ranges.f.coerceAtMost(tArr.length, 429496729) * 5) + 2);
        a(tArr, sb2, new ArrayList());
        return sb2.toString();
    }

    @NotNull
    public static <T> List<T> flatten(@NotNull T[][] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        int length = 0;
        for (T[] tArr2 : tArr) {
            length += tArr2.length;
        }
        ArrayList arrayList = new ArrayList(length);
        for (T[] tArr3 : tArr) {
            k0.addAll(arrayList, tArr3);
        }
        return arrayList;
    }

    @NotNull
    public static final <T, R> Pair<List<T>, List<R>> unzip(@NotNull Pair<? extends T, ? extends R>[] pairArr) {
        Intrinsics.checkNotNullParameter(pairArr, "<this>");
        ArrayList arrayList = new ArrayList(pairArr.length);
        ArrayList arrayList2 = new ArrayList(pairArr.length);
        for (Pair<? extends T, ? extends R> pair : pairArr) {
            arrayList.add(pair.getFirst());
            arrayList2.add(pair.getSecond());
        }
        return kotlin.m.to(arrayList, arrayList2);
    }
}
