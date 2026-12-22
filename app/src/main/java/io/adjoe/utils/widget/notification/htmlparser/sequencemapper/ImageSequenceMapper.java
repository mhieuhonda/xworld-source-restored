package io.adjoe.utils.widget.notification.htmlparser.sequencemapper;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import com.facebook.share.internal.ShareConstants;
import com.vk.silentauth.SilentAuthInfo;
import io.adjoe.R;
import io.adjoe.utils.widget.notification.htmlparser.AdjoeHtmlParserParams;
import io.adjoe.utils.widget.notification.htmlparser.Sequence;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;
import v4.h;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ImageSequenceMapper;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/SequenceMapper;", "Landroid/app/Activity;", "activity", "Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", "params", "", "sequenceStart", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "mapSequence", "(Landroid/app/Activity;Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;I)Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "", "getStartTag", "()Ljava/lang/String;", "startTag", "getEndTag", "endTag", "MapperSequence", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ImageSequenceMapper extends SequenceMapper {

    @NotNull
    public static final ImageSequenceMapper INSTANCE = new ImageSequenceMapper();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J<\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0010¨\u0006%"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ImageSequenceMapper$MapperSequence;", "", "Landroid/graphics/drawable/Drawable;", "drawable", "", "url", "", "width", "height", "<init>", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;II)V", "component1", "()Landroid/graphics/drawable/Drawable;", "component2", "()Ljava/lang/String;", "component3", "()I", "component4", "copy", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;II)Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ImageSequenceMapper$MapperSequence;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/graphics/drawable/Drawable;", "getDrawable", "b", "Ljava/lang/String;", "getUrl", "c", "I", "getWidth", "d", "getHeight", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MapperSequence {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final Drawable drawable;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final String url;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final int width;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final int height;

        public MapperSequence(Drawable drawable, String str, int i10, int i11) {
            this.drawable = drawable;
            this.url = str;
            this.width = i10;
            this.height = i11;
        }

        public static /* synthetic */ MapperSequence copy$default(MapperSequence mapperSequence, Drawable drawable, String str, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                drawable = mapperSequence.drawable;
            }
            if ((i12 & 2) != 0) {
                str = mapperSequence.url;
            }
            if ((i12 & 4) != 0) {
                i10 = mapperSequence.width;
            }
            if ((i12 & 8) != 0) {
                i11 = mapperSequence.height;
            }
            return mapperSequence.copy(drawable, str, i10, i11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Drawable getDrawable() {
            return this.drawable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        @NotNull
        public final MapperSequence copy(Drawable drawable, String url, int width, int height) {
            return new MapperSequence(drawable, url, width, height);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapperSequence)) {
                return false;
            }
            MapperSequence mapperSequence = (MapperSequence) other;
            return Intrinsics.areEqual(this.drawable, mapperSequence.drawable) && Intrinsics.areEqual(this.url, mapperSequence.url) && this.width == mapperSequence.width && this.height == mapperSequence.height;
        }

        public final Drawable getDrawable() {
            return this.drawable;
        }

        public final int getHeight() {
            return this.height;
        }

        public final String getUrl() {
            return this.url;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            Drawable drawable = this.drawable;
            int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
            String str = this.url;
            return this.height + ((this.width + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31);
        }

        @NotNull
        public String toString() {
            return "MapperSequence(drawable=" + this.drawable + ", url=" + this.url + ", width=" + this.width + ", height=" + this.height + ')';
        }
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public String getEndTag() {
        return "/>";
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public String getStartTag() {
        return "<img";
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public Sequence mapSequence(@NotNull Activity activity, @NotNull AdjoeHtmlParserParams params, int sequenceStart) {
        int i10;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        String str = params.getCom.tapjoy.TJAdUnitConstants.String.HTML java.lang.String();
        int iIndexOf$default = e0.indexOf$default((CharSequence) str, ">", sequenceStart, false, 4, (Object) null);
        if (iIndexOf$default == -1) {
            iIndexOf$default = str.length();
        }
        String html = str.substring(sequenceStart, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(html, "substring(...)");
        String strA = SequenceMapper.a(ShareConstants.WEB_DIALOG_PARAM_HREF, html);
        String strA2 = SequenceMapper.a(SilentAuthInfo.KEY_TOKEN, html);
        Intrinsics.checkNotNullParameter("width", "valueKey");
        Intrinsics.checkNotNullParameter(html, "html");
        String strA3 = SequenceMapper.a("width", html);
        int i11 = 0;
        if (strA3 != null) {
            try {
                i10 = Integer.parseInt(strA3);
            } catch (Exception unused) {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        Intrinsics.checkNotNullParameter("height", "valueKey");
        Intrinsics.checkNotNullParameter(html, "html");
        String strA4 = SequenceMapper.a("height", html);
        if (strA4 != null) {
            try {
                i11 = Integer.parseInt(strA4);
            } catch (Exception unused2) {
            }
        }
        Drawable drawable = null;
        if (strA2 != null) {
            INSTANCE.getClass();
            if (Intrinsics.areEqual(strA2, "coin")) {
                drawable = h.getDrawable(activity.getResources(), R.drawable.notification_coin_icon, null);
            }
        }
        return new Sequence.Image(new MapperSequence(drawable, strA, i10, i11));
    }
}
