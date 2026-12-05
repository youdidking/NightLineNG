package p۰۹۰z2;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.f;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class P extends i implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۵۱۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ InterfaceC۰۹۱۷f f۱۲۵۱۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ int f۱۲۵۱۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ S f۱۲۵۱۹k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(S s3, d dVar) {
        super(3, dVar);
        this.f۱۲۵۱۹k = s3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        P p3 = new P(this.f۱۲۵۱۹k, (d) obj3);
        p3.f۱۲۵۱۷i = (InterfaceC۰۹۱۷f) obj;
        p3.f۱۲۵۱۸j = iIntValue;
        return p3.invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[RETURN] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۹۱۷f r3;
        J j3;
        long j4;
        J j5;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۵۱۶h;
        S s3 = this.f۱۲۵۱۹k;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    r3 = this.f۱۲۵۱۷i;
                    Y0.d.T(obj);
                    if (s3.f۱۲۵۲۲b > 0) {
                        j3 = J.f۱۲۵۰۴i;
                        this.f۱۲۵۱۷i = r3;
                        this.f۱۲۵۱۶h = 3;
                        if (r3.c(j3, this) == aVar) {
                            return aVar;
                        }
                        j4 = s3.f۱۲۵۲۲b;
                        this.f۱۲۵۱۷i = r3;
                        this.f۱۲۵۱۶h = 4;
                        if (AbstractC۰۸۸۳z.f(j4, this) == aVar) {
                            return aVar;
                        }
                    }
                } else if (i3 == 3) {
                    r3 = this.f۱۲۵۱۷i;
                    Y0.d.T(obj);
                    j4 = s3.f۱۲۵۲۲b;
                    this.f۱۲۵۱۷i = r3;
                    this.f۱۲۵۱۶h = 4;
                    if (AbstractC۰۸۸۳z.f(j4, this) == aVar) {
                        return aVar;
                    }
                } else if (i3 == 4) {
                    r3 = this.f۱۲۵۱۷i;
                    Y0.d.T(obj);
                } else if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j5 = J.f۱۲۵۰۵j;
                this.f۱۲۵۱۷i = null;
                this.f۱۲۵۱۶h = 5;
                if (r3.c(j5, this) == aVar) {
                    return aVar;
                }
            }
            Y0.d.T(obj);
        } else {
            Y0.d.T(obj);
            r3 = this.f۱۲۵۱۷i;
            if (this.f۱۲۵۱۸j > 0) {
                J j6 = J.f۱۲۵۰۳h;
                this.f۱۲۵۱۶h = 1;
                if (r3.c(j6, this) == aVar) {
                    return aVar;
                }
            } else {
                long j7 = s3.f۱۲۵۲۱a;
                this.f۱۲۵۱۷i = r3;
                this.f۱۲۵۱۶h = 2;
                if (AbstractC۰۸۸۳z.f(j7, this) == aVar) {
                    return aVar;
                }
                if (s3.f۱۲۵۲۲b > 0) {
                    j3 = J.f۱۲۵۰۴i;
                    this.f۱۲۵۱۷i = r3;
                    this.f۱۲۵۱۶h = 3;
                    if (r3.c(j3, this) == aVar) {
                        return aVar;
                    }
                    j4 = s3.f۱۲۵۲۲b;
                    this.f۱۲۵۱۷i = r3;
                    this.f۱۲۵۱۶h = 4;
                    if (AbstractC۰۸۸۳z.f(j4, this) == aVar) {
                        return aVar;
                    }
                }
                j5 = J.f۱۲۵۰۵j;
                this.f۱۲۵۱۷i = null;
                this.f۱۲۵۱۶h = 5;
                if (r3.c(j5, this) == aVar) {
                    return aVar;
                }
            }
        }
        return n.f۶۷۷۲a;
    }
}
