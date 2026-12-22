package pro.xworld.app.net.bean;

import androidx.compose.animation.f;
import com.google.gson.annotations.SerializedName;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lpro/xworld/app/net/bean/TabMessage;", "", "tabName", "", TJAdUnitConstants.String.VISIBLE, "", "msgCount", "", "msgType", "cpRemainInfo", "Lpro/xworld/app/net/bean/CplRemainInfo;", "<init>", "(Ljava/lang/String;ZILjava/lang/String;Lpro/xworld/app/net/bean/CplRemainInfo;)V", "getTabName", "()Ljava/lang/String;", "getVisible", "()Z", "getMsgCount", "()I", "getMsgType", "getCpRemainInfo", "()Lpro/xworld/app/net/bean/CplRemainInfo;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TabMessage {

    @SerializedName("cpl_remain_info")
    private final CplRemainInfo cpRemainInfo;

    @SerializedName("msg_count")
    private final int msgCount;

    @SerializedName("msg_type")
    private final String msgType;

    @SerializedName("tab_name")
    private final String tabName;

    @SerializedName(TJAdUnitConstants.String.VISIBLE)
    private final boolean visible;

    public TabMessage(String str, boolean z10, int i10, String str2, CplRemainInfo cplRemainInfo) {
        this.tabName = str;
        this.visible = z10;
        this.msgCount = i10;
        this.msgType = str2;
        this.cpRemainInfo = cplRemainInfo;
    }

    public static /* synthetic */ TabMessage copy$default(TabMessage tabMessage, String str, boolean z10, int i10, String str2, CplRemainInfo cplRemainInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = tabMessage.tabName;
        }
        if ((i11 & 2) != 0) {
            z10 = tabMessage.visible;
        }
        if ((i11 & 4) != 0) {
            i10 = tabMessage.msgCount;
        }
        if ((i11 & 8) != 0) {
            str2 = tabMessage.msgType;
        }
        if ((i11 & 16) != 0) {
            cplRemainInfo = tabMessage.cpRemainInfo;
        }
        CplRemainInfo cplRemainInfo2 = cplRemainInfo;
        int i12 = i10;
        return tabMessage.copy(str, z10, i12, str2, cplRemainInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTabName() {
        return this.tabName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMsgCount() {
        return this.msgCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMsgType() {
        return this.msgType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CplRemainInfo getCpRemainInfo() {
        return this.cpRemainInfo;
    }

    @NotNull
    public final TabMessage copy(String tabName, boolean visible, int msgCount, String msgType, CplRemainInfo cpRemainInfo) {
        return new TabMessage(tabName, visible, msgCount, msgType, cpRemainInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabMessage)) {
            return false;
        }
        TabMessage tabMessage = (TabMessage) other;
        return Intrinsics.areEqual(this.tabName, tabMessage.tabName) && this.visible == tabMessage.visible && this.msgCount == tabMessage.msgCount && Intrinsics.areEqual(this.msgType, tabMessage.msgType) && Intrinsics.areEqual(this.cpRemainInfo, tabMessage.cpRemainInfo);
    }

    public final CplRemainInfo getCpRemainInfo() {
        return this.cpRemainInfo;
    }

    public final int getMsgCount() {
        return this.msgCount;
    }

    public final String getMsgType() {
        return this.msgType;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public int hashCode() {
        String str = this.tabName;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + f.a(this.visible)) * 31) + this.msgCount) * 31;
        String str2 = this.msgType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CplRemainInfo cplRemainInfo = this.cpRemainInfo;
        return iHashCode2 + (cplRemainInfo != null ? cplRemainInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TabMessage(tabName=" + this.tabName + ", visible=" + this.visible + ", msgCount=" + this.msgCount + ", msgType=" + this.msgType + ", cpRemainInfo=" + this.cpRemainInfo + ')';
    }

    public /* synthetic */ TabMessage(String str, boolean z10, int i10, String str2, CplRemainInfo cplRemainInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : str2, cplRemainInfo);
    }
}
