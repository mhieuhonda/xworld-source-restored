package tech.sud.gip.asr.base;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public interface f {
    void handleGameASR(String str);

    void pushAudio(ByteBuffer byteBuffer, int i10);

    void stopASR(boolean z10);
}
