package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lpro/xworld/app/net/bean/PetNft;", "", "petNftId", "", "entryInfo", "", "Lpro/xworld/app/net/bean/EntryInfo;", "<init>", "(Ljava/lang/Long;Ljava/util/List;)V", "getPetNftId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEntryInfo", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/util/List;)Lpro/xworld/app/net/bean/PetNft;", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PetNft {

    @SerializedName("entry_info")
    private final List<EntryInfo> entryInfo;

    @SerializedName("pet_nft_id")
    private final Long petNftId;

    public PetNft(Long l10, List<EntryInfo> list) {
        this.petNftId = l10;
        this.entryInfo = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PetNft copy$default(PetNft petNft, Long l10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = petNft.petNftId;
        }
        if ((i10 & 2) != 0) {
            list = petNft.entryInfo;
        }
        return petNft.copy(l10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getPetNftId() {
        return this.petNftId;
    }

    public final List<EntryInfo> component2() {
        return this.entryInfo;
    }

    @NotNull
    public final PetNft copy(Long petNftId, List<EntryInfo> entryInfo) {
        return new PetNft(petNftId, entryInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PetNft)) {
            return false;
        }
        PetNft petNft = (PetNft) other;
        return Intrinsics.areEqual(this.petNftId, petNft.petNftId) && Intrinsics.areEqual(this.entryInfo, petNft.entryInfo);
    }

    public final List<EntryInfo> getEntryInfo() {
        return this.entryInfo;
    }

    public final Long getPetNftId() {
        return this.petNftId;
    }

    public int hashCode() {
        Long l10 = this.petNftId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        List<EntryInfo> list = this.entryInfo;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PetNft(petNftId=" + this.petNftId + ", entryInfo=" + this.entryInfo + ')';
    }
}
