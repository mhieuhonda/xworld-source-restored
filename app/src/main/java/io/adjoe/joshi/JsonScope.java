package io.adjoe.joshi;

import he.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J5\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lio/adjoe/joshi/JsonScope;", "", "()V", "CLOSED", "", "DANGLING_NAME", "EMPTY_ARRAY", "EMPTY_DOCUMENT", "EMPTY_OBJECT", "NONEMPTY_ARRAY", "NONEMPTY_DOCUMENT", "NONEMPTY_OBJECT", "STREAMING_VALUE", "getPath", "", "stackSize", "stack", "", "pathNames", "", "pathIndices", "(I[I[Ljava/lang/String;[I)Ljava/lang/String;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JsonScope {
    public static final int CLOSED = 8;
    public static final int DANGLING_NAME = 4;
    public static final int EMPTY_ARRAY = 1;
    public static final int EMPTY_DOCUMENT = 6;
    public static final int EMPTY_OBJECT = 3;

    @NotNull
    public static final JsonScope INSTANCE = new JsonScope();
    public static final int NONEMPTY_ARRAY = 2;
    public static final int NONEMPTY_DOCUMENT = 7;
    public static final int NONEMPTY_OBJECT = 5;
    public static final int STREAMING_VALUE = 9;

    private JsonScope() {
    }

    @NotNull
    public static final String getPath(int stackSize, @NotNull int[] stack, @NotNull String[] pathNames, @NotNull int[] pathIndices) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        Intrinsics.checkNotNullParameter(pathNames, "pathNames");
        Intrinsics.checkNotNullParameter(pathIndices, "pathIndices");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        for (int i10 = 0; i10 < stackSize; i10++) {
            int i11 = stack[i10];
            if (i11 == 1 || i11 == 2) {
                sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
                sb2.append(pathIndices[i10]);
                sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
            } else if (i11 == 3 || i11 == 4 || i11 == 5) {
                sb2.append(e.EXTENSION_SEPARATOR);
                String str = pathNames[i10];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
