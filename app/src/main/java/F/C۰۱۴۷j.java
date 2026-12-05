package F;

import H.C۰۱۹۸l0;

/* JADX INFO: renamed from: F.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۴۷j extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۰۱۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۱۵۵s f۲۰۱۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۱۴۷j(C۰۱۵۵s r3, int i3) {
        super(0);
        this.f۲۰۱۰i = i3;
        this.f۲۰۱۱j = r3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        Object objB;
        switch (this.f۲۰۱۰i) {
            case 0:
                return this.f۲۰۱۱j.d();
            case 1:
                C۰۱۵۵s r3 = this.f۲۰۱۱j;
                return new Y1.g(r3.d(), r3.f۲۰۴۳h.getValue());
            case 2:
                C۰۱۵۵s r4 = this.f۲۰۱۱j;
                Object value = r4.f۲۰۴۶k.getValue();
                if (value != null) {
                    return value;
                }
                float fH = r4.f۲۰۴۴i.h();
                boolean zIsNaN = Float.isNaN(fH);
                C۰۱۹۸l0 r5 = r4.f۲۰۴۲g;
                if (zIsNaN) {
                    return r5.getValue();
                }
                Object value2 = r5.getValue();
                B bD = r4.d();
                float fD = bD.d(value2);
                if (fD != fH && !Float.isNaN(fD) && (fD >= fH ? (objB = bD.b(fH, false)) != null : (objB = bD.b(fH, true)) != null)) {
                    value2 = objB;
                }
                return value2;
            default:
                C۰۱۵۵s r6 = this.f۲۰۱۱j;
                Object value3 = r6.f۲۰۴۶k.getValue();
                if (value3 != null) {
                    return value3;
                }
                float fH2 = r6.f۲۰۴۴i.h();
                boolean zIsNaN2 = Float.isNaN(fH2);
                C۰۱۹۸l0 r7 = r6.f۲۰۴۲g;
                return !zIsNaN2 ? r6.c(fH2, 0.0f, r7.getValue()) : r7.getValue();
        }
    }
}
