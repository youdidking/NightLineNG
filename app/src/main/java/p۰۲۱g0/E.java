package p۰۲۱g0;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import N0.k;
import Z.f;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import p۰۰۱a0.C۰۴۴۶c;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۱a0.C۰۴۵۷n;
import p۰۰۱a0.D;
import p۰۰۱a0.K;
import p۰۰۱a0.r;
import p۰۰۱a0.u;
import p۰۰۷c0.b;
import p۰۰۷c0.d;
import p۰۴۱l2.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class E extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۵۵۳c f۸۰۹۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f۸۱۰۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۸۱۰۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۵۵۱a f۸۱۰۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f۸۱۰۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C۰۱۹۸l0 f۸۱۰۴g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C۰۴۵۶m f۸۱۰۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۱۹۸l0 f۸۱۰۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f۸۱۰۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f۸۱۰۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f۸۱۰۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final D f۸۱۱۰m;

    public E(C۰۵۵۳c r4) {
        this.f۸۰۹۹b = r4;
        r4.f۸۱۵۷i = new D(this, 0);
        this.f۸۱۰۰c = "";
        this.f۸۱۰۱d = true;
        this.f۸۱۰۲e = new C۰۵۵۱a();
        this.f۸۱۰۳f = C۰۵۵۷g.f۸۲۰۲k;
        X x3 = X.f۲۷۲۶m;
        this.f۸۱۰۴g = C۰۱۸۱d.O(null, x3);
        this.f۸۱۰۶i = C۰۱۸۱d.O(new f(0L), x3);
        this.f۸۱۰۷j = 9205357640488583168L;
        this.f۸۱۰۸k = 1.0f;
        this.f۸۱۰۹l = 1.0f;
        this.f۸۱۱۰m = new D(this, 1);
    }

    @Override // p۰۲۱g0.C
    public final void a(d dVar) {
        e(dVar, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    public final void e(d dVar, float f3, C۰۴۵۶m r31) {
        C۰۴۵۶m r3;
        long jM;
        C۰۴۵۰g r4;
        C۰۴۴۶c r6;
        long j3;
        ColorFilter porterDuffColorFilter;
        C۰۴۵۶m r25;
        C۰۵۵۳c r5 = this.f۸۰۹۹b;
        boolean z3 = r5.f۸۱۵۲d;
        C۰۱۹۸l0 r7 = this.f۸۱۰۴g;
        int i3 = (z3 && r5.f۸۱۵۳e != 16 && G.a((C۰۴۵۶m) r7.getValue()) && G.a(r31)) ? 1 : 0;
        boolean z4 = this.f۸۱۰۱d;
        C۰۵۵۱a r8 = this.f۸۱۰۲e;
        if (z4 || !f.a(this.f۸۱۰۷j, dVar.f())) {
            if (D.a(i3, 1)) {
                j3 = r5.f۸۱۵۳e;
                if (Build.VERSION.SDK_INT >= 29) {
                    porterDuffColorFilter = C۰۴۵۷n.f۶۹۷۰a.a(j3, 5);
                } else {
                    porterDuffColorFilter = new PorterDuffColorFilter(K.C(j3), K.F(5));
                }
                r3 = new C۰۴۵۶m(j3, 5, porterDuffColorFilter);
            } else {
                r3 = null;
            }
            this.f۸۱۰۵h = r3;
            float fD = f.d(dVar.f());
            C۰۱۹۸l0 r9 = this.f۸۱۰۶i;
            this.f۸۱۰۸k = fD / f.d(((f) r9.getValue()).f۶۸۰۸a);
            this.f۸۱۰۹l = f.b(dVar.f()) / f.b(((f) r9.getValue()).f۶۸۰۸a);
            jM = p۰۰۰a.a.m((int) Math.ceil(f.d(dVar.f())), (int) Math.ceil(f.b(dVar.f())));
            k layoutDirection = dVar.getLayoutDirection();
            r4 = r8.f۸۱۴۳a;
            C۰۴۴۶c r10 = r8.f۸۱۴۴b;
            if (r4 != null || r10 == null) {
                r4 = K.f((int) (jM >> 32), (int) (jM & 4294967295L), i3);
                r6 = K.a(r4);
                r8.f۸۱۴۳a = r4;
                r8.f۸۱۴۴b = r6;
                r8.f۸۱۴۶d = i3;
            } else {
                int i4 = (int) (jM >> 32);
                Bitmap bitmap = r4.f۶۹۵۶a;
                if (i4 > bitmap.getWidth() || ((int) (jM & 4294967295L)) > bitmap.getHeight() || !D.a(r8.f۸۱۴۶d, i3)) {
                    r4 = K.f((int) (jM >> 32), (int) (jM & 4294967295L), i3);
                    r6 = K.a(r4);
                    r8.f۸۱۴۳a = r4;
                    r8.f۸۱۴۴b = r6;
                    r8.f۸۱۴۶d = i3;
                } else {
                    r6 = r10;
                }
            }
            r8.f۸۱۴۵c = jM;
            long jL0 = p۰۰۰a.a.l0(jM);
            b bVar = r8.f۸۱۴۷e;
            p۰۰۷c0.a aVar = bVar.f۷۸۸۱h;
            N0.b bVar2 = aVar.f۷۸۷۷a;
            k kVar = aVar.f۷۸۷۸b;
            r rVar = aVar.f۷۸۷۹c;
            long j4 = aVar.f۷۸۸۰d;
            aVar.f۷۸۷۷a = dVar;
            aVar.f۷۸۷۸b = layoutDirection;
            aVar.f۷۸۷۹c = r6;
            aVar.f۷۸۸۰d = jL0;
            r6.f();
            d.W(bVar, u.f۶۹۷۷b, 0L, 0L, 0.0f, 62);
            this.f۸۱۱۰m.i(bVar);
            r6.b();
            p۰۰۷c0.a aVar2 = bVar.f۷۸۸۱h;
            aVar2.f۷۸۷۷a = bVar2;
            aVar2.f۷۸۷۸b = kVar;
            aVar2.f۷۸۷۹c = rVar;
            aVar2.f۷۸۸۰d = j4;
            r4.f۶۹۵۶a.prepareToDraw();
            this.f۸۱۰۱d = false;
            this.f۸۱۰۷j = dVar.f();
        } else {
            C۰۴۵۰g r11 = r8.f۸۱۴۳a;
            if (!D.a(i3, r11 != null ? r11.a() : 0)) {
                if (D.a(i3, 1)) {
                    j3 = r5.f۸۱۵۳e;
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C۰۴۵۷n.f۶۹۷۰a.a(j3, 5);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(K.C(j3), K.F(5));
                    }
                    r3 = new C۰۴۵۶m(j3, 5, porterDuffColorFilter);
                } else {
                    r3 = null;
                }
                this.f۸۱۰۵h = r3;
                float fD2 = f.d(dVar.f());
                C۰۱۹۸l0 r12 = this.f۸۱۰۶i;
                this.f۸۱۰۸k = fD2 / f.d(((f) r12.getValue()).f۶۸۰۸a);
                this.f۸۱۰۹l = f.b(dVar.f()) / f.b(((f) r12.getValue()).f۶۸۰۸a);
                jM = p۰۰۰a.a.m((int) Math.ceil(f.d(dVar.f())), (int) Math.ceil(f.b(dVar.f())));
                k layoutDirection2 = dVar.getLayoutDirection();
                r4 = r8.f۸۱۴۳a;
                C۰۴۴۶c r13 = r8.f۸۱۴۴b;
                if (r4 != null) {
                    r4 = K.f((int) (jM >> 32), (int) (jM & 4294967295L), i3);
                    r6 = K.a(r4);
                    r8.f۸۱۴۳a = r4;
                    r8.f۸۱۴۴b = r6;
                    r8.f۸۱۴۶d = i3;
                } else {
                    r4 = K.f((int) (jM >> 32), (int) (jM & 4294967295L), i3);
                    r6 = K.a(r4);
                    r8.f۸۱۴۳a = r4;
                    r8.f۸۱۴۴b = r6;
                    r8.f۸۱۴۶d = i3;
                }
                r8.f۸۱۴۵c = jM;
                long jL1 = p۰۰۰a.a.l0(jM);
                b bVar3 = r8.f۸۱۴۷e;
                p۰۰۷c0.a aVar3 = bVar3.f۷۸۸۱h;
                N0.b bVar4 = aVar3.f۷۸۷۷a;
                k kVar2 = aVar3.f۷۸۷۸b;
                r rVar2 = aVar3.f۷۸۷۹c;
                long j5 = aVar3.f۷۸۸۰d;
                aVar3.f۷۸۷۷a = dVar;
                aVar3.f۷۸۷۸b = layoutDirection2;
                aVar3.f۷۸۷۹c = r6;
                aVar3.f۷۸۸۰d = jL1;
                r6.f();
                d.W(bVar3, u.f۶۹۷۷b, 0L, 0L, 0.0f, 62);
                this.f۸۱۱۰m.i(bVar3);
                r6.b();
                p۰۰۷c0.a aVar4 = bVar3.f۷۸۸۱h;
                aVar4.f۷۸۷۷a = bVar4;
                aVar4.f۷۸۷۸b = kVar2;
                aVar4.f۷۸۷۹c = rVar2;
                aVar4.f۷۸۸۰d = j5;
                r4.f۶۹۵۶a.prepareToDraw();
                this.f۸۱۰۱d = false;
                this.f۸۱۰۷j = dVar.f();
            }
        }
        if (r31 != null) {
            r25 = r31;
        } else {
            r25 = ((C۰۴۵۶m) r7.getValue()) != null ? (C۰۴۵۶m) r7.getValue() : this.f۸۱۰۵h;
        }
        C۰۴۵۰g r14 = r8.f۸۱۴۳a;
        if (r14 != null) {
            d.D(dVar, r14, 0L, r8.f۸۱۴۵c, 0L, f3, r25, 0, 858);
        } else {
            Y0.d.R("drawCachedImage must be invoked first before attempting to draw the result into another destination");
            throw null;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.f۸۱۰۰c);
        sb.append("\n\tviewportWidth: ");
        C۰۱۹۸l0 r3 = this.f۸۱۰۶i;
        sb.append(f.d(((f) r3.getValue()).f۶۸۰۸a));
        sb.append("\n\tviewportHeight: ");
        sb.append(f.b(((f) r3.getValue()).f۶۸۰۸a));
        sb.append("\n");
        String string = sb.toString();
        j.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
