package p۰۷۹x;

import B.U;
import B0.I;
import H0.C۰۲۳۲g;
import Y1.n;
import java.util.List;
import p۰۳۳j1.i;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۵۴p.X;

/* JADX INFO: renamed from: x.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۸۸e extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۸۸۸e f۱۱۹۲۹j = new C۰۸۸۸e(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۸۸۸e f۱۱۹۳۰k = new C۰۸۸۸e(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C۰۸۸۸e f۱۱۹۳۱l = new C۰۸۸۸e(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C۰۸۸۸e f۱۱۹۳۲m = new C۰۸۸۸e(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C۰۸۸۸e f۱۱۹۳۳n = new C۰۸۸۸e(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C۰۸۸۸e f۱۱۹۳۴o = new C۰۸۸۸e(1, 5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C۰۸۸۸e f۱۱۹۳۵p = new C۰۸۸۸e(1, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C۰۸۸۸e f۱۱۹۳۶q = new C۰۸۸۸e(1, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C۰۸۸۸e f۱۱۹۳۷r = new C۰۸۸۸e(1, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C۰۸۸۸e f۱۱۹۳۸s = new C۰۸۸۸e(1, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C۰۸۸۸e f۱۱۹۳۹t = new C۰۸۸۸e(1, 10);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۹۴۰i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۸۸۸e(int i3, int i4) {
        super(i3);
        this.f۱۱۹۴۰i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        n nVar = n.f۶۷۷۲a;
        switch (this.f۱۱۹۴۰i) {
            case 0:
                return nVar;
            case 1:
                return nVar;
            case 2:
                return nVar;
            case 3:
                return nVar;
            case 4:
                U u3 = (U) obj;
                long j3 = u3.f۲۲۳f;
                int i3 = I.f۴۳۷c;
                return new C۰۲۳۲g(((int) (j3 & 4294967295L)) - L.o((int) (4294967295L & j3), u3.f۲۲۴g.f۴۶۳a), 0);
            case 5:
                U u4 = (U) obj;
                String str = u4.f۲۲۴g.f۴۶۳a;
                long j4 = u4.f۲۲۳f;
                int i4 = I.f۴۳۷c;
                int iL = L.l((int) (j4 & 4294967295L), str);
                if (iL != -1) {
                    return new C۰۲۳۲g(0, iL - ((int) (4294967295L & u4.f۲۲۳f)));
                }
                return null;
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                U u5 = (U) obj;
                Integer numE = u5.e();
                if (numE == null) {
                    return null;
                }
                int iIntValue = numE.intValue();
                long j5 = u5.f۲۲۳f;
                int i5 = I.f۴۳۷c;
                return new C۰۲۳۲g(((int) (4294967295L & j5)) - iIntValue, 0);
            case i.DOUBLE_FIELD_NUMBER /* 7 */:
                U u6 = (U) obj;
                Integer numD = u6.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue2 = numD.intValue();
                long j6 = u6.f۲۲۳f;
                int i6 = I.f۴۳۷c;
                return new C۰۲۳۲g(0, iIntValue2 - ((int) (4294967295L & j6)));
            case i.BYTES_FIELD_NUMBER /* 8 */:
                U u7 = (U) obj;
                Integer numC = u7.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue3 = numC.intValue();
                long j7 = u7.f۲۲۳f;
                int i7 = I.f۴۳۷c;
                return new C۰۲۳۲g(((int) (4294967295L & j7)) - iIntValue3, 0);
            case 9:
                U u8 = (U) obj;
                Integer numB = u8.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue4 = numB.intValue();
                long j8 = u8.f۲۲۳f;
                int i8 = I.f۴۳۷c;
                return new C۰۲۳۲g(0, iIntValue4 - ((int) (4294967295L & j8)));
            default:
                List list = (List) obj;
                Object obj2 = list.get(1);
                j.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                X x3 = ((Boolean) obj2).booleanValue() ? X.f۹۷۹۵h : X.f۹۷۹۶i;
                Object obj3 = list.get(0);
                j.d(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new l0(x3, ((Float) obj3).floatValue());
        }
    }
}
