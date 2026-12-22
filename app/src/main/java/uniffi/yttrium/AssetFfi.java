package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Luniffi/yttrium/AssetFfi;", "", "()V", "Companion", "Erc20", "Erc721", "Native", "Luniffi/yttrium/AssetFfi$Erc20;", "Luniffi/yttrium/AssetFfi$Erc721;", "Luniffi/yttrium/AssetFfi$Native;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class AssetFfi {

    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\r\u0010\u0011\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Luniffi/yttrium/AssetFfi$Erc20;", "Luniffi/yttrium/AssetFfi;", "address", "Luniffi/yttrium/AddressOrNative;", "balance", "", "Luniffi/yttrium/U256;", "metadata", "Luniffi/yttrium/Erc20Metadata;", "(Luniffi/yttrium/AddressOrNative;Ljava/lang/String;Luniffi/yttrium/Erc20Metadata;)V", "getAddress", "()Luniffi/yttrium/AddressOrNative;", "getBalance", "()Ljava/lang/String;", "getMetadata", "()Luniffi/yttrium/Erc20Metadata;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Erc20 extends AssetFfi {

        @NotNull
        private final AddressOrNative address;

        @NotNull
        private final String balance;

        @NotNull
        private final Erc20Metadata metadata;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Erc20(@NotNull AddressOrNative address, @NotNull String balance, @NotNull Erc20Metadata metadata) {
            super(null);
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(balance, "balance");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            this.address = address;
            this.balance = balance;
            this.metadata = metadata;
        }

        public static /* synthetic */ Erc20 copy$default(Erc20 erc20, AddressOrNative addressOrNative, String str, Erc20Metadata erc20Metadata, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                addressOrNative = erc20.address;
            }
            if ((i10 & 2) != 0) {
                str = erc20.balance;
            }
            if ((i10 & 4) != 0) {
                erc20Metadata = erc20.metadata;
            }
            return erc20.copy(addressOrNative, str, erc20Metadata);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AddressOrNative getAddress() {
            return this.address;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBalance() {
            return this.balance;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Erc20Metadata getMetadata() {
            return this.metadata;
        }

        @NotNull
        public final Erc20 copy(@NotNull AddressOrNative address, @NotNull String balance, @NotNull Erc20Metadata metadata) {
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(balance, "balance");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            return new Erc20(address, balance, metadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Erc20)) {
                return false;
            }
            Erc20 erc20 = (Erc20) other;
            return Intrinsics.areEqual(this.address, erc20.address) && Intrinsics.areEqual(this.balance, erc20.balance) && Intrinsics.areEqual(this.metadata, erc20.metadata);
        }

        @NotNull
        public final AddressOrNative getAddress() {
            return this.address;
        }

        @NotNull
        public final String getBalance() {
            return this.balance;
        }

        @NotNull
        public final Erc20Metadata getMetadata() {
            return this.metadata;
        }

        public int hashCode() {
            return (((this.address.hashCode() * 31) + this.balance.hashCode()) * 31) + this.metadata.hashCode();
        }

        @NotNull
        public String toString() {
            return "Erc20(address=" + this.address + ", balance=" + this.balance + ", metadata=" + this.metadata + ")";
        }
    }

    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\r\u0010\u0011\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Luniffi/yttrium/AssetFfi$Erc721;", "Luniffi/yttrium/AssetFfi;", "address", "Luniffi/yttrium/AddressOrNative;", "balance", "", "Luniffi/yttrium/U256;", "metadata", "Luniffi/yttrium/Erc721Metadata;", "(Luniffi/yttrium/AddressOrNative;Ljava/lang/String;Luniffi/yttrium/Erc721Metadata;)V", "getAddress", "()Luniffi/yttrium/AddressOrNative;", "getBalance", "()Ljava/lang/String;", "getMetadata", "()Luniffi/yttrium/Erc721Metadata;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Erc721 extends AssetFfi {

        @NotNull
        private final AddressOrNative address;

        @NotNull
        private final String balance;

        @NotNull
        private final Erc721Metadata metadata;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Erc721(@NotNull AddressOrNative address, @NotNull String balance, @NotNull Erc721Metadata metadata) {
            super(null);
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(balance, "balance");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            this.address = address;
            this.balance = balance;
            this.metadata = metadata;
        }

        public static /* synthetic */ Erc721 copy$default(Erc721 erc721, AddressOrNative addressOrNative, String str, Erc721Metadata erc721Metadata, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                addressOrNative = erc721.address;
            }
            if ((i10 & 2) != 0) {
                str = erc721.balance;
            }
            if ((i10 & 4) != 0) {
                erc721Metadata = erc721.metadata;
            }
            return erc721.copy(addressOrNative, str, erc721Metadata);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AddressOrNative getAddress() {
            return this.address;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBalance() {
            return this.balance;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Erc721Metadata getMetadata() {
            return this.metadata;
        }

        @NotNull
        public final Erc721 copy(@NotNull AddressOrNative address, @NotNull String balance, @NotNull Erc721Metadata metadata) {
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(balance, "balance");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            return new Erc721(address, balance, metadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Erc721)) {
                return false;
            }
            Erc721 erc721 = (Erc721) other;
            return Intrinsics.areEqual(this.address, erc721.address) && Intrinsics.areEqual(this.balance, erc721.balance) && Intrinsics.areEqual(this.metadata, erc721.metadata);
        }

        @NotNull
        public final AddressOrNative getAddress() {
            return this.address;
        }

        @NotNull
        public final String getBalance() {
            return this.balance;
        }

        @NotNull
        public final Erc721Metadata getMetadata() {
            return this.metadata;
        }

        public int hashCode() {
            return (((this.address.hashCode() * 31) + this.balance.hashCode()) * 31) + this.metadata.hashCode();
        }

        @NotNull
        public String toString() {
            return "Erc721(address=" + this.address + ", balance=" + this.balance + ", metadata=" + this.metadata + ")";
        }
    }

    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\r\u0010\u0011\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Luniffi/yttrium/AssetFfi$Native;", "Luniffi/yttrium/AssetFfi;", "address", "Luniffi/yttrium/AddressOrNative;", "balance", "", "Luniffi/yttrium/U256;", "metadata", "Luniffi/yttrium/NativeMetadata;", "(Luniffi/yttrium/AddressOrNative;Ljava/lang/String;Luniffi/yttrium/NativeMetadata;)V", "getAddress", "()Luniffi/yttrium/AddressOrNative;", "getBalance", "()Ljava/lang/String;", "getMetadata", "()Luniffi/yttrium/NativeMetadata;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Native extends AssetFfi {

        @NotNull
        private final AddressOrNative address;

        @NotNull
        private final String balance;

        @NotNull
        private final NativeMetadata metadata;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Native(@NotNull AddressOrNative address, @NotNull String balance, @NotNull NativeMetadata metadata) {
            super(null);
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(balance, "balance");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            this.address = address;
            this.balance = balance;
            this.metadata = metadata;
        }

        public static /* synthetic */ Native copy$default(Native r02, AddressOrNative addressOrNative, String str, NativeMetadata nativeMetadata, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                addressOrNative = r02.address;
            }
            if ((i10 & 2) != 0) {
                str = r02.balance;
            }
            if ((i10 & 4) != 0) {
                nativeMetadata = r02.metadata;
            }
            return r02.copy(addressOrNative, str, nativeMetadata);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AddressOrNative getAddress() {
            return this.address;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBalance() {
            return this.balance;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final NativeMetadata getMetadata() {
            return this.metadata;
        }

        @NotNull
        public final Native copy(@NotNull AddressOrNative address, @NotNull String balance, @NotNull NativeMetadata metadata) {
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(balance, "balance");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            return new Native(address, balance, metadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Native)) {
                return false;
            }
            Native r52 = (Native) other;
            return Intrinsics.areEqual(this.address, r52.address) && Intrinsics.areEqual(this.balance, r52.balance) && Intrinsics.areEqual(this.metadata, r52.metadata);
        }

        @NotNull
        public final AddressOrNative getAddress() {
            return this.address;
        }

        @NotNull
        public final String getBalance() {
            return this.balance;
        }

        @NotNull
        public final NativeMetadata getMetadata() {
            return this.metadata;
        }

        public int hashCode() {
            return (((this.address.hashCode() * 31) + this.balance.hashCode()) * 31) + this.metadata.hashCode();
        }

        @NotNull
        public String toString() {
            return "Native(address=" + this.address + ", balance=" + this.balance + ", metadata=" + this.metadata + ")";
        }
    }

    public /* synthetic */ AssetFfi(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AssetFfi() {
    }
}
