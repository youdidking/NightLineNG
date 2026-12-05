package p۰۸۷z;

import B1.c;
import E.C۰۰۹۱k;
import H.C۰۱۸۱d;
import H.Z;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.G;
import p۰۹۰z2.z;

/* JADX INFO: renamed from: z.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۱۰b extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۲۷۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f۱۲۲۷۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ s f۱۲۲۷۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۹۱۰b(f fVar, s sVar, d dVar) {
        super(2, dVar);
        this.f۱۲۲۷۴i = fVar;
        this.f۱۲۲۷۵j = sVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۹۱۰b(this.f۱۲۲۷۴i, this.f۱۲۲۷۵j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۹۱۰b) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۲۷۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۹۰۹a r6 = C۰۹۰۹a.f۱۲۲۶۹j;
            this.f۱۲۲۷۳h = 1;
            if (C۰۱۸۱d.I(getContext()).i(new Z(0, r6), this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
                throw new c();
            }
            Y0.d.T(obj);
        }
        z zVarI = this.f۱۲۲۷۴i.i();
        if (zVarI == null) {
            return n.f۶۷۷۲a;
        }
        C۰۰۹۱k r3 = new C۰۰۹۱k(7, this.f۱۲۲۷۵j);
        this.f۱۲۲۷۳h = 2;
        G.m((G) zVarI, r3, this);
        return aVar;
    }
}
