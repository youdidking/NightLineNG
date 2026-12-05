package p۰۵۶q0;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p۰۴۱l2.c;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: q0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۴۰z implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۱۱۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f۱۰۱۱۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D f۱۰۱۲۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۱۲۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I f۱۰۱۲۲e;

    public /* synthetic */ C۰۷۴۰z(I i3, D d3, int i4, I i5, int i6) {
        this.f۱۰۱۱۸a = i6;
        this.f۱۰۱۲۰c = d3;
        this.f۱۰۱۲۱d = i4;
        this.f۱۰۱۲۲e = i5;
        this.f۱۰۱۱۹b = i3;
    }

    @Override // p۰۵۶q0.I
    public final int f() {
        switch (this.f۱۰۱۱۸a) {
            case 0:
                break;
        }
        return this.f۱۰۱۱۹b.f();
    }

    @Override // p۰۵۶q0.I
    public final int h() {
        switch (this.f۱۰۱۱۸a) {
            case 0:
                break;
        }
        return this.f۱۰۱۱۹b.h();
    }

    @Override // p۰۵۶q0.I
    public final Map i() {
        switch (this.f۱۰۱۱۸a) {
            case 0:
                break;
        }
        return this.f۱۰۱۱۹b.i();
    }

    @Override // p۰۵۶q0.I
    public final void j() {
        boolean z3;
        switch (this.f۱۰۱۱۸a) {
            case 0:
                int i3 = this.f۱۰۱۲۱d;
                D d3 = this.f۱۰۱۲۰c;
                d3.f۱۰۰۲۲l = i3;
                this.f۱۰۱۲۲e.j();
                Set setEntrySet = d3.f۱۰۰۲۹s.entrySet();
                j.f(setEntrySet, "<this>");
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    W w3 = (W) entry.getValue();
                    int iK = d3.f۱۰۰۳۰t.k(key);
                    if (iK < 0 || iK >= d3.f۱۰۰۲۲l) {
                        w3.a();
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (Boolean.valueOf(z3).booleanValue()) {
                        it.remove();
                    }
                }
                break;
            default:
                D d4 = this.f۱۰۱۲۰c;
                d4.f۱۰۰۲۱k = this.f۱۰۱۲۱d;
                this.f۱۰۱۲۲e.j();
                d4.d(d4.f۱۰۰۲۱k);
                break;
        }
    }

    @Override // p۰۵۶q0.I
    public final c k() {
        switch (this.f۱۰۱۱۸a) {
            case 0:
                break;
        }
        return this.f۱۰۱۱۹b.k();
    }
}
