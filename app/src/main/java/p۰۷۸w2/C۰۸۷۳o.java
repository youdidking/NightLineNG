package p۰۷۸w2;

import java.util.concurrent.CancellationException;
import p۰۴۱l2.c;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: w2.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۷۳o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۱۱۷۳۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۸۶۳e f۱۱۷۳۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f۱۱۷۳۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f۱۱۷۴۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f۱۱۷۴۱e;

    public C۰۸۷۳o(Object obj, C۰۸۶۳e r3, c cVar, Object obj2, Throwable th) {
        this.f۱۱۷۳۷a = obj;
        this.f۱۱۷۳۸b = r3;
        this.f۱۱۷۳۹c = cVar;
        this.f۱۱۷۴۰d = obj2;
        this.f۱۱۷۴۱e = th;
    }

    public static C۰۸۷۳o a(C۰۸۷۳o r6, C۰۸۶۳e r7, CancellationException cancellationException, int i3) {
        Object obj = r6.f۱۱۷۳۷a;
        if ((i3 & 2) != 0) {
            r7 = r6.f۱۱۷۳۸b;
        }
        C۰۸۶۳e r3 = r7;
        c cVar = r6.f۱۱۷۳۹c;
        Object obj2 = r6.f۱۱۷۴۰d;
        Throwable th = cancellationException;
        if ((i3 & 16) != 0) {
            th = r6.f۱۱۷۴۱e;
        }
        r6.getClass();
        return new C۰۸۷۳o(obj, r3, cVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۸۷۳o)) {
            return false;
        }
        C۰۸۷۳o r5 = (C۰۸۷۳o) obj;
        return j.a(this.f۱۱۷۳۷a, r5.f۱۱۷۳۷a) && j.a(this.f۱۱۷۳۸b, r5.f۱۱۷۳۸b) && j.a(this.f۱۱۷۳۹c, r5.f۱۱۷۳۹c) && j.a(this.f۱۱۷۴۰d, r5.f۱۱۷۴۰d) && j.a(this.f۱۱۷۴۱e, r5.f۱۱۷۴۱e);
    }

    public final int hashCode() {
        Object obj = this.f۱۱۷۳۷a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        C۰۸۶۳e r3 = this.f۱۱۷۳۸b;
        int iHashCode2 = (iHashCode + (r3 == null ? 0 : r3.hashCode())) * 31;
        c cVar = this.f۱۱۷۳۹c;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Object obj2 = this.f۱۱۷۴۰d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f۱۱۷۴۱e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f۱۱۷۳۷a + ", cancelHandler=" + this.f۱۱۷۳۸b + ", onCancellation=" + this.f۱۱۷۳۹c + ", idempotentResume=" + this.f۱۱۷۴۰d + ", cancelCause=" + this.f۱۱۷۴۱e + ')';
    }

    public /* synthetic */ C۰۸۷۳o(Object obj, C۰۸۶۳e r10, c cVar, CancellationException cancellationException, int i3) {
        this(obj, (i3 & 2) != 0 ? null : r10, (i3 & 4) != 0 ? null : cVar, (Object) null, (i3 & 16) != 0 ? null : cancellationException);
    }
}
