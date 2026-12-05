package B0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: B0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۳۱c implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f۴۵۵a = new StringBuilder(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f۴۵۶b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f۴۵۷c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f۴۵۸d = new ArrayList();

    public C۰۰۳۱c(C۰۰۳۴f r3) {
        new ArrayList();
        b(r3);
    }

    public final void a(C c3, int i3, int i4) {
        this.f۴۵۶b.add(new C۰۰۳۰b(i3, i4, c3));
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c3) {
        this.f۴۵۵a.append(c3);
        return this;
    }

    public final void b(C۰۰۳۴f r11) {
        StringBuilder sb = this.f۴۵۵a;
        int length = sb.length();
        sb.append(r11.f۴۶۳a);
        List list = r11.f۴۶۴b;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                C۰۰۳۲d r5 = (C۰۰۳۲d) list.get(i3);
                a((C) r5.f۴۵۹a, r5.f۴۶۰b + length, r5.f۴۶۱c + length);
            }
        }
        List list2 = r11.f۴۶۵c;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                C۰۰۳۲d r6 = (C۰۰۳۲d) list2.get(i4);
                this.f۴۵۷c.add(new C۰۰۳۰b(r6.f۴۶۰b + length, r6.f۴۶۱c + length, (t) r6.f۴۵۹a));
            }
        }
        List list3 = r11.f۴۶۶d;
        if (list3 != null) {
            int size3 = list3.size();
            for (int i5 = 0; i5 < size3; i5++) {
                C۰۰۳۲d r3 = (C۰۰۳۲d) list3.get(i5);
                this.f۴۵۸d.add(new C۰۰۳۰b(r3.f۴۵۹a, r3.f۴۶۰b + length, r3.f۴۶۱c + length, r3.f۴۶۲d));
            }
        }
    }

    public final C۰۰۳۴f c() {
        StringBuilder sb = this.f۴۵۵a;
        String string = sb.toString();
        ArrayList arrayList = this.f۴۵۶b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList2.add(((C۰۰۳۰b) arrayList.get(i3)).a(sb.length()));
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        ArrayList arrayList3 = this.f۴۵۷c;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        for (int i4 = 0; i4 < size2; i4++) {
            arrayList4.add(((C۰۰۳۰b) arrayList3.get(i4)).a(sb.length()));
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = this.f۴۵۸d;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int size3 = arrayList5.size();
        for (int i5 = 0; i5 < size3; i5++) {
            arrayList6.add(((C۰۰۳۰b) arrayList5.get(i5)).a(sb.length()));
        }
        return new C۰۰۳۴f(string, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C۰۰۳۴f) {
            b((C۰۰۳۴f) charSequence);
        } else {
            this.f۴۵۵a.append(charSequence);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i3, int i4) {
        ?? arrayList;
        ?? arrayList2;
        boolean z3 = charSequence instanceof C۰۰۳۴f;
        StringBuilder sb = this.f۴۵۵a;
        if (z3) {
            C۰۰۳۴f r13 = (C۰۰۳۴f) charSequence;
            int length = sb.length();
            sb.append((CharSequence) r13.f۴۶۳a, i3, i4);
            List listB = AbstractC۰۰۳۵g.b(r13, i3, i4);
            if (listB != null) {
                int size = listB.size();
                for (int i5 = 0; i5 < size; i5++) {
                    C۰۰۳۲d r5 = (C۰۰۳۲d) listB.get(i5);
                    a((C) r5.f۴۵۹a, r5.f۴۶۰b + length, r5.f۴۶۱c + length);
                }
            }
            ?? r3 = 0;
            r3 = 0;
            String str = r13.f۴۶۳a;
            if (i3 == i4 || (arrayList = r13.f۴۶۵c) == 0) {
                arrayList = 0;
            } else if (i3 != 0 || i4 < str.length()) {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size2 = arrayList.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    Object obj = arrayList.get(i6);
                    C۰۰۳۲d r9 = (C۰۰۳۲d) obj;
                    if (AbstractC۰۰۳۵g.c(i3, i4, r9.f۴۶۰b, r9.f۴۶۱c)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList(arrayList3.size());
                int size3 = arrayList3.size();
                for (int i7 = 0; i7 < size3; i7++) {
                    C۰۰۳۲d r8 = (C۰۰۳۲d) arrayList3.get(i7);
                    arrayList.add(new C۰۰۳۲d(X.k.s(r8.f۴۶۰b, i3, i4) - i3, X.k.s(r8.f۴۶۱c, i3, i4) - i3, r8.f۴۵۹a));
                }
            }
            if (arrayList != 0) {
                int size4 = arrayList.size();
                for (int i8 = 0; i8 < size4; i8++) {
                    C۰۰۳۲d r7 = (C۰۰۳۲d) arrayList.get(i8);
                    this.f۴۵۷c.add(new C۰۰۳۰b(r7.f۴۶۰b + length, r7.f۴۶۱c + length, (t) r7.f۴۵۹a));
                }
            }
            if (i3 != i4 && (arrayList2 = r13.f۴۶۶d) != 0) {
                if (i3 != 0 || i4 < str.length()) {
                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                    int size5 = arrayList2.size();
                    for (int i9 = 0; i9 < size5; i9++) {
                        Object obj2 = arrayList2.get(i9);
                        C۰۰۳۲d r6 = (C۰۰۳۲d) obj2;
                        if (AbstractC۰۰۳۵g.c(i3, i4, r6.f۴۶۰b, r6.f۴۶۱c)) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList(arrayList4.size());
                    int size6 = arrayList4.size();
                    for (int i10 = 0; i10 < size6; i10++) {
                        C۰۰۳۲d r10 = (C۰۰۳۲d) arrayList4.get(i10);
                        arrayList2.add(new C۰۰۳۲d(r10.f۴۵۹a, X.k.s(r10.f۴۶۰b, i3, i4) - i3, X.k.s(r10.f۴۶۱c, i3, i4) - i3, r10.f۴۶۲d));
                    }
                }
                r3 = arrayList2;
            }
            if (r3 != 0) {
                int size7 = r3.size();
                for (int i11 = 0; i11 < size7; i11++) {
                    C۰۰۳۲d r14 = (C۰۰۳۲d) r3.get(i11);
                    this.f۴۵۸d.add(new C۰۰۳۰b(r14.f۴۵۹a, r14.f۴۶۰b + length, r14.f۴۶۱c + length, r14.f۴۶۲d));
                }
            }
        } else {
            sb.append(charSequence, i3, i4);
        }
        return this;
    }
}
