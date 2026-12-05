package I1;

import android.content.Context;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: renamed from: I1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۹۱n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۲۹۱n f۳۸۳۸a = new C۰۲۹۱n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C۰۲۶۴e f۳۸۳۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f۳۸۴۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p۰۴۱l2.a f۳۸۴۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static p۰۴۱l2.c f۳۸۴۲e;

    static {
        EnumC۰۲۷۰g r10 = EnumC۰۲۷۰g.f۳۷۱۵h;
        C۰۲۶۴e r3 = new C۰۲۶۴e("geoip.dat", "Xray", r10, "https://github.com/v2fly/geoip/releases/latest/download/geoip.dat", 1048576L, 67108864L);
        C۰۲۶۴e r11 = new C۰۲۶۴e("geosite.dat", "Xray", r10, "https://github.com/v2fly/domain-list-community/releases/latest/download/dlc.dat", 262144L, 33554432L);
        EnumC۰۲۷۰g r4 = EnumC۰۲۷۰g.f۳۷۱۶i;
        C۰۲۶۴e r5 = new C۰۲۶۴e("geoip-ir.srs", "sing-box", r4, "https://raw.githubusercontent.com/Chocolate4U/Iran-sing-box-rules/rule-set/geoip-ir.srs", 1024L, 16777216L);
        C۰۲۶۴e r6 = new C۰۲۶۴e("geosite-ir.srs", "sing-box", r4, "https://raw.githubusercontent.com/Chocolate4U/Iran-sing-box-rules/rule-set/geosite-ir.srs", 1024L, 16777216L);
        C۰۲۶۴e r7 = new C۰۲۶۴e("geosite-category-ads-all.srs", "sing-box", r4, "https://raw.githubusercontent.com/SagerNet/sing-geosite/rule-set/geosite-category-ads-all.srs", 1024L, 16777216L);
        C۰۲۶۴e r8 = new C۰۲۶۴e("psiphon_servers.dat", "Psiphon", EnumC۰۲۷۰g.f۳۷۱۷j, null, 16384L, 8388608L);
        f۳۸۳۹b = r8;
        f۳۸۴۰c = Z1.o.S(r3, r11, r5, r6, r7, r8);
    }

    public static final void a(Context context, C۰۲۶۴e r5) {
        Object objS;
        File fileG = g(h(context), r5);
        String str = r5.f۳۶۹۰a;
        if (fileG == null) {
            return;
        }
        try {
            int iOrdinal = r5.f۳۶۹۲c.ordinal();
            if (iOrdinal != 0) {
                Y1.n nVar = Y1.n.f۶۷۷۲a;
                if (iOrdinal != 1) {
                    objS = nVar;
                    if (iOrdinal != 2) {
                        throw new B1.c();
                    }
                } else {
                    File fileA = AbstractC۰۲۷۲g1.a(context);
                    p۰۳۴j2.k.Q(fileG, new File(fileA, str));
                    p۰۳۴j2.k.U(new File(fileA, str + ".downloaded"), "1");
                    objS = nVar;
                }
            } else {
                File file = new File(l(context), str);
                p۰۳۴j2.k.Q(fileG, file);
                objS = file;
            }
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            L.f۳۵۲۶a.b("ASSETS", "Applying " + str + " failed: " + thA.getMessage());
        }
    }

    public static C۰۲۶۴e b(String str) {
        Object next;
        p۰۴۵m2.j.f(str, "fileName");
        Iterator it = f۳۸۴۰c.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (p۰۴۵m2.j.a(((C۰۲۶۴e) next).f۳۶۹۰a, str)) {
                return (C۰۲۶۴e) next;
            }
        }
        next = null;
        return (C۰۲۶۴e) next;
    }

    public static Serializable d(File file, C۰۲۶۴e r10, File file2, EnumC۰۲۷۳h r12) {
        p۰۴۵m2.j.f(r10, "def");
        String str = r10.f۳۶۹۰a;
        try {
            file.mkdirs();
            File file3 = new File(file, str + ".part");
            FileInputStream fileInputStream = new FileInputStream(file2);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                try {
                    Y0.d.p(fileInputStream, fileOutputStream, 8192);
                    X.d.q(fileOutputStream, null);
                    X.d.q(fileInputStream, null);
                    FileInputStream fileInputStream2 = new FileInputStream(file3);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
                        byte[] bArr = new byte[8];
                        int i3 = 8;
                        while (i3 > 0) {
                            int i4 = fileInputStream2.read(bArr, 0, Math.min(8, i3));
                            if (i4 < 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i4);
                            i3 -= i4;
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        p۰۴۵m2.j.e(byteArray, "toByteArray(...)");
                        X.d.q(fileInputStream2, null);
                        if (!k(r10, file3.length(), byteArray)) {
                            throw new IllegalStateException(("implausible " + str).toString());
                        }
                        if (r10.f۳۶۹۲c == EnumC۰۲۷۰g.f۳۷۱۷j && !j(r10, p۰۳۴j2.k.S(file3))) {
                            throw new IllegalStateException(("unsigned " + str).toString());
                        }
                        File file4 = new File(file, str);
                        if (!file3.renameTo(file4)) {
                            p۰۳۴j2.k.Q(file3, file4);
                            file3.delete();
                        }
                        p۰۳۴j2.k.U(f(file, r10), r12.name());
                        return file4;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            X.d.q(fileInputStream2, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        X.d.q(fileOutputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    X.d.q(fileInputStream, th5);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            return Y0.d.s(th7);
        }
    }

    public static File f(File file, C۰۲۶۴e r3) {
        return new File(file, r3.f۳۶۹۰a + ".origin");
    }

    public static File g(File file, C۰۲۶۴e r4) {
        p۰۴۵m2.j.f(r4, "def");
        File file2 = new File(file, r4.f۳۶۹۰a);
        if (!file2.isFile() || file2.length() <= 0) {
            return null;
        }
        return file2;
    }

    public static File h(Context context) {
        p۰۴۵m2.j.f(context, "context");
        File file = new File(context.getFilesDir(), "asset-overrides");
        file.mkdirs();
        return file;
    }

    public static byte[] i(Context context) {
        Object objS;
        Object objS2;
        p۰۴۵m2.j.f(context, "context");
        File fileH = h(context);
        C۰۲۶۴e r3 = f۳۸۳۹b;
        File fileG = g(fileH, r3);
        if (fileG != null) {
            try {
                objS = p۰۳۴j2.k.S(fileG);
            } catch (Throwable th) {
                objS = Y0.d.s(th);
            }
            if (objS instanceof Y1.i) {
                objS = null;
            }
            byte[] bArr = (byte[]) objS;
            if (bArr != null && j(r3, bArr)) {
                return bArr;
            }
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open("psiphon_servers.dat");
            try {
                p۰۴۵m2.j.c(inputStreamOpen);
                objS2 = Y0.d.J(inputStreamOpen);
                X.d.q(inputStreamOpen, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    X.d.q(inputStreamOpen, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            objS2 = Y0.d.s(th4);
        }
        return (byte[]) (objS2 instanceof Y1.i ? null : objS2);
    }

    public static boolean j(C۰۲۶۴e r4, byte[] bArr) {
        Object objS;
        p۰۴۵m2.j.f(r4, "def");
        long length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, Math.min(bArr.length, 8));
        p۰۴۵m2.j.e(bArrCopyOf, "copyOf(...)");
        if (!k(r4, length, bArrCopyOf)) {
            return false;
        }
        if (AbstractC۰۲۷۶i.f۳۷۳۲a[r4.f۳۶۹۲c.ordinal()] != 3) {
            return true;
        }
        try {
            p۰۷۱u2.e eVar = J1.J.f۴۱۱۳a;
            objS = J1.J.d(bArr, "MIICIDANBgkqhkiG9w0BAQEFAAOCAg0AMIICCAKCAgEAt7Ls+/39r+T6zNW7GiVpJfzq/xvL9SBH5rIFnk0RXYEYavax3WS6HOD35eTAqn8AniOwiH+DOkvgSKF2caqk/y1dfq47Pdymtwzp9ikpB1C5OfAysXzBiwVJlCdajBKvBZDerV1cMvRzCKvKwRmvDmHgphQQ7WfXIGbRbmmk6opMBh3roE42KcotLFtqp0RRwLtcBRNtCdsrVsjiI1Lqz/lH+T61sGjSjQ3CHMuZYSQJZo/KrvzgQXpkaCTdbObxHqb6/+i1qaVOfEsvjoiyzTxJADvSytVtcTjijhPEV6XskJVHE1Zgl+7rATr/pDQkw6DPCNBS1+Y6fy7GstZALQXwEDN/qhQI9kWkHijT8ns+i1vGg00Mk/6J75arLhqcodWsdeG/M/moWgqQAnlZAGVtJI1OgeF5fsPpXu4kctOfuZlGjVZXQNW34aOzm8r8S0eVZitPlbhcPiR4gT/aSMz/wd8lZlzZYsje/Jr8u/YtlwjjreZrGRmG8KMOzukV3lLmMppXFMvl4bxv6YFEmIuTsOhbLTwFgh7KYNjodLj/LsqRVfwz31PgWQFTEPICV7GCvgVlPRxnofqKSjgTWI4mxDhBpVcATvaoBl1L/6WLbFvBsoAUBItWwctO2xalKxF5szhGm8lccoc5MZr8kfE0uxMgsxz4er68iCID+rsCAQM=");
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        return true ^ (objS instanceof Y1.i);
    }

    public static boolean k(C۰۲۶۴e r4, long j3, byte[] bArr) {
        p۰۴۵m2.j.f(r4, "def");
        if (j3 < r4.f۳۶۹۴e || j3 > r4.f۳۶۹۵f) {
            return false;
        }
        int iOrdinal = r4.f۳۶۹۲c.ordinal();
        if (iOrdinal == 0) {
            if (!(!(bArr.length == 0)) || bArr[0] != 10) {
                return false;
            }
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new B1.c();
            }
            if (j3 <= 0) {
                return false;
            }
        } else if (bArr.length < 3 || bArr[0] != 83 || bArr[1] != 82 || bArr[2] != 83) {
            return false;
        }
        return true;
    }

    public static File l(Context context) {
        p۰۴۵m2.j.f(context, "context");
        File dir = context.getDir("assets", 0);
        p۰۴۵m2.j.e(dir, "getDir(...)");
        return dir;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(C۰۲۶۴e r6, Context context, c2.d dVar) throws Throwable {
        C۰۲۷۹j r3;
        if (dVar instanceof C۰۲۷۹j) {
            r3 = (C۰۲۷۹j) dVar;
            int i3 = r3.f۳۷۳۸j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۳۷۳۸j = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۲۷۹j(this, dVar);
            }
        } else {
            r3 = new C۰۲۷۹j(this, dVar);
        }
        Object objZ = r3.f۳۷۳۶h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۳۷۳۸j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            C۰۲۸۲k r4 = new C۰۲۸۲k(r6, context, null);
            r3.f۳۷۳۸j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, r4, r3);
            if (objZ == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(objZ);
        }
        return ((Y1.j) objZ).f۶۷۶۴h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Context context, C۰۲۶۴e r7, Uri uri, c2.d dVar) throws Throwable {
        C۰۲۸۵l r3;
        if (dVar instanceof C۰۲۸۵l) {
            r3 = (C۰۲۸۵l) dVar;
            int i3 = r3.f۳۷۵۰j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۳۷۵۰j = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۲۸۵l(this, dVar);
            }
        } else {
            r3 = new C۰۲۸۵l(this, dVar);
        }
        Object objZ = r3.f۳۷۴۸h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۳۷۵۰j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            C۰۲۸۸m r4 = new C۰۲۸۸m(context, r7, uri, null);
            r3.f۳۷۵۰j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, r4, r3);
            if (objZ == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(objZ);
        }
        return ((Y1.j) objZ).f۶۷۶۴h;
    }
}
