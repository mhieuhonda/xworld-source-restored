package io.adjoe.utils.widget.notification.htmlparser.sequencemapper;

import android.app.Activity;
import com.tapjoy.TJAdUnitConstants;
import io.adjoe.utils.widget.notification.htmlparser.AdjoeHtmlParserParams;
import io.adjoe.utils.widget.notification.htmlparser.Sequence;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/SequenceMapper;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", "params", "", "sequenceStart", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "mapSequence", "(Landroid/app/Activity;Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;I)Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "startIndex", "", TJAdUnitConstants.String.HTML, "checkStartIndex", "(ILjava/lang/String;)I", "checkEndIndex", "getStartTag", "()Ljava/lang/String;", "startTag", "getEndTag", "endTag", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class SequenceMapper {
    public static String a(String valueKey, String html) {
        int i10;
        int iIndexOf$default;
        Intrinsics.checkNotNullParameter(valueKey, "valueKey");
        Intrinsics.checkNotNullParameter(html, "html");
        int iIndexOf$default2 = e0.indexOf$default((CharSequence) html, valueKey, 0, false, 6, (Object) null);
        int iIndexOf$default3 = e0.indexOf$default((CharSequence) html, "=", iIndexOf$default2, false, 4, (Object) null);
        int iIndexOf$default4 = e0.indexOf$default((CharSequence) html, "\"", iIndexOf$default2, false, 4, (Object) null);
        if (iIndexOf$default2 == -1 || iIndexOf$default3 == -1 || iIndexOf$default4 == -1 || iIndexOf$default3 >= iIndexOf$default4 || (iIndexOf$default = e0.indexOf$default((CharSequence) html, "\"", (i10 = iIndexOf$default4 + 1), false, 4, (Object) null)) == -1) {
            return null;
        }
        String strSubstring = html.substring(i10, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final int checkEndIndex(int startIndex, @NotNull String html) {
        Intrinsics.checkNotNullParameter(html, "html");
        int iIndexOf$default = e0.indexOf$default((CharSequence) html, getEndTag(), startIndex, false, 4, (Object) null);
        return iIndexOf$default != -1 ? getEndTag().length() + iIndexOf$default : iIndexOf$default;
    }

    public final int checkStartIndex(int startIndex, @NotNull String html) {
        Intrinsics.checkNotNullParameter(html, "html");
        return e0.indexOf$default((CharSequence) html, getStartTag(), startIndex, false, 4, (Object) null);
    }

    @NotNull
    public abstract String getEndTag();

    @NotNull
    public abstract String getStartTag();

    @NotNull
    public abstract Sequence mapSequence(@NotNull Activity activity, @NotNull AdjoeHtmlParserParams params, int sequenceStart);
}
