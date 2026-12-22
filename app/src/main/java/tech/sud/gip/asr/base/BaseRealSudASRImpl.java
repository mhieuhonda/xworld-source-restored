package tech.sud.gip.asr.base;

import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import tech.sud.gip.asr.base.model.InitASRParamModel;
import tech.sud.gip.core.ISudFSTAPP;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;
import tech.sud.mgp.SudMGPWrapper.state.SudMGPAPPState;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseRealSudASRImpl implements f {
    private static final String FILE_TAG = "BaseRealSudASRImpl";
    private x0.c _matchASRInfoEvent;
    protected final InitASRParamModel _paramModel;
    protected boolean isIntentRunning;
    protected String mLanguage;
    protected x0.b mgCommonGameASR;
    private final String _TAG = "SudGIP ".concat(getClass().getSimpleName());
    protected HashSet<String> hitKeywordSet = new HashSet<>();

    public BaseRealSudASRImpl(InitASRParamModel initASRParamModel) {
        this._paramModel = initASRParamModel;
    }

    private void numberConver(String str, x0.b bVar) {
        Matcher matcher = Pattern.compile("[0-9]+").matcher(str);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            try {
                arrayList.add(Integer.valueOf(matcher.group()));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        if (arrayList.size() > 0) {
            notifyAppCommonSelfTextHit(false, null, null, bVar.Sudint, null, arrayList);
        }
    }

    private void numberMatch(String str, x0.b bVar) {
        ArrayList arrayList;
        ArrayList arrayList2 = bVar.f47661Sudif;
        if (arrayList2 == null || arrayList2.size() == 0) {
            return;
        }
        ArrayList arrayList3 = bVar.f47661Sudif;
        int size = arrayList3.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            int i12 = i11 + 1;
            String str2 = (String) arrayList3.get(i11);
            if (str2 != null && str.contains(str2)) {
                this.hitKeywordSet.add(str2);
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(str2);
                try {
                    int i13 = Integer.parseInt(str2);
                    arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(i13));
                } catch (Exception e10) {
                    e10.printStackTrace();
                    arrayList = null;
                }
                notifyAppCommonSelfTextHit(true, str2, null, bVar.Sudint, arrayList4, arrayList);
            }
            i11 = i12;
        }
        ArrayList arrayList5 = bVar.f47661Sudif;
        int size2 = arrayList5.size();
        while (i10 < size2) {
            Object obj = arrayList5.get(i10);
            i10++;
            if (!this.hitKeywordSet.contains((String) obj)) {
                return;
            }
        }
        stopASR(true);
    }

    private void textMatch(String str, x0.b bVar) {
        ArrayList arrayList = bVar.f47661Sudif;
        if (arrayList == null || arrayList.size() == 0 || str == null) {
            return;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        ArrayList arrayList2 = bVar.f47661Sudif;
        int size = arrayList2.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            String str2 = (String) obj;
            if (str2 != null && lowerCase.contains(str2.toLowerCase(Locale.getDefault()))) {
                this.hitKeywordSet.add(str2);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(str2);
                notifyAppCommonSelfTextHit(true, str2, null, bVar.Sudint, arrayList3, null);
            }
        }
        ArrayList arrayList4 = bVar.f47661Sudif;
        int size2 = arrayList4.size();
        while (i10 < size2) {
            Object obj2 = arrayList4.get(i10);
            i10++;
            if (!this.hitKeywordSet.contains((String) obj2)) {
                return;
            }
        }
        stopASR(true);
    }

    public void displayException(Exception exc) {
        LogUtils.file(FILE_TAG, "displayException:" + LogUtils.getErrorInfo(exc));
        SudLogger.e(this._TAG, exc.getMessage() + System.lineSeparator() + TextUtils.join(System.lineSeparator(), exc.getStackTrace()));
    }

    @Override // tech.sud.gip.asr.base.f
    public void handleGameASR(String str) {
        LogUtils.file(FILE_TAG, "handleGameASR:" + str);
        SudLogger.d(this._TAG, "handleGameASR:" + str);
        if (TextUtils.isEmpty(str)) {
            this.mgCommonGameASR = null;
            stopASR(false);
            return;
        }
        x0.b bVarSuddo = x0.b.Suddo(str);
        this.mgCommonGameASR = bVarSuddo;
        if (bVarSuddo == null) {
            stopASR(false);
            return;
        }
        if (!bVarSuddo.f47660Suddo) {
            this.isIntentRunning = false;
            stopASR(true);
            return;
        }
        if (!isSupportWordType(bVarSuddo.Sudint)) {
            SudLogger.d(this._TAG, "handleGameASR nonsupport:" + bVarSuddo.Sudint);
            LogUtils.file(FILE_TAG, "handleGameASR nonsupport:" + bVarSuddo.Sudint);
            return;
        }
        if ("text".equals(bVarSuddo.Sudint) && !isValidLanguage(this._paramModel.supportTextLanguageList, bVarSuddo.Sudfor)) {
            SudLogger.d(this._TAG, "handleGameASR nonsupport:" + bVarSuddo.Sudfor);
            LogUtils.file(FILE_TAG, "handleGameASR nonsupport:" + bVarSuddo.Sudfor);
            return;
        }
        if (!"number".equals(bVarSuddo.Sudint) || isValidLanguage(this._paramModel.supportNumberLanguageList, bVarSuddo.Sudfor)) {
            this.isIntentRunning = true;
            String str2 = bVarSuddo.Sudfor;
            this.mLanguage = str2;
            startASR(str2);
            return;
        }
        SudLogger.d(this._TAG, "handleGameASR nonsupport:" + bVarSuddo.Sudfor);
        LogUtils.file(FILE_TAG, "handleGameASR nonsupport:" + bVarSuddo.Sudfor);
    }

    public boolean isSupportWordType(String str) {
        return "text".equals(str) || "number".equals(str);
    }

    public boolean isValidLanguage(JSONArray jSONArray, String str) {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                String string = jSONArray.getString(i10);
                if (string != null && !string.isEmpty() && string.equals(str)) {
                    return true;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public void notifyAppCommonSelfTextHit(boolean z10, String str, String str2, String str3, List<String> list, List<Integer> list2) {
        x0.a aVar = new x0.a();
        aVar.f47658Suddo = z10;
        aVar.f47659Sudif = str;
        aVar.Sudfor = str2;
        aVar.Sudint = str3;
        aVar.Sudnew = list;
        aVar.Sudtry = list2;
        ISudFSTAPP iSudFSTAPP = this._paramModel.iSudFSTAPP.get();
        if (iSudFSTAPP != null) {
            iSudFSTAPP.notifyStateChange(SudMGPAPPState.APP_COMMON_SELF_TEXT_HIT, aVar.Suddo(), null);
            SudLogger.d(this._TAG, "hit:" + aVar.Suddo());
            LogUtils.file(FILE_TAG, "hit:" + aVar.Suddo());
        }
    }

    public void onRecognizingResult(String str) {
        x0.b bVar;
        x0.c cVar = this._matchASRInfoEvent;
        if (cVar != null) {
            x0.e eVar = (x0.e) cVar;
            if (!eVar.Sudint.booleanValue()) {
                eVar.Sudint = Boolean.TRUE;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", eVar.f47663Suddo);
                    jSONObject.put("date", eVar.Sudfor);
                    eVar.f47664Sudif.Sudelse.put("matchASR", jSONObject);
                    e.c.Suddo(eVar.f47664Sudif);
                    a0.a.Suddo("TechSudMGPGlobal.sp").Suddo("key_sud_mgp_match_asr_last_date", eVar.Sudfor, false);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        if (!TextUtils.isEmpty(str) && (bVar = this.mgCommonGameASR) != null && bVar.f47660Suddo) {
            if (!"text".equals(bVar.Sudint)) {
                if ("number".equals(bVar.Sudint)) {
                    if (bVar.Sudnew) {
                        numberMatch(str, bVar);
                    }
                    if (bVar.Sudtry) {
                        numberConver(str, bVar);
                        return;
                    }
                    return;
                }
                return;
            }
            if (bVar.Sudnew) {
                textMatch(str, bVar);
            }
            if (bVar.Sudtry) {
                notifyAppCommonSelfTextHit(false, null, str, bVar.Sudint, null, null);
            }
        }
    }

    @Override // tech.sud.gip.asr.base.f
    public abstract /* synthetic */ void pushAudio(ByteBuffer byteBuffer, int i10);

    public void setMatchASREvent(x0.c cVar) {
        this._matchASRInfoEvent = cVar;
    }

    public void startASR(String str) {
        this.hitKeywordSet.clear();
    }

    @Override // tech.sud.gip.asr.base.f
    public void stopASR(boolean z10) {
        if (z10) {
            this.isIntentRunning = false;
        }
        this.hitKeywordSet.clear();
    }
}
