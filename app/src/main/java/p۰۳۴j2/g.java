package p۰۳۴j2;

import B1.c;
import Z1.AbstractC۰۴۳۶b;
import java.io.File;
import java.util.ArrayDeque;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC۰۴۳۶b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayDeque f۸۶۸۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f۸۶۸۶k;

    public g(i iVar) {
        this.f۸۶۸۶k = iVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f۸۶۸۵j = arrayDeque;
        if (((File) iVar.f۸۶۸۹b).isDirectory()) {
            arrayDeque.push(b((File) iVar.f۸۶۸۹b));
        } else {
            if (!((File) iVar.f۸۶۸۹b).isFile()) {
                this.f۶۸۵۹h = 2;
                return;
            }
            File file = (File) iVar.f۸۶۸۹b;
            j.f(file, "rootFile");
            arrayDeque.push(new e(file));
        }
    }

    @Override // Z1.AbstractC۰۴۳۶b
    public final void a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.f۸۶۸۵j;
            h hVar = (h) arrayDeque.peek();
            if (hVar != null) {
                File fileA = hVar.a();
                if (fileA != null) {
                    if (!fileA.equals(hVar.f۸۶۸۷a) && fileA.isDirectory()) {
                        int size = arrayDeque.size();
                        this.f۸۶۸۶k.getClass();
                        if (size < Integer.MAX_VALUE) {
                            arrayDeque.push(b(fileA));
                        }
                    }
                    file = fileA;
                    break;
                }
                arrayDeque.pop();
            } else {
                file = null;
                break;
            }
        }
        if (file == null) {
            this.f۶۸۵۹h = 2;
        } else {
            this.f۶۸۶۰i = file;
            this.f۶۸۵۹h = 1;
        }
    }

    public final c b(File file) {
        int iOrdinal = ((j) this.f۸۶۸۶k.f۸۶۹۰c).ordinal();
        if (iOrdinal == 0) {
            return new f(this, file);
        }
        if (iOrdinal == 1) {
            return new d(this, file);
        }
        throw new c();
    }
}
