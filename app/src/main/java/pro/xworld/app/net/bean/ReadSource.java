package pro.xworld.app.net.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.motion.utils.x;
import com.google.mlkit.common.MlKitException;
import com.xiao.nicevideoplayer.NiceVideoPlayer;
import kh.a;

/* JADX INFO: loaded from: classes7.dex */
public enum ReadSource implements Parcelable {
    UNKNOWN(0),
    LIST(1),
    WEB3(2),
    SEARCH_POST(4),
    POSTDETIAL_REPLY(5),
    SEARCH_SUGGEST(6),
    BA_HOMEPAGE_FEEDS(7),
    BA_HOMEPAGE_QUALIFIED(201),
    BA_HOMEPAGE_topic(202),
    MESSAGE_INTERACTION(8),
    MESSAGE_NOTIC(10),
    COLLECTION(11),
    HISTORY(12),
    HOMEPAGE_POST(13),
    HOMEPAGE_BA(14),
    HOMEPAGE_ACHIEVEMENT(15),
    SEARCH_BA(16),
    MY_POST(17),
    MY_REPLY(18),
    POST_DETAIL(19),
    REPLY_DETAIL(20),
    HOME_BA(21),
    PUSH(23),
    HASHTAG(24),
    TAG(25),
    DEEPLINK(NiceVideoPlayer.TYPE_IJK),
    BA_HOMEPAGE(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR),
    HOME_REC_BA(301),
    HOME_MY_BA_GALLERY(303),
    HOME_MY_BA_GRID(304),
    LOGIN_SET_NICKNAME(306),
    HOME_REC_BA_V2(310),
    MUST_JOIN_BA_PAGE(206),
    SEARCH(315),
    SEARCH_TREND_TOPICS(x.a.TYPE_PATH_ROTATE),
    TREND_TOPICS(x.a.TYPE_EASING),
    TREND_TOPIC_POSTS(x.a.TYPE_PIVOT_TARGET),
    PLAZA_POSTS(a.DilithiumPolyT1PackedBytes),
    HOME_MY_BA(321);

    public static final Parcelable.Creator<ReadSource> CREATOR = new Parcelable.Creator<ReadSource>() { // from class: pro.xworld.app.net.bean.ReadSource.1
        @Override // android.os.Parcelable.Creator
        public ReadSource createFromParcel(Parcel parcel) {
            return ReadSource.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        public ReadSource[] newArray(int i10) {
            return new ReadSource[i10];
        }
    };
    public final int paramValue;

    ReadSource(int i10) {
        this.paramValue = i10;
    }

    public static ReadSource fromParamValue(int i10) {
        for (ReadSource readSource : values()) {
            if (readSource.paramValue == i10) {
                return readSource;
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(ordinal());
    }
}
