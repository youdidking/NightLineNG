package O1;

import H.InterfaceC۰۱۸۲d0;
import J1.EnumC۰۳۲۸d;
import J1.EnumC۰۳۳۳i;
import io.nekohasekai.libbox.Libbox;
import java.util.List;

/* JADX INFO: renamed from: O1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۳۷۹l implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۵۷۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۵۷۴i;

    public /* synthetic */ C۰۳۷۹l(int i3, InterfaceC۰۱۸۲d0 r3) {
        this.f۵۵۷۳h = i3;
        this.f۵۵۷۴i = r3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        InterfaceC۰۱۸۲d0 r5 = this.f۵۵۷۴i;
        switch (this.f۵۵۷۳h) {
            case 0:
                String str = (String) obj;
                p۰۴۵m2.j.f(str, "value");
                List list = AbstractC۰۳۸۷n.f۵۷۱۱a;
                r5.setValue(str);
                H1.m.e(new C۰۳۶۳h(str, 1));
                break;
            case 1:
                String str2 = (String) obj;
                p۰۴۵m2.j.f(str2, "value");
                r5.setValue(str2);
                H1.m.e(new C۰۳۶۳h(str2, 2));
                break;
            case 2:
                String str3 = (String) obj;
                p۰۴۵m2.j.f(str3, "it");
                r5.setValue(str3);
                break;
            case 3:
                String str4 = (String) obj;
                p۰۴۵m2.j.f(str4, "it");
                r5.setValue(str4);
                break;
            case 4:
                String str5 = (String) obj;
                p۰۴۵m2.j.f(str5, "it");
                r5.setValue(str5);
                break;
            case 5:
                String str6 = (String) obj;
                p۰۴۵m2.j.f(str6, "it");
                r5.setValue(str6);
                break;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                String str7 = (String) obj;
                p۰۴۵m2.j.f(str7, "it");
                r5.setValue(str7);
                break;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                String str8 = (String) obj;
                p۰۴۵m2.j.f(str8, "it");
                r5.setValue(str8);
                break;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                r5.setValue(bool);
                break;
            case 9:
                String str9 = (String) obj;
                p۰۴۵m2.j.f(str9, "it");
                r5.setValue(str9);
                break;
            case 10:
                String str10 = (String) obj;
                p۰۴۵m2.j.f(str10, "it");
                r5.setValue(str10);
                break;
            case 11:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                r5.setValue(bool2);
                break;
            case 12:
                String str11 = (String) obj;
                p۰۴۵m2.j.f(str11, "it");
                r5.setValue(str11);
                break;
            case 13:
                String str12 = (String) obj;
                p۰۴۵m2.j.f(str12, "it");
                r5.setValue(str12);
                break;
            case 14:
                String str13 = (String) obj;
                p۰۴۵m2.j.f(str13, "it");
                r5.setValue(str13);
                break;
            case 15:
                String str14 = (String) obj;
                p۰۴۵m2.j.f(str14, "it");
                r5.setValue(str14);
                break;
            case 16:
                String str15 = (String) obj;
                p۰۴۵m2.j.f(str15, "it");
                r5.setValue(str15);
                break;
            case 17:
                String str16 = (String) obj;
                p۰۴۵m2.j.f(str16, "it");
                r5.setValue(str16);
                break;
            case 18:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                r5.setValue(bool3);
                break;
            case 19:
                String str17 = (String) obj;
                p۰۴۵m2.j.f(str17, "it");
                r5.setValue(str17);
                break;
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                String str18 = (String) obj;
                p۰۴۵m2.j.f(str18, "it");
                StringBuilder sb = new StringBuilder();
                int length = str18.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = str18.charAt(i3);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String string = sb.toString();
                p۰۴۵m2.j.e(string, "toString(...)");
                r5.setValue(string);
                break;
            case 21:
                String str19 = (String) obj;
                p۰۴۵m2.j.f(str19, "it");
                r5.setValue(str19);
                break;
            case 22:
                r5.setValue(J1.p.a((J1.p) r5.getValue(), (EnumC۰۳۳۳i) EnumC۰۳۳۳i.f۴۱۶۷q.get(((Integer) obj).intValue()), null, null, null, false, null, null, false, null, null, null, null, null, 8190));
                break;
            case 23:
                String str20 = (String) obj;
                p۰۴۵m2.j.f(str20, "it");
                r5.setValue(J1.p.a((J1.p) r5.getValue(), null, null, null, null, false, str20, null, false, null, null, null, null, null, 8159));
                break;
            case 24:
                String str21 = (String) obj;
                p۰۴۵m2.j.f(str21, "it");
                r5.setValue(J1.p.a((J1.p) r5.getValue(), null, null, null, null, false, null, str21, false, null, null, null, null, null, 8127));
                break;
            case 25:
                r5.setValue(J1.p.a((J1.p) r5.getValue(), null, null, null, null, false, null, null, ((Boolean) obj).booleanValue(), null, null, null, null, null, 8063));
                break;
            case 26:
                String str22 = (String) obj;
                p۰۴۵m2.j.f(str22, "it");
                r5.setValue(J1.p.a((J1.p) r5.getValue(), null, null, null, null, false, null, null, false, str22, null, null, null, null, 7935));
                break;
            case 27:
                String str23 = (String) obj;
                p۰۴۵m2.j.f(str23, "it");
                r5.setValue(J1.p.a((J1.p) r5.getValue(), null, null, null, null, false, null, null, false, null, str23, null, null, null, 7679));
                break;
            case 28:
                r5.setValue(J1.p.a((J1.p) r5.getValue(), null, null, null, null, false, null, null, false, null, null, (EnumC۰۳۲۸d) EnumC۰۳۲۸d.f۴۱۲۷B.get(((Integer) obj).intValue()), null, null, 7167));
                break;
            default:
                String str24 = (String) obj;
                p۰۴۵m2.j.f(str24, "it");
                r5.setValue(J1.p.a((J1.p) r5.getValue(), null, null, null, null, false, null, null, false, null, null, null, null, str24, 4095));
                break;
        }
        return nVar;
    }
}
