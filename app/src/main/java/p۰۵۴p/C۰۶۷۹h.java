package p۰۵۴p;

import p۰۴۱l2.a;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۶۷t2.i;
import p۰۶۸u.e;
import p۰۷۸w2.AbstractC۰۸۸۱x;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;

/* JADX INFO: renamed from: p.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۷۹h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f۹۸۵۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC۰۸۶۴f f۹۸۶۰b;

    public C۰۶۷۹h(e eVar, C۰۸۶۵g r3) {
        this.f۹۸۵۹a = eVar;
        this.f۹۸۶۰b = r3;
    }

    public final String toString() {
        InterfaceC۰۸۶۴f r3 = this.f۹۸۶۰b;
        AbstractC۰۶۲۱j.b(r3.getContext().O(AbstractC۰۸۸۱x.f۱۱۷۶۴i));
        StringBuilder sb = new StringBuilder("Request@");
        int iHashCode = hashCode();
        i.b(16);
        String string = Integer.toString(iHashCode, 16);
        j.e(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        sb.append("(currentBounds()=");
        sb.append(this.f۹۸۵۹a.invoke());
        sb.append(", continuation=");
        sb.append(r3);
        sb.append(')');
        return sb.toString();
    }
}
