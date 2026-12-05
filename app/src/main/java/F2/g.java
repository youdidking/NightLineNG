package F2;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f۲۱۱۶a;

    static {
        k kVar;
        try {
            Class.forName("java.nio.file.Files");
            kVar = new l();
        } catch (ClassNotFoundException unused) {
            kVar = new k();
        }
        f۲۱۱۶a = kVar;
        String str = o.f۲۱۲۹i;
        String property = System.getProperty("java.io.tmpdir");
        p۰۴۵m2.j.e(property, "getProperty(\"java.io.tmpdir\")");
        n.q(property, false);
        ClassLoader classLoader = G2.e.class.getClassLoader();
        p۰۴۵m2.j.e(classLoader, "ResourceFileSystem::class.java.classLoader");
        new G2.e(classLoader);
    }

    public abstract void a(o oVar, o oVar2);

    public abstract void b(o oVar);

    public abstract void c(o oVar);

    public final boolean d(o oVar) {
        p۰۴۵m2.j.f(oVar, "path");
        return e(oVar) != null;
    }

    public abstract f e(o oVar);

    public abstract j f(o oVar);

    public abstract j g(o oVar);

    public abstract x h(o oVar);
}
