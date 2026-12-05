package p۰۲۱g0;

import Z1.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: g0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۵۴d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۸۱۶۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۸۱۶۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۱۷۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۱۷۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۸۱۷۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۸۱۷۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f۸۱۷۴g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f۸۱۷۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f۸۱۷۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f۸۱۷۷j;

    public C۰۵۵۴d(String str, float f3, float f4, float f5, float f6, float f7, float f8, float f9, List list, int i3) {
        str = (i3 & 1) != 0 ? "" : str;
        f3 = (i3 & 2) != 0 ? 0.0f : f3;
        f4 = (i3 & 4) != 0 ? 0.0f : f4;
        f5 = (i3 & 8) != 0 ? 0.0f : f5;
        f6 = (i3 & 16) != 0 ? 1.0f : f6;
        f7 = (i3 & 32) != 0 ? 1.0f : f7;
        f8 = (i3 & 64) != 0 ? 0.0f : f8;
        f9 = (i3 & 128) != 0 ? 0.0f : f9;
        if ((i3 & 256) != 0) {
            int i4 = G.f۸۱۲۱a;
            list = w.f۶۸۷۷h;
        }
        ArrayList arrayList = new ArrayList();
        this.f۸۱۶۸a = str;
        this.f۸۱۶۹b = f3;
        this.f۸۱۷۰c = f4;
        this.f۸۱۷۱d = f5;
        this.f۸۱۷۲e = f6;
        this.f۸۱۷۳f = f7;
        this.f۸۱۷۴g = f8;
        this.f۸۱۷۵h = f9;
        this.f۸۱۷۶i = list;
        this.f۸۱۷۷j = arrayList;
    }
}
