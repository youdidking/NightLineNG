package H1;

import J1.EnumC۰۳۲۸d;
import J1.EnumC۰۳۳۳i;
import Z1.C۰۴۳۷c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p۰۲۲g1.InterfaceC۰۵۶۹i;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.S;
import p۰۷۸w2.o0;
import p۰۹۰z2.V;

/* JADX INFO: renamed from: H1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۲۴۲g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B2.e f۳۱۶۵a = AbstractC۰۸۸۳z.a(X.k.I(AbstractC۰۸۸۳z.b(), p۰۷۸w2.F.f۱۱۶۷۷b));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B2.e f۳۱۶۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile InterfaceC۰۵۶۹i f۳۱۶۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V f۳۱۶۸d;

    static {
        o0 o0VarB = AbstractC۰۸۸۳z.b();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        p۰۴۵m2.j.e(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        f۳۱۶۶b = AbstractC۰۸۸۳z.a(X.k.I(o0VarB, new S(executorServiceNewSingleThreadExecutor)));
        f۳۱۶۸d = p۰۹۰z2.H.c(new J1.p());
    }

    public static J1.p a() {
        return (J1.p) f۳۱۶۸d.getValue();
    }

    public static J1.p b(p۰۳۷k1.b bVar) {
        Object next;
        p۰۱۹f2.b bVar2 = EnumC۰۳۳۳i.f۴۱۶۷q;
        bVar2.getClass();
        C۰۴۳۷c r3 = new C۰۴۳۷c(0, bVar2);
        do {
            if (!r3.hasNext()) {
                next = null;
                break;
            }
            next = r3.next();
        } while (!p۰۴۵m2.j.a(((EnumC۰۳۳۳i) next).name(), bVar.c(AbstractC۰۲۳۶a.f۳۱۰۱a)));
        EnumC۰۳۳۳i r4 = (EnumC۰۳۳۳i) next;
        if (r4 == null) {
            r4 = EnumC۰۳۳۳i.f۴۱۶۰j;
        }
        EnumC۰۳۳۳i r5 = r4;
        String str = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۳b);
        String str2 = str == null ? "" : str;
        String str3 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۵c);
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۷d);
        String str6 = str5 == null ? "" : str5;
        Boolean bool = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۰۹e);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        String str7 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۱f);
        if (str7 == null) {
            str7 = "";
        }
        String str8 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۳g);
        if (str8 == null) {
            str8 = "";
        }
        Boolean bool2 = (Boolean) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۵h);
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        String str9 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۷i);
        String str10 = str9 == null ? "" : str9;
        String str11 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۱۹j);
        String str12 = str11 == null ? "" : str11;
        F2.n nVar = EnumC۰۳۲۸d.f۴۱۲۸y;
        String str13 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۱k);
        nVar.getClass();
        EnumC۰۳۲۸d r12 = F2.n.h(str13);
        String str14 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۳l);
        String str15 = str14 == null ? "" : str14;
        String str16 = (String) bVar.c(AbstractC۰۲۳۶a.f۳۱۲۵m);
        return new J1.p(r5, str2, str4, str6, zBooleanValue, str7, str8, zBooleanValue2, str10, str12, r12, str15, str16 == null ? "" : str16);
    }
}
