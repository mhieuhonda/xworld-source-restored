package io.adjoe.logger;

import kotlin.Metadata;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0010\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Lio/adjoe/logger/LogTag;", "", "", "label", "parent", "<init>", "(Ljava/lang/String;Lio/adjoe/logger/LogTag;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Lio/adjoe/logger/LogTag;", "getParent", "()Lio/adjoe/logger/LogTag;", "fullLabel$delegate", "Lkotlin/i;", "getFullLabel", "fullLabel", "joelogger_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LogTag {

    /* JADX INFO: renamed from: fullLabel$delegate, reason: from kotlin metadata */
    private final i fullLabel;
    private final String label;
    private final LogTag parent;

    public LogTag(String label, LogTag logTag) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.parent = logTag;
        this.fullLabel = j.lazy(new Function0<String>() { // from class: io.adjoe.logger.LogTag$fullLabel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                String strConcat;
                String fullLabel;
                StringBuilder sb2 = new StringBuilder();
                LogTag parent = this.this$0.getParent();
                if (parent == null || (fullLabel = parent.getFullLabel()) == null || (strConcat = fullLabel.concat(v8.a.JWT_DELIMITER)) == null) {
                    strConcat = "";
                }
                sb2.append(strConcat);
                sb2.append(this.this$0.getLabel());
                return sb2.toString();
            }
        });
    }

    public final String getFullLabel() {
        return (String) this.fullLabel.getValue();
    }

    public final String getLabel() {
        return this.label;
    }

    public final LogTag getParent() {
        return this.parent;
    }

    public /* synthetic */ LogTag(String str, LogTag logTag, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : logTag);
    }
}
