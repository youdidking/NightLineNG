package p۰۳۴j2;

import java.io.File;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۸۶۷۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f۸۶۷۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۶۷۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۸۶۷۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f۸۶۷۹f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, File file) {
        super(file);
        j.f(file, "rootDir");
        this.f۸۶۷۹f = gVar;
    }

    @Override // p۰۳۴j2.h
    public final File a() {
        boolean z3 = this.f۸۶۷۸e;
        File file = this.f۸۶۸۷a;
        g gVar = this.f۸۶۷۹f;
        if (!z3 && this.f۸۶۷۶c == null) {
            gVar.f۸۶۸۶k.getClass();
            File[] fileArrListFiles = file.listFiles();
            this.f۸۶۷۶c = fileArrListFiles;
            if (fileArrListFiles == null) {
                gVar.f۸۶۸۶k.getClass();
                this.f۸۶۷۸e = true;
            }
        }
        File[] fileArr = this.f۸۶۷۶c;
        if (fileArr != null) {
            int i3 = this.f۸۶۷۷d;
            j.c(fileArr);
            if (i3 < fileArr.length) {
                File[] fileArr2 = this.f۸۶۷۶c;
                j.c(fileArr2);
                int i4 = this.f۸۶۷۷d;
                this.f۸۶۷۷d = i4 + 1;
                return fileArr2[i4];
            }
        }
        if (this.f۸۶۷۵b) {
            gVar.f۸۶۸۶k.getClass();
            return null;
        }
        this.f۸۶۷۵b = true;
        return file;
    }
}
