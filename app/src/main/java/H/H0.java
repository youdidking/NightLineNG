package H;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class H0 implements Iterable, p۰۴۹n2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۲۶۲۲i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۲۶۲۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۲۶۲۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۲۶۲۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۲۶۲۷n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public HashMap f۲۶۲۹p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p۰۳۱j.q f۲۶۳۰q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f۲۶۲۱h = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object[] f۲۶۲۳j = new Object[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f۲۶۲۸o = new ArrayList();

    public final int b(C۰۱۷۹c r3) {
        if (!(!this.f۲۶۲۶m)) {
            C۰۱۸۱d.y("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (r3.a()) {
            return r3.f۲۷۳۸a;
        }
        C۰۱۸۱d.X("Anchor refers to a group that was removed");
        throw null;
    }

    public final void c() {
        this.f۲۶۲۹p = new HashMap();
    }

    public final G0 g() {
        if (this.f۲۶۲۶m) {
            throw new IllegalStateException("Cannot read while a writer is pending".toString());
        }
        this.f۲۶۲۵l++;
        return new G0(this);
    }

    public final J0 i() {
        if (!(!this.f۲۶۲۶m)) {
            C۰۱۸۱d.y("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (!(this.f۲۶۲۵l <= 0)) {
            C۰۱۸۱d.y("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f۲۶۲۶m = true;
        this.f۲۶۲۷n++;
        return new J0(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new N(this, 0, this.f۲۶۲۲i);
    }

    public final boolean j(C۰۱۷۹c r4) {
        int iU;
        return r4.a() && (iU = C۰۱۸۱d.U(this.f۲۶۲۸o, r4.f۲۷۳۸a, this.f۲۶۲۲i)) >= 0 && p۰۴۵m2.j.a(this.f۲۶۲۸o.get(iU), r4);
    }
}
