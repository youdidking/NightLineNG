package I1;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f۳۵۷۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۳۵۷۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f۳۵۷۳c;

    public Q() {
        this.f۳۵۷۲b = new p۰۴۰l1.p();
        this.f۳۵۷۳c = new p۰۴۰l1.p();
    }

    public List a() throws IllegalAccessException, IOException, InvocationTargetException {
        File file = (File) this.f۳۵۷۲b;
        boolean zExists = file.exists();
        Z1.w wVar = Z1.w.f۶۸۷۷h;
        if (!zExists) {
            return wVar;
        }
        long length = file.length();
        if (length < this.f۳۵۷۱a) {
            this.f۳۵۷۱a = 0L;
            this.f۳۵۷۳c = "";
        }
        if (length == this.f۳۵۷۱a) {
            return wVar;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            randomAccessFile.seek(this.f۳۵۷۱a);
            byte[] bArr = new byte[(int) (length - this.f۳۵۷۱a)];
            randomAccessFile.readFully(bArr);
            this.f۳۵۷۱a = length;
            X.d.q(randomAccessFile, null);
            List listS = p۰۷۱u2.g.S(((String) this.f۳۵۷۳c) + new String(bArr, p۰۷۱u2.a.f۱۱۶۰۰a), new char[]{'\n'}, 0, 6);
            this.f۳۵۷۳c = (String) Z1.n.l0(listS);
            int size = listS.size() - 1;
            if (size < 0) {
                size = 0;
            }
            List listV0 = Z1.n.v0(size, listS);
            ArrayList arrayList = new ArrayList(Z1.p.W(listV0));
            Iterator it = listV0.iterator();
            while (it.hasNext()) {
                arrayList.add(p۰۷۱u2.g.f0((String) it.next(), '\r'));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!p۰۷۱u2.g.H((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                X.d.q(randomAccessFile, th);
                throw th2;
            }
        }
    }

    public Q(File file) {
        this.f۳۵۷۲b = file;
        this.f۳۵۷۳c = "";
    }
}
