package p۰۲۹i1;

import F2.g;
import F2.j;
import F2.o;
import F2.q;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۳۷k1.h;

/* JADX INFO: loaded from: classes.dex */
public final class k extends c {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [F2.j] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [i1.j] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Object b(d dVar, Object obj) throws Throwable {
        ?? jVar;
        ?? r3;
        n nVar;
        Throwable th;
        q qVar;
        j jVar2;
        n nVar2;
        ?? r4;
        if (dVar instanceof j) {
            j jVar3 = (j) dVar;
            int i3 = jVar3.f۸۵۴۲m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jVar3.f۸۵۴۲m = i3 - Integer.MIN_VALUE;
                jVar = jVar3;
            } else {
                jVar = new j(this, dVar);
            }
        } else {
            jVar = new j(this, dVar);
        }
        Object obj2 = jVar.f۸۵۴۰k;
        a aVar = a.f۸۰۵۰h;
        int i4 = jVar.f۸۵۴۲m;
        n nVar3 = n.f۶۷۷۲a;
        Throwable th2 = null;
        try {
            if (i4 == 0) {
                Y0.d.T(obj2);
                if (!(!this.f۸۵۰۷d.f۸۴۹۸a.get())) {
                    throw new IllegalStateException("This scope has already been closed.".toString());
                }
                g gVar = this.f۸۵۰۴a;
                gVar.getClass();
                o oVar = this.f۸۵۰۵b;
                p۰۴۵m2.j.f(oVar, "file");
                j jVarG = gVar.g(oVar);
                try {
                    q qVar2 = new q(j.a(jVarG));
                    try {
                        h hVar = this.f۸۵۰۶c;
                        jVar.f۸۵۳۷h = jVarG;
                        jVar.f۸۵۳۸i = jVarG;
                        jVar.f۸۵۳۹j = qVar2;
                        jVar.f۸۵۴۲m = 1;
                        hVar.b(obj, qVar2);
                        if (nVar3 == aVar) {
                            return aVar;
                        }
                        j jVar4 = jVarG;
                        jVar2 = jVar4;
                        qVar = qVar2;
                        jVar = jVar4;
                    } catch (Throwable th3) {
                        jVar = jVarG;
                        th = th3;
                        qVar = qVar2;
                        if (qVar != null) {
                            qVar.close();
                        }
                        nVar2 = null;
                        r4 = jVar;
                    }
                } catch (Throwable th4) {
                    r3 = jVarG;
                    th = th4;
                    if (r3 != 0) {
                        try {
                            r3.close();
                        } catch (Throwable th5) {
                            X.d.k(th, th5);
                        }
                    }
                    th2 = th;
                    nVar = null;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qVar = jVar.f۸۵۳۹j;
                j jVar5 = jVar.f۸۵۳۸i;
                jVar = jVar.f۸۵۳۷h;
                try {
                    Y0.d.T(obj2);
                    jVar = jVar;
                    jVar2 = jVar5;
                } catch (Throwable th6) {
                    th = th6;
                    if (qVar != null) {
                        try {
                            qVar.close();
                        } catch (Throwable th7) {
                            X.d.k(th, th7);
                        }
                    }
                    nVar2 = null;
                    r4 = jVar;
                }
            }
            jVar2.flush();
            if (qVar != null) {
                try {
                    qVar.close();
                } catch (Throwable th8) {
                    th = th8;
                }
            }
            th = null;
            nVar2 = nVar3;
            r4 = jVar;
            if (th != null) {
                throw th;
            }
            p۰۴۵m2.j.c(nVar2);
            if (r4 != 0) {
                try {
                    r4.close();
                } catch (Throwable th9) {
                    th2 = th9;
                }
            }
            nVar = nVar3;
            if (th2 != null) {
                throw th2;
            }
            p۰۴۵m2.j.c(nVar);
            return nVar3;
        } catch (Throwable th10) {
            th = th10;
            r3 = jVar;
        }
    }
}
