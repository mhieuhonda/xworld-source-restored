package pro.xworld.app.utils.stats;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.tapjoy.TJAdUnitConstants;
import com.xb.library.stats.StatsEvent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class ClickEvent extends StatsEvent {

    @SerializedName("e")
    private String event;

    @SerializedName("r")
    private int page;

    @SerializedName("p")
    private Map<String, Object> params;

    public interface EventName {
        public static final String IMG_DETAIL = "img_detail";
        public static final String LIKE_BTN = "like_btn";
        public static final String LIKE_BTN_CANCEL = "like_btn_cancel";
        public static final String POST_DETAIL = "post_detail";
        public static final String RECOMMEND_BTN = "recommend_btn";
        public static final String VIDEO_DETAIL = "video_detail";
    }

    public ClickEvent(String str, int i10, Object... objArr) {
        this.event = str;
        this.page = i10;
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        this.params = new HashMap();
        for (int i11 = 0; i11 < objArr.length - 1; i11 += 2) {
            Object obj = objArr[i11];
            Object obj2 = objArr[i11 + 1];
            if (obj instanceof String) {
                this.params.put((String) obj, obj2);
            }
        }
    }

    public void addParam(String str, Object obj) {
        this.params.put(str, obj);
    }

    @Override // com.xb.library.stats.StatsEvent
    public String getEventName() {
        return TJAdUnitConstants.String.CLICK;
    }

    @Override // com.xb.library.stats.StatsEvent
    public String getModule() {
        return "client";
    }
}
