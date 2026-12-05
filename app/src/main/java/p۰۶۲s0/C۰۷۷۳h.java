package p۰۶۲s0;

import Y.j;
import Y0.d;

/* JADX INFO: renamed from: s0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۷۳h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۷۷۳h f۱۰۶۸۶a = new C۰۷۷۳h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f۱۰۶۸۷b;

    @Override // Y.j
    public final boolean a() {
        Boolean bool = f۱۰۶۸۷b;
        if (bool != null) {
            return bool.booleanValue();
        }
        d.S("canFocus is read before it is written");
        throw null;
    }

    @Override // Y.j
    public final void b(boolean z3) {
        f۱۰۶۸۷b = Boolean.valueOf(z3);
    }
}
