package I1;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L f۳۵۲۶a = new L();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SimpleDateFormat f۳۵۲۷b = new SimpleDateFormat("HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p۰۹۰z2.V f۳۵۲۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p۰۹۰z2.V f۳۵۲۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile p۰۴۱l2.c f۳۵۳۰e;

    static {
        p۰۹۰z2.V vC = p۰۹۰z2.H.c(Z1.w.f۶۸۷۷h);
        f۳۵۲۸c = vC;
        f۳۵۲۹d = vC;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final synchronized void a(String str) {
        try {
            p۰۹۰z2.V v3 = f۳۵۲۸c;
            ArrayList arrayListR0 = Z1.n.r0((Collection) v3.getValue(), str);
            int size = arrayListR0.size();
            List listC0 = arrayListR0;
            if (size > 300) {
                listC0 = Z1.n.c0(arrayListR0.size() - 300, arrayListR0);
            }
            v3.getClass();
            v3.l(null, listC0);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b(String str, String str2) {
        p۰۴۵m2.j.f(str2, "message");
        String str3 = f۳۵۲۷b.format(new Date()) + "  " + str + "  " + F1.a.f۲۰۹۶b.b(F1.a.f۲۰۹۵a.b(str2, "$1[REDACTED]"), "$1=[REDACTED]");
        a(str3);
        p۰۴۱l2.c cVar = f۳۵۳۰e;
        if (cVar != null) {
            try {
                cVar.i(str3);
            } catch (Throwable th) {
                Y0.d.s(th);
            }
        }
    }
}
