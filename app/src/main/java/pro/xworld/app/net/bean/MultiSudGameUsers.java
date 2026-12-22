package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lpro/xworld/app/net/bean/MultiSudGameUsers;", "", "maxUserCnt", "", "users", "", "Lpro/xworld/app/net/bean/SudGameResult;", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "getMaxUserCnt", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUsers", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lpro/xworld/app/net/bean/MultiSudGameUsers;", "equals", "", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MultiSudGameUsers {

    @SerializedName("max_user_cnt")
    private final Integer maxUserCnt;

    @SerializedName("users")
    private final List<SudGameResult> users;

    /* JADX WARN: Multi-variable type inference failed */
    public MultiSudGameUsers() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiSudGameUsers copy$default(MultiSudGameUsers multiSudGameUsers, Integer num, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = multiSudGameUsers.maxUserCnt;
        }
        if ((i10 & 2) != 0) {
            list = multiSudGameUsers.users;
        }
        return multiSudGameUsers.copy(num, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMaxUserCnt() {
        return this.maxUserCnt;
    }

    public final List<SudGameResult> component2() {
        return this.users;
    }

    @NotNull
    public final MultiSudGameUsers copy(Integer maxUserCnt, List<SudGameResult> users) {
        return new MultiSudGameUsers(maxUserCnt, users);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiSudGameUsers)) {
            return false;
        }
        MultiSudGameUsers multiSudGameUsers = (MultiSudGameUsers) other;
        return Intrinsics.areEqual(this.maxUserCnt, multiSudGameUsers.maxUserCnt) && Intrinsics.areEqual(this.users, multiSudGameUsers.users);
    }

    public final Integer getMaxUserCnt() {
        return this.maxUserCnt;
    }

    public final List<SudGameResult> getUsers() {
        return this.users;
    }

    public int hashCode() {
        Integer num = this.maxUserCnt;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<SudGameResult> list = this.users;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MultiSudGameUsers(maxUserCnt=" + this.maxUserCnt + ", users=" + this.users + ')';
    }

    public MultiSudGameUsers(Integer num, List<SudGameResult> list) {
        this.maxUserCnt = num;
        this.users = list;
    }

    public /* synthetic */ MultiSudGameUsers(Integer num, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : list);
    }
}
