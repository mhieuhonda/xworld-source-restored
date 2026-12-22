package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001e\u0010\u0016\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001e\u0010\u0019\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001e\u0010\u001c\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001e\u0010\u001f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020#8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R \u0010+\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR \u0010.\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001e\u00101\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0010\"\u0004\b3\u0010\u0012R\u001e\u00104\u001a\u0002058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006:"}, d2 = {"Lpro/xworld/app/net/bean/WebData;", "", "<init>", "()V", "url", "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "fullscreen", "", "getFullscreen", "()Z", "setFullscreen", "(Z)V", "statusbarLight", "getStatusbarLight", "setStatusbarLight", "showTitleBar", "getShowTitleBar", "setShowTitleBar", "showProgressBar", "getShowProgressBar", "setShowProgressBar", "trusted", "getTrusted", "setTrusted", "pinClose", "getPinClose", "setPinClose", "multipleTasks", "", "getMultipleTasks", "()I", "setMultipleTasks", "(I)V", TJAdUnitConstants.String.ORIENTATION, "getOrientation", "setOrientation", "gameName", "getGameName", "setGameName", "gamePid", "getGamePid", "setGamePid", "innerMiniGame", "getInnerMiniGame", "setInnerMiniGame", "productId", "", "getProductId", "()J", "setProductId", "(J)V", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WebData {

    @SerializedName("fullscreen")
    private boolean fullscreen;

    @SerializedName("gameName")
    private String gameName;

    @SerializedName("gamePid")
    private String gamePid;

    @SerializedName("innerMiniGame")
    private boolean innerMiniGame;

    @SerializedName("multipleTasks")
    private int multipleTasks;

    @SerializedName("pinClose")
    private boolean pinClose;

    @SerializedName("productId")
    private long productId;

    @SerializedName("showTitleBar")
    private boolean showTitleBar;

    @SerializedName("statusbarLight")
    private boolean statusbarLight;

    @SerializedName("title")
    private String title;

    @SerializedName("trusted")
    private boolean trusted;

    @SerializedName("url")
    @NotNull
    private String url = "";

    @SerializedName("showProgressBar")
    private boolean showProgressBar = true;

    @SerializedName(TJAdUnitConstants.String.ORIENTATION)
    private int orientation = 1;

    public final boolean getFullscreen() {
        return this.fullscreen;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final String getGamePid() {
        return this.gamePid;
    }

    public final boolean getInnerMiniGame() {
        return this.innerMiniGame;
    }

    public final int getMultipleTasks() {
        return this.multipleTasks;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final boolean getPinClose() {
        return this.pinClose;
    }

    public final long getProductId() {
        return this.productId;
    }

    public final boolean getShowProgressBar() {
        return this.showProgressBar;
    }

    public final boolean getShowTitleBar() {
        return this.showTitleBar;
    }

    public final boolean getStatusbarLight() {
        return this.statusbarLight;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getTrusted() {
        return this.trusted;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final void setFullscreen(boolean z10) {
        this.fullscreen = z10;
    }

    public final void setGameName(String str) {
        this.gameName = str;
    }

    public final void setGamePid(String str) {
        this.gamePid = str;
    }

    public final void setInnerMiniGame(boolean z10) {
        this.innerMiniGame = z10;
    }

    public final void setMultipleTasks(int i10) {
        this.multipleTasks = i10;
    }

    public final void setOrientation(int i10) {
        this.orientation = i10;
    }

    public final void setPinClose(boolean z10) {
        this.pinClose = z10;
    }

    public final void setProductId(long j10) {
        this.productId = j10;
    }

    public final void setShowProgressBar(boolean z10) {
        this.showProgressBar = z10;
    }

    public final void setShowTitleBar(boolean z10) {
        this.showTitleBar = z10;
    }

    public final void setStatusbarLight(boolean z10) {
        this.statusbarLight = z10;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTrusted(boolean z10) {
        this.trusted = z10;
    }

    public final void setUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }
}
