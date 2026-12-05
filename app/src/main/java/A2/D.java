package A2;

import B2.AbstractC۰۰۴۱a;
import F.C۰۱۴۰c;
import F.C۰۱۴۳f;
import F.C۰۱۴۴g;
import H.C۰۲۰۸q0;
import H.Y0;
import p۰۴۲m.g0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;
import p۰۹۰z2.C۰۹۱۴c;
import p۰۹۰z2.C۰۹۱۵d;
import p۰۹۰z2.C۰۹۲۶o;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC۰۹۱۷f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۱۰۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۱۰۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f۱۰۳k;

    public /* synthetic */ D(Object obj, Object obj2, Object obj3, int i3) {
        this.f۱۰۰h = i3;
        this.f۱۰۱i = obj;
        this.f۱۰۲j = obj2;
        this.f۱۰۳k = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p۰۹۰z2.InterfaceC۰۹۱۷f
    public final Object c(Object obj, c2.d dVar) throws Throwable {
        C۰۱۴۴g r3;
        D d3;
        boolean zBooleanValue;
        C۰۹۱۴c r4;
        C۰۹۲۶o r5;
        D d4;
        switch (this.f۱۰۰h) {
            case 0:
                Object objA = AbstractC۰۰۰۲c.a((c2.i) this.f۱۰۱i, obj, this.f۱۰۲j, (C) this.f۱۰۳k, dVar);
                return objA == p۰۱۱d2.a.f۸۰۵۰h ? objA : Y1.n.f۶۷۷۲a;
            case 1:
                if (dVar instanceof C۰۱۴۴g) {
                    r3 = (C۰۱۴۴g) dVar;
                    int i3 = r3.f۲۰۰۱l;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        r3.f۲۰۰۱l = i3 - Integer.MIN_VALUE;
                    } else {
                        r3 = new C۰۱۴۴g(this, dVar);
                    }
                } else {
                    r3 = new C۰۱۴۴g(this, dVar);
                }
                Object obj2 = r3.f۱۹۹۹j;
                p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
                int i4 = r3.f۲۰۰۱l;
                if (i4 == 0) {
                    Y0.d.T(obj2);
                    X x3 = (X) ((p۰۴۵m2.u) this.f۱۰۱i).f۹۳۱۲h;
                    if (x3 != null) {
                        x3.b(new C۰۱۴۰c());
                        r3.f۱۹۹۷h = this;
                        r3.f۱۹۹۸i = obj;
                        r3.getClass();
                        r3.f۲۰۰۱l = 1;
                        if (x3.e(r3) == aVar) {
                            return aVar;
                        }
                    }
                    d3 = this;
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = r3.f۱۹۹۸i;
                    d3 = r3.f۱۹۹۷h;
                    Y0.d.T(obj2);
                }
                p۰۴۵m2.u uVar = (p۰۴۵m2.u) d3.f۱۰۱i;
                p۰۴۱l2.e eVar = (p۰۴۱l2.e) d3.f۱۰۳k;
                InterfaceC۰۸۸۲y r6 = (InterfaceC۰۸۸۲y) d3.f۱۰۲j;
                uVar.f۹۳۱۲h = AbstractC۰۸۸۳z.r(r6, null, 4, new C۰۱۴۳f(eVar, obj, r6, null), 1);
                return Y1.n.f۶۷۷۲a;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    p۰۴۱l2.e eVar2 = (p۰۴۱l2.e) ((Y0) this.f۱۰۳k).getValue();
                    g0 g0Var = (g0) this.f۱۰۲j;
                    zBooleanValue = ((Boolean) eVar2.invoke(g0Var.c(), g0Var.f۹۱۱۵d.getValue())).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ((C۰۲۰۸q0) this.f۱۰۱i).setValue(Boolean.valueOf(zBooleanValue));
                return Y1.n.f۶۷۷۲a;
            case 3:
                if (dVar instanceof C۰۹۱۴c) {
                    r4 = (C۰۹۱۴c) dVar;
                    int i5 = r4.f۱۲۵۴۲j;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        r4.f۱۲۵۴۲j = i5 - Integer.MIN_VALUE;
                    } else {
                        r4 = new C۰۹۱۴c(this, dVar);
                    }
                } else {
                    r4 = new C۰۹۱۴c(this, dVar);
                }
                Object obj3 = r4.f۱۲۵۴۰h;
                p۰۱۱d2.a aVar2 = p۰۱۱d2.a.f۸۰۵۰h;
                int i6 = r4.f۱۲۵۴۲j;
                Y1.n nVar = Y1.n.f۶۷۷۲a;
                if (i6 == 0) {
                    Y0.d.T(obj3);
                    C۰۹۱۵d r10 = (C۰۹۱۵d) this.f۱۰۱i;
                    Object objI = r10.f۱۲۵۴۴i.i(obj);
                    p۰۴۵m2.u uVar2 = (p۰۴۵m2.u) this.f۱۰۲j;
                    Object obj4 = uVar2.f۹۳۱۲h;
                    if (obj4 == AbstractC۰۰۰۲c.f۱۱۰b || !((Boolean) r10.f۱۲۵۴۵j.invoke(obj4, objI)).booleanValue()) {
                        uVar2.f۹۳۱۲h = objI;
                        r4.f۱۲۵۴۲j = 1;
                        if (((InterfaceC۰۹۱۷f) this.f۱۰۳k).c(obj, r4) == aVar2) {
                            return aVar2;
                        }
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Y0.d.T(obj3);
                }
                return nVar;
            default:
                if (dVar instanceof C۰۹۲۶o) {
                    r5 = (C۰۹۲۶o) dVar;
                    int i7 = r5.f۱۲۵۷۷l;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        r5.f۱۲۵۷۷l = i7 - Integer.MIN_VALUE;
                    } else {
                        r5 = new C۰۹۲۶o(this, dVar);
                    }
                } else {
                    r5 = new C۰۹۲۶o(this, dVar);
                }
                Object objInvoke = r5.f۱۲۵۷۵j;
                p۰۱۱d2.a aVar3 = p۰۱۱d2.a.f۸۰۵۰h;
                int i8 = r5.f۱۲۵۷۷l;
                Y1.n nVar2 = Y1.n.f۶۷۷۲a;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            obj = r5.f۱۲۵۷۴i;
                            d4 = r5.f۱۲۵۷۳h;
                            Y0.d.T(objInvoke);
                            if (!((Boolean) objInvoke).booleanValue()) {
                                ((p۰۴۵m2.q) d4.f۱۰۱i).f۹۳۰۸h = true;
                                r5.f۱۲۵۷۳h = null;
                                r5.f۱۲۵۷۴i = null;
                                r5.f۱۲۵۷۷l = 3;
                                if (((InterfaceC۰۹۱۷f) d4.f۱۰۲j).c(obj, r5) == aVar3) {
                                    return aVar3;
                                }
                            }
                        } else if (i8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    Y0.d.T(objInvoke);
                } else {
                    Y0.d.T(objInvoke);
                    if (((p۰۴۵m2.q) this.f۱۰۱i).f۹۳۰۸h) {
                        r5.f۱۲۵۷۷l = 1;
                        if (((InterfaceC۰۹۱۷f) this.f۱۰۲j).c(obj, r5) == aVar3) {
                            return aVar3;
                        }
                    } else {
                        r5.f۱۲۵۷۳h = this;
                        r5.f۱۲۵۷۴i = obj;
                        r5.f۱۲۵۷۷l = 2;
                        objInvoke = ((p۰۴۱l2.e) this.f۱۰۳k).invoke(obj, r5);
                        if (objInvoke == aVar3) {
                            return aVar3;
                        }
                        d4 = this;
                        if (!((Boolean) objInvoke).booleanValue()) {
                            ((p۰۴۵m2.q) d4.f۱۰۱i).f۹۳۰۸h = true;
                            r5.f۱۲۵۷۳h = null;
                            r5.f۱۲۵۷۴i = null;
                            r5.f۱۲۵۷۷l = 3;
                            if (((InterfaceC۰۹۱۷f) d4.f۱۰۲j).c(obj, r5) == aVar3) {
                                return aVar3;
                            }
                        }
                    }
                }
                return nVar2;
        }
    }

    public D(InterfaceC۰۹۱۷f r3, c2.i iVar) {
        this.f۱۰۰h = 0;
        this.f۱۰۱i = iVar;
        this.f۱۰۲j = AbstractC۰۰۴۱a.k(iVar);
        this.f۱۰۳k = new C(r3, null);
    }
}
