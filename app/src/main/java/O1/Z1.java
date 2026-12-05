package O1;

import H.InterfaceC۰۱۸۲d0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z1 implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۳۱۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۳۱۶i;

    public /* synthetic */ Z1(int i3, InterfaceC۰۱۸۲d0 r3) {
        this.f۵۳۱۵h = i3;
        this.f۵۳۱۶i = r3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Integer num = null;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        InterfaceC۰۱۸۲d0 r6 = this.f۵۳۱۶i;
        String str = (String) obj;
        switch (this.f۵۳۱۵h) {
            case 0:
                p۰۴۵m2.j.f(str, "value");
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = str.charAt(i3);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String string = sb.toString();
                p۰۴۵m2.j.e(string, "toString(...)");
                String strC0 = p۰۷۱u2.g.c0(5, string);
                r6.setValue(strC0);
                Integer numW = p۰۷۱u2.n.w(strC0);
                if (numW != null) {
                    int iIntValue = numW.intValue();
                    if (576 <= iIntValue && iIntValue < 9001) {
                        num = numW;
                    }
                    if (num != null) {
                        H1.m.e(new I1.Z0(num.intValue(), 24));
                    }
                }
                break;
            case 1:
                p۰۴۵m2.j.f(str, "value");
                r6.setValue(str);
                Integer numW2 = p۰۷۱u2.n.w(str);
                if (numW2 != null) {
                    int iIntValue2 = numW2.intValue();
                    if (1 <= iIntValue2 && iIntValue2 < 65536) {
                        num = numW2;
                    }
                    if (num != null) {
                        H1.m.e(new I1.Z0(num.intValue(), 22));
                    }
                }
                break;
            case 2:
                p۰۴۵m2.j.f(str, "value");
                r6.setValue(str);
                Integer numW3 = p۰۷۱u2.n.w(str);
                if (numW3 != null) {
                    int iIntValue3 = numW3.intValue();
                    if (1 <= iIntValue3 && iIntValue3 < 65536) {
                        num = numW3;
                    }
                    if (num != null) {
                        H1.m.e(new I1.Z0(num.intValue(), 21));
                    }
                }
                break;
            case 3:
                p۰۴۵m2.j.f(str, "value");
                r6.setValue(str);
                Integer numW4 = p۰۷۱u2.n.w(str);
                if (numW4 != null) {
                    int iIntValue4 = numW4.intValue();
                    if (1024 <= iIntValue4 && iIntValue4 < 65533) {
                        num = numW4;
                    }
                    if (num != null) {
                        H1.m.e(new I1.Z0(num.intValue(), 23));
                    }
                }
                break;
            case 4:
                p۰۴۵m2.j.f(str, "it");
                r6.setValue(str);
                break;
            case 5:
                p۰۴۵m2.j.f(str, "it");
                r6.setValue(str);
                break;
            default:
                p۰۴۵m2.j.f(str, "it");
                List list = S2.f۵۱۸۵a;
                r6.setValue(str);
                break;
        }
        return nVar;
    }
}
