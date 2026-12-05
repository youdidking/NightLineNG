package p۰۵۶q0;

import java.util.ArrayList;
import java.util.List;
import p۰۳۶k0.c;

/* JADX INFO: loaded from: classes.dex */
public interface H {
    default int a(InterfaceC۰۷۳۰o r9, List list, int i3) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = 2;
            arrayList.add(new C۰۷۲۷l((G) list.get(i4), i5, i5, 0));
        }
        return c(new C۰۷۳۲q(r9, r9.getLayoutDirection()), arrayList, c.d(i3, 0, 13)).h();
    }

    default int b(InterfaceC۰۷۳۰o r9, List list, int i3) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = 1;
            arrayList.add(new C۰۷۲۷l((G) list.get(i4), i5, i5, 0));
        }
        return c(new C۰۷۳۲q(r9, r9.getLayoutDirection()), arrayList, c.d(0, i3, 7)).f();
    }

    I c(J j3, List list, long j4);

    default int g(InterfaceC۰۷۳۰o r10, List list, int i3) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(new C۰۷۲۷l((G) list.get(i4), 1, 2, 0));
        }
        return c(new C۰۷۳۲q(r10, r10.getLayoutDirection()), arrayList, c.d(i3, 0, 13)).h();
    }

    default int i(InterfaceC۰۷۳۰o r10, List list, int i3) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(new C۰۷۲۷l((G) list.get(i4), 2, 1, 0));
        }
        return c(new C۰۷۳۲q(r10, r10.getLayoutDirection()), arrayList, c.d(0, i3, 7)).f();
    }
}
