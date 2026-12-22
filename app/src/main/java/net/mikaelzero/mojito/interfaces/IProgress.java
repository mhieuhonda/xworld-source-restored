package net.mikaelzero.mojito.interfaces;

import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public interface IProgress {
    void attach(int i10, FrameLayout frameLayout);

    View getProgressView(int i10);

    void onFailed(int i10);

    void onFinish(int i10);

    void onProgress(int i10, int i11);

    void onStart(int i10);
}
