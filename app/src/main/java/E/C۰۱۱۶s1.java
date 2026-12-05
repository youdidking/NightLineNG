package E;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: E.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۱۶s1 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f۱۶۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f۱۶۹۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List f۱۶۹۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ List f۱۶۹۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ G f۱۷۰۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f۱۷۰۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f۱۷۰۲o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p۰۵۸r.Z f۱۷۰۳p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.Z f۱۷۰۴q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f۱۷۰۵r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f۱۷۰۶s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Integer f۱۷۰۷t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ List f۱۷۰۸u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Integer f۱۷۰۹v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۱۶s1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, G g3, int i3, int i4, p۰۵۸r.Z z3, p۰۵۶q0.Z z4, int i5, int i6, Integer num, ArrayList arrayList5, Integer num2) {
        super(1);
        this.f۱۶۹۶i = arrayList;
        this.f۱۶۹۷j = arrayList2;
        this.f۱۶۹۸k = arrayList3;
        this.f۱۶۹۹l = arrayList4;
        this.f۱۷۰۰m = g3;
        this.f۱۷۰۱n = i3;
        this.f۱۷۰۲o = i4;
        this.f۱۷۰۳p = z3;
        this.f۱۷۰۴q = z4;
        this.f۱۷۰۵r = i5;
        this.f۱۷۰۶s = i6;
        this.f۱۷۰۷t = num;
        this.f۱۷۰۸u = arrayList5;
        this.f۱۷۰۹v = num2;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        int i3;
        p۰۵۶q0.O o3 = (p۰۵۶q0.O) obj;
        List list = this.f۱۶۹۶i;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            p۰۵۶q0.O.d(o3, (p۰۵۶q0.P) list.get(i4), 0, 0);
        }
        List list2 = this.f۱۶۹۷j;
        int size2 = list2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            p۰۵۶q0.O.d(o3, (p۰۵۶q0.P) list2.get(i5), 0, 0);
        }
        List list3 = this.f۱۶۹۸k;
        int size3 = list3.size();
        int i6 = 0;
        while (true) {
            i3 = this.f۱۷۰۵r;
            if (i6 >= size3) {
                break;
            }
            p۰۵۶q0.P p3 = (p۰۵۶q0.P) list3.get(i6);
            int i7 = (this.f۱۷۰۱n - this.f۱۷۰۲o) / 2;
            p۰۵۶q0.Z z3 = this.f۱۷۰۴q;
            p۰۵۶q0.O.d(o3, p3, this.f۱۷۰۳p.b(z3, z3.getLayoutDirection()) + i7, i3 - this.f۱۷۰۶s);
            i6++;
        }
        List list4 = this.f۱۶۹۹l;
        int size4 = list4.size();
        for (int i8 = 0; i8 < size4; i8++) {
            p۰۵۶q0.P p4 = (p۰۵۶q0.P) list4.get(i8);
            Integer num = this.f۱۷۰۷t;
            p۰۵۶q0.O.d(o3, p4, 0, i3 - (num != null ? num.intValue() : 0));
        }
        G g3 = this.f۱۷۰۰m;
        if (g3 != null) {
            List list5 = this.f۱۷۰۸u;
            int size5 = list5.size();
            for (int i9 = 0; i9 < size5; i9++) {
                p۰۵۶q0.P p5 = (p۰۵۶q0.P) list5.get(i9);
                Integer num2 = this.f۱۷۰۹v;
                p۰۴۵m2.j.c(num2);
                p۰۵۶q0.O.d(o3, p5, g3.f۹۳۹a, i3 - num2.intValue());
            }
        }
        return Y1.n.f۶۷۷۲a;
    }
}
