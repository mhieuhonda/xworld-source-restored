package td;

import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.RequestLevel;
import net.mikaelzero.mojito.view.sketch.core.request.i;

/* JADX INFO: loaded from: classes7.dex */
public class g implements d {
    @Override // td.d
    public void filter(@NonNull i iVar) {
        if (iVar instanceof net.mikaelzero.mojito.view.sketch.core.request.e) {
            RequestLevel requestLevel = iVar.getRequestLevel();
            if (requestLevel == null || requestLevel.getLevel() > RequestLevel.MEMORY.getLevel()) {
                iVar.setRequestLevel(RequestLevel.MEMORY);
            }
        }
    }
}
