package p۰۷۹x;

import B0.C۰۰۳۴f;
import B0.J;
import B0.p;
import G0.o;
import N0.b;
import N0.k;
import java.util.List;
import p۰۵۳o2.a;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۰۳۴f f۱۱۸۸۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f۱۱۸۸۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۱۸۸۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۱۱۸۸۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۱۱۸۸۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f۱۱۸۸۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f۱۱۸۸۶g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f۱۱۸۸۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f۱۱۸۸۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f۱۱۸۸۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f۱۱۸۹۰k;

    public W(C۰۰۳۴f r3, J j3, int i3, int i4, boolean z3, int i5, b bVar, o oVar, List list) {
        this.f۱۱۸۸۰a = r3;
        this.f۱۱۸۸۱b = j3;
        this.f۱۱۸۸۲c = i3;
        this.f۱۱۸۸۳d = i4;
        this.f۱۱۸۸۴e = z3;
        this.f۱۱۸۸۵f = i5;
        this.f۱۱۸۸۶g = bVar;
        this.f۱۱۸۸۷h = oVar;
        this.f۱۱۸۸۸i = list;
        if (i3 <= 0) {
            throw new IllegalArgumentException("no maxLines".toString());
        }
        if (i4 <= 0) {
            throw new IllegalArgumentException("no minLines".toString());
        }
        if (i4 > i3) {
            throw new IllegalArgumentException("minLines greater than maxLines".toString());
        }
    }

    public final void a(k kVar) {
        p pVar = this.f۱۱۸۸۹j;
        if (pVar == null || kVar != this.f۱۱۸۹۰k || pVar.b()) {
            this.f۱۱۸۹۰k = kVar;
            pVar = new p(this.f۱۱۸۸۰a, a.o0(this.f۱۱۸۸۱b, kVar), this.f۱۱۸۸۸i, this.f۱۱۸۸۶g, this.f۱۱۸۸۷h);
        }
        this.f۱۱۸۸۹j = pVar;
    }
}
