package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Luniffi/yttrium/PrepareResponseSuccess;", "", "()V", "Available", "Companion", "NotRequired", "Luniffi/yttrium/PrepareResponseSuccess$Available;", "Luniffi/yttrium/PrepareResponseSuccess$NotRequired;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class PrepareResponseSuccess {

    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/PrepareResponseSuccess$Available;", "Luniffi/yttrium/PrepareResponseSuccess;", "v1", "Luniffi/yttrium/PrepareResponseAvailable;", "(Luniffi/yttrium/PrepareResponseAvailable;)V", "getV1", "()Luniffi/yttrium/PrepareResponseAvailable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Available extends PrepareResponseSuccess {

        @NotNull
        private final PrepareResponseAvailable v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Available(@NotNull PrepareResponseAvailable v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        public static /* synthetic */ Available copy$default(Available available, PrepareResponseAvailable prepareResponseAvailable, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                prepareResponseAvailable = available.v1;
            }
            return available.copy(prepareResponseAvailable);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PrepareResponseAvailable getV1() {
            return this.v1;
        }

        @NotNull
        public final Available copy(@NotNull PrepareResponseAvailable v12) {
            Intrinsics.checkNotNullParameter(v12, "v1");
            return new Available(v12);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Available) && Intrinsics.areEqual(this.v1, ((Available) other).v1);
        }

        @NotNull
        public final PrepareResponseAvailable getV1() {
            return this.v1;
        }

        public int hashCode() {
            return this.v1.hashCode();
        }

        @NotNull
        public String toString() {
            return "Available(v1=" + this.v1 + ")";
        }
    }

    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/PrepareResponseSuccess$NotRequired;", "Luniffi/yttrium/PrepareResponseSuccess;", "v1", "Luniffi/yttrium/PrepareResponseNotRequired;", "(Luniffi/yttrium/PrepareResponseNotRequired;)V", "getV1", "()Luniffi/yttrium/PrepareResponseNotRequired;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class NotRequired extends PrepareResponseSuccess {

        @NotNull
        private final PrepareResponseNotRequired v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotRequired(@NotNull PrepareResponseNotRequired v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        public static /* synthetic */ NotRequired copy$default(NotRequired notRequired, PrepareResponseNotRequired prepareResponseNotRequired, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                prepareResponseNotRequired = notRequired.v1;
            }
            return notRequired.copy(prepareResponseNotRequired);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PrepareResponseNotRequired getV1() {
            return this.v1;
        }

        @NotNull
        public final NotRequired copy(@NotNull PrepareResponseNotRequired v12) {
            Intrinsics.checkNotNullParameter(v12, "v1");
            return new NotRequired(v12);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotRequired) && Intrinsics.areEqual(this.v1, ((NotRequired) other).v1);
        }

        @NotNull
        public final PrepareResponseNotRequired getV1() {
            return this.v1;
        }

        public int hashCode() {
            return this.v1.hashCode();
        }

        @NotNull
        public String toString() {
            return "NotRequired(v1=" + this.v1 + ")";
        }
    }

    public /* synthetic */ PrepareResponseSuccess(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PrepareResponseSuccess() {
    }
}
