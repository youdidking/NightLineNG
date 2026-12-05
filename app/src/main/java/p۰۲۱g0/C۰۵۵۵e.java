package p۰۲۱g0;

import Y0.d;
import java.util.ArrayList;
import p۰۰۱a0.u;

/* JADX INFO: renamed from: g0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۵۵e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۸۱۷۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۸۱۷۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۱۸۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۱۸۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۸۱۸۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f۸۱۸۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۸۱۸۴g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f۸۱۸۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f۸۱۸۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C۰۵۵۴d f۸۱۸۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۸۱۸۸k;

    public C۰۵۵۵e(String str, float f3, float f4, float f5, float f6, long j3, int i3, boolean z3, int i4) {
        String str2 = (i4 & 1) != 0 ? "" : str;
        long j4 = (i4 & 32) != 0 ? u.f۶۹۸۲g : j3;
        int i5 = (i4 & 64) != 0 ? 5 : i3;
        this.f۸۱۷۸a = str2;
        this.f۸۱۷۹b = f3;
        this.f۸۱۸۰c = f4;
        this.f۸۱۸۱d = f5;
        this.f۸۱۸۲e = f6;
        this.f۸۱۸۳f = j4;
        this.f۸۱۸۴g = i5;
        this.f۸۱۸۵h = z3;
        ArrayList arrayList = new ArrayList();
        this.f۸۱۸۶i = arrayList;
        C۰۵۵۴d r13 = new C۰۵۵۴d(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.f۸۱۸۷j = r13;
        arrayList.add(r13);
    }

    public final C۰۵۵۶f a() {
        b();
        while (true) {
            ArrayList arrayList = this.f۸۱۸۶i;
            if (arrayList.size() <= 1) {
                C۰۵۵۴d r3 = this.f۸۱۸۷j;
                C۰۵۵۶f r4 = new C۰۵۵۶f(this.f۸۱۷۸a, this.f۸۱۷۹b, this.f۸۱۸۰c, this.f۸۱۸۱d, this.f۸۱۸۲e, new F(r3.f۸۱۶۸a, r3.f۸۱۶۹b, r3.f۸۱۷۰c, r3.f۸۱۷۱d, r3.f۸۱۷۲e, r3.f۸۱۷۳f, r3.f۸۱۷۴g, r3.f۸۱۷۵h, r3.f۸۱۷۶i, r3.f۸۱۷۷j), this.f۸۱۸۳f, this.f۸۱۸۴g, this.f۸۱۸۵h);
                this.f۸۱۸۸k = true;
                return r4;
            }
            b();
            C۰۵۵۴d r5 = (C۰۵۵۴d) arrayList.remove(arrayList.size() - 1);
            ((C۰۵۵۴d) arrayList.get(arrayList.size() - 1)).f۸۱۷۷j.add(new F(r5.f۸۱۶۸a, r5.f۸۱۶۹b, r5.f۸۱۷۰c, r5.f۸۱۷۱d, r5.f۸۱۷۲e, r5.f۸۱۷۳f, r5.f۸۱۷۴g, r5.f۸۱۷۵h, r5.f۸۱۷۶i, r5.f۸۱۷۷j));
        }
    }

    public final void b() {
        if (!this.f۸۱۸۸k) {
            return;
        }
        d.R("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    }
}
