package androidx.datastore.preferences.protobuf;

import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C۰۴۷۲j extends IOException {
    public C۰۴۷۲j(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": ".concat(str));
        }
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        super(string);
    }

    public C۰۴۷۲j(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }
}
