package B;

import java.util.List;

/* JADX INFO: renamed from: B.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۲۷y extends p۰۱۵e2.h implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۳۶۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۳۶۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ X f۳۶۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C۰۰۱۵l f۳۶۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p۰۷۹x.X f۳۶۷m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۲۷y(X x3, C۰۰۱۵l r3, p۰۷۹x.X x4, c2.d dVar) {
        super(dVar);
        this.f۳۶۵k = x3;
        this.f۳۶۶l = r3;
        this.f۳۶۷m = x4;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۰۲۷y r3 = new C۰۰۲۷y(this.f۳۶۵k, this.f۳۶۶l, this.f۳۶۷m, dVar);
        r3.f۳۶۴j = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۰۲۷y) create((p۰۴۳m0.A) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[RETURN] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۴۳m0.A a3;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۳۶۳i;
        if (i3 != 0) {
            if (i3 == 1) {
                a3 = (p۰۴۳m0.A) this.f۳۶۴j;
                Y0.d.T(obj);
            } else {
                if (i3 != 2 && i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            return Y1.n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        a3 = (p۰۴۳m0.A) this.f۳۶۴j;
        this.f۳۶۴j = a3;
        this.f۳۶۳i = 1;
        obj = p۰۵۳o2.a.y(a3, this);
        if (obj == aVar) {
            return aVar;
        }
        p۰۴۳m0.h hVar = (p۰۴۳m0.h) obj;
        if (p۰۵۳o2.a.d0(hVar) && (hVar.f۹۲۳۶b & 33) != 0) {
            List list = hVar.f۹۲۳۵a;
            int size = list.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    this.f۳۶۴j = null;
                    this.f۳۶۳i = 2;
                    if (p۰۵۳o2.a.B(a3, this.f۳۶۵k, this.f۳۶۶l, hVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (!(!((p۰۴۳m0.r) list.get(i4)).b())) {
                        break;
                    }
                    i4++;
                }
            }
            if (!p۰۵۳o2.a.d0(hVar)) {
                this.f۳۶۴j = null;
                this.f۳۶۳i = 3;
                if (p۰۵۳o2.a.C(a3, this.f۳۶۷m, hVar, this) == aVar) {
                    return aVar;
                }
            }
        } else if (!p۰۵۳o2.a.d0(hVar)) {
            this.f۳۶۴j = null;
            this.f۳۶۳i = 3;
            if (p۰۵۳o2.a.C(a3, this.f۳۶۷m, hVar, this) == aVar) {
                return aVar;
            }
        }
        return Y1.n.f۶۷۷۲a;
    }
}
