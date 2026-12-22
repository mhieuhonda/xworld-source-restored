package uniffi.yttrium;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Luniffi/yttrium/Transactions;", "", "()V", "Companion", "Eip155", "Luniffi/yttrium/Transactions$Eip155;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class Transactions {

    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Luniffi/yttrium/Transactions$Eip155;", "Luniffi/yttrium/Transactions;", "v1", "", "Luniffi/yttrium/Transaction;", "(Ljava/util/List;)V", "getV1", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Eip155 extends Transactions {

        @NotNull
        private final List<Transaction> v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Eip155(@NotNull List<Transaction> v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Eip155 copy$default(Eip155 eip155, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = eip155.v1;
            }
            return eip155.copy(list);
        }

        @NotNull
        public final List<Transaction> component1() {
            return this.v1;
        }

        @NotNull
        public final Eip155 copy(@NotNull List<Transaction> v12) {
            Intrinsics.checkNotNullParameter(v12, "v1");
            return new Eip155(v12);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Eip155) && Intrinsics.areEqual(this.v1, ((Eip155) other).v1);
        }

        @NotNull
        public final List<Transaction> getV1() {
            return this.v1;
        }

        public int hashCode() {
            return this.v1.hashCode();
        }

        @NotNull
        public String toString() {
            return "Eip155(v1=" + this.v1 + ")";
        }
    }

    public /* synthetic */ Transactions(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Transactions() {
    }
}
