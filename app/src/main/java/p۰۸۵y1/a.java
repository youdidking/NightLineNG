package p۰۸۵y1;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface a extends Closeable {
    Cursor E(d dVar, CancellationSignal cancellationSignal);

    Cursor M(String str);

    boolean N();

    void c();

    void d();

    boolean h();

    boolean isOpen();

    void o(String str);

    void t();

    e w(String str);

    Cursor x(d dVar);

    void y();
}
