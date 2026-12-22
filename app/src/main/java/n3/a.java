package n3;

import androidx.compose.foundation.text.c0;
import androidx.compose.foundation.text2.input.internal.undo.TextDeleteType;
import androidx.compose.foundation.text2.input.internal.undo.TextEditType;
import androidx.compose.runtime.saveable.d;
import androidx.compose.runtime.saveable.e;
import androidx.compose.ui.text.d0;
import androidx.compose.ui.text.e0;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int $stable = 0;

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f33381i = new C0481a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f33385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f33386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f33387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextEditType f33389h;

    /* JADX INFO: renamed from: n3.a$a, reason: collision with other inner class name */
    public static final class C0481a implements d {
        @Override // androidx.compose.runtime.saveable.d
        @NotNull
        public a restore(@NotNull Object obj) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj2).intValue();
            Object obj3 = list.get(1);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            Object obj4 = list.get(2);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
            Object obj5 = list.get(3);
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) obj5).intValue();
            Object obj6 = list.get(4);
            Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Int");
            long jTextRange = e0.TextRange(iIntValue2, ((Integer) obj6).intValue());
            Object obj7 = list.get(5);
            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue3 = ((Integer) obj7).intValue();
            Object obj8 = list.get(6);
            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Int");
            long jTextRange2 = e0.TextRange(iIntValue3, ((Integer) obj8).intValue());
            Object obj9 = list.get(7);
            Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Long");
            return new a(iIntValue, (String) obj3, (String) obj4, jTextRange, jTextRange2, ((Long) obj9).longValue(), false, 64, null);
        }

        @Override // androidx.compose.runtime.saveable.d
        @NotNull
        public Object save(@NotNull e eVar, @NotNull a aVar) {
            return f0.listOf(Integer.valueOf(aVar.getIndex()), aVar.getPreText(), aVar.getPostText(), Integer.valueOf(d0.m3328getStartimpl(aVar.m5533getPreSelectiond9O1mEE())), Integer.valueOf(d0.m3323getEndimpl(aVar.m5533getPreSelectiond9O1mEE())), Integer.valueOf(d0.m3328getStartimpl(aVar.m5532getPostSelectiond9O1mEE())), Integer.valueOf(d0.m3323getEndimpl(aVar.m5532getPostSelectiond9O1mEE())), Long.valueOf(aVar.getTimeInMillis()));
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d getSaver() {
            return a.f33381i;
        }

        public b() {
        }
    }

    public /* synthetic */ a(int i10, String str, String str2, long j10, long j11, long j12, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, j10, j11, j12, z10);
    }

    public final boolean getCanMerge() {
        return this.f33388g;
    }

    @NotNull
    public final TextDeleteType getDeletionType() {
        return this.f33389h != TextEditType.Delete ? TextDeleteType.NotByUser : !d0.m3322getCollapsedimpl(this.f33386e) ? TextDeleteType.NotByUser : d0.m3322getCollapsedimpl(this.f33385d) ? d0.m3328getStartimpl(this.f33385d) > d0.m3328getStartimpl(this.f33386e) ? TextDeleteType.Start : TextDeleteType.End : (d0.m3328getStartimpl(this.f33385d) == d0.m3328getStartimpl(this.f33386e) && d0.m3328getStartimpl(this.f33385d) == this.f33382a) ? TextDeleteType.Inner : TextDeleteType.NotByUser;
    }

    public final int getIndex() {
        return this.f33382a;
    }

    /* JADX INFO: renamed from: getPostSelection-d9O1mEE, reason: not valid java name */
    public final long m5532getPostSelectiond9O1mEE() {
        return this.f33386e;
    }

    @NotNull
    public final String getPostText() {
        return this.f33384c;
    }

    /* JADX INFO: renamed from: getPreSelection-d9O1mEE, reason: not valid java name */
    public final long m5533getPreSelectiond9O1mEE() {
        return this.f33385d;
    }

    @NotNull
    public final String getPreText() {
        return this.f33383b;
    }

    @NotNull
    public final TextEditType getTextEditType() {
        return this.f33389h;
    }

    public final long getTimeInMillis() {
        return this.f33387f;
    }

    public a(int i10, String str, String str2, long j10, long j11, long j12, boolean z10) {
        this.f33382a = i10;
        this.f33383b = str;
        this.f33384c = str2;
        this.f33385d = j10;
        this.f33386e = j11;
        this.f33387f = j12;
        this.f33388g = z10;
        if (str.length() == 0 && str2.length() == 0) {
            throw new IllegalArgumentException("Either pre or post text must not be empty");
        }
        this.f33389h = (str.length() != 0 || str2.length() <= 0) ? (str.length() <= 0 || str2.length() != 0) ? TextEditType.Replace : TextEditType.Delete : TextEditType.Insert;
    }

    public /* synthetic */ a(int i10, String str, String str2, long j10, long j11, long j12, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, j10, j11, (i11 & 32) != 0 ? c0.timeNowMillis() : j12, (i11 & 64) != 0 ? true : z10, null);
    }
}
