package pi;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class d extends BufferedWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public char[] f37588b;

    public d(Writer writer) {
        super(writer);
        this.f37588b = new char[64];
        String strLineSeparator = Strings.lineSeparator();
        this.f37587a = strLineSeparator != null ? strLineSeparator.length() : 2;
    }

    public final void a(byte[] bArr) throws IOException {
        char[] cArr;
        int i10;
        byte[] bArrEncode = org.bouncycastle.util.encoders.a.encode(bArr);
        int length = 0;
        while (length < bArrEncode.length) {
            int i11 = 0;
            while (true) {
                cArr = this.f37588b;
                if (i11 == cArr.length || (i10 = length + i11) >= bArrEncode.length) {
                    break;
                }
                cArr[i11] = (char) bArrEncode[i10];
                i11++;
            }
            write(cArr, 0, i11);
            newLine();
            length += this.f37588b.length;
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
        int length = ((bVar.getType().length() + 10 + this.f37587a) * 2) + 10;
        if (!bVar.getHeaders().isEmpty()) {
            for (a aVar : bVar.getHeaders()) {
                length += aVar.getName().length() + 2 + aVar.getValue().length() + this.f37587a;
            }
            length += this.f37587a;
        }
        int length2 = ((bVar.getContent().length + 2) / 3) * 4;
        return length + length2 + (((length2 + 63) / 64) * this.f37587a);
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
