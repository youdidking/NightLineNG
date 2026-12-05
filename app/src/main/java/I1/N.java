package I1;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import p۰۰۳b.C۰۵۲۰f;
import p۰۷۸w2.InterfaceC۰۸۶۴f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۵۴۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۳۵۴۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۳۵۴۴j;

    public /* synthetic */ N(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f۳۵۴۲h = 6;
        this.f۳۵۴۴j = profileInstallerInitializer;
        this.f۳۵۴۳i = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = 0;
        Object obj = this.f۳۵۴۳i;
        Object obj2 = this.f۳۵۴۴j;
        switch (this.f۳۵۴۲h) {
            case 0:
                String str = (String) obj2;
                try {
                    File file = new File(((Context) obj).getFilesDir(), "engine-log.txt");
                    String str2 = str + "\n";
                    Charset charset = p۰۷۱u2.a.f۱۱۶۰۰a;
                    p۰۴۵m2.j.f(str2, "text");
                    p۰۴۵m2.j.f(charset, "charset");
                    FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                    try {
                        p۰۳۴j2.k.V(fileOutputStream, str2, charset);
                        X.d.q(fileOutputStream, null);
                        if (file.length() > 262144) {
                            Charset charset2 = p۰۷۱u2.a.f۱۱۶۰۰a;
                            p۰۴۵m2.j.f(charset2, "charset");
                            ArrayList arrayList = new ArrayList();
                            Y0.d.z(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset2)), new E.C0(19, arrayList));
                            p۰۳۴j2.k.U(file, Z1.n.k0(Z1.n.w0(300, arrayList), "\n", null, "\n", null, 58));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            X.d.q(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    Y0.d.s(th3);
                    return;
                }
            case 1:
                break;
            case 2:
                V.a.a((V.c) obj, (LongSparseArray) obj2);
                return;
            case 3:
                ((InterfaceC۰۸۶۴f) ((p۰۸۷z.s) obj).f۱۲۳۰۵i).resumeWith((Typeface) obj2);
                return;
            case 4:
                Runnable runnable = (Runnable) obj;
                p۰۴۵m2.j.f(runnable, "$command");
                androidx.room.E e3 = (androidx.room.E) obj2;
                p۰۴۵m2.j.f(e3, "this$0");
                try {
                    runnable.run();
                    return;
                } finally {
                    e3.a();
                }
            case 5:
                p۰۰۳b.l lVar = (p۰۰۳b.l) obj;
                p۰۴۵m2.j.f(lVar, "this$0");
                p۰۰۳b.D d3 = (p۰۰۳b.D) obj2;
                p۰۴۵m2.j.f(d3, "$dispatcher");
                E1.m mVar = (E1.m) lVar;
                int i4 = p۰۰۳b.l.f۷۶۷۰A;
                mVar.f۶۴۹۲h.a(new C۰۵۲۰f(d3, i3, mVar));
                return;
            default:
                ((ProfileInstallerInitializer) obj2).getClass();
                (Build.VERSION.SDK_INT >= 28 ? p۰۷۰u1.g.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new p۰۷۰u1.e((Context) obj, i3), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
        }
        while (true) {
            K1.k kVar = (K1.k) obj;
            AtomicBoolean atomicBoolean = kVar.f۴۳۱۵h;
            if (!atomicBoolean.get()) {
                return;
            }
            ServerSocket serverSocket = (ServerSocket) obj2;
            if (serverSocket.isClosed()) {
                return;
            }
            try {
                kVar.f۴۳۲۱n.execute(new K1.h(kVar, serverSocket.accept(), kVar.f۴۳۱۶i.incrementAndGet() % 10000));
            } catch (Throwable unused) {
                if (!atomicBoolean.get()) {
                    return;
                }
            }
        }
    }

    public /* synthetic */ N(Object obj, int i3, Object obj2) {
        this.f۳۵۴۲h = i3;
        this.f۳۵۴۳i = obj;
        this.f۳۵۴۴j = obj2;
    }
}
