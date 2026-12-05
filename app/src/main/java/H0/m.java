package H0;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f۲۹۸۸g = new m(false, 0, true, 1, 1, I0.b.f۳۳۹۷j);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f۲۹۸۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۲۹۹۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۲۹۹۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۲۹۹۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f۲۹۹۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final I0.b f۲۹۹۴f;

    public m(boolean z3, int i3, boolean z4, int i4, int i5, I0.b bVar) {
        this.f۲۹۸۹a = z3;
        this.f۲۹۹۰b = i3;
        this.f۲۹۹۱c = z4;
        this.f۲۹۹۲d = i4;
        this.f۲۹۹۳e = i5;
        this.f۲۹۹۴f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f۲۹۸۹a != mVar.f۲۹۸۹a || !n.a(this.f۲۹۹۰b, mVar.f۲۹۹۰b) || this.f۲۹۹۱c != mVar.f۲۹۹۱c || !o.a(this.f۲۹۹۲d, mVar.f۲۹۹۲d) || !l.a(this.f۲۹۹۳e, mVar.f۲۹۹۳e)) {
            return false;
        }
        mVar.getClass();
        return p۰۴۵m2.j.a(null, null) && p۰۴۵m2.j.a(this.f۲۹۹۴f, mVar.f۲۹۹۴f);
    }

    public final int hashCode() {
        return this.f۲۹۹۴f.f۳۳۹۸h.hashCode() + AbstractC۰۶۲۱j.a(this.f۲۹۹۳e, AbstractC۰۶۲۱j.a(this.f۲۹۹۲d, p۰۳۸l.H.c(AbstractC۰۶۲۱j.a(this.f۲۹۹۰b, Boolean.hashCode(this.f۲۹۸۹a) * 31, 31), 31, this.f۲۹۹۱c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f۲۹۸۹a + ", capitalization=" + ((Object) n.b(this.f۲۹۹۰b)) + ", autoCorrect=" + this.f۲۹۹۱c + ", keyboardType=" + ((Object) o.b(this.f۲۹۹۲d)) + ", imeAction=" + ((Object) l.b(this.f۲۹۹۳e)) + ", platformImeOptions=null, hintLocales=" + this.f۲۹۹۴f + ')';
    }
}
