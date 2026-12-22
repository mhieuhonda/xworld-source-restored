package pro.xworld.app.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class NoticMsg implements Parcelable {
    public static final Parcelable.Creator<NoticMsg> CREATOR = new a();
    public static final String NOTIC_DIRECTION_CASHOUT = "cashout";
    public static final String NOTIC_DIRECTION_HOME = "home";
    public static final String NOTIC_DIRECTION_TASK = "task";

    @SerializedName("channel_desc")
    private String channelDesc;

    @SerializedName("channel_id")
    private String channelId;

    @SerializedName("channel_name")
    private String channelName;

    @SerializedName("group")
    private String group;

    @SerializedName("icon")
    private String icon;

    @SerializedName("link")
    private String link;

    @SerializedName("msg_id")
    private String msgId;

    @SerializedName("pmute")
    private int pmute;

    @SerializedName("text")
    private String text;

    @SerializedName("title")
    private String title;

    @SerializedName("type")
    private int type;

    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public NoticMsg createFromParcel(Parcel parcel) {
            return new NoticMsg(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public NoticMsg[] newArray(int i10) {
            return new NoticMsg[i10];
        }
    }

    public NoticMsg() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getChannelDesc() {
        return this.channelDesc;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public String getGroup() {
        return this.group;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getLink() {
        return this.link;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public int getPmute() {
        return this.pmute;
    }

    public String getText() {
        return this.text;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setChannelDesc(String str) {
        this.channelDesc = str;
    }

    public void setChannelId(String str) {
        this.channelId = str;
    }

    public void setChannelName(String str) {
        this.channelName = str;
    }

    public void setGroup(String str) {
        this.group = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setMsgId(String str) {
        this.msgId = str;
    }

    public void setPmute(int i10) {
        this.pmute = i10;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.type);
        parcel.writeString(this.msgId);
        parcel.writeString(this.title);
        parcel.writeString(this.text);
        parcel.writeString(this.link);
        parcel.writeString(this.icon);
        parcel.writeString(this.group);
        parcel.writeInt(this.pmute);
        parcel.writeString(this.channelId);
        parcel.writeString(this.channelName);
        parcel.writeString(this.channelDesc);
    }

    public NoticMsg(Parcel parcel) {
        this.type = parcel.readInt();
        this.msgId = parcel.readString();
        this.title = parcel.readString();
        this.text = parcel.readString();
        this.link = parcel.readString();
        this.icon = parcel.readString();
        this.group = parcel.readString();
        this.pmute = parcel.readInt();
        this.channelId = parcel.readString();
        this.channelName = parcel.readString();
        this.channelDesc = parcel.readString();
    }
}
