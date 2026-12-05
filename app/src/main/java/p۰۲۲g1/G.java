package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class G extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۳۱۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P f۸۳۱۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۸۳۱۶j = false;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(P p3, d dVar) {
        super(2, dVar);
        this.f۸۳۱۵i = p3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new G(this.f۸۳۱۵i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((G) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۱۴h;
        P p3 = this.f۸۳۱۵i;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    Y0.d.T(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Y0.d.T(obj);
                }
                return (a0) obj;
            }
            Y0.d.T(obj);
            if (p3.f۸۳۵۲n.g() instanceof Q) {
                return p3.f۸۳۵۲n.g();
            }
            this.f۸۳۱۴h = 1;
            if (p3.g(this) == aVar) {
                return aVar;
            }
            this.f۸۳۱۴h = 2;
            obj = P.d(p3, this.f۸۳۱۶j, this);
            if (obj == aVar) {
                return aVar;
            }
            return (a0) obj;
        } catch (Throwable th) {
            return new T(-1, th);
        }
    }
}
