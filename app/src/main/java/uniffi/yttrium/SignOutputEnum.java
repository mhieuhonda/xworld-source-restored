package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Luniffi/yttrium/SignOutputEnum;", "", "()V", "Companion", "SignOutput", "Signature", "Luniffi/yttrium/SignOutputEnum$SignOutput;", "Luniffi/yttrium/SignOutputEnum$Signature;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class SignOutputEnum {

    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/SignOutputEnum$SignOutput;", "Luniffi/yttrium/SignOutputEnum;", "v1", "Luniffi/yttrium/SignOutputObject;", "(Luniffi/yttrium/SignOutputObject;)V", "getV1", "()Luniffi/yttrium/SignOutputObject;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class SignOutput extends SignOutputEnum {

        @NotNull
        private final SignOutputObject v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SignOutput(@NotNull SignOutputObject v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        public static /* synthetic */ SignOutput copy$default(SignOutput signOutput, SignOutputObject signOutputObject, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                signOutputObject = signOutput.v1;
            }
            return signOutput.copy(signOutputObject);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SignOutputObject getV1() {
            return this.v1;
        }

        @NotNull
        public final SignOutput copy(@NotNull SignOutputObject v12) {
            Intrinsics.checkNotNullParameter(v12, "v1");
            return new SignOutput(v12);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SignOutput) && Intrinsics.areEqual(this.v1, ((SignOutput) other).v1);
        }

        @NotNull
        public final SignOutputObject getV1() {
            return this.v1;
        }

        public int hashCode() {
            return this.v1.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignOutput(v1=" + this.v1 + ")";
        }
    }

    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/SignOutputEnum$Signature;", "Luniffi/yttrium/SignOutputEnum;", "v1", "", "Luniffi/yttrium/Bytes;", "(Ljava/lang/String;)V", "getV1", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Signature extends SignOutputEnum {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Signature(@NotNull String v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        public static /* synthetic */ Signature copy$default(Signature signature, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = signature.v1;
            }
            return signature.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getV1() {
            return this.v1;
        }

        @NotNull
        public final Signature copy(@NotNull String v12) {
            Intrinsics.checkNotNullParameter(v12, "v1");
            return new Signature(v12);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Signature) && Intrinsics.areEqual(this.v1, ((Signature) other).v1);
        }

        @NotNull
        public final String getV1() {
            return this.v1;
        }

        public int hashCode() {
            return this.v1.hashCode();
        }

        @NotNull
        public String toString() {
            return "Signature(v1=" + this.v1 + ")";
        }
    }

    public /* synthetic */ SignOutputEnum(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SignOutputEnum() {
    }
}
