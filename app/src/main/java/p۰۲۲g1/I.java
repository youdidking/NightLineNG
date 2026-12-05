package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class I extends i implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f۸۳۲۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۳۲۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f۸۳۲۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c2.i f۸۳۲۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f۸۳۲۴l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(P p3, c2.i iVar, e eVar, d dVar) {
        super(1, dVar);
        this.f۸۳۲۲j = p3;
        this.f۸۳۲۳k = iVar;
        this.f۸۳۲۴l = eVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(d dVar) {
        return new I(this.f۸۳۲۲j, this.f۸۳۲۳k, this.f۸۳۲۴l, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        return ((I) create((d) obj)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C۰۵۶۳c r3;
        Object obj2;
        int iHashCode;
        Object obj3;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۲۱i;
        P p3 = this.f۸۳۲۲j;
        if (i3 != 0) {
            if (i3 == 1) {
                Y0.d.T(obj);
            } else if (i3 == 2) {
                r3 = (C۰۵۶۳c) this.f۸۳۲۰h;
                Y0.d.T(obj);
                obj2 = r3.f۸۳۸۵b;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (iHashCode == r3.f۸۳۸۶c) {
                    throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.".toString());
                }
                if (!j.a(r3.f۸۳۸۵b, obj)) {
                    return obj;
                }
                this.f۸۳۲۰h = obj;
                this.f۸۳۲۱i = 3;
                if (p3.i(obj, true, this) == aVar) {
                    return aVar;
                }
                obj3 = obj;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj3 = this.f۸۳۲۰h;
                Y0.d.T(obj);
            }
            return obj3;
        }
        Y0.d.T(obj);
        this.f۸۳۲۱i = 1;
        obj = P.e(p3, true, this);
        if (obj == aVar) {
            return aVar;
        }
        r3 = (C۰۵۶۳c) obj;
        H h3 = new H(this.f۸۳۲۴l, r3, null);
        this.f۸۳۲۰h = r3;
        this.f۸۳۲۱i = 2;
        obj = AbstractC۰۸۸۳z.z(this.f۸۳۲۳k, h3, this);
        if (obj == aVar) {
            return aVar;
        }
        obj2 = r3.f۸۳۸۵b;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        if (iHashCode == r3.f۸۳۸۶c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.".toString());
        }
        if (!j.a(r3.f۸۳۸۵b, obj)) {
            return obj;
        }
        this.f۸۳۲۰h = obj;
        this.f۸۳۲۱i = 3;
        if (p3.i(obj, true, this) == aVar) {
            return aVar;
        }
        obj3 = obj;
        return obj3;
    }
}
