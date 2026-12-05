package I1;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: renamed from: I1.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۲۷۲g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۳۷۲۳a = Z1.o.S("geoip-ir.srs", "geosite-ir.srs", "geosite-category-ads-all.srs");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile File f۳۷۲۴b;

    public static File a(Context context) {
        p۰۴۵m2.j.f(context, "context");
        File file = new File(context.getFilesDir(), "rule-sets");
        file.mkdirs();
        return file;
    }

    public static void b(Context context) {
        Object objS;
        p۰۴۵m2.j.f(context, "context");
        try {
            File fileA = a(context);
            C۰۲۹۱n r3 = C۰۲۹۱n.f۳۸۳۸a;
            File fileH = C۰۲۹۱n.h(context);
            for (String str : f۳۷۲۳a) {
                C۰۲۹۱n r4 = C۰۲۹۱n.f۳۸۳۸a;
                C۰۲۶۴e r5 = C۰۲۹۱n.b(str);
                File fileG = r5 != null ? C۰۲۹۱n.g(fileH, r5) : null;
                if (fileG != null) {
                    File file = new File(fileA, str);
                    if (!file.isFile() || file.length() != fileG.length()) {
                        p۰۳۴j2.k.Q(fileG, file);
                    }
                    p۰۳۴j2.k.U(new File(fileA, str + ".downloaded"), "1");
                } else {
                    if (new File(fileA, str + ".downloaded").isFile()) {
                        continue;
                    } else {
                        InputStream inputStreamOpen = context.getAssets().open(str);
                        try {
                            p۰۴۵m2.j.c(inputStreamOpen);
                            byte[] bArrJ = Y0.d.J(inputStreamOpen);
                            X.d.q(inputStreamOpen, null);
                            File file2 = new File(fileA, str);
                            if (!file2.isFile() || file2.length() != bArrJ.length) {
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                try {
                                    fileOutputStream.write(bArrJ);
                                    X.d.q(fileOutputStream, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        X.d.q(fileOutputStream, th);
                                        throw th2;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                X.d.q(inputStreamOpen, th3);
                                throw th4;
                            }
                        }
                    }
                }
            }
            f۳۷۲۴b = fileA;
            objS = Y1.n.f۶۷۷۲a;
        } catch (Throwable th5) {
            objS = Y0.d.s(th5);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("Bundled rule-set copy failed: ", thA.getMessage(), L.f۳۵۲۶a, "RULESETS");
        }
    }
}
