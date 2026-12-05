package p۰۲۲g1;

import B.X;
import Y1.n;
import c2.d;
import java.util.concurrent.atomic.AtomicInteger;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۲n;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۸۶y2.b;
import p۰۸۶y2.g;
import p۰۸۶y2.h;
import p۰۸۶y2.l;

/* JADX INFO: loaded from: classes.dex */
public final class K extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۳۲۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۸۳۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f۸۳۲۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f۸۳۳۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(P p3, e eVar, d dVar) {
        super(2, dVar);
        this.f۸۳۲۹j = p3;
        this.f۸۳۳۰k = eVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        K k2 = new K(this.f۸۳۲۹j, this.f۸۳۳۰k, dVar);
        k2.f۸۳۲۸i = obj;
        return k2;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((K) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۲۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r9 = (InterfaceC۰۸۸۲y) this.f۸۳۲۸i;
            C۰۸۷۲n r3 = new C۰۸۷۲n(true);
            r3.R(null);
            P p3 = this.f۸۳۲۹j;
            S s3 = new S(this.f۸۳۳۰k, r3, p3.f۸۳۵۲n.g(), r9.l());
            H2.e eVar = p3.f۸۳۵۶r;
            Object objJ = ((b) eVar.f۳۳۳۶k).j(s3);
            if (objJ instanceof g) {
                g gVar = objJ instanceof g ? (g) objJ : null;
                Throwable th = gVar != null ? gVar.f۱۲۲۵۱a : null;
                if (th == null) {
                    throw new l("Channel was closed normally");
                }
                throw th;
            }
            if (!(!(objJ instanceof h))) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((AtomicInteger) ((X) eVar.f۳۳۳۷l).f۲۳۱h).getAndIncrement() == 0) {
                AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) eVar.f۳۳۳۵j, null, 0, new V(eVar, null), 3);
            }
            this.f۸۳۲۷h = 1;
            obj = r3.f0(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return obj;
    }
}
