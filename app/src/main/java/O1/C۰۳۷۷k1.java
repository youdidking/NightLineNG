package O1;

import H.InterfaceC۰۱۸۲d0;
import io.nekohasekai.libbox.Libbox;
import java.util.List;

/* JADX INFO: renamed from: O1.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۳۷۷k1 implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۵۶۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۵۷۰i;

    public /* synthetic */ C۰۳۷۷k1(int i3, InterfaceC۰۱۸۲d0 r3) {
        this.f۵۵۶۹h = i3;
        this.f۵۵۷۰i = r3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        int i3 = 0;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        InterfaceC۰۱۸۲d0 r5 = this.f۵۵۷۰i;
        switch (this.f۵۵۶۹h) {
            case 0:
                String str = (String) obj;
                p۰۴۵m2.j.f(str, "it");
                List list = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str);
                break;
            case 1:
                String str2 = (String) obj;
                p۰۴۵m2.j.f(str2, "it");
                List list2 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str2);
                break;
            case 2:
                String str3 = (String) obj;
                p۰۴۵m2.j.f(str3, "it");
                List list3 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str3);
                break;
            case 3:
                String str4 = (String) obj;
                p۰۴۵m2.j.f(str4, "it");
                List list4 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str4);
                break;
            case 4:
                String str5 = (String) obj;
                p۰۴۵m2.j.f(str5, "it");
                List list5 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str5);
                break;
            case 5:
                String str6 = (String) obj;
                p۰۴۵m2.j.f(str6, "it");
                List list6 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str6);
                break;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                String str7 = (String) obj;
                p۰۴۵m2.j.f(str7, "it");
                List list7 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str7);
                break;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                List list8 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(bool);
                break;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                String str8 = (String) obj;
                p۰۴۵m2.j.f(str8, "it");
                StringBuilder sb = new StringBuilder();
                int length = str8.length();
                while (i3 < length) {
                    char cCharAt = str8.charAt(i3);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                    i3++;
                }
                String string = sb.toString();
                p۰۴۵m2.j.e(string, "toString(...)");
                List list9 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(string);
                break;
            case 9:
                String str9 = (String) obj;
                p۰۴۵m2.j.f(str9, "it");
                List list10 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str9);
                break;
            case 10:
                String str10 = (String) obj;
                p۰۴۵m2.j.f(str10, "it");
                List list11 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str10);
                break;
            case 11:
                String str11 = (String) obj;
                p۰۴۵m2.j.f(str11, "it");
                List list12 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str11);
                break;
            case 12:
                String str12 = (String) obj;
                p۰۴۵m2.j.f(str12, "value");
                StringBuilder sb2 = new StringBuilder();
                int length2 = str12.length();
                while (i3 < length2) {
                    char cCharAt2 = str12.charAt(i3);
                    if (Character.isDigit(cCharAt2)) {
                        sb2.append(cCharAt2);
                    }
                    i3++;
                }
                String string2 = sb2.toString();
                p۰۴۵m2.j.e(string2, "toString(...)");
                List list13 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(string2);
                break;
            case 13:
                String str13 = (String) obj;
                p۰۴۵m2.j.f(str13, "it");
                List list14 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str13);
                break;
            case 14:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                List list15 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(bool2);
                break;
            case 15:
                String str14 = (String) obj;
                p۰۴۵m2.j.f(str14, "it");
                List list16 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str14);
                break;
            case 16:
                String str15 = (String) obj;
                p۰۴۵m2.j.f(str15, "it");
                List list17 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str15);
                break;
            case 17:
                String str16 = (String) obj;
                p۰۴۵m2.j.f(str16, "it");
                List list18 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str16);
                break;
            case 18:
                String str17 = (String) obj;
                p۰۴۵m2.j.f(str17, "it");
                List list19 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str17);
                break;
            case 19:
                String str18 = (String) obj;
                p۰۴۵m2.j.f(str18, "it");
                List list20 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str18);
                break;
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                String str19 = (String) obj;
                p۰۴۵m2.j.f(str19, "it");
                List list21 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str19);
                break;
            case 21:
                String str20 = (String) obj;
                p۰۴۵m2.j.f(str20, "it");
                List list22 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str20);
                break;
            case 22:
                String str21 = (String) obj;
                p۰۴۵m2.j.f(str21, "it");
                List list23 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str21);
                break;
            case 23:
                String str22 = (String) obj;
                p۰۴۵m2.j.f(str22, "it");
                List list24 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r5.setValue(str22);
                break;
            case 24:
                String str23 = (String) obj;
                p۰۴۵m2.j.f(str23, "it");
                r5.setValue(str23);
                break;
            case 25:
                String str24 = (String) obj;
                p۰۴۵m2.j.f(str24, "it");
                r5.setValue(str24);
                break;
            case 26:
                String str25 = (String) obj;
                p۰۴۵m2.j.f(str25, "value");
                r5.setValue(str25);
                H1.m.e(new C۰۳۶۳h(str25, 6));
                break;
            case 27:
                String str26 = (String) obj;
                p۰۴۵m2.j.f(str26, "value");
                r5.setValue(str26);
                H1.m.e(new C۰۳۶۳h(str26, 4));
                break;
            case 28:
                String str27 = (String) obj;
                p۰۴۵m2.j.f(str27, "value");
                r5.setValue(str27);
                H1.m.e(new C۰۳۶۳h(str27, 5));
                break;
            default:
                String str28 = (String) obj;
                p۰۴۵m2.j.f(str28, "value");
                r5.setValue(str28);
                H1.m.e(new C۰۳۶۳h(str28, 7));
                break;
        }
        return nVar;
    }
}
