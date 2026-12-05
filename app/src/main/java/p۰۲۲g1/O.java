package p۰۲۲g1;

import B.X;
import Y1.n;
import c2.d;
import java.util.concurrent.atomic.AtomicInteger;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۲۹i1.k;
import p۰۴۱l2.e;
import p۰۴۵m2.s;

/* JADX INFO: loaded from: classes.dex */
public final class O extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s f۸۳۳۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۳۴۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۸۳۴۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ s f۸۳۴۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ P f۸۳۴۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۸۳۴۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f۸۳۴۵n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(s sVar, P p3, Object obj, boolean z3, d dVar) {
        super(2, dVar);
        this.f۸۳۴۲k = sVar;
        this.f۸۳۴۳l = p3;
        this.f۸۳۴۴m = obj;
        this.f۸۳۴۵n = z3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        O o3 = new O(this.f۸۳۴۲k, this.f۸۳۴۳l, this.f۸۳۴۴m, this.f۸۳۴۵n, dVar);
        o3.f۸۳۴۱j = obj;
        return o3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((O) create((k) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        s sVar;
        k kVar;
        int iHashCode;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۴۰i;
        Object obj2 = this.f۸۳۴۴m;
        P p3 = this.f۸۳۴۳l;
        s sVar2 = this.f۸۳۴۲k;
        if (i3 != 0) {
            if (i3 == 1) {
                sVar = this.f۸۳۳۹h;
                kVar = (k) this.f۸۳۴۱j;
                Y0.d.T(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            if (this.f۸۳۴۵n) {
                X x3 = p3.f۸۳۵۲n;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                x3.u(new C۰۵۶۳c(iHashCode, sVar2.f۹۳۱۰h, obj2));
            }
            return n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        k kVar2 = (k) this.f۸۳۴۱j;
        Z zF = p3.f();
        this.f۸۳۴۱j = kVar2;
        this.f۸۳۳۹h = sVar2;
        this.f۸۳۴۰i = 1;
        Integer num = new Integer(((AtomicInteger) zF.f۸۳۸۲b.f۲۳۱h).incrementAndGet());
        if (num == aVar) {
            return aVar;
        }
        sVar = sVar2;
        kVar = kVar2;
        obj = num;
        sVar.f۹۳۱۰h = ((Number) obj).intValue();
        this.f۸۳۴۱j = null;
        this.f۸۳۳۹h = null;
        this.f۸۳۴۰i = 2;
        if (kVar.b(this, obj2) == aVar) {
            return aVar;
        }
        if (this.f۸۳۴۵n) {
            X x4 = p3.f۸۳۵۲n;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            x4.u(new C۰۵۶۳c(iHashCode, sVar2.f۹۳۱۰h, obj2));
        }
        return n.f۶۷۷۲a;
    }
}
