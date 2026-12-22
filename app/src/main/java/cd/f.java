package cd;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ad.f f16594b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull yc.b element) {
        super(element);
        Intrinsics.checkNotNullParameter(element, "element");
        this.f16594b = new e(element.getDescriptor());
    }

    @Override // cd.w, cd.a, yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return this.f16594b;
    }

    @Override // cd.a
    @NotNull
    public List<Object> toResult(@NotNull ArrayList<Object> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return arrayList;
    }

    @Override // cd.a
    @NotNull
    public ArrayList<Object> builder() {
        return new ArrayList<>();
    }

    @Override // cd.a
    public int builderSize(@NotNull ArrayList<Object> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // cd.a
    public void checkCapacity(@NotNull ArrayList<Object> arrayList, int i10) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        arrayList.ensureCapacity(i10);
    }

    @Override // cd.w
    public void insert(@NotNull ArrayList<Object> arrayList, int i10, Object obj) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        arrayList.add(i10, obj);
    }

    @Override // cd.a
    @NotNull
    public ArrayList<Object> toBuilder(@NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList<Object> arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList<>(list) : arrayList;
    }
}
