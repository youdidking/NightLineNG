package p۰۷۸w2;

import p۰۴۱l2.c;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: w2.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۷۵q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۱۱۷۴۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۱۱۷۴۶b;

    public C۰۸۷۵q(Object obj, c cVar) {
        this.f۱۱۷۴۵a = obj;
        this.f۱۱۷۴۶b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۸۷۵q)) {
            return false;
        }
        C۰۸۷۵q r5 = (C۰۸۷۵q) obj;
        return j.a(this.f۱۱۷۴۵a, r5.f۱۱۷۴۵a) && j.a(this.f۱۱۷۴۶b, r5.f۱۱۷۴۶b);
    }

    public final int hashCode() {
        Object obj = this.f۱۱۷۴۵a;
        return this.f۱۱۷۴۶b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f۱۱۷۴۵a + ", onCancellation=" + this.f۱۱۷۴۶b + ')';
    }
}
