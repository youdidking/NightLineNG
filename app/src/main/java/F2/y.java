package F2;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class y extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f۲۱۵۱e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f۲۱۵۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f۲۱۵۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f۲۱۵۴d;

    static {
        String str = o.f۲۱۲۹i;
        f۲۱۵۱e = n.q("/", false);
    }

    public y(o oVar, k kVar, LinkedHashMap linkedHashMap) {
        p۰۴۵m2.j.f(kVar, "fileSystem");
        this.f۲۱۵۲b = oVar;
        this.f۲۱۵۳c = kVar;
        this.f۲۱۵۴d = linkedHashMap;
    }

    @Override // F2.g
    public final void a(o oVar, o oVar2) throws IOException {
        p۰۴۵m2.j.f(oVar2, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // F2.g
    public final void b(o oVar) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // F2.g
    public final void c(o oVar) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // F2.g
    public final f e(o oVar) throws Throwable {
        s sVarQ;
        p۰۴۵m2.j.f(oVar, "path");
        o oVar2 = f۲۱۵۱e;
        oVar2.getClass();
        G2.f fVar = (G2.f) this.f۲۱۵۴d.get(G2.b.b(oVar2, oVar, true));
        Throwable th = null;
        if (fVar == null) {
            return null;
        }
        boolean z3 = fVar.f۲۵۳۳b;
        f fVar2 = new f(!z3, z3, z3 ? null : Long.valueOf(fVar.f۲۵۳۵d), null, fVar.f۲۵۳۷f, null);
        long j3 = fVar.f۲۵۳۸g;
        if (j3 == -1) {
            return fVar2;
        }
        j jVarF = this.f۲۱۵۳c.f(this.f۲۱۵۲b);
        try {
            sVarQ = p۰۰۰a.a.Q(jVarF.e(j3));
            try {
                jVarF.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (jVarF != null) {
                try {
                    jVarF.close();
                } catch (Throwable th4) {
                    X.d.k(th3, th4);
                }
            }
            sVarQ = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        p۰۴۵m2.j.c(sVarQ);
        f fVarE = G2.a.e(sVarQ, fVar2);
        p۰۴۵m2.j.c(fVarE);
        return fVarE;
    }

    @Override // F2.g
    public final j f(o oVar) {
        p۰۴۵m2.j.f(oVar, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // F2.g
    public final j g(o oVar) throws IOException {
        p۰۴۵m2.j.f(oVar, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // F2.g
    public final x h(o oVar) throws Throwable {
        Throwable th;
        s sVarQ;
        p۰۴۵m2.j.f(oVar, "file");
        o oVar2 = f۲۱۵۱e;
        oVar2.getClass();
        G2.f fVar = (G2.f) this.f۲۱۵۴d.get(G2.b.b(oVar2, oVar, true));
        if (fVar == null) {
            throw new FileNotFoundException("no such file: " + oVar);
        }
        j jVarF = this.f۲۱۵۳c.f(this.f۲۱۵۲b);
        try {
            sVarQ = p۰۰۰a.a.Q(jVarF.e(fVar.f۲۵۳۸g));
            try {
                jVarF.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (jVarF != null) {
                try {
                    jVarF.close();
                } catch (Throwable th4) {
                    X.d.k(th3, th4);
                }
            }
            th = th3;
            sVarQ = null;
        }
        if (th != null) {
            throw th;
        }
        p۰۴۵m2.j.c(sVarQ);
        G2.a.e(sVarQ, null);
        int i3 = fVar.f۲۵۳۶e;
        long j3 = fVar.f۲۵۳۵d;
        return i3 == 0 ? new G2.d(sVarQ, j3, true) : new G2.d(new h(new G2.d(sVarQ, fVar.f۲۵۳۴c, true), new Inflater(true)), j3, false);
    }
}
