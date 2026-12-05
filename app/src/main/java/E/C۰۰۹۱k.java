package E;

import A2.C۰۰۰۰a;
import I1.C۰۳۲۳z;
import android.os.Build;
import android.view.View;
import com.youdidking.nightlineng.NightLineApp;
import p۰۲۲g1.C۰۵۶۳c;
import p۰۲۲g1.C۰۵۸۳x;
import p۰۶۵t0.C۰۸۵۸z0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: renamed from: E.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۹۱k implements InterfaceC۰۹۱۷f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۵۳۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۱۵۳۷i;

    public /* synthetic */ C۰۰۹۱k(int i3, Object obj) {
        this.f۱۵۳۶h = i3;
        this.f۱۵۳۷i = obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:91:0x0165  */
    @Override // p۰۹۰z2.InterfaceC۰۹۱۷f
    public final Object c(Object obj, c2.d dVar) throws Throwable {
        Object obj2;
        Object objS;
        C۰۵۸۳x r3;
        Object objD;
        switch (this.f۱۵۳۶h) {
            case 0:
                p۰۵۵q.j jVar = (p۰۵۵q.j) obj;
                boolean z3 = jVar instanceof p۰۵۵q.h;
                R.r rVar = (R.r) this.f۱۵۳۷i;
                if (z3) {
                    rVar.add(jVar);
                } else {
                    if (jVar instanceof p۰۵۵q.i) {
                        obj2 = ((p۰۵۵q.i) jVar).f۱۰۰۰۶a;
                    } else if (jVar instanceof p۰۵۵q.d) {
                        rVar.add(jVar);
                    } else if (jVar instanceof p۰۵۵q.e) {
                        obj2 = ((p۰۵۵q.e) jVar).f۹۹۹۹a;
                    } else if (jVar instanceof p۰۵۵q.n) {
                        rVar.add(jVar);
                    } else if (jVar instanceof p۰۵۵q.o) {
                        obj2 = ((p۰۵۵q.o) jVar).f۱۰۰۱۰a;
                    } else if (jVar instanceof p۰۵۵q.m) {
                        obj2 = ((p۰۵۵q.m) jVar).f۱۰۰۰۸a;
                    }
                    rVar.remove(obj2);
                }
                return Y1.n.f۶۷۷۲a;
            case 1:
                I1.D d3 = (I1.D) obj;
                Y1.n nVar = Y1.n.f۶۷۷۲a;
                try {
                    M1.e.f۴۵۱۶a.a((NightLineApp) this.f۱۵۳۷i, d3);
                    objS = nVar;
                } catch (Throwable th) {
                    objS = Y0.d.s(th);
                }
                Throwable thA = Y1.j.a(objS);
                if (thA != null) {
                    A.k.q("Auto fallback check failed: ", thA.getMessage(), I1.L.f۳۵۲۶a, "APP");
                }
                return nVar;
            case 2:
                I1.D d4 = (I1.D) obj;
                I1.F1 f3 = (I1.F1) this.f۱۵۳۷i;
                f3.getClass();
                if (d4 instanceof I1.B) {
                    f3.d();
                } else if (d4 instanceof C۰۳۲۳z) {
                    f3.f();
                    f3.e(d4, 0.0d, 0.0d);
                } else {
                    if (!(d4 instanceof I1.A) && !(d4 instanceof I1.C)) {
                        throw new B1.c();
                    }
                    f3.e(d4, 0.0d, 0.0d);
                }
                return Y1.n.f۶۷۷۲a;
            case 3:
                Object objC = ((p۰۸۶y2.n) ((p۰۸۶y2.o) this.f۱۵۳۷i)).f۱۲۲۵۶k.c(dVar, obj);
                return objC == p۰۱۱d2.a.f۸۰۵۰h ? objC : Y1.n.f۶۷۷۲a;
            case 4:
                if (dVar instanceof C۰۵۸۳x) {
                    r3 = (C۰۵۸۳x) dVar;
                    int i3 = r3.f۸۴۵۵i;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        r3.f۸۴۵۵i = i3 - Integer.MIN_VALUE;
                    } else {
                        r3 = new C۰۵۸۳x(this, dVar);
                    }
                } else {
                    r3 = new C۰۵۸۳x(this, dVar);
                }
                Object obj3 = r3.f۸۴۵۴h;
                p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
                int i4 = r3.f۸۴۵۵i;
                if (i4 == 0) {
                    Y0.d.T(obj3);
                    p۰۲۲g1.a0 a0Var = (p۰۲۲g1.a0) obj;
                    if (a0Var instanceof p۰۲۲g1.T) {
                        throw ((p۰۲۲g1.T) a0Var).f۸۳۶۲b;
                    }
                    if (!(a0Var instanceof C۰۵۶۳c)) {
                        if (a0Var instanceof p۰۲۲g1.Q ? true : a0Var instanceof p۰۲۲g1.d0) {
                            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542".toString());
                        }
                        throw new B1.c();
                    }
                    Object obj4 = ((C۰۵۶۳c) a0Var).f۸۳۸۵b;
                    r3.f۸۴۵۵i = 1;
                    if (((InterfaceC۰۹۱۷f) this.f۱۵۳۷i).c(obj4, r3) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Y0.d.T(obj3);
                }
                return Y1.n.f۶۷۷۲a;
            case 5:
                p۰۲۲g1.P p3 = (p۰۲۲g1.P) this.f۱۵۳۷i;
                boolean z4 = p3.f۸۳۵۲n.g() instanceof p۰۲۲g1.Q;
                Y1.n nVar2 = Y1.n.f۶۷۷۲a;
                return (z4 || (objD = p۰۲۲g1.P.d(p3, true, dVar)) != p۰۱۱d2.a.f۸۰۵۰h) ? nVar2 : objD;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                ((C۰۸۵۸z0) this.f۱۵۳۷i).f۱۱۴۵۱h.i(((Number) obj).floatValue());
                return Y1.n.f۶۷۷۲a;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                p۰۸۷z.s sVar = (p۰۸۷z.s) this.f۱۵۳۷i;
                if (Build.VERSION.SDK_INT >= 34) {
                    p۰۸۷z.h.f۱۲۲۹۳a.a(sVar.A(), (View) sVar.f۱۲۳۰۵i);
                } else {
                    sVar.getClass();
                }
                return Y1.n.f۶۷۷۲a;
            default:
                ((p۰۴۵m2.u) this.f۱۵۳۷i).f۹۳۱۲h = obj;
                throw new C۰۰۰۰a(this);
        }
    }

    public C۰۰۹۱k(InterfaceC۰۸۸۲y r3, NightLineApp nightLineApp) {
        this.f۱۵۳۶h = 1;
        this.f۱۵۳۷i = nightLineApp;
    }
}
