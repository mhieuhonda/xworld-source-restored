package io.adjoe.utils.widget.notification.htmlparser.sequencemapper;

import android.app.Activity;
import io.adjoe.utils.widget.notification.htmlparser.AdjoeHtmlParserParams;
import io.adjoe.utils.widget.notification.htmlparser.Sequence;
import io.adjoe.utils.widget.notification.htmlparser.SequenceParser;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/BoldSequenceMapper;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/SequenceMapper;", "Landroid/app/Activity;", "activity", "Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", "params", "", "sequenceStart", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "mapSequence", "(Landroid/app/Activity;Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;I)Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "", "getStartTag", "()Ljava/lang/String;", "startTag", "getEndTag", "endTag", "MapperSequence", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BoldSequenceMapper extends SequenceMapper {

    @NotNull
    public static final BoldSequenceMapper INSTANCE = new BoldSequenceMapper();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/BoldSequenceMapper$MapperSequence;", "", "", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "sequenceList", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/BoldSequenceMapper$MapperSequence;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getSequenceList", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MapperSequence {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final List sequenceList;

        public MapperSequence(@NotNull List<? extends Sequence> sequenceList) {
            Intrinsics.checkNotNullParameter(sequenceList, "sequenceList");
            this.sequenceList = sequenceList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MapperSequence copy$default(MapperSequence mapperSequence, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = mapperSequence.sequenceList;
            }
            return mapperSequence.copy(list);
        }

        @NotNull
        public final List<Sequence> component1() {
            return this.sequenceList;
        }

        @NotNull
        public final MapperSequence copy(@NotNull List<? extends Sequence> sequenceList) {
            Intrinsics.checkNotNullParameter(sequenceList, "sequenceList");
            return new MapperSequence(sequenceList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MapperSequence) && Intrinsics.areEqual(this.sequenceList, ((MapperSequence) other).sequenceList);
        }

        @NotNull
        public final List<Sequence> getSequenceList() {
            return this.sequenceList;
        }

        public int hashCode() {
            return this.sequenceList.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapperSequence(sequenceList=" + this.sequenceList + ')';
        }
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public String getEndTag() {
        return "</b>";
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public String getStartTag() {
        return "<b";
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public Sequence mapSequence(@NotNull Activity activity, @NotNull AdjoeHtmlParserParams params, int sequenceStart) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        String str = params.getCom.tapjoy.TJAdUnitConstants.String.HTML java.lang.String();
        int iIndexOf$default = e0.indexOf$default((CharSequence) str, ">", sequenceStart, false, 4, (Object) null) + 1;
        int iIndexOf$default2 = e0.indexOf$default((CharSequence) str, getEndTag(), sequenceStart, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            iIndexOf$default2 = str.length();
        }
        String strSubstring = str.substring(iIndexOf$default, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return new Sequence.Bold(new MapperSequence(SequenceParser.INSTANCE.parseSequence(activity, params.clone(strSubstring))));
    }
}
