package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lpro/xworld/app/net/bean/RegisterReward;", "", "ctokenContribute", "", "redPacket", "Lpro/xworld/app/net/bean/RedPacket;", "<init>", "(Ljava/lang/Float;Lpro/xworld/app/net/bean/RedPacket;)V", "getCtokenContribute", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getRedPacket", "()Lpro/xworld/app/net/bean/RedPacket;", "component1", "component2", "copy", "(Ljava/lang/Float;Lpro/xworld/app/net/bean/RedPacket;)Lpro/xworld/app/net/bean/RegisterReward;", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RegisterReward {

    @SerializedName("ctoken_contribute")
    private final Float ctokenContribute;

    @SerializedName("red_res")
    private final RedPacket redPacket;

    public RegisterReward(Float f10, RedPacket redPacket) {
        this.ctokenContribute = f10;
        this.redPacket = redPacket;
    }

    public static /* synthetic */ RegisterReward copy$default(RegisterReward registerReward, Float f10, RedPacket redPacket, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = registerReward.ctokenContribute;
        }
        if ((i10 & 2) != 0) {
            redPacket = registerReward.redPacket;
        }
        return registerReward.copy(f10, redPacket);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getCtokenContribute() {
        return this.ctokenContribute;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RedPacket getRedPacket() {
        return this.redPacket;
    }

    @NotNull
    public final RegisterReward copy(Float ctokenContribute, RedPacket redPacket) {
        return new RegisterReward(ctokenContribute, redPacket);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterReward)) {
            return false;
        }
        RegisterReward registerReward = (RegisterReward) other;
        return Intrinsics.areEqual((Object) this.ctokenContribute, (Object) registerReward.ctokenContribute) && Intrinsics.areEqual(this.redPacket, registerReward.redPacket);
    }

    public final Float getCtokenContribute() {
        return this.ctokenContribute;
    }

    public final RedPacket getRedPacket() {
        return this.redPacket;
    }

    public int hashCode() {
        Float f10 = this.ctokenContribute;
        int iHashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
        RedPacket redPacket = this.redPacket;
        return iHashCode + (redPacket != null ? redPacket.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RegisterReward(ctokenContribute=" + this.ctokenContribute + ", redPacket=" + this.redPacket + ')';
    }
}
