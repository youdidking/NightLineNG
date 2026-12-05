package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f۷۳۳۴a = new a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f۷۳۳۵b = new b0();

    public static String c(C۰۴۶۹g r5) {
        String str;
        StringBuilder sb = new StringBuilder(r5.size());
        for (int i3 = 0; i3 < r5.size(); i3++) {
            int iB = r5.b(i3);
            if (iB == 34) {
                str = "\\\"";
            } else if (iB == 39) {
                str = "\\'";
            } else if (iB != 92) {
                switch (iB) {
                    case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                        str = "\\a";
                        break;
                    case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (iB < 32 || iB > 126) {
                            sb.append('\\');
                            sb.append((char) (((iB >>> 6) & 3) + 48));
                            sb.append((char) (((iB >>> 3) & 7) + 48));
                            iB = (iB & 7) + 48;
                        }
                        sb.append((char) iB);
                        continue;
                        break;
                }
            } else {
                str = "\\\\";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public static boolean d(byte b3) {
        return b3 > -65;
    }

    public abstract String a(byte[] bArr, int i3, int i4);

    public abstract int b(CharSequence charSequence, byte[] bArr, int i3, int i4);

    public abstract int e(byte[] bArr, int i3, int i4);

    public abstract void f(byte[] bArr, int i3, int i4);
}
