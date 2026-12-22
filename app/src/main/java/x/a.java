package x;

import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.constraintlayout.core.widgets.i;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public final byte[] f47647Sudbreak;
    public final int[][] Sudbyte;
    public final int[][] Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public final int[] f47648Sudchar;
    public final int[] Sudelse;
    public final char[] Sudgoto;
    public final char[][] Sudlong;
    public final byte[] Sudthis;
    public final int[][] Sudtry;
    public int[] Sudvoid;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final boolean[] f47649Suddo = new boolean[256];

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final byte[] f47650Sudif = new byte[256];
    public final byte[] Sudfor = new byte[18002];
    public final byte[] Sudint = new byte[18002];
    public final int[] Sudnew = new int[256];

    public a(int i10) {
        Class cls = Integer.TYPE;
        this.Sudtry = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.Sudbyte = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.Sudcase = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.f47648Sudchar = new int[6];
        this.Sudelse = new int[i.OPTIMIZATION_STANDARD];
        this.Sudgoto = new char[256];
        this.Sudlong = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 6, 258);
        this.Sudthis = new byte[6];
        this.f47647Sudbreak = new byte[i10 * AndroidComposeViewAccessibilityDelegateCompat.ParcelSafeTextLength];
    }
}
