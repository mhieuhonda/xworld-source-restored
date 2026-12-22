package d1;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.alphawallet.ethereum.EthereumNetworkBase;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.ServerProtocol;
import com.google.android.gms.actions.SearchIntents;
import com.tapjoy.TJAdUnitConstants;
import i.v;
import i.z;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import oo.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tech.sud.gip.base.ThreadUtils;
import tech.sud.gip.core.GameInfo;
import tech.sud.gip.core.ISudCfg;
import tech.sud.gip.core.ISudFSMMG;
import tech.sud.gip.core.ISudListenerNotifyStateChange;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;
import tech.sud.runtime.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a1.d {
    public static final String Sudgoto = "SudGIP ".concat(h.class.getSimpleName());
    public static final ExecutorService Sudlong = Executors.newSingleThreadExecutor();
    public static boolean Sudthis;
    public final m1.b Sudbyte;
    public final oo.h Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public a1.b f23826Sudchar;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final Activity f23827Suddo;
    public final String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final FrameLayout f23828Sudif;
    public final long Sudint;
    public i.d Sudnew;
    public boolean Sudelse = false;
    public final b Sudtry = new b(this);

    static {
        try {
            f fVar = new f();
            i.d.Sudreturn = fVar;
            n.b.f33311Suddo = fVar;
        } catch (Throwable th2) {
            th2.printStackTrace();
            LogUtils.file("SUDRealSudFSTAPPImpl", "初始化引擎的日志监听发生了异常：" + LogUtils.getErrorInfo(th2));
        }
    }

    public h(Activity activity, String str, long j10, FrameLayout frameLayout, u uVar) {
        this.f23827Suddo = activity;
        this.f23828Sudif = frameLayout;
        this.Sudfor = str;
        this.Sudint = j10;
        this.Sudcase = uVar;
        this.Sudbyte = new m1.b(uVar);
    }

    @Override // a1.d
    public final void Suddo(GameInfo gameInfo, String str) {
        int i10;
        String string;
        i.a aVar;
        JSONObject jSONObject;
        LogUtils.file("SUDRealSudFSTAPPImpl", "_startGame");
        String str2 = Sudgoto;
        SudLogger.d(str2, "_startGame");
        if (this.Sudelse) {
            return;
        }
        i.d dVar = new i.d(this.f23827Suddo);
        this.Sudnew = dVar;
        dVar.Suddo("custom.CustomCommand", new e(this.Sudbyte));
        i.d dVar2 = this.Sudnew;
        dVar2.Sudcase = this.Sudtry;
        this.f23828Sudif.addView(dVar2.Sudelse, 0, new FrameLayout.LayoutParams(-1, -1));
        v vVar = this.Sudnew.f25556Suddo;
        if (vVar == null || !vVar.Suddo()) {
            LogUtils.file("SUDRealSudFSTAPPImpl", "error _startGame This device does not support OpenGL ES 2.0.");
            SudLogger.e(str2, "_startGame This device does not support OpenGL ES 2.0.");
            return;
        }
        i.d dVar3 = this.Sudnew;
        dVar3.Sudvoid = "";
        dVar3.f25558Sudthrow = false;
        dVar3.Sudsuper = false;
        dVar3.Sudshort = true;
        if (a1.a.f83Suddo) {
            dVar3.f25554Sudbreak = true;
            dVar3.Sudclass = "";
            dVar3.Sudfloat = true;
        } else {
            dVar3.f25554Sudbreak = false;
            dVar3.Sudclass = "";
            dVar3.Sudfloat = false;
        }
        e0.a aVar2 = e0.b.f24287Suddo;
        dVar3.Sudnative = "true".equals(aVar2.Sudint.get(ISudCfg.DISABLE_AUDIO_FOCUS));
        String str3 = (String) aVar2.Sudint.get(ISudCfg.KEYBOARD_BOTTOM_OFFSET);
        if (str3 != null) {
            try {
                this.Sudnew.Sudpublic = Integer.valueOf(Integer.parseInt(str3));
            } catch (Exception e10) {
                LogUtils.file("SUDRealSudFSTAPPImpl", LogUtils.getErrorInfo(e10));
            }
        }
        i.d dVar4 = this.Sudnew;
        dVar4.Suddouble = "local_storage.db";
        dVar4.Sudfinal = "SudPlugin";
        i.f fVar = new i.f();
        Locale locale = Locale.US;
        String absolutePath = new File(this.f23827Suddo.getFilesDir(), "sud/mgp/user/" + this.Sudfor + "/" + gameInfo.mgId + "/data").getAbsolutePath();
        i.d dVar5 = this.Sudnew;
        String str4 = this.Sudfor;
        String strValueOf = String.valueOf(gameInfo.mgId);
        if (dVar5.f25556Suddo != null) {
            if (dVar5.Sudlong) {
                n.b.Suddo("WXGame", "Game.start called more than once, skipped.");
            } else {
                dVar5.Sudlong = true;
                try {
                    int i11 = dVar5.Sudimport;
                    if (i11 == 6 || i11 == 8 || i11 == 0 || i11 == 1) {
                        dVar5.f25557Sudif.setRequestedOrientation(i11);
                        dVar5.f25556Suddo.Suddo("defaultOrientation", "1");
                    }
                    String str5 = str4 + "_" + strValueOf;
                    if (absolutePath == null || absolutePath.length() == 0) {
                        absolutePath = "{{USER_ID}}/{{GAME_ID}}";
                    }
                    if (!new File(absolutePath).isAbsolute()) {
                        absolutePath = new File(dVar5.f25557Sudif.getFilesDir(), absolutePath).getAbsolutePath();
                    }
                    if (!absolutePath.contains("{{USER_ID}}") && !absolutePath.contains("{{GAME_ID}}")) {
                        absolutePath = new File(absolutePath, "{{USER_ID}}/{{GAME_ID}}").getAbsolutePath();
                    }
                    String strReplace = absolutePath.replace("{{USER_ID}}", str4).replace("{{GAME_ID}}", strValueOf);
                    v vVar2 = dVar5.f25556Suddo;
                    i.u uVar = vVar2.f25576Sudif;
                    uVar.Sudfor = strReplace;
                    uVar.f25573Suddo = dVar5.f25554Sudbreak;
                    vVar2.Suddo("runtime.mode", "" + dVar5.Sudcatch);
                    dVar5.f25556Suddo.Suddo("runtime.LoadPath", dVar5.Sudvoid);
                    v vVar3 = dVar5.f25556Suddo;
                    try {
                        jSONObject = new JSONObject();
                        if (fVar.f25560Suddo == 0) {
                            fVar.f25560Suddo = EthereumNetworkBase.KLAYTN_BAOBAB_ID;
                        }
                        i10 = 0;
                    } catch (Exception e11) {
                        e = e11;
                        i10 = 0;
                    }
                    try {
                        jSONObject.put("scene", fVar.f25560Suddo);
                        String str6 = fVar.f25561Sudif;
                        if (str6 == null || str6.length() == 0) {
                            fVar.f25561Sudif = "{}";
                        }
                        jSONObject.put(SearchIntents.EXTRA_QUERY, fVar.f25561Sudif);
                        jSONObject.put("shareTicket", "");
                        jSONObject.put("referrerInfo", new JSONObject());
                        string = jSONObject.toString();
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        string = "{}";
                    }
                    vVar3.Suddo("wx.launchOptions", string);
                    dVar5.f25556Suddo.Suddo("wx.packHost", dVar5.Sudclass);
                    dVar5.f25556Suddo.Suddo("wx.packExt", dVar5.Sudconst);
                    dVar5.f25556Suddo.Suddo("wx.pluginPath", dVar5.Sudfinal);
                    dVar5.f25556Suddo.Suddo("wx.identification", str5);
                    dVar5.f25556Suddo.Suddo("wx.gameId", strValueOf);
                    dVar5.f25556Suddo.Suddo("wx.userId", str4);
                    dVar5.f25556Suddo.Suddo("systemLanguage", dVar5.Sudwhile);
                    dVar5.f25556Suddo.Suddo("disableAudioFocus", dVar5.Sudnative ? "true" : TJAdUnitConstants.String.FALSE);
                    if (dVar5.Sudpublic != null) {
                        dVar5.f25556Suddo.Suddo("keyboardBottomOffset", dVar5.Sudpublic + "");
                    }
                    if (!dVar5.Sudshort) {
                        dVar5.f25556Suddo.Suddo("jsConsole.noLogcat", "1");
                    }
                    String str7 = dVar5.Suddouble;
                    if (str7 != null) {
                        dVar5.f25556Suddo.Suddo("localStorageDb", str7.replace("{{USER_ID}}", str4).replace("{{GAME_ID}}", strValueOf));
                    }
                    if (dVar5.Sudfloat) {
                        dVar5.f25556Suddo.Suddo("jsConsole", "1");
                        dVar5.f25556Suddo.Suddo("jsConsole.autoCreate", AppEventsConstants.EVENT_PARAM_VALUE_NO);
                    }
                    if (!dVar5.f25558Sudthrow) {
                        dVar5.f25556Suddo.Suddo("sysUIVis", AppEventsConstants.EVENT_PARAM_VALUE_NO);
                    }
                    if (!dVar5.Sudsuper) {
                        dVar5.f25556Suddo.Suddo("activityLifecycle", AppEventsConstants.EVENT_PARAM_VALUE_NO);
                    }
                    v vVar4 = dVar5.f25556Suddo;
                    HashMap map = vVar4.Sudnew;
                    HashMap<String, String> map2 = map == null ? new HashMap<>() : (HashMap) map.clone();
                    map2.put("Entry", str);
                    StringBuilder sb2 = new StringBuilder("");
                    vVar4.f25576Sudif.getClass();
                    sb2.append(0L);
                    map2.put("loadingTimeout", sb2.toString());
                    if (vVar4.f25576Sudif.f25573Suddo) {
                        map2.put("fps.show", "true");
                        vVar4.f25576Sudif.getClass();
                        map2.put("fps.logTime", Long.valueOf(30).toString());
                    }
                    map2.put("nativeRender", vVar4.f25576Sudif.f25574Sudif ? "NO" : "YES");
                    vVar4.f25576Sudif.getClass();
                    map2.put("nativeGLBatch", "NO");
                    map2.put("cachePath", vVar4.f25576Sudif.Sudfor);
                    map2.put("preloadPath", vVar4.f25576Sudif.Sudint);
                    vVar4.f25576Sudif.getClass();
                    map2.put("transparent", AppEventsConstants.EVENT_PARAM_VALUE_NO);
                    map2.put("immersiveMode", vVar4.f25576Sudif.Sudnew ? "1" : AppEventsConstants.EVENT_PARAM_VALUE_NO);
                    map2.put("useCutout", vVar4.f25576Sudif.Sudtry ? "1" : AppEventsConstants.EVENT_PARAM_VALUE_NO);
                    vVar4.f25576Sudif.getClass();
                    map2.put("enableOrientation", AppEventsConstants.EVENT_PARAM_VALUE_NO);
                    n.b.Suddo("SudNative", "NativePlayerFactory precreate");
                    try {
                        vVar4.Sudfor = new tech.sud.runtime.a.c();
                    } catch (Exception e13) {
                        e13.printStackTrace();
                        StringBuilder sb3 = new StringBuilder("NativePlayerFactory CreatePlayer error:");
                        StringBuffer stringBuffer = new StringBuffer();
                        StringWriter stringWriter = new StringWriter();
                        PrintWriter printWriter = new PrintWriter(stringWriter);
                        e13.printStackTrace(printWriter);
                        for (Throwable cause = e13.getCause(); cause != null; cause = cause.getCause()) {
                            cause.printStackTrace(printWriter);
                        }
                        printWriter.close();
                        stringBuffer.append(stringWriter.toString());
                        stringBuffer.append(he.f.LINE_SEPARATOR_UNIX + Log.getStackTraceString(e13));
                        sb3.append(stringBuffer.toString());
                        n.b.Suddo("SudNative", sb3.toString());
                    }
                    if (vVar4.Sudfor != null) {
                        if (v.Sudcase == null && vVar4.Sudtry != null) {
                            synchronized (v.class) {
                                try {
                                    if (v.Sudcase == null && (aVar = vVar4.Sudtry) != null) {
                                        v.Sudcase = aVar;
                                        vVar4.Sudfor.a(aVar);
                                    }
                                } finally {
                                }
                            }
                        }
                        vVar4.Sudfor.a(vVar4.f25575Suddo, map2);
                        String[] strArrE = vVar4.Sudfor.e();
                        if (strArrE.length >= 2 && strArrE[i10].equals(strArrE[1])) {
                            String str8 = strArrE[i10];
                            vVar4.f25576Sudif.getClass();
                            for (Map.Entry entry : vVar4.Sudbyte.entrySet()) {
                                vVar4.Sudfor.a((String) entry.getKey(), (a.InterfaceC0679a) entry.getValue());
                            }
                            vVar4.Sudbyte.clear();
                            vVar4.Sudint = true;
                            FrameLayout frameLayout = dVar5.Sudelse;
                            tech.sud.runtime.a.c cVar = dVar5.f25556Suddo.Sudfor;
                            frameLayout.addView(cVar == null ? null : (FrameLayout) cVar.a(), -1, new FrameLayout.LayoutParams(-1, -1));
                            if (dVar5.Sudthis == null) {
                                dVar5.Sudthis = new FrameLayout(dVar5.f25557Sudif);
                            }
                            dVar5.Sudelse.addView(dVar5.Sudthis, new FrameLayout.LayoutParams(-1, -1));
                            dVar5.Sudelse.addView(dVar5.Sudgoto, new FrameLayout.LayoutParams(-1, -1));
                            if (dVar5.Sudbyte == null) {
                                dVar5.Sudbyte = new j.a(dVar5.f25557Sudif, dVar5);
                            }
                            if (dVar5.Sudfloat) {
                                v vVar5 = dVar5.f25556Suddo;
                                FrameLayout frameLayout2 = dVar5.Sudelse;
                                tech.sud.runtime.a.c cVar2 = vVar5.Sudfor;
                                if (cVar2 == null) {
                                    return;
                                }
                                cVar2.a(frameLayout2);
                                return;
                            }
                            return;
                        }
                        for (int i12 = i10; i12 < strArrE.length; i12++) {
                            String str9 = "index:" + i12 + "  version:" + strArrE[i12];
                            if (n.b.f33311Suddo != null) {
                                LogUtils.file(5, "SudNative", str9);
                                if (Sudthis) {
                                    SudLogger.w("SudNative", str9);
                                }
                            }
                        }
                        if (n.b.f33311Suddo != null) {
                            LogUtils.file(5, "SudNative", "Versions of jar and so are different.");
                            if (Sudthis) {
                                SudLogger.w("SudNative", "Versions of jar and so are different.");
                            }
                        }
                    } else if (n.b.f33311Suddo != null) {
                        LogUtils.file(5, "SudNative", "Unable to create player object.");
                        if (Sudthis) {
                            SudLogger.w("SudNative", "Unable to create player object.");
                        }
                    }
                } catch (Exception e14) {
                    e14.printStackTrace();
                    n.b.Suddo("WXGame", "read game.json failed");
                }
            }
        }
        LogUtils.file("SUDRealSudFSTAPPImpl", "error _game->start failed.");
        SudLogger.e(Sudgoto, "_game->start failed.");
    }

    @Override // a1.d
    public final void Sudif(GameInfo gameInfo, String str) {
        if (this.Sudelse) {
            return;
        }
        LogUtils.file("SUDRealSudFSTAPPImpl", "exeCommonGameReload");
        i.d dVar = this.Sudnew;
        if (dVar != null) {
            dVar.Suddo();
            this.Sudnew = null;
        }
        Suddo(gameInfo, str);
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final boolean destroyMG() {
        ISudFSMMG iSudFSMMG;
        if (!this.Sudelse) {
            this.Sudelse = true;
            LogUtils.file("SUDRealSudFSTAPPImpl", "_destroyMGInternal");
            String str = Sudgoto;
            SudLogger.d(str, "_destroyMGInternal");
            i.d dVar = this.Sudnew;
            if (dVar != null) {
                dVar.Suddo();
                this.Sudnew = null;
                oo.h hVar = this.Sudcase;
                if (hVar != null && (iSudFSMMG = (ISudFSMMG) ((u) hVar).Sudfor.get()) != null) {
                    SudLogger.i(str, "onGameDestroyed");
                    iSudFSMMG.onGameDestroyed();
                }
                new Thread(new c(this)).start();
            }
        }
        return true;
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final String getGameState(String str) {
        if (!ThreadUtils.checkUIThread()) {
            SudLogger.e(Sudgoto, "Please call on UI or Main thread");
        }
        oo.h hVar = this.Sudcase;
        if (hVar == null) {
            return "";
        }
        String str2 = (String) ((u) hVar).Sudelse.get(str);
        return str2 == null ? "{}" : str2;
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final View getGameView() {
        return this.f23828Sudif;
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final String getPlayerState(String str, String str2) {
        String str3;
        if (!ThreadUtils.checkUIThread()) {
            SudLogger.e(Sudgoto, "Please call on UI or Main thread");
        }
        oo.h hVar = this.Sudcase;
        if (hVar == null) {
            return "";
        }
        Map map = (Map) ((u) hVar).Sudgoto.get(str);
        return (map == null || (str3 = (String) map.get(str2)) == null) ? "{}" : str3;
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final void notifyStateChange(String str, String str2, final ISudListenerNotifyStateChange iSudListenerNotifyStateChange) {
        String string;
        int i10;
        if (!ThreadUtils.checkUIThread()) {
            SudLogger.e(Sudgoto, "Please call on UI or Main thread");
        }
        oo.h hVar = this.Sudcase;
        if (hVar != null) {
            ((u) hVar).Sudlong.put(str, str2);
        }
        if (this.Sudnew == null) {
            if (iSudListenerNotifyStateChange != null) {
                iSudListenerNotifyStateChange.onFailure(-1, "This game has been destroyed");
                return;
            }
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ServerProtocol.DIALOG_PARAM_STATE, str);
            jSONObject.put("dataJson", new JSONObject(str2));
            string = null;
        } catch (JSONException e10) {
            LogUtils.file("error 发送给游戏的消息格式错误：" + LogUtils.getErrorInfo(e10));
            string = e10.toString();
        }
        if (string != null) {
            if (iSudListenerNotifyStateChange != null) {
                iSudListenerNotifyStateChange.onFailure(-1, string);
                return;
            }
            return;
        }
        LogUtils.file("SUDRealSudFSTAPPImpl", "notifyStateChange:" + jSONObject.toString());
        i.d dVar = this.Sudnew;
        z zVar = new z() { // from class: d1.g
            @Override // i.z
            public final void Suddo(JSONArray jSONArray) {
                h.Suddo(iSudListenerNotifyStateChange, jSONArray);
            }
        };
        dVar.getClass();
        if (dVar.f25556Suddo != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("cmd", "custom.CustomCommandEvent");
                synchronized (dVar.Sudtry) {
                    i10 = dVar.Sudnew + 1;
                    dVar.Sudnew = i10;
                    dVar.Sudtry.put(i10, zVar);
                }
                jSONObject2.put("id", i10);
                jSONObject2.put("data", jSONObject);
                v vVar = dVar.f25556Suddo;
                String string2 = jSONObject2.toString();
                tech.sud.runtime.a.c cVar = vVar.Sudfor;
                if (cVar == null) {
                    return;
                }
                cVar.a("RTGlobalEvent", string2);
            } catch (JSONException e11) {
                n.b.Suddo("WXGame", e11.getMessage());
            }
        }
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final void pauseMG() {
        tech.sud.runtime.a.c cVar;
        if (!ThreadUtils.checkUIThread()) {
            SudLogger.e(Sudgoto, "Please call on UI or Main thread");
        }
        if (this.Sudnew != null) {
            notifyStateChange("a2ms-notify-pause-game", "{}", null);
            v vVar = this.Sudnew.f25556Suddo;
            if (vVar == null || (cVar = vVar.Sudfor) == null) {
                return;
            }
            cVar.c();
        }
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final void playMG() {
        tech.sud.runtime.a.c cVar;
        if (!ThreadUtils.checkUIThread()) {
            SudLogger.e(Sudgoto, "Please call on UI or Main thread");
        }
        i.d dVar = this.Sudnew;
        if (dVar != null) {
            v vVar = dVar.f25556Suddo;
            if (vVar != null && (cVar = vVar.Sudfor) != null) {
                cVar.d();
            }
            notifyStateChange("a2ms-notify-resume-game", "{}", null);
        }
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final void startMG() {
        if (ThreadUtils.checkUIThread()) {
            return;
        }
        SudLogger.e(Sudgoto, "Please call on UI or Main thread");
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final void stopMG() {
        if (ThreadUtils.checkUIThread()) {
            return;
        }
        SudLogger.e(Sudgoto, "Please call on UI or Main thread");
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final void updateCode(String str, ISudListenerNotifyStateChange iSudListenerNotifyStateChange) {
        String string;
        if (!ThreadUtils.checkUIThread()) {
            SudLogger.e(Sudgoto, "Please call on UI or Main thread");
        }
        if (this.Sudelse) {
            if (iSudListenerNotifyStateChange != null) {
                iSudListenerNotifyStateChange.onFailure(-1, "This Game has been destroyed");
                return;
            }
            return;
        }
        oo.h hVar = this.Sudcase;
        if (hVar != null) {
            ((u) hVar).Sudtry = str;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret_code", 0);
            jSONObject.put("ret_msg", "success");
            jSONObject.put(ru.ok.android.sdk.d.PARAM_CODE, str);
            string = jSONObject.toString();
        } catch (Exception e10) {
            SudLogger.e(Sudgoto, e10.toString());
            string = "";
        }
        notifyStateChange("a2ms-update-code", string, iSudListenerNotifyStateChange);
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final void reloadMG() {
    }

    @Override // a1.d, tech.sud.gip.core.ISudFSTAPP
    public final void pushAudio(ByteBuffer byteBuffer, int i10) {
    }

    public static /* synthetic */ void Suddo(ISudListenerNotifyStateChange iSudListenerNotifyStateChange, JSONArray jSONArray) {
        if (iSudListenerNotifyStateChange != null) {
            if (jSONArray.length() > 0) {
                try {
                    iSudListenerNotifyStateChange.onSuccess(jSONArray.getString(0));
                    return;
                } catch (Exception e10) {
                    iSudListenerNotifyStateChange.onFailure(-1, e10.toString());
                    return;
                }
            }
            iSudListenerNotifyStateChange.onSuccess("{}");
        }
    }

    @Override // a1.d
    public final void Suddo(a1.b bVar) {
        this.f23826Sudchar = bVar;
    }
}
