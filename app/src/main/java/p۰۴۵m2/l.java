package p۰۴۵m2;

import Y1.f;
import p۰۶۳s2.a;
import p۰۶۳s2.d;
import p۰۶۳s2.e;
import p۰۸۸z0.s;

/* JADX INFO: loaded from: classes.dex */
public final class l extends m implements d, e {
    public l(String str, String str2) {
        super(a.f۹۲۹۱h, s.class, str, str2, 1);
    }

    @Override // p۰۴۵m2.b
    public final a a() {
        v.f۹۳۱۳a.getClass();
        return this;
    }

    @Override // p۰۶۳s2.d
    public final void g() {
        if (this.f۹۳۰۷n) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        a aVarC = c();
        if (aVarC == this) {
            throw new f("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((l) ((e) aVarC)).g();
    }

    @Override // p۰۶۳s2.d
    public final Object get(Object obj) {
        g();
        throw null;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        g();
        throw null;
    }
}
