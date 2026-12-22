package pro.xworld.app.net.report;

import com.google.gson.annotations.SerializedName;
import com.vk.silentauth.SilentAuthInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lpro/xworld/app/net/report/ReportResult;", "Ljava/io/Serializable;", "<init>", "()V", SilentAuthInfo.KEY_TOKEN, "", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "human", "Lpro/xworld/app/net/report/HumanData;", "getHuman", "()Lpro/xworld/app/net/report/HumanData;", "setHuman", "(Lpro/xworld/app/net/report/HumanData;)V", "humans", "", "Lpro/xworld/app/net/report/HumanDetection;", "getHumans", "()Ljava/util/List;", "setHumans", "(Ljava/util/List;)V", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReportResult implements Serializable {

    @SerializedName("human_testing")
    private HumanData human;

    @SerializedName("human_testings")
    private List<HumanDetection> humans;

    @SerializedName("device_token")
    private String token;

    public final HumanData getHuman() {
        return this.human;
    }

    public final List<HumanDetection> getHumans() {
        return this.humans;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setHuman(HumanData humanData) {
        this.human = humanData;
    }

    public final void setHumans(List<HumanDetection> list) {
        this.humans = list;
    }

    public final void setToken(String str) {
        this.token = str;
    }
}
