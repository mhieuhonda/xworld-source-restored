package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lpro/xworld/app/net/bean/GoogleDriveInfo;", "", "fileid", "", "filename", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFileid", "()Ljava/lang/String;", "getFilename", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GoogleDriveInfo {

    @SerializedName("fileid")
    private final String fileid;

    @SerializedName("filename")
    private final String filename;

    public GoogleDriveInfo(String str, String str2) {
        this.fileid = str;
        this.filename = str2;
    }

    public static /* synthetic */ GoogleDriveInfo copy$default(GoogleDriveInfo googleDriveInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = googleDriveInfo.fileid;
        }
        if ((i10 & 2) != 0) {
            str2 = googleDriveInfo.filename;
        }
        return googleDriveInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileid() {
        return this.fileid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFilename() {
        return this.filename;
    }

    @NotNull
    public final GoogleDriveInfo copy(String fileid, String filename) {
        return new GoogleDriveInfo(fileid, filename);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoogleDriveInfo)) {
            return false;
        }
        GoogleDriveInfo googleDriveInfo = (GoogleDriveInfo) other;
        return Intrinsics.areEqual(this.fileid, googleDriveInfo.fileid) && Intrinsics.areEqual(this.filename, googleDriveInfo.filename);
    }

    public final String getFileid() {
        return this.fileid;
    }

    public final String getFilename() {
        return this.filename;
    }

    public int hashCode() {
        String str = this.fileid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.filename;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GoogleDriveInfo(fileid=" + this.fileid + ", filename=" + this.filename + ')';
    }
}
