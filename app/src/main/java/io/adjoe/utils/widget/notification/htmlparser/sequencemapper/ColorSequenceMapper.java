package io.adjoe.utils.widget.notification.htmlparser.sequencemapper;

import android.app.Activity;
import android.graphics.Color;
import com.vk.silentauth.SilentAuthInfo;
import io.adjoe.utils.widget.notification.htmlparser.AdjoeHtmlParserParams;
import io.adjoe.utils.widget.notification.htmlparser.Sequence;
import io.adjoe.utils.widget.notification.htmlparser.SequenceParser;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/SequenceMapper;", "Landroid/app/Activity;", "activity", "Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", "params", "", "sequenceStart", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "mapSequence", "(Landroid/app/Activity;Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;I)Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "", "getStartTag", "()Ljava/lang/String;", "startTag", "getEndTag", "endTag", "MapperSequence", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorSequenceMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSequenceMapper.kt\nio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,76:1\n470#2:77\n*S KotlinDebug\n*F\n+ 1 ColorSequenceMapper.kt\nio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper\n*L\n55#1:77\n*E\n"})
public final class ColorSequenceMapper extends SequenceMapper {

    @NotNull
    public static final ColorSequenceMapper INSTANCE = new ColorSequenceMapper();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper$MapperSequence;", "", "", "color", "", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "sequenceList", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper$MapperSequence;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "getColor", "b", "Ljava/util/List;", "getSequenceList", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MapperSequence {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final Integer color;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final List sequenceList;

        public MapperSequence(Integer num, @NotNull List<? extends Sequence> sequenceList) {
            Intrinsics.checkNotNullParameter(sequenceList, "sequenceList");
            this.color = num;
            this.sequenceList = sequenceList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MapperSequence copy$default(MapperSequence mapperSequence, Integer num, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = mapperSequence.color;
            }
            if ((i10 & 2) != 0) {
                list = mapperSequence.sequenceList;
            }
            return mapperSequence.copy(num, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getColor() {
            return this.color;
        }

        @NotNull
        public final List<Sequence> component2() {
            return this.sequenceList;
        }

        @NotNull
        public final MapperSequence copy(Integer color, @NotNull List<? extends Sequence> sequenceList) {
            Intrinsics.checkNotNullParameter(sequenceList, "sequenceList");
            return new MapperSequence(color, sequenceList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapperSequence)) {
                return false;
            }
            MapperSequence mapperSequence = (MapperSequence) other;
            return Intrinsics.areEqual(this.color, mapperSequence.color) && Intrinsics.areEqual(this.sequenceList, mapperSequence.sequenceList);
        }

        public final Integer getColor() {
            return this.color;
        }

        @NotNull
        public final List<Sequence> getSequenceList() {
            return this.sequenceList;
        }

        public int hashCode() {
            Integer num = this.color;
            return this.sequenceList.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
        }

        @NotNull
        public String toString() {
            return "MapperSequence(color=" + this.color + ", sequenceList=" + this.sequenceList + ')';
        }
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public String getEndTag() {
        return "</color>";
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public String getStartTag() {
        return "<color";
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public Sequence mapSequence(@NotNull Activity activity, @NotNull AdjoeHtmlParserParams params, int sequenceStart) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        String str = params.getCom.tapjoy.TJAdUnitConstants.String.HTML java.lang.String();
        int iIndexOf$default = e0.indexOf$default((CharSequence) str, ">", sequenceStart, false, 4, (Object) null) + 1;
        int iIndexOf$default2 = e0.indexOf$default((CharSequence) str, getEndTag(), sequenceStart, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            iIndexOf$default2 = str.length();
        }
        String strSubstring = str.substring(sequenceStart, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(iIndexOf$default, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        List<Sequence> sequence = SequenceParser.INSTANCE.parseSequence(activity, params.clone(strSubstring2));
        String strA = SequenceMapper.a("hex", strSubstring);
        String strA2 = SequenceMapper.a(SilentAuthInfo.KEY_TOKEN, strSubstring);
        Integer primaryColor = null;
        if (strA != null) {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strA));
            } catch (Exception unused) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        if (strA2 != null) {
            INSTANCE.getClass();
            if (Intrinsics.areEqual(strA2, "primary_color")) {
                primaryColor = params.getPrimaryColor();
            }
        } else {
            primaryColor = numValueOf;
        }
        return new Sequence.Color(new MapperSequence(primaryColor, sequence));
    }
}
