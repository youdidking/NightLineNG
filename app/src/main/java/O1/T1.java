package O1;

import I1.C۰۲۹۰m1;
import java.util.Comparator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class T1 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۵۱۹۲a;

    public /* synthetic */ T1(int i3) {
        this.f۵۱۹۲a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f۵۱۹۲a) {
            case 0:
                String str = ((C۰۲۹۰m1) obj).f۳۷۹۱b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((C۰۲۹۰m1) obj2).f۳۷۹۱b.toLowerCase(locale);
                p۰۴۵m2.j.e(lowerCase2, "toLowerCase(...)");
                return X.k.v(lowerCase, lowerCase2);
            default:
                String str2 = ((S) obj).f۵۱۶۷b;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str2.toLowerCase(locale2);
                p۰۴۵m2.j.e(lowerCase3, "toLowerCase(...)");
                String lowerCase4 = ((S) obj2).f۵۱۶۷b.toLowerCase(locale2);
                p۰۴۵m2.j.e(lowerCase4, "toLowerCase(...)");
                return X.k.v(lowerCase3, lowerCase4);
        }
    }
}
