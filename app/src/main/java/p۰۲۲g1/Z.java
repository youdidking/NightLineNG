package p۰۲۲g1;

import B.X;
import E2.a;
import E2.d;
import E2.e;
import java.util.concurrent.atomic.AtomicInteger;
import p۰۴۱l2.c;
import p۰۴۲m.q0;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f۸۳۸۱a = e.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f۸۳۸۲b = new X(24);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f۸۳۸۳c = new q0(new Y(2, null));

    public Z(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.f۸۳۸۲b.f۲۳۱h).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(c cVar, c2.d dVar) {
        W w3;
        d dVar2;
        Throwable th;
        a aVar;
        if (dVar instanceof W) {
            w3 = (W) dVar;
            int i3 = w3.f۸۳۷۵l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                w3.f۸۳۷۵l = i3 - Integer.MIN_VALUE;
            } else {
                w3 = new W(this, dVar);
            }
        } else {
            w3 = new W(this, dVar);
        }
        Object obj = w3.f۸۳۷۳j;
        p۰۱۱d2.a aVar2 = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = w3.f۸۳۷۵l;
        try {
            if (i4 == 0) {
                Y0.d.T(obj);
                w3.f۸۳۷۱h = cVar;
                dVar2 = this.f۸۳۸۱a;
                w3.f۸۳۷۲i = dVar2;
                w3.f۸۳۷۵l = 1;
                if (dVar2.c(w3, null) == aVar2) {
                    return aVar2;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (a) w3.f۸۳۷۱h;
                    try {
                        Y0.d.T(obj);
                        ((d) aVar).e(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        ((d) aVar).e(null);
                        throw th;
                    }
                }
                d dVar3 = w3.f۸۳۷۲i;
                c cVar2 = (c) w3.f۸۳۷۱h;
                Y0.d.T(obj);
                dVar2 = dVar3;
                cVar = cVar2;
            }
            w3.f۸۳۷۱h = dVar2;
            w3.f۸۳۷۲i = null;
            w3.f۸۳۷۵l = 2;
            Object objI = cVar.i(w3);
            if (objI == aVar2) {
                return aVar2;
            }
            d dVar4 = dVar2;
            obj = objI;
            aVar = dVar4;
            ((d) aVar).e(null);
            return obj;
        } catch (Throwable th3) {
            d dVar5 = dVar2;
            th = th3;
            aVar = dVar5;
            ((d) aVar).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(p۰۴۱l2.e eVar, c2.d dVar) {
        X x3;
        d dVar2;
        Throwable th;
        boolean z3;
        if (dVar instanceof X) {
            x3 = (X) dVar;
            int i3 = x3.f۸۳۸۰l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                x3.f۸۳۸۰l = i3 - Integer.MIN_VALUE;
            } else {
                x3 = new X(this, dVar);
            }
        } else {
            x3 = new X(this, dVar);
        }
        Object obj = x3.f۸۳۷۸j;
        Object obj2 = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = x3.f۸۳۸۰l;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3 = x3.f۸۳۷۷i;
            dVar2 = x3.f۸۳۷۶h;
            try {
                Y0.d.T(obj);
                if (z3) {
                    dVar2.e(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z3) {
                    dVar2.e(null);
                }
                throw th;
            }
        }
        Y0.d.T(obj);
        d dVar3 = this.f۸۳۸۱a;
        boolean zD = dVar3.d(null);
        try {
            Object objValueOf = Boolean.valueOf(zD);
            x3.f۸۳۷۶h = dVar3;
            x3.f۸۳۷۷i = zD;
            x3.f۸۳۸۰l = 1;
            Object objInvoke = eVar.invoke(objValueOf, x3);
            if (objInvoke == obj2) {
                return obj2;
            }
            dVar2 = dVar3;
            obj = objInvoke;
            z3 = zD;
            if (z3) {
                dVar2.e(null);
            }
            return obj;
        } catch (Throwable th3) {
            dVar2 = dVar3;
            th = th3;
            z3 = zD;
            if (z3) {
                dVar2.e(null);
            }
            throw th;
        }
    }
}
