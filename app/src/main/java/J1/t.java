package J1;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        String name = file.getName();
        p۰۴۵m2.j.e(name, "getName(...)");
        for (int i3 = 0; i3 < name.length(); i3++) {
            if (!Character.isDigit(name.charAt(i3))) {
                return false;
            }
        }
        return true;
    }
}
