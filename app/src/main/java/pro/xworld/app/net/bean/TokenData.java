package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lpro/xworld/app/net/bean/TokenData;", "", "tokenInfo", "Lpro/xworld/app/net/bean/AiAgent;", "aiAgentAttrs", "Lpro/xworld/app/net/bean/AiAgentAttrs;", "<init>", "(Lpro/xworld/app/net/bean/AiAgent;Lpro/xworld/app/net/bean/AiAgentAttrs;)V", "getTokenInfo", "()Lpro/xworld/app/net/bean/AiAgent;", "getAiAgentAttrs", "()Lpro/xworld/app/net/bean/AiAgentAttrs;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TokenData {

    @SerializedName("aiagent_attrs")
    private final AiAgentAttrs aiAgentAttrs;

    @SerializedName("token_info")
    private final AiAgent tokenInfo;

    public TokenData(AiAgent aiAgent, AiAgentAttrs aiAgentAttrs) {
        this.tokenInfo = aiAgent;
        this.aiAgentAttrs = aiAgentAttrs;
    }

    public static /* synthetic */ TokenData copy$default(TokenData tokenData, AiAgent aiAgent, AiAgentAttrs aiAgentAttrs, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aiAgent = tokenData.tokenInfo;
        }
        if ((i10 & 2) != 0) {
            aiAgentAttrs = tokenData.aiAgentAttrs;
        }
        return tokenData.copy(aiAgent, aiAgentAttrs);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AiAgent getTokenInfo() {
        return this.tokenInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AiAgentAttrs getAiAgentAttrs() {
        return this.aiAgentAttrs;
    }

    @NotNull
    public final TokenData copy(AiAgent tokenInfo, AiAgentAttrs aiAgentAttrs) {
        return new TokenData(tokenInfo, aiAgentAttrs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) other;
        return Intrinsics.areEqual(this.tokenInfo, tokenData.tokenInfo) && Intrinsics.areEqual(this.aiAgentAttrs, tokenData.aiAgentAttrs);
    }

    public final AiAgentAttrs getAiAgentAttrs() {
        return this.aiAgentAttrs;
    }

    public final AiAgent getTokenInfo() {
        return this.tokenInfo;
    }

    public int hashCode() {
        AiAgent aiAgent = this.tokenInfo;
        int iHashCode = (aiAgent == null ? 0 : aiAgent.hashCode()) * 31;
        AiAgentAttrs aiAgentAttrs = this.aiAgentAttrs;
        return iHashCode + (aiAgentAttrs != null ? aiAgentAttrs.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TokenData(tokenInfo=" + this.tokenInfo + ", aiAgentAttrs=" + this.aiAgentAttrs + ')';
    }
}
