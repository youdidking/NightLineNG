package p۰۵۴p;

import A2.y;
import E.C۰۱۰۳o;
import X.k;
import Y1.n;
import c2.d;
import java.util.concurrent.CancellationException;
import p۰۱۵e2.i;
import p۰۴۱l2.a;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۳m0.C;
import p۰۴۶n.G;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۸۶y2.f;

/* JADX INFO: loaded from: classes.dex */
public final class F extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۶۶۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۶۶۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ N f۹۶۶۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C f۹۶۶۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f۹۶۶۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f۹۶۶۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ a f۹۶۷۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ a f۹۶۷۱o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ e f۹۶۷۲p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(N n3, C c3, y yVar, G g3, G g4, G g5, C۰۱۰۳o r7, d dVar) {
        super(2, dVar);
        this.f۹۶۶۶j = n3;
        this.f۹۶۶۷k = c3;
        this.f۹۶۶۸l = yVar;
        this.f۹۶۶۹m = g3;
        this.f۹۶۷۰n = g4;
        this.f۹۶۷۱o = g5;
        this.f۹۶۷۲p = r7;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        F f3 = new F(this.f۹۶۶۶j, this.f۹۶۶۷k, (y) this.f۹۶۶۸l, (G) this.f۹۶۶۹m, (G) this.f۹۶۷۰n, (G) this.f۹۶۷۱o, (C۰۱۰۳o) this.f۹۶۷۲p, dVar);
        f3.f۹۶۶۵i = obj;
        return f3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((F) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۸۸۲y r3;
        CancellationException e3;
        f fVar;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۹۶۶۴h;
        n nVar = n.f۶۷۷۲a;
        N n3 = this.f۹۶۶۶j;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r15 = (InterfaceC۰۸۸۲y) this.f۹۶۶۵i;
            try {
                X x3 = n3.f۹۷۳۱w;
                C c3 = this.f۹۶۶۷k;
                e eVar = this.f۹۶۶۸l;
                c cVar = this.f۹۶۶۹m;
                a aVar2 = this.f۹۶۷۰n;
                a aVar3 = this.f۹۶۷۱o;
                e eVar2 = this.f۹۶۷۲p;
                this.f۹۶۶۵i = r15;
                this.f۹۶۶۴h = 1;
                float f3 = E.f۹۶۶۱a;
                Object objM = k.m(c3, new A(aVar3, x3, eVar, eVar2, aVar2, cVar, null), this);
                if (objM != aVar) {
                    objM = nVar;
                }
                if (objM == aVar) {
                    return aVar;
                }
            } catch (CancellationException e4) {
                r3 = r15;
                e3 = e4;
                fVar = n3.f۹۷۲۸A;
                if (fVar != null) {
                    fVar.j(r.f۹۹۳۶a);
                }
                if (!AbstractC۰۸۸۳z.p(r3)) {
                    throw e3;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3 = (InterfaceC۰۸۸۲y) this.f۹۶۶۵i;
            try {
                Y0.d.T(obj);
            } catch (CancellationException e5) {
                e3 = e5;
                fVar = n3.f۹۷۲۸A;
                if (fVar != null) {
                    fVar.j(r.f۹۹۳۶a);
                }
                if (!AbstractC۰۸۸۳z.p(r3)) {
                    throw e3;
                }
            }
        }
        return nVar;
    }
}
