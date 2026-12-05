package p۰۶۵t0;

import Y1.g;
import Z.d;
import java.util.Comparator;
import p۰۸۸z0.n;

/* JADX INFO: renamed from: t0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۵۷z implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C۰۸۵۷z f۱۱۴۴۷b = new C۰۸۵۷z(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۸۵۷z f۱۱۴۴۸c = new C۰۸۵۷z(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C۰۸۵۷z f۱۱۴۴۹d = new C۰۸۵۷z(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۴۵۰a;

    public /* synthetic */ C۰۸۵۷z(int i3) {
        this.f۱۱۴۵۰a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f۱۱۴۵۰a) {
            case 0:
                d dVarF = ((n) obj).f();
                d dVarF2 = ((n) obj2).f();
                int iCompare = Float.compare(dVarF.f۶۷۹۶a, dVarF2.f۶۷۹۶a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(dVarF.f۶۷۹۷b, dVarF2.f۶۷۹۷b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(dVarF.f۶۷۹۹d, dVarF2.f۶۷۹۹d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(dVarF.f۶۷۹۸c, dVarF2.f۶۷۹۸c);
            case 1:
                d dVarF3 = ((n) obj).f();
                d dVarF4 = ((n) obj2).f();
                int iCompare4 = Float.compare(dVarF4.f۶۷۹۸c, dVarF3.f۶۷۹۸c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(dVarF3.f۶۷۹۷b, dVarF4.f۶۷۹۷b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(dVarF3.f۶۷۹۹d, dVarF4.f۶۷۹۹d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(dVarF4.f۶۷۹۶a, dVarF3.f۶۷۹۶a);
            default:
                g gVar = (g) obj;
                g gVar2 = (g) obj2;
                int iCompare7 = Float.compare(((d) gVar.f۶۷۶۱h).f۶۷۹۷b, ((d) gVar2.f۶۷۶۱h).f۶۷۹۷b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((d) gVar.f۶۷۶۱h).f۶۷۹۹d, ((d) gVar2.f۶۷۶۱h).f۶۷۹۹d);
        }
    }
}
