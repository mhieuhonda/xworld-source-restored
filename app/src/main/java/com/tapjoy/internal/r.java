package com.tapjoy.internal;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes6.dex */
public enum r {
    UNSPECIFIED,
    PORTRAIT,
    LANDSCAPE,
    SQUARE,
    NATURAL_PORTRAIT(PORTRAIT),
    RIGHT_LANDSCAPE(LANDSCAPE, NATURAL_PORTRAIT),
    REVERSE_PORTRAIT(PORTRAIT, NATURAL_PORTRAIT),
    LEFT_LANDSCAPE(LANDSCAPE, NATURAL_PORTRAIT),
    NATURAL_LANDSCAPE(LANDSCAPE),
    RIGHT_PORTRAIT(PORTRAIT, NATURAL_LANDSCAPE),
    REVERSE_LANDSCAPE(LANDSCAPE, NATURAL_LANDSCAPE),
    LEFT_PORTRAIT(PORTRAIT, NATURAL_LANDSCAPE),
    NATURAL_SQUARE(SQUARE),
    RIGHT_SQUARE(SQUARE, NATURAL_SQUARE),
    REVERSE_SQUARE(SQUARE, NATURAL_SQUARE),
    LEFT_SQUARE(SQUARE, NATURAL_SQUARE);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f23135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f23136b;

    r() {
        this.f23135a = this;
        this.f23136b = null;
    }

    public int a() {
        if (this.f23136b != null) {
            return ordinal() - this.f23136b.ordinal();
        }
        return 0;
    }

    public boolean b() {
        r rVar = LANDSCAPE;
        return this == rVar || this.f23135a == rVar;
    }

    public boolean c() {
        r rVar = PORTRAIT;
        return this == rVar || this.f23135a == rVar;
    }

    public static r a(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int rotation = defaultDisplay.getRotation();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i10 = point.x;
        int i11 = point.y;
        if (i10 < i11) {
            int i12 = rotation & 3;
            return i12 != 1 ? i12 != 2 ? i12 != 3 ? NATURAL_PORTRAIT : LEFT_PORTRAIT : REVERSE_PORTRAIT : RIGHT_PORTRAIT;
        }
        if (i10 > i11) {
            int i13 = rotation & 3;
            return i13 != 1 ? i13 != 2 ? i13 != 3 ? NATURAL_LANDSCAPE : LEFT_LANDSCAPE : REVERSE_LANDSCAPE : RIGHT_LANDSCAPE;
        }
        int i14 = rotation & 3;
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? NATURAL_SQUARE : LEFT_SQUARE : REVERSE_SQUARE : RIGHT_SQUARE;
    }

    r(r rVar) {
        this.f23135a = rVar;
        this.f23136b = this;
    }

    r(r rVar, r rVar2) {
        this.f23135a = rVar;
        this.f23136b = rVar2;
    }
}
