package io.adjoe.sdk.custom;

import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000b2\u00020\u0001:\u0003\f\u000b\rJ\u0015\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lio/adjoe/sdk/custom/CampaignEngagementType;", "", "", "url", "appendToUrl", "(Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "type", "Companion", "Click", "Engage", "Lio/adjoe/sdk/custom/CampaignEngagementType$Click;", "Lio/adjoe/sdk/custom/CampaignEngagementType$Engage;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class CampaignEngagementType {

    @NotNull
    public static final String PARAM_NAME = "campaign_engagement_type";

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String type;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lio/adjoe/sdk/custom/CampaignEngagementType$Click;", "Lio/adjoe/sdk/custom/CampaignEngagementType;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Click extends CampaignEngagementType {

        @NotNull
        public static final Click INSTANCE = new Click();

        private Click() {
            super("click_to_app", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Click);
        }

        public int hashCode() {
            return -2106315949;
        }

        @NotNull
        public String toString() {
            return "Click";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lio/adjoe/sdk/custom/CampaignEngagementType$Engage;", "Lio/adjoe/sdk/custom/CampaignEngagementType;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Engage extends CampaignEngagementType {

        @NotNull
        public static final Engage INSTANCE = new Engage();

        private Engage() {
            super("engaged_click", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Engage);
        }

        public int hashCode() {
            return -812241162;
        }

        @NotNull
        public String toString() {
            return "Engage";
        }
    }

    public CampaignEngagementType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this.type = str;
    }

    @NotNull
    public final String appendToUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String str = "campaign_engagement_type=" + this.type;
        if (e0.contains((CharSequence) url, (CharSequence) "campaign_engagement_type=", true)) {
            return url;
        }
        URI uri = new URI(url);
        String query = uri.getQuery();
        if (query != null) {
            str = query + '&' + str;
        }
        String string = new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), str, uri.getFragment()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
