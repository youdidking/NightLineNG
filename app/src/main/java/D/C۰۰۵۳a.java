package D;

import H.C0;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.InterfaceC۰۱۸۲d0;
import H.X;
import H.Y0;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import p۰۰۱a0.AbstractC۰۴۴۷d;

/* JADX INFO: renamed from: D.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۵۳a extends v implements C0, s {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f۷۳۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f۷۳۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Y0 f۷۳۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Y0 f۷۴۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ViewGroup f۷۴۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public r f۷۴۲o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C۰۱۹۸l0 f۷۴۳p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C۰۱۹۸l0 f۷۴۴q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f۷۴۵r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f۷۴۶s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A.h f۷۴۷t;

    public C۰۰۵۳a(boolean z3, float f3, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, ViewGroup viewGroup) {
        super(r4, z3);
        this.f۷۳۷j = z3;
        this.f۷۳۸k = f3;
        this.f۷۳۹l = r3;
        this.f۷۴۰m = r4;
        this.f۷۴۱n = viewGroup;
        X x3 = X.f۲۷۲۶m;
        this.f۷۴۳p = C۰۱۸۱d.O(null, x3);
        this.f۷۴۴q = C۰۱۸۱d.O(Boolean.TRUE, x3);
        this.f۷۴۵r = 0L;
        this.f۷۴۶s = -1;
        this.f۷۴۷t = new A.h(2, this);
    }

    @Override // D.s
    public final void Y() {
        this.f۷۴۳p.setValue(null);
    }

    @Override // p۰۴۶n.P
    public final void a(p۰۶۲s0.G g3) {
        int iL;
        float fO;
        this.f۷۴۵r = g3.f۱۰۵۰۹h.f();
        float f3 = this.f۷۳۸k;
        if (Float.isNaN(f3)) {
            iL = p۰۵۳o2.a.r0(q.a(g3, this.f۷۳۷j, g3.f۱۰۵۰۹h.f()));
        } else {
            iL = g3.f۱۰۵۰۹h.l(f3);
        }
        this.f۷۴۶s = iL;
        long j3 = ((p۰۰۱a0.u) this.f۷۳۹l.getValue()).f۶۹۸۴a;
        float f4 = ((C۰۰۶۰h) this.f۷۴۰m.getValue()).f۷۶۶d;
        g3.a();
        if (Float.isNaN(f3)) {
            fO = q.a(g3, this.f۸۰۹h, g3.f۱۰۵۰۹h.f());
        } else {
            fO = g3.O(f3);
        }
        this.f۸۱۰i.a(g3, fO, j3);
        p۰۰۱a0.r rVarH = g3.f۱۰۵۰۹h.f۷۸۸۲i.h();
        ((Boolean) this.f۷۴۴q.getValue()).booleanValue();
        u uVar = (u) this.f۷۴۳p.getValue();
        if (uVar != null) {
            uVar.e(g3.f۱۰۵۰۹h.f(), j3, f4);
            uVar.draw(AbstractC۰۴۴۷d.a(rVarH));
        }
    }

    @Override // H.C0
    public final void b() {
        r rVar = this.f۷۴۲o;
        if (rVar != null) {
            Y();
            p۰۸۷z.s sVar = rVar.f۷۹۸k;
            u uVar = (u) ((LinkedHashMap) sVar.f۱۲۳۰۵i).get(this);
            if (uVar != null) {
                uVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) sVar.f۱۲۳۰۵i;
                u uVar2 = (u) linkedHashMap.get(this);
                if (uVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f۷۹۷j.add(uVar);
            }
        }
    }

    @Override // H.C0
    public final void d() {
        r rVar = this.f۷۴۲o;
        if (rVar != null) {
            Y();
            p۰۸۷z.s sVar = rVar.f۷۹۸k;
            u uVar = (u) ((LinkedHashMap) sVar.f۱۲۳۰۵i).get(this);
            if (uVar != null) {
                uVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) sVar.f۱۲۳۰۵i;
                u uVar2 = (u) linkedHashMap.get(this);
                if (uVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f۷۹۷j.add(uVar);
            }
        }
    }

    @Override // H.C0
    public final void c() {
    }
}
