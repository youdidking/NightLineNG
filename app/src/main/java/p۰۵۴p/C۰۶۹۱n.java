package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: p.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۹۱n extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۹۰۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۹۱۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۶۹۷q f۹۹۱۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f۹۹۱۲k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۹۱n(C۰۶۹۷q r3, e eVar, d dVar) {
        super(2, dVar);
        this.f۹۹۱۱j = r3;
        this.f۹۹۱۲k = eVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۹۱n r3 = new C۰۶۹۱n(this.f۹۹۱۱j, this.f۹۹۱۲k, dVar);
        r3.f۹۹۱۰i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۹۱n) create((InterfaceC۰۶۶۸b0) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۹۰۹h;
        C۰۶۹۷q r3 = this.f۹۹۱۱j;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                InterfaceC۰۶۶۸b0 r6 = (InterfaceC۰۶۶۸b0) this.f۹۹۱۰i;
                r3.f۹۹۲۹d.setValue(Boolean.TRUE);
                e eVar = this.f۹۹۱۲k;
                this.f۹۹۰۹h = 1;
                if (eVar.invoke(r6, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            r3.f۹۹۲۹d.setValue(Boolean.FALSE);
            return n.f۶۷۷۲a;
        } catch (Throwable th) {
            r3.f۹۹۲۹d.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
