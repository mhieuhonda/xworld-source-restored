package km;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class d extends BufferedWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public char[] f30229b;

    public d(Writer writer) {
        super(writer);
        this.f30229b = new char[64];
        String strLineSeparator = Strings.lineSeparator();
        if (strLineSeparator != null) {
            this.f30228a = strLineSeparator.length();
        } else {
            this.f30228a = 2;
        }
    }

    public final void a(byte[] bArr) throws IOException {
        char[] cArr;
        int i10;
        byte[] bArrEncode = org.spongycastle.util.encoders.a.encode(bArr);
        int length = 0;
        while (length < bArrEncode.length) {
            int i11 = 0;
            while (true) {
                cArr = this.f30229b;
                if (i11 == cArr.length || (i10 = length + i11) >= bArrEncode.length) {
                    break;
                }
                cArr[i11] = (char) bArrEncode[i10];
                i11++;
            }
            write(cArr, 0, i11);
            newLine();
            length += this.f30229b.length;
        }
    }

    public final void b(String str) throws IOException {
        write("-----END " + str + "-----");
        newLine();
    }

    public final void c(String str) throws IOException {
        write("-----BEGIN " + str + "-----");
        newLine();
    }

    public int getOutputSize(b bVar) {
        int length = ((bVar.getType().length() + 10 + this.f30228a) * 2) + 10;
        if (!bVar.getHeaders().isEmpty()) {
            for (a aVar : bVar.getHeaders()) {
                length += aVar.getName().length() + 2 + aVar.getValue().length() + this.f30228a;
            }
            length += this.f30228a;
        }
        int length2 = ((bVar.getContent().length + 2) / 3) * 4;
        return length + length2 + (((length2 + 63) / 64) * this.f30228a);
    }

    public void writeObject(c cVar) throws IOException {
        b bVarGenerate = cVar.generate();
        c(bVarGenerate.getType());
        if (!bVarGenerate.getHeaders().isEmpty()) {
            for (a aVar : bVarGenerate.getHeaders()) {
                write(aVar.getName());
                write(": ");
                write(aVar.getValue());
                newLine();
            }
            newLine();
        }
        a(bVarGenerate.getContent());
        b(bVarGenerate.getType());
    }
}
