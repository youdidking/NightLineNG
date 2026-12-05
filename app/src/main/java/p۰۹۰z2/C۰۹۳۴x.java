package p۰۹۰z2;

import B2.x;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: z2.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۳۴x extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۶۰۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۶۰۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۹۱۶e f۱۲۶۰۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ z f۱۲۶۱۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۲۶۱۱l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۹۳۴x(InterfaceC۰۹۱۶e r3, z zVar, Object obj, d dVar) {
        super(2, dVar);
        this.f۱۲۶۰۹j = r3;
        this.f۱۲۶۱۰k = zVar;
        this.f۱۲۶۱۱l = obj;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۹۳۴x r3 = new C۰۹۳۴x(this.f۱۲۶۰۹j, this.f۱۲۶۱۰k, this.f۱۲۶۱۱l, dVar);
        r3.f۱۲۶۰۸i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۹۳۴x) create((J) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۶۰۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            int iOrdinal = ((J) this.f۱۲۶۰۸i).ordinal();
            z zVar = this.f۱۲۶۱۰k;
            if (iOrdinal == 0) {
                this.f۱۲۶۰۷h = 1;
                if (this.f۱۲۶۰۹j.k(zVar, this) == aVar) {
                    return aVar;
                }
            } else if (iOrdinal == 2) {
                x xVar = H.f۱۲۴۹۸a;
                Object obj2 = this.f۱۲۶۱۱l;
                if (obj2 == xVar) {
                    zVar.b();
                } else {
                    zVar.d(obj2);
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return n.f۶۷۷۲a;
    }
}
