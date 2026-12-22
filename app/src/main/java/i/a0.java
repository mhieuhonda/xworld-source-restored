package i;

import android.view.View;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements View.OnClickListener {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ o f25551Suddo;

    public a0(o oVar) {
        this.f25551Suddo = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f25551Suddo.Sudif(TJAdUnitConstants.String.CLICK, null);
    }
}
