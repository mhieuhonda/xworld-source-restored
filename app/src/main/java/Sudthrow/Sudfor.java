package Sudthrow;

import androidx.core.view.a1;
import java.nio.charset.CharacterCodingException;

/* JADX INFO: loaded from: classes.dex */
public class Sudfor extends Exception {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final int f78Suddo;

    public Sudfor(int i10) {
        this.f78Suddo = i10;
    }

    public Sudfor(int i10, String str) {
        super(str);
        this.f78Suddo = i10;
    }

    public Sudfor(CharacterCodingException characterCodingException) {
        super(characterCodingException);
        this.f78Suddo = a1.TYPE_CROSSHAIR;
    }
}
