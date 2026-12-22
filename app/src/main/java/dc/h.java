package dc;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h {
    public static final String a(kotlin.reflect.jvm.internal.impl.name.b bVar) {
        String strAsString = bVar.getRelativeClassName().asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "relativeClassName.asString()");
        String strReplace$default = z.replace$default(strAsString, he.e.EXTENSION_SEPARATOR, '$', false, 4, (Object) null);
        if (bVar.getPackageFqName().isRoot()) {
            return strReplace$default;
        }
        return bVar.getPackageFqName() + he.e.EXTENSION_SEPARATOR + strReplace$default;
    }
}
