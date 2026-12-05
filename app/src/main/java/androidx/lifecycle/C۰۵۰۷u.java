package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۰۷u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC۰۵۰۲o f۷۵۱۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f۷۵۱۴b;

    public final void a(InterfaceC۰۵۰۶t r4, EnumC۰۵۰۱n r5) {
        EnumC۰۵۰۲o r3 = r5.a();
        EnumC۰۵۰۲o r6 = this.f۷۵۱۳a;
        p۰۴۵m2.j.f(r6, "state1");
        if (r3.compareTo(r6) < 0) {
            r6 = r3;
        }
        this.f۷۵۱۳a = r6;
        this.f۷۵۱۴b.e(r4, r5);
        this.f۷۵۱۳a = r3;
    }
}
