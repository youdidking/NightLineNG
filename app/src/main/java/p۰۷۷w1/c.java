package p۰۷۷w1;

import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۱۱۶۵۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۱۱۶۶۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f۱۱۶۶۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f۱۱۶۶۲k;

    public c(int i3, String str, String str2, int i4) {
        this.f۱۱۶۵۹h = i3;
        this.f۱۱۶۶۰i = i4;
        this.f۱۱۶۶۱j = str;
        this.f۱۱۶۶۲k = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c cVar = (c) obj;
        j.f(cVar, "other");
        int i3 = this.f۱۱۶۵۹h - cVar.f۱۱۶۵۹h;
        return i3 == 0 ? this.f۱۱۶۶۰i - cVar.f۱۱۶۶۰i : i3;
    }
}
