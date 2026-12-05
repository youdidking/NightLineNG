package p۰۸۸z0;

import Y1.c;
import Z1.n;
import java.util.ArrayList;
import java.util.List;
import p۰۳۳j1.i;
import p۰۴۱l2.e;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class p extends k implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p f۱۲۴۰۳j = new p(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p f۱۲۴۰۴k = new p(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p f۱۲۴۰۵l = new p(2, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p f۱۲۴۰۶m = new p(2, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p f۱۲۴۰۷n = new p(2, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p f۱۲۴۰۸o = new p(2, 5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p f۱۲۴۰۹p = new p(2, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final p f۱۲۴۱۰q = new p(2, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final p f۱۲۴۱۱r = new p(2, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p f۱۲۴۱۲s = new p(2, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p f۱۲۴۱۳t = new p(2, 10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final p f۱۲۴۱۴u = new p(2, 11);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۴۱۵i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(int i3, int i4) {
        super(i3);
        this.f۱۲۴۱۵i = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        String str;
        c cVar;
        switch (this.f۱۲۴۱۵i) {
            case 0:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListA0 = n.A0(list);
                arrayListA0.addAll(list2);
                return arrayListA0;
            case 1:
                return (Y1.n) obj;
            case 2:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 3:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 4:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 5:
                g gVar = (g) obj;
                int i3 = ((g) obj2).f۱۲۳۵۸a;
                return gVar;
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                return (String) obj;
            case i.DOUBLE_FIELD_NUMBER /* 7 */:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayListA1 = n.A0(list3);
                arrayListA1.addAll(list4);
                return arrayListA1;
            case i.BYTES_FIELD_NUMBER /* 8 */:
                Float f3 = (Float) obj;
                ((Number) obj2).floatValue();
                return f3;
            case 9:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 10:
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                if (aVar == null || (str = aVar.f۱۲۳۴۷a) == null) {
                    str = aVar2.f۱۲۳۴۷a;
                }
                if (aVar == null || (cVar = aVar.f۱۲۳۴۸b) == null) {
                    cVar = aVar2.f۱۲۳۴۸b;
                }
                return new a(str, cVar);
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
