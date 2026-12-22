package uniffi.yttrium;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0001+B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0011\u001a\u00020\u0007HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\"R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010&R(\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010*\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006,"}, d2 = {"Luniffi/yttrium/Metadata;", "", "", "Luniffi/yttrium/FundingMetadata;", "fundingFrom", "Luniffi/yttrium/InitialTransactionMetadata;", "initialTransaction", "Lkotlin/r;", "checkIn", "<init>", "(Ljava/util/List;Luniffi/yttrium/InitialTransactionMetadata;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/util/List;", "component2", "()Luniffi/yttrium/InitialTransactionMetadata;", "component3-s-VKNKU", "()J", "component3", "copy-aPcrCvc", "(Ljava/util/List;Luniffi/yttrium/InitialTransactionMetadata;J)Luniffi/yttrium/Metadata;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getFundingFrom", "setFundingFrom", "(Ljava/util/List;)V", "Luniffi/yttrium/InitialTransactionMetadata;", "getInitialTransaction", "setInitialTransaction", "(Luniffi/yttrium/InitialTransactionMetadata;)V", "J", "getCheckIn-s-VKNKU", "setCheckIn-VKZWuLQ", "(J)V", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Metadata {
    private long checkIn;

    @NotNull
    private List<FundingMetadata> fundingFrom;

    @NotNull
    private InitialTransactionMetadata initialTransaction;

    public /* synthetic */ Metadata(List list, InitialTransactionMetadata initialTransactionMetadata, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, initialTransactionMetadata, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-aPcrCvc$default, reason: not valid java name */
    public static /* synthetic */ Metadata m6750copyaPcrCvc$default(Metadata metadata, List list, InitialTransactionMetadata initialTransactionMetadata, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = metadata.fundingFrom;
        }
        if ((i10 & 2) != 0) {
            initialTransactionMetadata = metadata.initialTransaction;
        }
        if ((i10 & 4) != 0) {
            j10 = metadata.checkIn;
        }
        return metadata.m6752copyaPcrCvc(list, initialTransactionMetadata, j10);
    }

    @NotNull
    public final List<FundingMetadata> component1() {
        return this.fundingFrom;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InitialTransactionMetadata getInitialTransaction() {
        return this.initialTransaction;
    }

    /* JADX INFO: renamed from: component3-s-VKNKU, reason: not valid java name and from getter */
    public final long getCheckIn() {
        return this.checkIn;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-aPcrCvc, reason: not valid java name */
    public final Metadata m6752copyaPcrCvc(@NotNull List<FundingMetadata> fundingFrom, @NotNull InitialTransactionMetadata initialTransaction, long checkIn) {
        Intrinsics.checkNotNullParameter(fundingFrom, "fundingFrom");
        Intrinsics.checkNotNullParameter(initialTransaction, "initialTransaction");
        return new Metadata(fundingFrom, initialTransaction, checkIn, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Metadata)) {
            return false;
        }
        Metadata metadata = (Metadata) other;
        return Intrinsics.areEqual(this.fundingFrom, metadata.fundingFrom) && Intrinsics.areEqual(this.initialTransaction, metadata.initialTransaction) && this.checkIn == metadata.checkIn;
    }

    /* JADX INFO: renamed from: getCheckIn-s-VKNKU, reason: not valid java name */
    public final long m6753getCheckInsVKNKU() {
        return this.checkIn;
    }

    @NotNull
    public final List<FundingMetadata> getFundingFrom() {
        return this.fundingFrom;
    }

    @NotNull
    public final InitialTransactionMetadata getInitialTransaction() {
        return this.initialTransaction;
    }

    public int hashCode() {
        return (((this.fundingFrom.hashCode() * 31) + this.initialTransaction.hashCode()) * 31) + r.m5000hashCodeimpl(this.checkIn);
    }

    /* JADX INFO: renamed from: setCheckIn-VKZWuLQ, reason: not valid java name */
    public final void m6754setCheckInVKZWuLQ(long j10) {
        this.checkIn = j10;
    }

    public final void setFundingFrom(@NotNull List<FundingMetadata> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.fundingFrom = list;
    }

    public final void setInitialTransaction(@NotNull InitialTransactionMetadata initialTransactionMetadata) {
        Intrinsics.checkNotNullParameter(initialTransactionMetadata, "<set-?>");
        this.initialTransaction = initialTransactionMetadata;
    }

    @NotNull
    public String toString() {
        return "Metadata(fundingFrom=" + this.fundingFrom + ", initialTransaction=" + this.initialTransaction + ", checkIn=" + r.m5001toStringimpl(this.checkIn) + ")";
    }

    private Metadata(List<FundingMetadata> fundingFrom, InitialTransactionMetadata initialTransaction, long j10) {
        Intrinsics.checkNotNullParameter(fundingFrom, "fundingFrom");
        Intrinsics.checkNotNullParameter(initialTransaction, "initialTransaction");
        this.fundingFrom = fundingFrom;
        this.initialTransaction = initialTransaction;
        this.checkIn = j10;
    }
}
