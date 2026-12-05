package J1;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: J1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۳۳۱g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۴۱۵۲a = Z1.o.S("aether.toml", "aether-wg.toml", "aether-wg-secondary.toml", "aether-masque.toml", "aether-masque-secondary.toml", "aether-masque-gool.toml");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile File f۴۱۵۳b;

    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    public static String a(File file) {
        Object objS;
        Object next;
        String str;
        String string;
        String strE0;
        if (!file.isFile()) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), p۰۷۱u2.a.f۱۱۶۰۰a), 8192);
            try {
                Iterator it = ((p۰۶۷t2.a) p۰۶۷t2.h.l(new Z1.u(1, bufferedReader))).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!p۰۷۱u2.n.u(p۰۷۱u2.g.d0((String) next).toString(), "device_id", false));
                String str2 = (String) next;
                if (str2 == null || (string = p۰۷۱u2.g.d0(p۰۷۱u2.g.X(str2, '=', "")).toString()) == null || (strE0 = p۰۷۱u2.g.e0(string, '\"')) == null) {
                    str = null;
                } else {
                    int length = strE0.length();
                    str = strE0;
                    if (length <= 0) {
                        str = null;
                    }
                }
                X.d.q(bufferedReader, null);
                objS = str;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    X.d.q(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objS = Y0.d.s(th3);
        }
        return (String) (objS instanceof Y1.i ? null : objS);
    }

    public static int b(LinkedHashMap linkedHashMap) {
        File file = f۴۱۵۳b;
        File file2 = file != null ? new File(file, "aether") : null;
        int i3 = 0;
        if (file2 == null) {
            return 0;
        }
        file2.mkdirs();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (f۴۱۵۲a.contains(str) && !p۰۷۱u2.g.H(str2)) {
                p۰۳۴j2.k.U(new File(file2, str), str2);
                i3++;
            }
        }
        return i3;
    }

    public static Set c(Context context) {
        Object objS;
        p۰۴۵m2.j.f(context, "context");
        try {
            File file = new File(d(context), "psiphon-regions.txt");
            if (!file.isFile()) {
                file = null;
            }
            if (file != null) {
                List listS = p۰۷۱u2.g.S(p۰۳۴j2.k.T(file), new char[]{' '}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listS) {
                    if (!p۰۷۱u2.g.H((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                objS = Z1.n.C0(arrayList);
            } else {
                objS = null;
            }
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Set set = (Set) (objS instanceof Y1.i ? null : objS);
        return set == null ? Z1.y.f۶۸۷۹h : set;
    }

    public static File d(Context context) {
        p۰۴۵m2.j.f(context, "context");
        File file = new File(context.getFilesDir(), "aether");
        file.mkdirs();
        return file;
    }
}
