package i;

import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.common.base.Ascii;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;
import pro.xworld.app.net.bean.rich.RichContent;

/* JADX INFO: loaded from: classes.dex */
public final class o extends t {

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public String f25566Sudbreak;
    public String Sudbyte;
    public String Sudcase;
    public int Sudcatch;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public int f25567Sudchar;
    public int Sudclass;
    public int Sudconst;
    public int Sudelse;
    public Button Sudfor;
    public int Sudgoto;
    public ImageButton Sudint;
    public int Sudlong;
    public float Sudnew;
    public String Sudthis;
    public final String Sudtry;
    public String Sudvoid;

    public o(JSONObject jSONObject) {
        this.Sudtry = jSONObject.optString("type");
        this.Sudbyte = jSONObject.optString("text");
        this.Sudcase = jSONObject.optString(RichContent.RICH_TYPE_IMAGE);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
        if (jSONObjectOptJSONObject != null) {
            this.f25567Sudchar = jSONObjectOptJSONObject.optInt("left");
            this.Sudelse = jSONObjectOptJSONObject.optInt("top");
            this.Sudgoto = jSONObjectOptJSONObject.optInt("width");
            this.Sudlong = jSONObjectOptJSONObject.optInt("height");
            this.Sudthis = jSONObjectOptJSONObject.optString("color");
            this.Sudvoid = jSONObjectOptJSONObject.optString(TJAdUnitConstants.String.BACKGROUND_COLOR);
            this.f25566Sudbreak = jSONObjectOptJSONObject.optString("borderColor");
            this.Sudcatch = jSONObjectOptJSONObject.optInt("borderWidth");
            this.Sudclass = jSONObjectOptJSONObject.optInt("borderRadius");
            jSONObjectOptJSONObject.optString("textAlign");
            this.Sudconst = jSONObjectOptJSONObject.optInt("fontSize");
            jSONObjectOptJSONObject.optInt("lineHeight");
        }
    }

    public static int Suddo(String str) {
        if ((str.length() == 7 || str.length() == 9) && str.charAt(0) == '#') {
            return Color.parseColor(str);
        }
        return -16777216;
    }

    @Override // i.t
    public final void Sudfor() {
        Button button = this.Sudfor;
        if (button != null) {
            this.f25572Sudif.Sudthis.removeView(button);
            this.Sudfor = null;
        }
        ImageButton imageButton = this.Sudint;
        if (imageButton != null) {
            this.f25572Sudif.Sudthis.removeView(imageButton);
            this.Sudint = null;
        }
    }

    public final void Sudint() {
        Button button = this.Sudfor;
        if (button != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) button.getBackground();
            gradientDrawable.setColor(Suddo(this.Sudvoid));
            gradientDrawable.setCornerRadius(this.Sudclass * this.Sudnew);
            gradientDrawable.setStroke((int) (this.Sudcatch * this.Sudnew), Suddo(this.f25566Sudbreak));
            this.Sudfor.setBackground(gradientDrawable);
        }
    }

    @Override // i.t
    public final void Suddo() {
        d dVar = this.f25572Sudif;
        this.Sudnew = dVar.f25555Sudchar;
        FrameLayout frameLayout = dVar.Sudthis;
        if (this.Sudtry.equals(RichContent.RICH_TYPE_IMAGE)) {
            ImageButton imageButton = new ImageButton(this.f25572Sudif.f25557Sudif);
            imageButton.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
            imageButton.setOnClickListener(new x(this));
            imageButton.setBackgroundColor(0);
            imageButton.setScaleType(ImageView.ScaleType.FIT_XY);
            this.Sudint = imageButton;
            String str = this.Sudcase;
            if (str != null && !str.isEmpty()) {
                this.Sudint.setImageBitmap(BitmapFactory.decodeFile(this.Sudcase));
            }
            frameLayout.addView(imageButton);
        } else {
            Button button = new Button(this.f25572Sudif.f25557Sudif);
            button.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
            this.Sudfor = button;
            button.setPadding(0, 0, 0, 0);
            button.setMinWidth(0);
            button.setMinHeight(0);
            button.setMinimumHeight(0);
            button.setMinimumWidth(0);
            button.setText(this.Sudbyte);
            button.setBackground(new GradientDrawable());
            button.setTextSize(this.Sudconst);
            button.setTextColor(Suddo(this.Sudthis));
            Sudint();
            button.setOnClickListener(new a0(this));
            frameLayout.addView(button);
        }
        Button button2 = this.Sudfor;
        if (button2 != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) button2.getLayoutParams();
            float f10 = this.Sudgoto;
            float f11 = this.Sudnew;
            layoutParams.width = (int) (f10 * f11);
            layoutParams.height = (int) (this.Sudlong * f11);
            layoutParams.leftMargin = (int) (this.f25567Sudchar * f11);
            layoutParams.topMargin = (int) (this.Sudelse * f11);
            button2.setLayoutParams(layoutParams);
        }
        ImageButton imageButton2 = this.Sudint;
        if (imageButton2 != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageButton2.getLayoutParams();
            float f12 = this.Sudgoto;
            float f13 = this.Sudnew;
            layoutParams2.width = (int) (f12 * f13);
            layoutParams2.height = (int) (this.Sudlong * f13);
            layoutParams2.leftMargin = (int) (this.f25567Sudchar * f13);
            layoutParams2.topMargin = (int) (this.Sudelse * f13);
            imageButton2.setLayoutParams(layoutParams2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // i.t
    public final boolean Suddo(String str, JSONObject jSONObject) {
        byte b10;
        str.getClass();
        b10 = 3;
        switch (str) {
            case "hide":
                Button button = this.Sudfor;
                if (button != null) {
                    button.setVisibility(4);
                }
                ImageButton imageButton = this.Sudint;
                if (imageButton != null) {
                    imageButton.setVisibility(4);
                }
                return true;
            case "prop":
                String strOptString = jSONObject.optString("prop");
                String strOptString2 = jSONObject.optString("value");
                strOptString.getClass();
                if (strOptString.equals("text")) {
                    this.Sudbyte = strOptString2;
                    Button button2 = this.Sudfor;
                    if (button2 != null) {
                        button2.setText(strOptString2);
                    }
                } else if (strOptString.equals(RichContent.RICH_TYPE_IMAGE)) {
                    this.Sudcase = strOptString2;
                    if (this.Sudint != null && strOptString2 != null && !strOptString2.isEmpty()) {
                        this.Sudint.setImageBitmap(BitmapFactory.decodeFile(this.Sudcase));
                    }
                }
                return true;
            case "show":
                Button button3 = this.Sudfor;
                if (button3 != null) {
                    button3.setVisibility(0);
                }
                ImageButton imageButton2 = this.Sudint;
                if (imageButton2 != null) {
                    imageButton2.setVisibility(0);
                }
                return true;
            case "style":
                String strOptString3 = jSONObject.optString("prop");
                strOptString3.getClass();
                switch (strOptString3.hashCode()) {
                    case -1221029593:
                        b10 = !strOptString3.equals("height") ? (byte) -1 : (byte) 0;
                        break;
                    case -1065511464:
                        b10 = !strOptString3.equals("textAlign") ? (byte) -1 : (byte) 1;
                        break;
                    case -515807685:
                        b10 = !strOptString3.equals("lineHeight") ? (byte) -1 : (byte) 2;
                        break;
                    case 115029:
                        if (!strOptString3.equals("top")) {
                            b10 = -1;
                        }
                        break;
                    case 3317767:
                        b10 = !strOptString3.equals("left") ? (byte) -1 : (byte) 4;
                        break;
                    case 94842723:
                        b10 = !strOptString3.equals("color") ? (byte) -1 : (byte) 5;
                        break;
                    case 113126854:
                        b10 = !strOptString3.equals("width") ? (byte) -1 : (byte) 6;
                        break;
                    case 365601008:
                        b10 = !strOptString3.equals("fontSize") ? (byte) -1 : (byte) 7;
                        break;
                    case 722830999:
                        b10 = !strOptString3.equals("borderColor") ? (byte) -1 : (byte) 8;
                        break;
                    case 741115130:
                        b10 = !strOptString3.equals("borderWidth") ? (byte) -1 : (byte) 9;
                        break;
                    case 1287124693:
                        b10 = !strOptString3.equals(TJAdUnitConstants.String.BACKGROUND_COLOR) ? (byte) -1 : (byte) 10;
                        break;
                    case 1349188574:
                        b10 = !strOptString3.equals("borderRadius") ? (byte) -1 : Ascii.VT;
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                switch (b10) {
                    case 0:
                        this.Sudlong = jSONObject.optInt("value");
                        Button button4 = this.Sudfor;
                        if (button4 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) button4.getLayoutParams();
                            float f10 = this.Sudgoto;
                            float f11 = this.Sudnew;
                            layoutParams.width = (int) (f10 * f11);
                            layoutParams.height = (int) (this.Sudlong * f11);
                            layoutParams.leftMargin = (int) (this.f25567Sudchar * f11);
                            layoutParams.topMargin = (int) (this.Sudelse * f11);
                            button4.setLayoutParams(layoutParams);
                        }
                        ImageButton imageButton3 = this.Sudint;
                        if (imageButton3 != null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageButton3.getLayoutParams();
                            float f12 = this.Sudgoto;
                            float f13 = this.Sudnew;
                            layoutParams2.width = (int) (f12 * f13);
                            layoutParams2.height = (int) (this.Sudlong * f13);
                            layoutParams2.leftMargin = (int) (this.f25567Sudchar * f13);
                            layoutParams2.topMargin = (int) (this.Sudelse * f13);
                            imageButton3.setLayoutParams(layoutParams2);
                        }
                        return true;
                    case 1:
                        jSONObject.optString("value");
                        return true;
                    case 2:
                        jSONObject.optInt("value");
                        return true;
                    case 3:
                        this.Sudelse = jSONObject.optInt("value");
                        Button button5 = this.Sudfor;
                        if (button5 != null) {
                            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) button5.getLayoutParams();
                            float f14 = this.Sudgoto;
                            float f15 = this.Sudnew;
                            layoutParams3.width = (int) (f14 * f15);
                            layoutParams3.height = (int) (this.Sudlong * f15);
                            layoutParams3.leftMargin = (int) (this.f25567Sudchar * f15);
                            layoutParams3.topMargin = (int) (this.Sudelse * f15);
                            button5.setLayoutParams(layoutParams3);
                        }
                        ImageButton imageButton4 = this.Sudint;
                        if (imageButton4 != null) {
                            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) imageButton4.getLayoutParams();
                            float f16 = this.Sudgoto;
                            float f17 = this.Sudnew;
                            layoutParams4.width = (int) (f16 * f17);
                            layoutParams4.height = (int) (this.Sudlong * f17);
                            layoutParams4.leftMargin = (int) (this.f25567Sudchar * f17);
                            layoutParams4.topMargin = (int) (this.Sudelse * f17);
                            imageButton4.setLayoutParams(layoutParams4);
                        }
                        return true;
                    case 4:
                        this.f25567Sudchar = jSONObject.optInt("value");
                        Button button6 = this.Sudfor;
                        if (button6 != null) {
                            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) button6.getLayoutParams();
                            float f18 = this.Sudgoto;
                            float f19 = this.Sudnew;
                            layoutParams5.width = (int) (f18 * f19);
                            layoutParams5.height = (int) (this.Sudlong * f19);
                            layoutParams5.leftMargin = (int) (this.f25567Sudchar * f19);
                            layoutParams5.topMargin = (int) (this.Sudelse * f19);
                            button6.setLayoutParams(layoutParams5);
                        }
                        ImageButton imageButton5 = this.Sudint;
                        if (imageButton5 != null) {
                            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) imageButton5.getLayoutParams();
                            float f20 = this.Sudgoto;
                            float f21 = this.Sudnew;
                            layoutParams6.width = (int) (f20 * f21);
                            layoutParams6.height = (int) (this.Sudlong * f21);
                            layoutParams6.leftMargin = (int) (this.f25567Sudchar * f21);
                            layoutParams6.topMargin = (int) (this.Sudelse * f21);
                            imageButton5.setLayoutParams(layoutParams6);
                        }
                        return true;
                    case 5:
                        String strOptString4 = jSONObject.optString("value");
                        this.Sudthis = strOptString4;
                        Button button7 = this.Sudfor;
                        if (button7 != null) {
                            button7.setTextColor(Suddo(strOptString4));
                        }
                        return true;
                    case 6:
                        this.Sudgoto = jSONObject.optInt("value");
                        Button button8 = this.Sudfor;
                        if (button8 != null) {
                            FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) button8.getLayoutParams();
                            float f22 = this.Sudgoto;
                            float f23 = this.Sudnew;
                            layoutParams7.width = (int) (f22 * f23);
                            layoutParams7.height = (int) (this.Sudlong * f23);
                            layoutParams7.leftMargin = (int) (this.f25567Sudchar * f23);
                            layoutParams7.topMargin = (int) (this.Sudelse * f23);
                            button8.setLayoutParams(layoutParams7);
                        }
                        ImageButton imageButton6 = this.Sudint;
                        if (imageButton6 != null) {
                            FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) imageButton6.getLayoutParams();
                            float f24 = this.Sudgoto;
                            float f25 = this.Sudnew;
                            layoutParams8.width = (int) (f24 * f25);
                            layoutParams8.height = (int) (this.Sudlong * f25);
                            layoutParams8.leftMargin = (int) (this.f25567Sudchar * f25);
                            layoutParams8.topMargin = (int) (this.Sudelse * f25);
                            imageButton6.setLayoutParams(layoutParams8);
                        }
                        return true;
                    case 7:
                        int iOptInt = jSONObject.optInt("value");
                        this.Sudconst = iOptInt;
                        Button button9 = this.Sudfor;
                        if (button9 != null) {
                            button9.setTextSize(iOptInt);
                        }
                        return true;
                    case 8:
                        this.f25566Sudbreak = jSONObject.optString("value");
                        Sudint();
                        return true;
                    case 9:
                        this.Sudcatch = jSONObject.optInt("value");
                        Sudint();
                        return true;
                    case 10:
                        this.Sudvoid = jSONObject.optString("value");
                        Sudint();
                        return true;
                    case 11:
                        this.Sudclass = jSONObject.optInt("value");
                        Sudint();
                        return true;
                    default:
                        return true;
                }
            default:
                return false;
        }
    }
}
