package pro.xworld.app.net.base;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\u000e\u0010\r\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\tJ.\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lpro/xworld/app/net/base/OddData1;", "T1", "T2", "", "data1", "data2", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getData1", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getData2", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Object;)Lpro/xworld/app/net/base/OddData1;", "equals", "", "other", "hashCode", "", "toString", "", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OddData1<T1, T2> {
    private final T1 data1;

    @SerializedName("last_login_type")
    private final T2 data2;

    public OddData1(T1 t12, T2 t22) {
        this.data1 = t12;
        this.data2 = t22;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OddData1 copy$default(OddData1 oddData1, Object obj, Object obj2, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = oddData1.data1;
        }
        if ((i10 & 2) != 0) {
            obj2 = oddData1.data2;
        }
        return oddData1.copy(obj, obj2);
    }

    public final T1 component1() {
        return this.data1;
    }

    public final T2 component2() {
        return this.data2;
    }

    @NotNull
    public final OddData1<T1, T2> copy(T1 data1, T2 data2) {
        return new OddData1<>(data1, data2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OddData1)) {
            return false;
        }
        OddData1 oddData1 = (OddData1) other;
        return Intrinsics.areEqual(this.data1, oddData1.data1) && Intrinsics.areEqual(this.data2, oddData1.data2);
    }

    public final T1 getData1() {
        return this.data1;
    }

    public final T2 getData2() {
        return this.data2;
    }

    public int hashCode() {
        T1 t12 = this.data1;
        int iHashCode = (t12 == null ? 0 : t12.hashCode()) * 31;
        T2 t22 = this.data2;
        return iHashCode + (t22 != null ? t22.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OddData1(data1=" + this.data1 + ", data2=" + this.data2 + ')';
    }
}
