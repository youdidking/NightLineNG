package F;

import H.InterfaceC۰۱۸۲d0;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K extends p۰۴۵m2.m implements p۰۶۳s2.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f۱۹۲۰o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(int i3, int i4, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i3);
        this.f۱۹۲۰o = i4;
    }

    @Override // p۰۴۵m2.b
    public final p۰۶۳s2.a a() {
        p۰۴۵m2.v.f۹۳۱۳a.getClass();
        return this;
    }

    @Override // p۰۶۳s2.c
    public final Object get() {
        switch (this.f۱۹۲۰o) {
            case 0:
                return ((InterfaceC۰۱۸۲d0) this.f۹۲۹۳i).getValue();
            default:
                return ((C۰۸۴۵t) this.f۹۲۹۳i).getLayoutDirection();
        }
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        return get();
    }
}
