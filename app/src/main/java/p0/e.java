package p0;

import D.Sudif;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import b0.b0;
import b0.e0;
import b0.f0;
import b0.h0;
import b0.q0;
import b0.u0;
import org.json.JSONObject;
import tech.sud.gip.R$id;
import tech.sud.gip.R$layout;
import tech.sud.gip.R$string;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e extends l {
    public static final String Sudsuper = "SudGIP ".concat(e.class.getSimpleName());

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public final View f37346Sudbreak;
    public final TextView Sudbyte;
    public final ImageView Sudcase;
    public final TextView Sudcatch;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public final ProgressBar f37347Sudchar;
    public final TextView Sudclass;
    public final TextView Sudconst;
    public final View Sudelse;
    public final boolean Sudfinal;
    public final boolean Sudfloat;
    public final TextView Sudgoto;
    public final TextView Sudlong;
    public final Context Sudnew;
    public ValueAnimator Sudshort;
    public final View Sudthis;
    public final View Sudtry;
    public final View Sudvoid;
    public int Sudfor = 0;
    public int Sudint = 0;

    public e(Context context) {
        String string;
        Sudif sudif;
        e0.a aVar = e0.b.f24287Suddo;
        boolean z10 = aVar.f24286Sudif;
        this.Sudfinal = z10;
        boolean z11 = aVar.f24285Suddo;
        this.Sudfloat = z11;
        this.Sudnew = context;
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.fsm_mgp_game_loading_layout, (ViewGroup) null);
        this.Sudtry = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(R$id.reload_btn);
        this.Sudbyte = textView;
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.big_loading_pic);
        this.Sudcase = imageView;
        this.f37347Sudchar = (ProgressBar) viewInflate.findViewById(R$id.loading_progress);
        this.Sudelse = viewInflate.findViewById(R$id.fsm_mgp_game_loading_progress);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.loading_tip);
        this.Sudgoto = textView2;
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.loading_tip_result);
        this.Sudlong = textView3;
        this.Sudthis = viewInflate.findViewById(R$id.loading_panel);
        View viewFindViewById = viewInflate.findViewById(R$id.container_progress);
        this.Sudvoid = viewFindViewById;
        this.f37346Sudbreak = viewInflate.findViewById(R$id.fsm_mgp_container_timeout);
        this.Sudcatch = (TextView) viewInflate.findViewById(R$id.fsm_mgp_tv_timeout_tip);
        TextView textView4 = (TextView) viewInflate.findViewById(R$id.fsm_mgp_tv_continue_wait);
        this.Sudclass = textView4;
        TextView textView5 = (TextView) viewInflate.findViewById(R$id.fsm_mgp_tv_timeout_reload);
        this.Sudconst = textView5;
        c.g gVarSudint = d.c.Sudint();
        if (gVarSudint == null || (sudif = gVarSudint.Sudint) == null) {
            string = context.getText(R$string.fsm_mgp_loading_reload_game).toString();
        } else {
            string = sudif.Suddo(d.c.Sudint);
            if (TextUtils.isEmpty(string)) {
                string = context.getText(R$string.fsm_mgp_loading_reload_game).toString();
            }
        }
        textView.setText(string);
        textView.setOnClickListener(new View.OnClickListener() { // from class: p0.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f37345a.Suddo(view);
            }
        });
        if (!z11) {
            imageView.setVisibility(4);
        }
        if (z10) {
            viewFindViewById.setVisibility(4);
            textView2.setVisibility(4);
            textView3.setVisibility(4);
        }
        textView4.setOnClickListener(new r(this));
        textView5.setOnClickListener(new t(this));
    }

    public final void Suddo(View view) {
        n0.e eVar = this.f37356Suddo;
        eVar.getClass();
        LogUtils.file("ProxySudFSTAPPImpl", "onLoadingRetry");
        SudLogger.d(n0.c.Sudthrows, "onLoadingRetry");
        eVar.f33321Suddo.f33319Sudthrow.Sudint();
        eVar.f33321Suddo.Suddo();
        n0.c cVar = eVar.f33321Suddo;
        cVar.Suddo(cVar.Sudbyte);
        this.Sudbyte.setVisibility(4);
    }

    public final void Sudfor() {
        ValueAnimator valueAnimator = this.Sudshort;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Sudshort = null;
        }
    }

    public final void Sudif() {
        Sudfor();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 80);
        this.Sudshort = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(1000L);
        this.Sudshort.setInterpolator(new LinearInterpolator());
        this.Sudshort.addUpdateListener(new b(this));
        this.Sudshort.start();
    }

    public final void Suddo(String str) {
        b0.a aVar;
        int i10;
        if (!this.Sudfloat || this.Sudfinal || TextUtils.isEmpty(str)) {
            return;
        }
        Context context = this.Sudnew;
        if (b0.b.Sudelse == null) {
            synchronized (b0.b.class) {
                try {
                    if (b0.b.Sudelse == null) {
                        if (context != null) {
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                Context applicationContext2 = applicationContext.getApplicationContext();
                                h0 h0Var = new h0(applicationContext2);
                                b0.s sVar = new b0.s(applicationContext2);
                                b0.r rVar = new b0.r();
                                q0 q0Var = new q0(sVar);
                                b0.b.Sudelse = new b0.b(applicationContext2, new b0.c(applicationContext2, rVar, b0.b.f16022Sudchar, h0Var, sVar, q0Var), sVar, q0Var);
                            } else {
                                throw new IllegalArgumentException("Context must not be null.");
                            }
                        } else {
                            throw new IllegalStateException("context == null");
                        }
                    }
                } finally {
                }
            }
        }
        b0.b bVar = b0.b.Sudelse;
        bVar.getClass();
        if (str == null) {
            aVar = new b0.a(bVar, null);
        } else if (str.trim().length() != 0) {
            aVar = new b0.a(bVar, Uri.parse(str));
        } else {
            throw new IllegalArgumentException("Path must not be empty.");
        }
        int i11 = aVar.Sudfor | 1;
        aVar.Sudfor = i11;
        int i12 = new int[]{2}[0];
        if (i12 != 0) {
            if (i12 == 1) {
                i10 = 1;
            } else {
                if (i12 != 2) {
                    throw null;
                }
                i10 = 2;
            }
            aVar.Sudfor = i10 | i11;
            ImageView imageView = this.Sudcase;
            System.nanoTime();
            u0.Suddo();
            if (imageView != null) {
                if (aVar.f16021Sudif.f16036Suddo == null) {
                    aVar.f16020Suddo.Suddo(imageView);
                    b0.k.Suddo(imageView);
                    return;
                }
                b0.a.Sudint.getAndIncrement();
                e0 e0Var = aVar.f16021Sudif;
                if (e0Var.f16037Sudif == 0) {
                    e0Var.f16037Sudif = 2;
                }
                Uri uri = e0Var.f16036Suddo;
                f0 f0Var = new f0(uri, e0Var.f16037Sudif);
                StringBuilder sb2 = u0.f16066Suddo;
                if (uri != null) {
                    String string = uri.toString();
                    sb2.ensureCapacity(string.length() + 50);
                    sb2.append(string);
                } else {
                    sb2.ensureCapacity(50);
                    sb2.append(0);
                }
                sb2.append('\n');
                String string2 = sb2.toString();
                sb2.setLength(0);
                if ((aVar.Sudfor & 1) == 0) {
                    b0.b bVar2 = aVar.f16020Suddo;
                    Bitmap bitmapSuddo = bVar2.Sudint.Suddo(string2);
                    if (bitmapSuddo != null) {
                        bVar2.Sudnew.f16060Sudif.sendEmptyMessage(0);
                    } else {
                        bVar2.Sudnew.f16060Sudif.sendEmptyMessage(1);
                    }
                    if (bitmapSuddo != null) {
                        aVar.f16020Suddo.Suddo(imageView);
                        b0.k.Suddo(imageView, aVar.f16020Suddo.f16024Sudif, bitmapSuddo, 1);
                        return;
                    }
                }
                b0.k.Suddo(imageView);
                b0.h hVar = new b0.h(aVar.f16020Suddo, imageView, f0Var, aVar.Sudfor, string2);
                b0.b bVar3 = aVar.f16020Suddo;
                Object objSudif = hVar.Sudif();
                if (objSudif != null && bVar3.Sudtry.get(objSudif) != hVar) {
                    bVar3.Suddo(objSudif);
                    bVar3.Sudtry.put(objSudif, hVar);
                }
                b0 b0Var = bVar3.Sudfor.Sudcase;
                b0Var.sendMessage(b0Var.obtainMessage(1, hVar));
                return;
            }
            throw new IllegalArgumentException("Target must not be null.");
        }
        throw new IllegalArgumentException("Memory policy cannot be null.");
    }

    public final void Suddo(int i10, JSONObject jSONObject) {
        if (i10 == 1) {
            this.Sudfor = 20;
            this.f37356Suddo.f33321Suddo.f33319Sudthrow.Suddo("getMgInfo", 20, jSONObject);
        } else if (i10 == 2) {
            this.Sudfor = 40;
            this.f37356Suddo.f33321Suddo.f33319Sudthrow.Suddo("downloadCore", 40, jSONObject);
        } else if (i10 == 3) {
            this.Sudfor = 80;
            this.f37356Suddo.f33321Suddo.f33319Sudthrow.Suddo("checkoutGamePackage", 80, jSONObject);
        } else if (i10 == 5) {
            this.Sudfor = 100;
            this.f37356Suddo.f33321Suddo.f33319Sudthrow.Suddo("loadGamePercent", 100, jSONObject);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.f37347Sudchar.setProgress(this.Sudfor, true);
        } else {
            this.f37347Sudchar.setProgress(this.Sudfor);
        }
        n0.e eVar = this.f37356Suddo;
        eVar.f33321Suddo.Suddo(2, 0, this.Sudfor, false);
        Sudfor();
        Suddo();
        Suddo(0, true, this.Sudfor, false);
    }

    public final void Suddo(long j10, long j11, int i10, int i11) {
        int i12 = (int) ((((long) i10) * j10) / j11);
        if (i12 < 0) {
            i12 = 0;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.f37347Sudchar.setProgress(this.Sudfor + i12, true);
        } else {
            this.f37347Sudchar.setProgress(this.Sudfor + i12);
        }
        this.f37356Suddo.f33321Suddo.Suddo(2, 0, this.Sudfor + i12, false);
        Sudfor();
        Suddo();
        Suddo(0, false, this.Sudfor + i12, false);
        if (j10 == j11) {
            this.Sudfor = i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Suddo(int r8, boolean r9, int r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.e.Suddo(int, boolean, int, boolean):void");
    }

    public final void Suddo() {
        if (this.Sudfinal) {
            return;
        }
        this.f37346Sudbreak.setVisibility(8);
    }
}
