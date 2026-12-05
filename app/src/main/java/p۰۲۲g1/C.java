package p۰۲۲g1;

import Y1.g;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: loaded from: classes.dex */
public final class C extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Throwable f۸۲۹۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۲۹۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ boolean f۸۲۹۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P f۸۲۹۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۸۲۹۴l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(P p3, int i3, d dVar) {
        super(2, dVar);
        this.f۸۲۹۳k = p3;
        this.f۸۲۹۴l = i3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C c3 = new C(this.f۸۲۹۳k, this.f۸۲۹۴l, dVar);
        c3.f۸۲۹۲j = ((Boolean) obj).booleanValue();
        return c3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C) create(bool, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v0 */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        int iIntValue;
        ?? r3;
        ?? r4;
        a0 a0Var;
        ?? r5;
        a aVar = a.f۸۰۵۰h;
        ?? r6 = this.f۸۲۹۱i;
        P p3 = this.f۸۲۹۳k;
        try {
            if (r6 == 0) {
                Y0.d.T(obj);
                boolean z3 = this.f۸۲۹۲j;
                this.f۸۲۹۲j = z3;
                this.f۸۲۹۱i = 1;
                obj = P.e(p3, z3, this);
                r6 = z3;
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (r6 != 1) {
                    if (r6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z4 = this.f۸۲۹۲j;
                    th = this.f۸۲۹۰h;
                    Y0.d.T(obj);
                    r4 = z4;
                    iIntValue = ((Number) obj).intValue();
                    r3 = r4;
                    T t3 = new T(iIntValue, th);
                    r5 = r3;
                    a0Var = t3;
                    return new g(a0Var, Boolean.valueOf((boolean) r5));
                }
                boolean z5 = this.f۸۲۹۲j;
                Y0.d.T(obj);
                r6 = z5;
            }
            a0Var = (a0) obj;
            r5 = r6;
        } catch (Throwable th2) {
            if (r6 != 0) {
                Z zF = p3.f();
                this.f۸۲۹۰h = th2;
                this.f۸۲۹۲j = r6;
                this.f۸۲۹۱i = 2;
                Integer numA = zF.a();
                if (numA == aVar) {
                    return aVar;
                }
                r4 = r6;
                th = th2;
                obj = numA;
            } else {
                ?? r7 = r6;
                th = th2;
                iIntValue = this.f۸۲۹۴l;
                r3 = r7 == true ? 1 : 0;
            }
            T t4 = new T(iIntValue, th);
            r5 = r3;
            a0Var = t4;
            return new g(a0Var, Boolean.valueOf((boolean) r5));
        }
        return new g(a0Var, Boolean.valueOf((boolean) r5));
    }
}
