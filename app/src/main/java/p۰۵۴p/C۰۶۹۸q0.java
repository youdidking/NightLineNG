package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: p.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۹۸q0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۹۳۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۷۰۱s0 f۹۹۳۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f۹۹۳۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f۹۹۳۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۹۸q0(C۰۷۰۱s0 r3, float f3, float f4, d dVar) {
        super(2, dVar);
        this.f۹۹۳۳i = r3;
        this.f۹۹۳۴j = f3;
        this.f۹۹۳۵k = f4;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۹۸q0(this.f۹۹۳۳i, this.f۹۹۳۴j, this.f۹۹۳۵k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۹۸q0) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۹۳۲h;
        if (i3 == 0) {
            Y0.d.T(obj);
            A0 a1 = this.f۹۹۳۳i.f۹۹۴۶J;
            long jG = X.d.g(this.f۹۹۳۴j, this.f۹۹۳۵k);
            this.f۹۹۳۲h = 1;
            if (androidx.compose.foundation.gestures.a.a(a1, jG, this) == aVar) {
                return aVar;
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
