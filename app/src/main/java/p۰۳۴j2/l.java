package p۰۳۴j2;

import Z1.u;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p۰۴۵m2.j;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Iterator, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f۸۶۹۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۸۶۹۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ u f۸۶۹۵j;

    public l(u uVar) {
        this.f۸۶۹۵j = uVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.f۸۶۹۳h == null && !this.f۸۶۹۴i) {
            String line = ((BufferedReader) this.f۸۶۹۵j.f۶۸۷۵b).readLine();
            this.f۸۶۹۳h = line;
            if (line == null) {
                this.f۸۶۹۴i = true;
            }
        }
        return this.f۸۶۹۳h != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f۸۶۹۳h;
        this.f۸۶۹۳h = null;
        j.c(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
