package p۰۴۳m0;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class y extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۲۸۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f۹۲۸۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ A f۹۲۸۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(long j3, d dVar, A a3) {
        super(2, dVar);
        this.f۹۲۸۶i = j3;
        this.f۹۲۸۷j = a3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new y(this.f۹۲۸۶i, dVar, this.f۹۲۸۷j);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC۰۸۶۴f r11;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۲۸۵h;
        long j3 = this.f۹۲۸۶i;
        if (i3 != 0) {
            if (i3 == 1) {
                Y0.d.T(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            r11 = this.f۹۲۸۷j.f۹۲۰۰j;
            if (r11 != null) {
                r11.resumeWith(Y0.d.s(new j(j3)));
            }
            return n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        this.f۹۲۸۵h = 1;
        if (AbstractC۰۸۸۳z.f(j3 - 1, this) == aVar) {
            return aVar;
        }
        this.f۹۲۸۵h = 2;
        if (AbstractC۰۸۸۳z.f(1L, this) == aVar) {
            return aVar;
        }
        r11 = this.f۹۲۸۷j.f۹۲۰۰j;
        if (r11 != null) {
            r11.resumeWith(Y0.d.s(new j(j3)));
        }
        return n.f۶۷۷۲a;
    }
}
