package F2;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class k extends g {
    @Override // F2.g
    public void a(o oVar, o oVar2) throws IOException {
        p۰۴۵m2.j.f(oVar2, "target");
        if (oVar.e().renameTo(oVar2.e())) {
            return;
        }
        throw new IOException("failed to move " + oVar + " to " + oVar2);
    }

    @Override // F2.g
    public final void b(o oVar) throws IOException {
        if (oVar.e().mkdir()) {
            return;
        }
        f fVarE = e(oVar);
        if (fVarE == null || !fVarE.f۲۱۱۰b) {
            throw new IOException("failed to create directory: " + oVar);
        }
    }

    @Override // F2.g
    public final void c(o oVar) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileE = oVar.e();
        if (fileE.delete() || !fileE.exists()) {
            return;
        }
        throw new IOException("failed to delete " + oVar);
    }

    @Override // F2.g
    public f e(o oVar) {
        p۰۴۵m2.j.f(oVar, "path");
        File fileE = oVar.e();
        boolean zIsFile = fileE.isFile();
        boolean zIsDirectory = fileE.isDirectory();
        long jLastModified = fileE.lastModified();
        long length = fileE.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || fileE.exists()) {
            return new f(zIsFile, zIsDirectory, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
        }
        return null;
    }

    @Override // F2.g
    public final j f(o oVar) {
        p۰۴۵m2.j.f(oVar, "file");
        return new j(false, new RandomAccessFile(oVar.e(), "r"));
    }

    @Override // F2.g
    public final j g(o oVar) {
        p۰۴۵m2.j.f(oVar, "file");
        return new j(true, new RandomAccessFile(oVar.e(), "rw"));
    }

    @Override // F2.g
    public final x h(o oVar) {
        p۰۴۵m2.j.f(oVar, "file");
        File fileE = oVar.e();
        int i3 = m.f۲۱۲۷a;
        return new i(new FileInputStream(fileE));
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
