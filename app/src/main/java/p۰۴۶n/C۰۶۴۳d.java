package p۰۴۶n;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۵۴p.C۰۶۶۶a0;
import p۰۵۵q.j;
import p۰۵۵q.l;
import p۰۵۵q.m;
import p۰۵۵q.o;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;

/* JADX INFO: renamed from: n.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۴۳d extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۹۴۱۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۴۱۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۹۴۱۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۶a0 f۹۴۱۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f۹۴۱۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ l f۹۴۱۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۱w f۹۴۱۹n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۴۳d(C۰۶۶۶a0 r3, long j3, l lVar, C۰۶۶۱w r5, d dVar) {
        super(2, dVar);
        this.f۹۴۱۶k = r3;
        this.f۹۴۱۷l = j3;
        this.f۹۴۱۸m = lVar;
        this.f۹۴۱۹n = r5;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۴۳d r7 = new C۰۶۴۳d(this.f۹۴۱۶k, this.f۹۴۱۷l, this.f۹۴۱۸m, this.f۹۴۱۹n, dVar);
        r7.f۹۴۱۵j = obj;
        return r7;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۴۳d) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad A[RETURN] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        X xR;
        Object objC;
        boolean z3;
        p۰۵۵q.n nVar;
        o oVar;
        o oVar2;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۴۱۴i;
        C۰۶۶۱w r5 = this.f۹۴۱۹n;
        l lVar = this.f۹۴۱۸m;
        if (i3 != 0) {
            if (i3 == 1) {
                xR = (X) this.f۹۴۱۵j;
                Y0.d.T(obj);
                objC = obj;
            } else if (i3 == 2) {
                z3 = this.f۹۴۱۳h;
                Y0.d.T(obj);
                if (z3) {
                    nVar = new p۰۵۵q.n(this.f۹۴۱۷l);
                    oVar = new o(nVar);
                    this.f۹۴۱۵j = oVar;
                    this.f۹۴۱۴i = 3;
                    if (lVar.b(nVar, this) == aVar) {
                        return aVar;
                    }
                    oVar2 = oVar;
                    this.f۹۴۱۵j = null;
                    this.f۹۴۱۴i = 4;
                    if (lVar.b(oVar2, this) == aVar) {
                        return aVar;
                    }
                }
            } else if (i3 == 3) {
                oVar2 = (o) this.f۹۴۱۵j;
                Y0.d.T(obj);
                this.f۹۴۱۵j = null;
                this.f۹۴۱۴i = 4;
                if (lVar.b(oVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 4 && i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            r5.f۹۵۲۶G = null;
            return n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        xR = AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) this.f۹۴۱۵j, null, 0, new C۰۶۴۲c(this.f۹۴۱۹n, this.f۹۴۱۷l, this.f۹۴۱۸m, null), 3);
        this.f۹۴۱۵j = xR;
        this.f۹۴۱۴i = 1;
        objC = this.f۹۴۱۶k.c(this);
        if (objC == aVar) {
            return aVar;
        }
        boolean zBooleanValue = ((Boolean) objC).booleanValue();
        if (xR.a()) {
            this.f۹۴۱۵j = null;
            this.f۹۴۱۳h = zBooleanValue;
            this.f۹۴۱۴i = 2;
            if (AbstractC۰۸۸۳z.d(xR, this) == aVar) {
                return aVar;
            }
            z3 = zBooleanValue;
            if (z3) {
                nVar = new p۰۵۵q.n(this.f۹۴۱۷l);
                oVar = new o(nVar);
                this.f۹۴۱۵j = oVar;
                this.f۹۴۱۴i = 3;
                if (lVar.b(nVar, this) == aVar) {
                    return aVar;
                }
                oVar2 = oVar;
                this.f۹۴۱۵j = null;
                this.f۹۴۱۴i = 4;
                if (lVar.b(oVar2, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            p۰۵۵q.n nVar2 = r5.f۹۵۲۶G;
            if (nVar2 != null) {
                j oVar3 = zBooleanValue ? new o(nVar2) : new m(nVar2);
                this.f۹۴۱۵j = null;
                this.f۹۴۱۴i = 5;
                if (lVar.b(oVar3, this) == aVar) {
                    return aVar;
                }
            }
        }
        r5.f۹۵۲۶G = null;
        return n.f۶۷۷۲a;
    }
}
