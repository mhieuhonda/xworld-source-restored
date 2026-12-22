package ti;

import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

/* JADX INFO: loaded from: classes7.dex */
public class h extends aj.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PrintStream f46556a;

    public h(e eVar) {
        this(eVar.out());
    }

    public final PrintStream a() {
        return this.f46556a;
    }

    public String elapsedTimeAsString(long j10) {
        return NumberFormat.getInstance().format(j10 / 1000.0d);
    }

    public void printFailure(Failure failure, String str) {
        a().println(str + ") " + failure.getTestHeader());
        a().print(failure.getTrace());
    }

    public void printFailures(Result result) {
        List<Failure> failures = result.getFailures();
        if (failures.size() == 0) {
            return;
        }
        int i10 = 1;
        if (failures.size() == 1) {
            a().println("There was " + failures.size() + " failure:");
        } else {
            a().println("There were " + failures.size() + " failures:");
        }
        Iterator<Failure> it = failures.iterator();
        while (it.hasNext()) {
            printFailure(it.next(), "" + i10);
            i10++;
        }
    }

    public void printFooter(Result result) {
        if (result.wasSuccessful()) {
            a().println();
            a().print("OK");
            PrintStream printStreamA = a();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" (");
            sb2.append(result.getRunCount());
            sb2.append(" test");
            sb2.append(result.getRunCount() == 1 ? "" : "s");
            sb2.append(")");
            printStreamA.println(sb2.toString());
        } else {
            a().println();
            a().println("FAILURES!!!");
            a().println("Tests run: " + result.getRunCount() + ",  Failures: " + result.getFailureCount());
        }
        a().println();
    }

    public void printHeader(long j10) {
        a().println();
        a().println("Time: " + elapsedTimeAsString(j10));
    }

    @Override // aj.a
    public void testFailure(Failure failure) {
        this.f46556a.append('E');
    }

    @Override // aj.a
    public void testIgnored(Description description) {
        this.f46556a.append('I');
    }

    @Override // aj.a
    public void testRunFinished(Result result) {
        printHeader(result.getRunTime());
        printFailures(result);
        printFooter(result);
    }

    @Override // aj.a
    public void testStarted(Description description) {
        this.f46556a.append(he.e.EXTENSION_SEPARATOR);
    }

    public h(PrintStream printStream) {
        this.f46556a = printStream;
    }
}
