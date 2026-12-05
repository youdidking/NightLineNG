package J1;

import I1.L;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f۴۰۶۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f۴۰۶۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f۴۰۶۳c;

    static {
        List list = AbstractC۰۳۳۱g.f۴۱۵۲a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!p۰۴۵m2.j.a((String) obj, "aether.toml")) {
                arrayList.add(obj);
            }
        }
        f۴۰۶۱a = arrayList;
        f۴۰۶۲b = new Object();
    }

    public static List a(EnumC۰۳۳۳i r3) {
        p۰۴۵m2.j.f(r3, "kind");
        int iOrdinal = r3.ordinal();
        if (iOrdinal == 0) {
            return f۴۰۶۱a;
        }
        if (iOrdinal == 1) {
            return X.d.F("aether-wg.toml");
        }
        if (iOrdinal == 2) {
            return X.d.F("aether-masque.toml");
        }
        if (iOrdinal == 3) {
            return Z1.o.S("aether-wg.toml", "aether-wg-secondary.toml");
        }
        if (iOrdinal == 4) {
            return Z1.o.S("aether-masque.toml", "aether-masque-secondary.toml");
        }
        if (iOrdinal == 5) {
            return Z1.o.S("aether-masque.toml", "aether-masque-gool.toml");
        }
        throw new B1.c();
    }

    public static void b(File file, File file2) {
        Object objS;
        try {
            objS = Files.move(file.toPath(), file2.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (Y1.j.a(objS) != null) {
            try {
                p۰۳۴j2.k.Q(file, file2);
                file.delete();
            } catch (Throwable th2) {
                Y0.d.s(th2);
            }
        }
    }

    public static void c(File file, File file2, File file3) {
        if (f۴۰۶۳c) {
            return;
        }
        if (file3.exists()) {
            try {
                p۰۳۴j2.k.R(file3);
            } catch (Throwable th) {
                Y0.d.s(th);
            }
        }
        if (file2.isDirectory() && new File(file2, "ready").isFile()) {
            file.mkdirs();
            for (String str : f۴۰۶۱a) {
                File file4 = new File(file2, str);
                if (file4.isFile()) {
                    b(file4, new File(file, str));
                }
            }
            File file5 = new File(file2, "aether.toml");
            File file6 = new File(file, "aether.toml");
            if (file5.isFile() && !file6.isFile()) {
                b(file5, file6);
            }
            try {
                p۰۳۴j2.k.R(file2);
            } catch (Throwable th2) {
                Y0.d.s(th2);
            }
            L.f۳۵۲۶a.b("AETHER", "Staged Aether keys settled into the live identity");
        }
    }
}
