package k;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {
    @Override // i.t
    public final void Suddo() {
        this.f25572Sudif.getClass();
        Sudint();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // i.t
    public final boolean Suddo(String str, JSONObject jSONObject) {
        str.getClass();
        switch (str) {
            case "style":
                String strOptString = jSONObject.optString("prop");
                strOptString.getClass();
                switch (strOptString) {
                    case "height":
                        jSONObject.optInt("value");
                        break;
                    case "top":
                        jSONObject.optInt("value");
                        break;
                    case "left":
                        jSONObject.optInt("value");
                        break;
                    case "width":
                        jSONObject.optInt("value");
                        break;
                }
            case "hide":
            case "show":
                return true;
            default:
                return false;
        }
    }

    @Override // i.t
    public final void Sudfor() {
    }
}
