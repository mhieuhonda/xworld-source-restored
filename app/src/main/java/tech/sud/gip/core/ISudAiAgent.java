package tech.sud.gip.core;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public interface ISudAiAgent {
    void pauseAudio();

    void pushAudio(ByteBuffer byteBuffer, int i10);

    void sendText(String str);

    void setISudListenerAiAgent(ISudListenerAiAgent iSudListenerAiAgent);

    void stopAudio();
}
