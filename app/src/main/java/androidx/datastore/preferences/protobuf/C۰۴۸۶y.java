package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C۰۴۸۶y extends IOException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۷۴۱۶h;

    public static C۰۴۸۶y a() {
        return new C۰۴۸۶y("Protocol message had invalid UTF-8.");
    }

    public static C۰۴۸۵x b() {
        return new C۰۴۸۵x("Protocol message tag had invalid wire type.");
    }

    public static C۰۴۸۶y c() {
        return new C۰۴۸۶y("CodedInputStream encountered a malformed varint.");
    }

    public static C۰۴۸۶y d() {
        return new C۰۴۸۶y("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static C۰۴۸۶y e() {
        return new C۰۴۸۶y("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
