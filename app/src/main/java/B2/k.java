package B2;

import H.Y0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k extends p۰۴۵m2.p implements p۰۶۳s2.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۵o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i3, int i4, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i3);
        this.f۶۱۵o = i4;
    }

    @Override // p۰۴۵m2.b
    public final p۰۶۳s2.a a() {
        p۰۴۵m2.v.f۹۳۱۳a.getClass();
        return this;
    }

    @Override // p۰۶۳s2.c
    public final Object get() {
        switch (this.f۶۱۵o) {
            case 0:
                return this.f۹۲۹۳i.getClass().getSimpleName();
            case 1:
                return ((Y0) this.f۹۲۹۳i).getValue();
            default:
                return ((Y0) this.f۹۲۹۳i).getValue();
        }
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        return get();
    }
}
