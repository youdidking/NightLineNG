package p۰۵۴p;

import Y1.n;
import Z.c;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.f;

/* JADX INFO: loaded from: classes.dex */
public final class O extends i implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۹۷۳۷h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(int i3, d dVar, int i4) {
        super(i3, dVar);
        this.f۹۷۳۷h = i4;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) throws Throwable {
        switch (this.f۹۷۳۷h) {
            case 0:
                long j3 = ((c) obj2).f۶۷۹۴a;
                O o3 = new O(3, (d) obj3, 0);
                n nVar = n.f۶۷۷۲a;
                o3.invokeSuspend(nVar);
                return nVar;
            case 1:
                ((Number) obj2).floatValue();
                O o4 = new O(3, (d) obj3, 1);
                n nVar2 = n.f۶۷۷۲a;
                o4.invokeSuspend(nVar2);
                return nVar2;
            default:
                long j4 = ((c) obj2).f۶۷۹۴a;
                O o5 = new O(3, (d) obj3, 2);
                n nVar3 = n.f۶۷۷۲a;
                o5.invokeSuspend(nVar3);
                return nVar3;
        }
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        n nVar = n.f۶۷۷۲a;
        switch (this.f۹۷۳۷h) {
            case 0:
                a aVar = a.f۸۰۵۰h;
                Y0.d.T(obj);
                break;
            case 1:
                a aVar2 = a.f۸۰۵۰h;
                Y0.d.T(obj);
                break;
            default:
                a aVar3 = a.f۸۰۵۰h;
                Y0.d.T(obj);
                break;
        }
        return nVar;
    }
}
