package e0;

import java.util.HashMap;
import java.util.Map;
import tech.sud.gip.core.ISudCfg;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ISudCfg {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public boolean f24285Suddo = true;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public boolean f24286Sudif = false;
    public final HashMap Sudfor = new HashMap();
    public final HashMap Sudint = new HashMap();

    @Override // tech.sud.gip.core.ISudCfg
    public final void addEmbeddedMGPkg(long j10, String str) {
        this.Sudfor.put(Long.valueOf(j10), str);
        bo.a aVar = (bo.a) bo.b.f16336Suddo.f16339Suddo.get(Long.valueOf(j10));
        if (aVar == null || aVar.f16335Sudif) {
            return;
        }
        aVar.f16334Suddo = true;
    }

    @Override // tech.sud.gip.core.ISudCfg
    public final Map getAdvancedConfigMap() {
        return this.Sudint;
    }

    @Override // tech.sud.gip.core.ISudCfg
    public final String getEmbeddedMGPkgPath(long j10) {
        return (String) this.Sudfor.get(Long.valueOf(j10));
    }

    @Override // tech.sud.gip.core.ISudCfg
    public final boolean getShowCustomLoading() {
        return this.f24286Sudif;
    }

    @Override // tech.sud.gip.core.ISudCfg
    public final boolean getShowLoadingGameBg() {
        return this.f24285Suddo;
    }

    @Override // tech.sud.gip.core.ISudCfg
    public final void removeEmbeddedMGPkg(long j10) {
        this.Sudfor.remove(Long.valueOf(j10));
    }

    @Override // tech.sud.gip.core.ISudCfg
    public final void setShowCustomLoading(boolean z10) {
        this.f24286Sudif = z10;
    }

    @Override // tech.sud.gip.core.ISudCfg
    public final void setShowLoadingGameBg(boolean z10) {
        this.f24285Suddo = z10;
    }
}
