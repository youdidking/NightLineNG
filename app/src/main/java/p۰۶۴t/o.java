package p۰۶۴t;

import X.k;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۹۶۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f۱۰۹۶۷b;

    public /* synthetic */ o(r rVar, int i3) {
        this.f۱۰۹۶۶a = i3;
        this.f۱۰۹۶۷b = rVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f۱۰۹۶۶a) {
            case 0:
                Object obj3 = ((p۰۶۱s.o) obj).f۱۰۴۱۲j;
                r rVar = this.f۱۰۹۶۷b;
                return k.v(Integer.valueOf(rVar.c(obj3)), Integer.valueOf(rVar.c(((p۰۶۱s.o) obj2).f۱۰۴۱۲j)));
            case 1:
                Object obj4 = ((p۰۶۱s.o) obj).f۱۰۴۱۲j;
                r rVar2 = this.f۱۰۹۶۷b;
                return k.v(Integer.valueOf(rVar2.c(obj4)), Integer.valueOf(rVar2.c(((p۰۶۱s.o) obj2).f۱۰۴۱۲j)));
            case 2:
                Object obj5 = ((p۰۶۱s.o) obj2).f۱۰۴۱۲j;
                r rVar3 = this.f۱۰۹۶۷b;
                return k.v(Integer.valueOf(rVar3.c(obj5)), Integer.valueOf(rVar3.c(((p۰۶۱s.o) obj).f۱۰۴۱۲j)));
            default:
                Object obj6 = ((p۰۶۱s.o) obj2).f۱۰۴۱۲j;
                r rVar4 = this.f۱۰۹۶۷b;
                return k.v(Integer.valueOf(rVar4.c(obj6)), Integer.valueOf(rVar4.c(((p۰۶۱s.o) obj).f۱۰۴۱۲j)));
        }
    }
}
