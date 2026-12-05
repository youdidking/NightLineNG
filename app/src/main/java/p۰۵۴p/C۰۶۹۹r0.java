package p۰۵۴p;

import Y1.n;
import Z.c;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: p.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۹۹r0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۹۳۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ long f۹۹۳۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۷۰۱s0 f۹۹۳۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۹۹r0(C۰۷۰۱s0 r3, d dVar) {
        super(2, dVar);
        this.f۹۹۳۹j = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۹۹r0 r3 = new C۰۶۹۹r0(this.f۹۹۳۹j, dVar);
        r3.f۹۹۳۸i = ((c) obj).f۶۷۹۴a;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        long j3 = ((c) obj).f۶۷۹۴a;
        C۰۶۹۹r0 r4 = new C۰۶۹۹r0(this.f۹۹۳۹j, (d) obj2);
        r4.f۹۹۳۸i = j3;
        return r4.invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۹۳۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            long j3 = this.f۹۹۳۸i;
            A0 a1 = this.f۹۹۳۹j.f۹۹۴۶J;
            this.f۹۹۳۷h = 1;
            obj = androidx.compose.foundation.gestures.a.a(a1, j3, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return obj;
    }
}
