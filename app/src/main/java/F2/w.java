package F2;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes.dex */
public interface w extends Closeable, Flushable {
    void close();

    @Override // java.io.Flushable
    void flush();

    void q(a aVar, long j3);
}
