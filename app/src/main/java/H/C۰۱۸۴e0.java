package H;

/* JADX INFO: renamed from: H.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۸۴e0 implements InterfaceC۰۱۸۳e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC۰۱۸۳e f۲۷۴۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۲۷۴۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۲۷۵۰c;

    public C۰۱۸۴e0(InterfaceC۰۱۸۳e r3, int i3) {
        this.f۲۷۴۸a = r3;
        this.f۲۷۴۹b = i3;
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void a(int i3, Object obj) {
        this.f۲۷۴۸a.a(i3 + (this.f۲۷۵۰c == 0 ? this.f۲۷۴۹b : 0), obj);
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void b(Object obj) {
        this.f۲۷۵۰c++;
        this.f۲۷۴۸a.b(obj);
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void c() {
        int i3 = this.f۲۷۵۰c;
        if (!(i3 > 0)) {
            C۰۱۸۱d.y("OffsetApplier up called with no corresponding down");
            throw null;
        }
        this.f۲۷۵۰c = i3 - 1;
        this.f۲۷۴۸a.c();
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void clear() {
        C۰۱۸۱d.y("Clear is not valid on OffsetApplier");
        throw null;
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void d(int i3, Object obj) {
        this.f۲۷۴۸a.d(i3 + (this.f۲۷۵۰c == 0 ? this.f۲۷۴۹b : 0), obj);
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void f(int i3, int i4, int i5) {
        int i6 = this.f۲۷۵۰c == 0 ? this.f۲۷۴۹b : 0;
        this.f۲۷۴۸a.f(i3 + i6, i4 + i6, i5);
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final Object g() {
        return this.f۲۷۴۸a.g();
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void h(int i3, int i4) {
        this.f۲۷۴۸a.h(i3 + (this.f۲۷۵۰c == 0 ? this.f۲۷۴۹b : 0), i4);
    }
}
