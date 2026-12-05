package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;

/* JADX INFO: renamed from: g1.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۷۹t extends i implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۴۴۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f۸۴۴۴i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۷۹t(F f3, d dVar) {
        super(1, dVar);
        this.f۸۴۴۴i = f3;
    }

    @Override // p۰۱۵e2.a
    public final d create(d dVar) {
        return new C۰۵۷۹t((F) this.f۸۴۴۴i, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        return ((C۰۵۷۹t) create((d) obj)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۴۴۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۸۴۴۳h = 1;
            obj = this.f۸۴۴۴i.i(this);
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
