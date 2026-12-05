package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: loaded from: classes.dex */
public final class E extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f۸۳۰۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۳۰۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ boolean f۸۳۰۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P f۸۳۰۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۸۳۰۸l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(P p3, int i3, d dVar) {
        super(2, dVar);
        this.f۸۳۰۷k = p3;
        this.f۸۳۰۸l = i3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        E e3 = new E(this.f۸۳۰۷k, this.f۸۳۰۸l, dVar);
        e3.f۸۳۰۶j = ((Boolean) obj).booleanValue();
        return e3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((E) create(bool, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z3;
        Object obj2;
        int iIntValue;
        int iHashCode;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۰۵i;
        P p3 = this.f۸۳۰۷k;
        if (i3 != 0) {
            if (i3 == 1) {
                z3 = this.f۸۳۰۶j;
                Y0.d.T(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f۸۳۰۴h;
                Y0.d.T(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C۰۵۶۳c(iHashCode, iIntValue, obj2);
        }
        Y0.d.T(obj);
        z3 = this.f۸۳۰۶j;
        this.f۸۳۰۶j = z3;
        this.f۸۳۰۵i = 1;
        obj = p3.h(this);
        if (obj == aVar) {
            return aVar;
        }
        if (z3) {
            Z zF = p3.f();
            this.f۸۳۰۴h = obj;
            this.f۸۳۰۵i = 2;
            Integer numA = zF.a();
            if (numA == aVar) {
                return aVar;
            }
            obj2 = obj;
            obj = numA;
            iIntValue = ((Number) obj).intValue();
        } else {
            obj2 = obj;
            iIntValue = this.f۸۳۰۸l;
        }
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C۰۵۶۳c(iHashCode, iIntValue, obj2);
    }
}
