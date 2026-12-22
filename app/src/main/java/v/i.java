package v;

import Sudchar.Sudcase;
import Sudchar.Sudfor;
import Sudchar.Sudif;
import Sudchar.Sudint;
import Sudchar.Sudnew;
import j$.util.Objects;
import java.net.SocketException;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public volatile boolean Sudbyte;
    public volatile boolean Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public volatile Exception f46924Sudchar;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public String f46925Suddo;
    public volatile boolean Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final d0.b f46926Sudif;
    public volatile boolean Sudint;
    public volatile boolean Sudnew;
    public volatile boolean Sudtry;

    public i(d0.b bVar) {
        this.f46926Sudif = bVar;
    }

    public final d0.b Suddo() {
        d0.b bVar = this.f46926Sudif;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalArgumentException();
    }

    public final boolean Sudif() {
        return this.Sudfor || this.Sudint || this.Sudnew || this.Sudtry || this.Sudbyte || this.Sudcase;
    }

    public final void Suddo(Exception exc) {
        if (this.Sudint) {
            return;
        }
        if (exc instanceof Sudnew) {
            this.Sudfor = true;
            this.f46924Sudchar = exc;
            return;
        }
        if (exc instanceof Sudcase) {
            this.Sudnew = true;
            this.f46924Sudchar = exc;
            return;
        }
        if (exc == Sudif.f74Suddo) {
            this.Sudbyte = true;
            return;
        }
        if (exc instanceof Sudint) {
            this.Sudcase = true;
            this.f46924Sudchar = exc;
        } else if (exc != Sudfor.f73Suddo) {
            this.Sudtry = true;
            this.f46924Sudchar = exc;
            if (exc instanceof SocketException) {
                return;
            }
            Objects.toString(exc);
        }
    }
}
