package H;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: H.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۰۳o extends AbstractC۰۲۱۰s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۲۷۸۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۲۷۸۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۲۷۸۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f۲۷۸۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f۲۷۸۵e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C۰۱۹۸l0 f۲۷۸۶f = C۰۱۸۱d.O(P.e.f۶۱۲۵k, X.f۲۷۲۴k);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C۰۲۰۷q f۲۷۸۷g;

    public C۰۲۰۳o(C۰۲۰۷q r3, int i3, boolean z3, boolean z4, C۰۲۲۲y r5) {
        this.f۲۷۸۷g = r3;
        this.f۲۷۸۱a = i3;
        this.f۲۷۸۲b = z3;
        this.f۲۷۸۳c = z4;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void a(C۰۲۱۶v r3, P.a aVar) {
        this.f۲۷۸۷g.f۲۸۱۲b.a(r3, aVar);
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void b() {
        this.f۲۷۸۷g.f۲۸۳۶z--;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final boolean c() {
        return this.f۲۷۸۷g.f۲۸۱۲b.c();
    }

    @Override // H.AbstractC۰۲۱۰s
    public final boolean d() {
        return this.f۲۷۸۲b;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final boolean e() {
        return this.f۲۷۸۳c;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final InterfaceC۰۲۰۶p0 f() {
        return (InterfaceC۰۲۰۶p0) this.f۲۷۸۶f.getValue();
    }

    @Override // H.AbstractC۰۲۱۰s
    public final int g() {
        return this.f۲۷۸۱a;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final c2.i h() {
        return this.f۲۷۸۷g.f۲۸۱۲b.h();
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void i(C۰۲۱۶v r4) {
        C۰۲۰۷q r3 = this.f۲۷۸۷g;
        r3.f۲۸۱۲b.i(r3.f۲۸۱۷g);
        r3.f۲۸۱۲b.i(r4);
    }

    @Override // H.AbstractC۰۲۱۰s
    public final AbstractC۰۱۷۶a0 j(AbstractC۰۱۷۸b0 r3) {
        return this.f۲۷۸۷g.f۲۸۱۲b.j(r3);
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void k(Set set) {
        HashSet hashSet = this.f۲۷۸۴d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f۲۷۸۴d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void l(C۰۲۰۷q r3) {
        this.f۲۷۸۵e.add(r3);
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void m(C۰۲۱۶v r3) {
        this.f۲۷۸۷g.f۲۸۱۲b.m(r3);
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void n() {
        this.f۲۷۸۷g.f۲۸۳۶z++;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void o(C۰۲۰۷q r4) {
        HashSet<Set> hashSet = this.f۲۷۸۴d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                p۰۴۵m2.j.d(r4, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(r4.f۲۸۱۳c);
            }
        }
        p۰۴۵m2.x.a(this.f۲۷۸۵e).remove(r4);
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void p(C۰۲۱۶v r3) {
        this.f۲۷۸۷g.f۲۸۱۲b.p(r3);
    }

    public final void q() {
        LinkedHashSet<C۰۲۰۷q> linkedHashSet = this.f۲۷۸۵e;
        if (!linkedHashSet.isEmpty()) {
            HashSet hashSet = this.f۲۷۸۴d;
            if (hashSet != null) {
                for (C۰۲۰۷q r3 : linkedHashSet) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(r3.f۲۸۱۳c);
                    }
                }
            }
            linkedHashSet.clear();
        }
    }
}
