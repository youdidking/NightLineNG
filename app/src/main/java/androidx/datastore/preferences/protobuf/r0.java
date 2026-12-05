package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f۷۴۱۰c;

    public /* synthetic */ r0(int i3) {
        this.f۷۴۱۰c = i3;
    }

    public static int g(byte[] bArr, int i3, long j3, int i4) {
        if (i4 == 0) {
            c0 c0Var = t0.f۷۴۱۳a;
            if (i3 > -12) {
                return -1;
            }
            return i3;
        }
        if (i4 == 1) {
            return t0.c(i3, q0.g(bArr, j3));
        }
        if (i4 == 2) {
            return t0.d(i3, q0.g(bArr, j3), q0.g(bArr, j3 + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:2: B:23:0x0054->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x012c A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.c0
    public final String a(byte[] bArr, int i3, int i4) throws C۰۴۸۶y {
        int i5;
        byte b3;
        int i6;
        byte b4;
        byte b5;
        byte b6;
        switch (this.f۷۴۱۰c) {
            case 0:
                if ((i3 | i4 | ((bArr.length - i3) - i4)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
                }
                int i7 = i3 + i4;
                char[] cArr = new char[i4];
                int i8 = 0;
                while (i3 < i7) {
                    byte b7 = bArr[i3];
                    if (b7 < 0) {
                        while (i3 < i7) {
                            i5 = i3 + 1;
                            b3 = bArr[i3];
                            if (b3 < 0) {
                                i6 = i8 + 1;
                                cArr[i8] = (char) b3;
                                while (i5 < i7) {
                                    b4 = bArr[i5];
                                    if (b4 >= 0) {
                                        i5++;
                                        cArr[i6] = (char) b4;
                                        i6++;
                                    } else {
                                        i8 = i6;
                                        i3 = i5;
                                    }
                                }
                                i8 = i6;
                                i3 = i5;
                            } else if (b3 < -32) {
                                if (i5 < i7) {
                                    throw C۰۴۸۶y.a();
                                }
                                i3 += 2;
                                byte b8 = bArr[i5];
                                int i9 = i8 + 1;
                                if (b3 >= -62 || c0.d(b8)) {
                                    throw C۰۴۸۶y.a();
                                }
                                cArr[i8] = (char) ((b8 & 63) | ((b3 & 31) << 6));
                                i8 = i9;
                            } else {
                                if (b3 >= -16) {
                                    if (i5 < i7 - 2) {
                                        throw C۰۴۸۶y.a();
                                    }
                                    b6 = bArr[i5];
                                    int i10 = i3 + 3;
                                    byte b9 = bArr[i3 + 2];
                                    i3 += 4;
                                    byte b10 = bArr[i10];
                                    int i11 = i8 + 1;
                                    if (!c0.d(b6)) {
                                        if ((((b6 + 112) + (b3 << 28)) >> 30) != 0 && !c0.d(b9) && !c0.d(b10)) {
                                            int i12 = ((b6 & 63) << 12) | ((b3 & 7) << 18) | ((b9 & 63) << 6) | (b10 & 63);
                                            cArr[i8] = (char) ((i12 >>> 10) + 55232);
                                            cArr[i11] = (char) ((i12 & 1023) + 56320);
                                            i8 += 2;
                                        }
                                    }
                                    throw C۰۴۸۶y.a();
                                }
                                if (i5 < i7 - 1) {
                                    throw C۰۴۸۶y.a();
                                }
                                int i13 = i3 + 2;
                                b5 = bArr[i5];
                                i3 += 3;
                                byte b11 = bArr[i13];
                                int i14 = i8 + 1;
                                if (!c0.d(b5) || ((b3 == -32 && b5 < -96) || ((b3 == -19 && b5 >= -96) || c0.d(b11)))) {
                                    throw C۰۴۸۶y.a();
                                }
                                cArr[i8] = (char) (((b5 & 63) << 6) | ((b3 & 15) << 12) | (b11 & 63));
                                i8 = i14;
                            }
                        }
                        return new String(cArr, 0, i8);
                    }
                    i3++;
                    cArr[i8] = (char) b7;
                    i8++;
                }
                while (i3 < i7) {
                    i5 = i3 + 1;
                    b3 = bArr[i3];
                    if (b3 < 0) {
                        if (b3 < -32) {
                            if (i5 < i7) {
                                throw C۰۴۸۶y.a();
                            }
                            i3 += 2;
                            byte b12 = bArr[i5];
                            int i15 = i8 + 1;
                            if (b3 >= -62) {
                            }
                            throw C۰۴۸۶y.a();
                        }
                        if (b3 >= -16) {
                            if (i5 < i7 - 1) {
                                throw C۰۴۸۶y.a();
                            }
                            int i16 = i3 + 2;
                            b5 = bArr[i5];
                            i3 += 3;
                            byte b13 = bArr[i16];
                            int i17 = i8 + 1;
                            if (c0.d(b5)) {
                            }
                            throw C۰۴۸۶y.a();
                        }
                        if (i5 < i7 - 2) {
                            throw C۰۴۸۶y.a();
                        }
                        b6 = bArr[i5];
                        int i18 = i3 + 3;
                        byte b14 = bArr[i3 + 2];
                        i3 += 4;
                        byte b15 = bArr[i18];
                        int i19 = i8 + 1;
                        if (!c0.d(b6)) {
                            if ((((b6 + 112) + (b3 << 28)) >> 30) != 0) {
                            }
                        }
                        throw C۰۴۸۶y.a();
                    }
                    i6 = i8 + 1;
                    cArr[i8] = (char) b3;
                    while (i5 < i7) {
                        b4 = bArr[i5];
                        if (b4 >= 0) {
                            i5++;
                            cArr[i6] = (char) b4;
                            i6++;
                        } else {
                            i8 = i6;
                            i3 = i5;
                        }
                    }
                    i8 = i6;
                    i3 = i5;
                }
                return new String(cArr, 0, i8);
            default:
                Charset charset = AbstractC۰۴۸۴w.f۷۴۱۴a;
                String str = new String(bArr, i3, i4, charset);
                if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i3, i4 + i3))) {
                    throw C۰۴۸۶y.a();
                }
                return str;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final int b(CharSequence charSequence, byte[] bArr, int i3, int i4) {
        int i5;
        int i6;
        char cCharAt;
        long j3;
        String str;
        String str2;
        int i7;
        char cCharAt2;
        switch (this.f۷۴۱۰c) {
            case 0:
                int length = charSequence.length();
                int i8 = i4 + i3;
                int i9 = 0;
                while (i9 < length && (i6 = i9 + i3) < i8 && (cCharAt = charSequence.charAt(i9)) < 128) {
                    bArr[i6] = (byte) cCharAt;
                    i9++;
                }
                if (i9 == length) {
                    return i3 + length;
                }
                int i10 = i3 + i9;
                while (i9 < length) {
                    char cCharAt3 = charSequence.charAt(i9);
                    if (cCharAt3 < 128 && i10 < i8) {
                        bArr[i10] = (byte) cCharAt3;
                        i10++;
                    } else if (cCharAt3 < 2048 && i10 <= i8 - 2) {
                        int i11 = i10 + 1;
                        bArr[i10] = (byte) ((cCharAt3 >>> 6) | 960);
                        i10 += 2;
                        bArr[i11] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i10 > i8 - 3) {
                            if (i10 > i8 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i5 = i9 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i5)))) {
                                    throw new s0(i9, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i10);
                            }
                            int i12 = i9 + 1;
                            if (i12 != charSequence.length()) {
                                char cCharAt4 = charSequence.charAt(i12);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i10] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i10 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i13 = i10 + 3;
                                    bArr[i10 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i10 += 4;
                                    bArr[i13] = (byte) ((codePoint & 63) | 128);
                                    i9 = i12;
                                } else {
                                    i9 = i12;
                                }
                            }
                            throw new s0(i9 - 1, length);
                        }
                        bArr[i10] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i14 = i10 + 2;
                        bArr[i10 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i10 += 3;
                        bArr[i14] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i9++;
                }
                return i10;
            default:
                long j4 = i3;
                long j5 = ((long) i4) + j4;
                int length2 = charSequence.length();
                String str3 = " at index ";
                String str4 = "Failed writing ";
                if (length2 > i4 || bArr.length - i4 < i3) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length2 - 1) + " at index " + (i3 + i4));
                }
                int i15 = 0;
                while (true) {
                    j3 = 1;
                    if (i15 < length2 && (cCharAt2 = charSequence.charAt(i15)) < 128) {
                        q0.n(bArr, j4, (byte) cCharAt2);
                        i15++;
                        j4 = 1 + j4;
                    }
                }
                if (i15 != length2) {
                    while (i15 < length2) {
                        char cCharAt5 = charSequence.charAt(i15);
                        if (cCharAt5 < 128 && j4 < j5) {
                            q0.n(bArr, j4, (byte) cCharAt5);
                            str2 = str4;
                            j4 += j3;
                            str = str3;
                        } else if (cCharAt5 >= 2048 || j4 > j5 - 2) {
                            str = str3;
                            str2 = str4;
                            if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j4 > j5 - 3) {
                                if (j4 > j5 - 4) {
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i7 = i15 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, charSequence.charAt(i7)))) {
                                        throw new s0(i15, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException(str2 + cCharAt5 + str + j4);
                                }
                                int i16 = i15 + 1;
                                if (i16 != length2) {
                                    char cCharAt6 = charSequence.charAt(i16);
                                    if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                        q0.n(bArr, j4, (byte) ((codePoint2 >>> 18) | 240));
                                        q0.n(bArr, j4 + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j6 = 3 + j4;
                                        q0.n(bArr, j4 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j4 += 4;
                                        q0.n(bArr, j6, (byte) ((codePoint2 & 63) | 128));
                                        i15 = i16;
                                    } else {
                                        i15 = i16;
                                    }
                                }
                                throw new s0(i15 - 1, length2);
                            }
                            q0.n(bArr, j4, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j7 = j4 + 2;
                            q0.n(bArr, j4 + 1, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j4 += 3;
                            q0.n(bArr, j7, (byte) ((cCharAt5 & '?') | 128));
                        } else {
                            str = str3;
                            str2 = str4;
                            long j8 = j4 + j3;
                            q0.n(bArr, j4, (byte) ((cCharAt5 >>> 6) | 960));
                            j4 += 2;
                            q0.n(bArr, j8, (byte) ((cCharAt5 & '?') | 128));
                        }
                        i15++;
                        str3 = str;
                        str4 = str2;
                        j3 = 1;
                    }
                }
                return (int) j4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ec  */
    @Override // androidx.datastore.preferences.protobuf.c0
    public final int e(byte[] bArr, int i3, int i4) {
        int i5;
        byte bG;
        int i6;
        long j3;
        byte bG2;
        long j4;
        byte bG3;
        long j5;
        int i7 = i3;
        switch (this.f۷۴۱۰c) {
            case 0:
                break;
            default:
                if ((i7 | i4 | (bArr.length - i4)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
                }
                long j6 = i7;
                int i8 = (int) (((long) i4) - j6);
                long j7 = 1;
                if (i8 < 16) {
                    i5 = 0;
                } else {
                    int i9 = 8 - (((int) j6) & 7);
                    long j8 = j6;
                    i5 = 0;
                    while (true) {
                        if (i5 < i9) {
                            long j9 = j8 + 1;
                            if (q0.g(bArr, j8) >= 0) {
                                i5++;
                                j8 = j9;
                            }
                        } else {
                            while (true) {
                                int i10 = i5 + 8;
                                if (i10 <= i8) {
                                    if ((q0.f۷۴۰۳c.h(q0.f۷۴۰۶f + j8, bArr) & (-9187201950435737472L)) == 0) {
                                        j8 += 8;
                                        i5 = i10;
                                    }
                                }
                            }
                            while (true) {
                                if (i5 < i8) {
                                    long j10 = j8 + 1;
                                    if (q0.g(bArr, j8) >= 0) {
                                        i5++;
                                        j8 = j10;
                                    }
                                } else {
                                    i5 = i8;
                                }
                            }
                        }
                    }
                }
                int i11 = i8 - i5;
                long j11 = j6 + ((long) i5);
                while (true) {
                    bG = 0;
                    while (i11 > 0) {
                        long j12 = j11 + j7;
                        bG = q0.g(bArr, j11);
                        if (bG >= 0) {
                            i11--;
                            j11 = j12;
                        } else {
                            j11 = j12;
                            if (i11 == 0) {
                                return 0;
                            }
                            i6 = i11 - 1;
                            if (bG < -32) {
                                if (i6 == 0) {
                                    return bG;
                                }
                                i11 -= 2;
                                if (bG >= -62) {
                                    j5 = j11 + j7;
                                    if (q0.g(bArr, j11) > -65) {
                                        j11 = j5;
                                        j7 = 1;
                                    }
                                }
                                return -1;
                            }
                            if (bG < -16) {
                                if (i6 < 2) {
                                    i11 -= 3;
                                    long j13 = j11 + j7;
                                    bG3 = q0.g(bArr, j11);
                                    if (bG3 > -65 && ((bG != -32 || bG3 >= -96) && (bG != -19 || bG3 < -96))) {
                                        j11 += 2;
                                        if (q0.g(bArr, j13) <= -65) {
                                            j7 = 1;
                                        }
                                    }
                                    return -1;
                                }
                            } else if (i6 < 3) {
                                i11 -= 4;
                                j3 = j11 + j7;
                                bG2 = q0.g(bArr, j11);
                                if (bG2 <= -65) {
                                    if ((((bG2 + 112) + (bG << 28)) >> 30) == 0) {
                                        j4 = j11 + 2;
                                        if (q0.g(bArr, j3) <= -65) {
                                            j11 += 3;
                                            if (q0.g(bArr, j4) > -65) {
                                                j7 = 1;
                                            }
                                        }
                                    }
                                }
                                return -1;
                            }
                        }
                    }
                    if (i11 == 0) {
                        return 0;
                    }
                    i6 = i11 - 1;
                    if (bG < -32) {
                        if (i6 == 0) {
                            return bG;
                        }
                        i11 -= 2;
                        if (bG >= -62) {
                            j5 = j11 + j7;
                            if (q0.g(bArr, j11) > -65) {
                                j11 = j5;
                                j7 = 1;
                            }
                        }
                        return -1;
                    }
                    if (bG < -16) {
                        if (i6 < 2) {
                            i11 -= 3;
                            long j14 = j11 + j7;
                            bG3 = q0.g(bArr, j11);
                            if (bG3 > -65) {
                            }
                            return -1;
                        }
                    } else if (i6 < 3) {
                        i11 -= 4;
                        j3 = j11 + j7;
                        bG2 = q0.g(bArr, j11);
                        if (bG2 <= -65) {
                            if ((((bG2 + 112) + (bG << 28)) >> 30) == 0) {
                                j4 = j11 + 2;
                                if (q0.g(bArr, j3) <= -65) {
                                    j11 += 3;
                                    if (q0.g(bArr, j4) > -65) {
                                        j7 = 1;
                                    }
                                }
                            }
                        }
                        return -1;
                    }
                }
                return g(bArr, bG, j11, i6);
        }
        while (i7 < i4 && bArr[i7] >= 0) {
            i7++;
        }
        if (i7 >= i4) {
            return 0;
        }
        while (i7 < i4) {
            int i12 = i7 + 1;
            byte b3 = bArr[i7];
            if (b3 < 0) {
                if (b3 < -32) {
                    if (i12 >= i4) {
                        return b3;
                    }
                    if (b3 >= -62) {
                        i7 += 2;
                        if (bArr[i12] > -65) {
                        }
                    }
                    return -1;
                }
                if (b3 < -16) {
                    if (i12 >= i4 - 1) {
                        return t0.a(bArr, i12, i4);
                    }
                    int i13 = i7 + 2;
                    byte b4 = bArr[i12];
                    if (b4 <= -65 && ((b3 != -32 || b4 >= -96) && (b3 != -19 || b4 < -96))) {
                        i7 += 3;
                        if (bArr[i13] > -65) {
                        }
                    }
                    return -1;
                }
                if (i12 >= i4 - 2) {
                    return t0.a(bArr, i12, i4);
                }
                int i14 = i7 + 2;
                byte b5 = bArr[i12];
                if (b5 <= -65) {
                    if ((((b5 + 112) + (b3 << 28)) >> 30) == 0) {
                        int i15 = i7 + 3;
                        if (bArr[i14] <= -65) {
                            i7 += 4;
                            if (bArr[i15] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i7 = i12;
        }
        return 0;
    }
}
