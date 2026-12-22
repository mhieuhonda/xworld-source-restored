package uniffi.yttrium;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Luniffi/yttrium/RouteSig;", "", "()V", "Companion", "Eip155", "Luniffi/yttrium/RouteSig$Eip155;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class RouteSig {

    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0013\u0010\t\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Luniffi/yttrium/RouteSig$Eip155;", "Luniffi/yttrium/RouteSig;", "v1", "", "", "Luniffi/yttrium/PrimitiveSignature;", "(Ljava/util/List;)V", "getV1", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Eip155 extends RouteSig {

        @NotNull
        private final List<String> v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Eip155(@NotNull List<String> v12) {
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
        public final List<String> component1() {
            return this.v1;
        }

        @NotNull
        public final Eip155 copy(@NotNull List<String> v12) {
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
        public final List<String> getV1() {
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

    public /* synthetic */ RouteSig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RouteSig() {
    }
}
