package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lpro/xworld/app/net/bean/PetInfos;", "", "petNfts", "", "Lpro/xworld/app/net/bean/PetInfo;", "<init>", "(Ljava/util/List;)V", "getPetNfts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PetInfos {

    @SerializedName("pet_nft_list")
    @NotNull
    private final List<PetInfo> petNfts;

    public PetInfos(@NotNull List<PetInfo> petNfts) {
        Intrinsics.checkNotNullParameter(petNfts, "petNfts");
        this.petNfts = petNfts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PetInfos copy$default(PetInfos petInfos, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = petInfos.petNfts;
        }
        return petInfos.copy(list);
    }

    @NotNull
    public final List<PetInfo> component1() {
        return this.petNfts;
    }

    @NotNull
    public final PetInfos copy(@NotNull List<PetInfo> petNfts) {
        Intrinsics.checkNotNullParameter(petNfts, "petNfts");
        return new PetInfos(petNfts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PetInfos) && Intrinsics.areEqual(this.petNfts, ((PetInfos) other).petNfts);
    }

    @NotNull
    public final List<PetInfo> getPetNfts() {
        return this.petNfts;
    }

    public int hashCode() {
        return this.petNfts.hashCode();
    }

    @NotNull
    public String toString() {
        return "PetInfos(petNfts=" + this.petNfts + ')';
    }
}
