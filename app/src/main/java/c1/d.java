package c1;

import android.text.TextUtils;
import f1.m;
import f1.n;
import java.nio.ByteBuffer;
import tech.sud.gip.asr.base.BaseRealSudASRImpl;
import tech.sud.gip.asr.base.model.InitASRParamModel;
import tech.sud.gip.asr.base.utils.ByteArrayBlockingQueue;
import tech.sud.gip.base.ThreadUtils;
import tech.sud.gip.core.model.DoubaoRtssCfg;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class d extends BaseRealSudASRImpl {
    public c Sudbyte;
    public boolean Sudcase;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final String f16376Suddo;
    public f1.d Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public boolean f16377Sudif;
    public a Sudint;
    public final DoubaoRtssCfg Sudnew;
    public boolean Sudtry;

    public d(InitASRParamModel initASRParamModel, DoubaoRtssCfg doubaoRtssCfg) {
        super(initASRParamModel);
        String strConcat = "SudGIP ".concat(d.class.getSimpleName());
        this.f16376Suddo = strConcat;
        this.Sudnew = doubaoRtssCfg;
        LogUtils.file("DoubaoRealSudASRImpl", "db asr init:");
        SudLogger.d(strConcat, "db asr init:");
    }

    @Override // tech.sud.gip.asr.base.BaseRealSudASRImpl, tech.sud.gip.asr.base.f
    public final void pushAudio(ByteBuffer byteBuffer, int i10) {
        if (byteBuffer == null || i10 <= 0) {
            return;
        }
        if (!this.f16377Sudif && this.isIntentRunning) {
            this.Sudtry = true;
            if (this.Sudbyte == null) {
                c cVar = new c(this);
                this.Sudbyte = cVar;
                if (this.Sudcase) {
                    this.Sudcase = false;
                    ThreadUtils.postDelayedUITask(cVar, 5000L);
                } else {
                    ThreadUtils.postUITask(cVar);
                }
            }
        }
        if (this.Sudint != null) {
            try {
                byte[] bArr = new byte[i10];
                byteBuffer.get(bArr, 0, i10);
                a aVar = this.Sudint;
                aVar.getClass();
                if (i10 == 0) {
                    return;
                }
                aVar.f16373Suddo.offerBuffer(bArr);
            } catch (Exception unused) {
            }
        }
    }

    @Override // tech.sud.gip.asr.base.BaseRealSudASRImpl
    public final void startASR(String str) {
        super.startASR(str);
        String str2 = "startASR:" + str + " currentIsRunning:" + this.f16377Sudif + " isHavePcmData:" + this.Sudtry;
        LogUtils.file("DoubaoRealSudASRImpl", str2);
        SudLogger.d(this.f16376Suddo, str2);
        if (this.f16377Sudif || !this.Sudtry) {
            return;
        }
        this.f16377Sudif = true;
        DoubaoRtssCfg doubaoRtssCfg = this.Sudnew;
        if (doubaoRtssCfg == null) {
            SudLogger.d(this.f16376Suddo, "mDoubaoRtssCfg can not be empty");
            LogUtils.file("DoubaoRealSudASRImpl", "mDoubaoRtssCfg can not be empty");
            return;
        }
        if (TextUtils.isEmpty(doubaoRtssCfg.url) || TextUtils.isEmpty(this.Sudnew.app_key) || TextUtils.isEmpty(this.Sudnew.access_key)) {
            SudLogger.d(this.f16376Suddo, "url and app_key and access_key can not be empty");
            LogUtils.file("DoubaoRealSudASRImpl", "url and app_key and access_key can not be empty");
            return;
        }
        f1.d dVar = this.Sudfor;
        if (dVar != null) {
            dVar.Sudfor();
        }
        this.Sudfor = new f1.d(null);
        m mVar = new m();
        DoubaoRtssCfg doubaoRtssCfg2 = this.Sudnew;
        if (doubaoRtssCfg2 != null) {
            mVar.f24632Suddo = doubaoRtssCfg2.url;
            mVar.f24633Sudif = doubaoRtssCfg2.app_key;
            mVar.Sudfor = doubaoRtssCfg2.access_key;
            mVar.Sudint = doubaoRtssCfg2.resource_id;
            mVar.Sudcase = doubaoRtssCfg2.model_name;
        }
        mVar.Sudnew = this._paramModel.userId;
        mVar.Sudbyte = str;
        a aVar = this.Sudint;
        if (aVar != null) {
            ByteArrayBlockingQueue byteArrayBlockingQueue = aVar.f16373Suddo;
            if (byteArrayBlockingQueue != null) {
                byteArrayBlockingQueue.offer((byte) 0);
                aVar.f16373Suddo = null;
            }
            this.Sudint = null;
        }
        a aVar2 = new a();
        this.Sudint = aVar2;
        mVar.Sudtry = aVar2;
        InitASRParamModel initASRParamModel = this._paramModel;
        mVar.f24631Sudchar = initASRParamModel.mgId;
        mVar.Sudelse = initASRParamModel.roomId;
        this.Sudfor.Suddo(new n(mVar), new b(this));
        LogUtils.file("DoubaoRealSudASRImpl", "startAudioRecognize success ");
        SudLogger.d(this.f16376Suddo, "startAudioRecognize success ");
    }

    @Override // tech.sud.gip.asr.base.BaseRealSudASRImpl, tech.sud.gip.asr.base.f
    public final void stopASR(boolean z10) {
        super.stopASR(z10);
        this.Sudtry = false;
        LogUtils.file("DoubaoRealSudASRImpl", "stopASR currentIsRunning:" + this.f16377Sudif);
        SudLogger.d(this.f16376Suddo, "stopASR currentIsRunning:" + this.f16377Sudif);
        if (this.f16377Sudif) {
            this.f16377Sudif = false;
            if (this.Sudfor != null) {
                a aVar = this.Sudint;
                if (aVar != null) {
                    ByteArrayBlockingQueue byteArrayBlockingQueue = aVar.f16373Suddo;
                    if (byteArrayBlockingQueue != null) {
                        byteArrayBlockingQueue.offer((byte) 0);
                        aVar.f16373Suddo = null;
                    }
                    this.Sudint = null;
                }
                f1.d dVar = this.Sudfor;
                if (dVar != null) {
                    dVar.Sudfor();
                    this.Sudfor = null;
                    LogUtils.file("DoubaoRealSudASRImpl", "Continuous recognition stopped.");
                    SudLogger.d(this.f16376Suddo, "Continuous recognition stopped.");
                }
            }
        }
    }
}
