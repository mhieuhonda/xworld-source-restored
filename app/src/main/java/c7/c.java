package c7;

import e7.k;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f16478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f16479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f16480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f16481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16483f;

    public c(List<k> list, char c10, double d10, double d11, String str, String str2) {
        this.f16478a = list;
        this.f16479b = c10;
        this.f16480c = d10;
        this.f16481d = d11;
        this.f16482e = str;
        this.f16483f = str2;
    }

    public static int hashFor(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<k> getShapes() {
        return this.f16478a;
    }

    public double getWidth() {
        return this.f16481d;
    }

    public int hashCode() {
        return hashFor(this.f16479b, this.f16483f, this.f16482e);
    }
}
