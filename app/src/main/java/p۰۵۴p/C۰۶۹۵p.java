package p۰۵۴p;

/* JADX INFO: renamed from: p.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۹۵p implements InterfaceC۰۶۶۸b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C۰۶۹۷q f۹۹۲۲a;

    public C۰۶۹۵p(C۰۶۹۷q r3) {
        this.f۹۹۲۲a = r3;
    }

    @Override // p۰۵۴p.InterfaceC۰۶۶۸b0
    public final float a(float f3) {
        if (Float.isNaN(f3)) {
            return 0.0f;
        }
        C۰۶۹۷q r3 = this.f۹۹۲۲a;
        float fFloatValue = ((Number) r3.f۹۹۲۶a.i(Float.valueOf(f3))).floatValue();
        r3.f۹۹۳۰e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        r3.f۹۹۳۱f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
