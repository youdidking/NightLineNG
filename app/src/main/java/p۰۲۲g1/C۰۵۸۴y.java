package p۰۲۲g1;

import A2.D;
import E.C۰۰۹۱k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۵m2.q;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۹۰z2.C۰۹۲۵n;
import p۰۹۰z2.InterfaceC۰۹۱۷f;
import p۰۹۰z2.V;
import p۰۹۰z2.X;

/* JADX INFO: renamed from: g1.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۸۴y extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C۰۵۶۳c f۸۴۵۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۴۵۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۸۴۵۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P f۸۴۶۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۸۴y(P p3, d dVar) {
        super(2, dVar);
        this.f۸۴۶۰k = p3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۵۸۴y r3 = new C۰۵۸۴y(this.f۸۴۶۰k, dVar);
        r3.f۸۴۵۹j = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۵۸۴y) create((InterfaceC۰۹۱۷f) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۹۱۷f r5;
        a0 a0Var;
        C۰۹۲۵n r6;
        C۰۵۸۲w r10;
        Object objK;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۴۵۸i;
        n nVar = n.f۶۷۷۲a;
        P p3 = this.f۸۴۶۰k;
        if (i3 != 0) {
            if (i3 == 1) {
                InterfaceC۰۹۱۷f r3 = (InterfaceC۰۹۱۷f) this.f۸۴۵۹j;
                Y0.d.T(obj);
                r5 = r3;
            } else if (i3 == 2) {
                a0Var = this.f۸۴۵۷h;
                r5 = (InterfaceC۰۹۱۷f) this.f۸۴۵۹j;
                Y0.d.T(obj);
                r6 = new C۰۹۲۵n((V) p3.f۸۳۵۲n.f۲۳۱h, new C۰۵۸۱v(2, null), 2);
                r10 = new C۰۵۸۲w(a0Var, null);
                this.f۸۴۵۹j = null;
                this.f۸۴۵۷h = null;
                this.f۸۴۵۸i = 3;
                if (!(r5 instanceof X)) {
                    throw ((X) r5).f۱۲۵۳۴h;
                }
                objK = r6.k(new D(new q(), new C۰۰۹۱k(4, r5), r10, 4), this);
                if (objK != aVar) {
                    objK = nVar;
                }
                if (objK != aVar) {
                    objK = nVar;
                }
                if (objK != aVar) {
                    objK = nVar;
                }
                if (objK == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            return nVar;
        }
        Y0.d.T(obj);
        InterfaceC۰۹۱۷f r11 = (InterfaceC۰۹۱۷f) this.f۸۴۵۹j;
        this.f۸۴۵۹j = r11;
        this.f۸۴۵۸i = 1;
        Object objZ = AbstractC۰۸۸۳z.z(p3.f۸۳۴۸j.l(), new G(p3, null), this);
        if (objZ == aVar) {
            return aVar;
        }
        r5 = r11;
        obj = objZ;
        a0Var = (a0) obj;
        if (a0Var instanceof C۰۵۶۳c) {
            Object obj2 = ((C۰۵۶۳c) a0Var).f۸۳۸۵b;
            this.f۸۴۵۹j = r5;
            this.f۸۴۵۷h = (C۰۵۶۳c) a0Var;
            this.f۸۴۵۸i = 2;
            if (r5.c(obj2, this) == aVar) {
                return aVar;
            }
        } else {
            if (a0Var instanceof d0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542".toString());
            }
            if (a0Var instanceof T) {
                throw ((T) a0Var).f۸۳۶۲b;
            }
            if (a0Var instanceof Q) {
                return nVar;
            }
        }
        r6 = new C۰۹۲۵n((V) p3.f۸۳۵۲n.f۲۳۱h, new C۰۵۸۱v(2, null), 2);
        r10 = new C۰۵۸۲w(a0Var, null);
        this.f۸۴۵۹j = null;
        this.f۸۴۵۷h = null;
        this.f۸۴۵۸i = 3;
        if (!(r5 instanceof X)) {
            throw ((X) r5).f۱۲۵۳۴h;
        }
        objK = r6.k(new D(new q(), new C۰۰۹۱k(4, r5), r10, 4), this);
        if (objK != aVar) {
            objK = nVar;
        }
        if (objK != aVar) {
            objK = nVar;
        }
        if (objK != aVar) {
            objK = nVar;
        }
        if (objK == aVar) {
            return aVar;
        }
        return nVar;
    }
}
