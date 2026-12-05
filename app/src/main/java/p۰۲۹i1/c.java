package p۰۲۹i1;

import F2.g;
import F2.k;
import F2.o;
import F2.s;
import c2.d;
import java.io.FileNotFoundException;
import p۰۱۱d2.a;
import p۰۲۲g1.InterfaceC۰۵۶۱a;
import p۰۳۷k1.b;
import p۰۳۷k1.h;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public class c implements InterfaceC۰۵۶۱a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f۸۵۰۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f۸۵۰۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f۸۵۰۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f۸۵۰۷d;

    public c(k kVar, o oVar) {
        h hVar = h.f۸۷۲۹a;
        j.f(kVar, "fileSystem");
        j.f(oVar, "path");
        this.f۸۵۰۴a = kVar;
        this.f۸۵۰۵b = oVar;
        this.f۸۵۰۶c = hVar;
        this.f۸۵۰۷d = new a();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0086 A[Catch: FileNotFoundException -> 0x008a, TRY_ENTER, TryCatch #5 {FileNotFoundException -> 0x008a, blocks: (B:43:0x0086, B:46:0x008e, B:20:0x0044), top: B:64:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x008e A[Catch: FileNotFoundException -> 0x008a, TRY_LEAVE, TryCatch #5 {FileNotFoundException -> 0x008a, blocks: (B:43:0x0086, B:46:0x008e, B:20:0x0044), top: B:64:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0099  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object a(c cVar, d dVar) throws Throwable {
        b bVar;
        c cVar2;
        FileNotFoundException e3;
        s sVar;
        Throwable th;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i3 = bVar.f۸۵۰۳l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f۸۵۰۳l = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(cVar, dVar);
            }
        } else {
            bVar = new b(cVar, dVar);
        }
        Object obj = bVar.f۸۵۰۱j;
        a aVar = a.f۸۰۵۰h;
        int i4 = bVar.f۸۵۰۳l;
        boolean z3 = true;
        Throwable th2 = null;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = bVar.f۸۵۰۰i;
            cVar2 = bVar.f۸۴۹۹h;
            try {
                Y0.d.T(obj);
                if (sVar != null) {
                    try {
                        sVar.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                if (sVar != null) {
                    try {
                        sVar.close();
                    } catch (Throwable th5) {
                        try {
                            X.d.k(th, th5);
                        } catch (FileNotFoundException e4) {
                            e3 = e4;
                            if (!cVar2.f۸۵۰۴a.d(cVar2.f۸۵۰۵b)) {
                                throw e3;
                            }
                            cVar2.f۸۵۰۶c.getClass();
                            return new b(z3);
                        }
                    }
                }
                th2 = th;
                obj = null;
            }
            if (th2 == null) {
                throw th2;
            }
            j.c(obj);
            return obj;
        }
        Y0.d.T(obj);
        if (!(!cVar.f۸۵۰۷d.f۸۴۹۸a.get())) {
            throw new IllegalStateException("This scope has already been closed.".toString());
        }
        try {
            s sVarQ = p۰۰۰a.a.Q(cVar.f۸۵۰۴a.h(cVar.f۸۵۰۵b));
            try {
                h hVar = cVar.f۸۵۰۶c;
                bVar.f۸۴۹۹h = cVar;
                bVar.f۸۵۰۰i = sVarQ;
                bVar.f۸۵۰۳l = 1;
                b bVarA = hVar.a(sVarQ);
                if (bVarA == aVar) {
                    return aVar;
                }
                cVar2 = cVar;
                sVar = sVarQ;
                obj = bVarA;
                if (sVar != null) {
                    sVar.close();
                }
                if (th2 == null) {
                    throw th2;
                }
                j.c(obj);
                return obj;
            } catch (Throwable th6) {
                cVar2 = cVar;
                sVar = sVarQ;
                th = th6;
                if (sVar != null) {
                    sVar.close();
                }
                th2 = th;
                obj = null;
            }
        } catch (FileNotFoundException e5) {
            cVar2 = cVar;
            e3 = e5;
            if (!cVar2.f۸۵۰۴a.d(cVar2.f۸۵۰۵b)) {
                throw e3;
            }
            cVar2.f۸۵۰۶c.getClass();
            return new b(z3);
        }
    }

    @Override // p۰۲۲g1.InterfaceC۰۵۶۱a
    public final void close() {
        this.f۸۵۰۷d.f۸۴۹۸a.set(true);
    }
}
