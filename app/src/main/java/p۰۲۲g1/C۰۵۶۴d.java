package p۰۲۲g1;

import Y1.n;
import c2.d;
import java.util.List;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: g1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۶۴d extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۳۸۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۸۳۹۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f۸۳۹۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۶۴d(List list, d dVar) {
        super(2, dVar);
        this.f۸۳۹۱j = list;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۵۶۴d r3 = new C۰۵۶۴d(this.f۸۳۹۱j, dVar);
        r3.f۸۳۹۰i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۵۶۴d) create((C۰۵۷۲l) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۸۹h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۵۷۲l r4 = (C۰۵۷۲l) this.f۸۳۹۰i;
            this.f۸۳۸۹h = 1;
            if (e0.a(this.f۸۳۹۱j, r4, this) == aVar) {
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
