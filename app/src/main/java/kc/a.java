package kc;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.p;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    @NotNull
    public static final C0408a Companion = new C0408a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f30098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f30102e;

    /* JADX INFO: renamed from: kc.a$a, reason: collision with other inner class name */
    public static final class C0408a {
        public /* synthetic */ C0408a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0408a() {
        }
    }

    public a(@NotNull int... numbers) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        this.f30098a = numbers;
        Integer orNull = z.getOrNull(numbers, 0);
        this.f30099b = orNull != null ? orNull.intValue() : -1;
        Integer orNull2 = z.getOrNull(numbers, 1);
        this.f30100c = orNull2 != null ? orNull2.intValue() : -1;
        Integer orNull3 = z.getOrNull(numbers, 2);
        this.f30101d = orNull3 != null ? orNull3.intValue() : -1;
        if (numbers.length <= 3) {
            listEmptyList = f0.emptyList();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + he.e.EXTENSION_SEPARATOR);
            }
            listEmptyList = p0.toList(p.asList(numbers).subList(3, numbers.length));
        }
        this.f30102e = listEmptyList;
    }

    public boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(getClass(), obj.getClass())) {
            return false;
        }
        a aVar = (a) obj;
        return this.f30099b == aVar.f30099b && this.f30100c == aVar.f30100c && this.f30101d == aVar.f30101d && Intrinsics.areEqual(this.f30102e, aVar.f30102e);
    }

    public final int getMajor() {
        return this.f30099b;
    }

    public final int getMinor() {
        return this.f30100c;
    }

    public int hashCode() {
        int i10 = this.f30099b;
        int i11 = i10 + (i10 * 31) + this.f30100c;
        int i12 = i11 + (i11 * 31) + this.f30101d;
        return i12 + (i12 * 31) + this.f30102e.hashCode();
    }

    public final boolean isAtLeast(@NotNull a version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return isAtLeast(version.f30099b, version.f30100c, version.f30101d);
    }

    public final boolean isAtMost(int i10, int i11, int i12) {
        int i13 = this.f30099b;
        if (i13 < i10) {
            return true;
        }
        if (i13 > i10) {
            return false;
        }
        int i14 = this.f30100c;
        if (i14 < i11) {
            return true;
        }
        return i14 <= i11 && this.f30101d <= i12;
    }

    public final boolean isCompatibleTo(@NotNull a ourVersion) {
        Intrinsics.checkNotNullParameter(ourVersion, "ourVersion");
        int i10 = this.f30099b;
        return i10 == 0 ? ourVersion.f30099b == 0 && this.f30100c == ourVersion.f30100c : i10 == ourVersion.f30099b && this.f30100c <= ourVersion.f30100c;
    }

    @NotNull
    public final int[] toArray() {
        return this.f30098a;
    }

    @NotNull
    public String toString() {
        int[] array = toArray();
        ArrayList arrayList = new ArrayList();
        for (int i10 : array) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? "unknown" : p0.joinToString$default(arrayList, v8.a.JWT_DELIMITER, null, null, 0, null, null, 62, null);
    }

    public final boolean isAtLeast(int i10, int i11, int i12) {
        int i13 = this.f30099b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f30100c;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.f30101d >= i12;
    }
}
