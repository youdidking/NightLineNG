package p۰۷۷w1;

import A.k;
import java.util.ArrayList;
import java.util.List;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۱۱۶۵۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۱۱۶۵۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۱۱۶۵۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f۱۱۶۵۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f۱۱۶۵۸e;

    public b(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        this.f۱۱۶۵۴a = str;
        this.f۱۱۶۵۵b = str2;
        this.f۱۱۶۵۶c = str3;
        this.f۱۱۶۵۷d = arrayList;
        this.f۱۱۶۵۸e = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (j.a(this.f۱۱۶۵۴a, bVar.f۱۱۶۵۴a) && j.a(this.f۱۱۶۵۵b, bVar.f۱۱۶۵۵b) && j.a(this.f۱۱۶۵۶c, bVar.f۱۱۶۵۶c) && j.a(this.f۱۱۶۵۷d, bVar.f۱۱۶۵۷d)) {
            return j.a(this.f۱۱۶۵۸e, bVar.f۱۱۶۵۸e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۱۱۶۵۸e.hashCode() + ((this.f۱۱۶۵۷d.hashCode() + k.b(k.b(this.f۱۱۶۵۴a.hashCode() * 31, 31, this.f۱۱۶۵۵b), 31, this.f۱۱۶۵۶c)) * 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.f۱۱۶۵۴a + "', onDelete='" + this.f۱۱۶۵۵b + " +', onUpdate='" + this.f۱۱۶۵۶c + "', columnNames=" + this.f۱۱۶۵۷d + ", referenceColumnNames=" + this.f۱۱۶۵۸e + '}';
    }
}
