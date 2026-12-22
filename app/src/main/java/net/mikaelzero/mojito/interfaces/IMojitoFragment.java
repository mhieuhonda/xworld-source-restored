package net.mikaelzero.mojito.interfaces;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0007"}, d2 = {"Lnet/mikaelzero/mojito/interfaces/IMojitoFragment;", "", "backToMin", "", "loadTargetUrl", "providerContext", "Landroidx/fragment/app/Fragment;", "mojito_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface IMojitoFragment {
    void backToMin();

    void loadTargetUrl();

    Fragment providerContext();
}
