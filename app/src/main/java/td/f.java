package td;

import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.RequestLevel;
import net.mikaelzero.mojito.view.sketch.core.request.i;
import net.mikaelzero.mojito.view.sketch.core.request.u;

/* JADX INFO: loaded from: classes7.dex */
public class f implements d {
    @Override // td.d
    public void filter(@NonNull i iVar) {
        if (iVar instanceof u) {
            RequestLevel requestLevel = iVar.getRequestLevel();
            if (requestLevel == null || requestLevel.getLevel() > RequestLevel.LOCAL.getLevel()) {
                iVar.setRequestLevel(RequestLevel.LOCAL);
            }
        }
    }
}
