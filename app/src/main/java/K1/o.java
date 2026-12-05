package K1;

import Z1.A;
import Z1.B;
import Z1.D;
import Z1.p;
import Z1.w;
import Z1.z;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۴۳۴۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f۴۳۴۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f۴۳۴۶c;

    static {
        List listS = Z1.o.S("VEC-27", "VEC-28", "VEC-24", "VEC-25", "VEC-26", "VEC-19", "VEC-20", "VEC-21", "VEC-22", "VEC-01", "VEC-18", "VEC-17", "VEC-23", "VEC-04", "VEC-02", "VEC-03", "VEC-05", "VEC-06", "VEC-07", "VEC-08", "VEC-09", "VEC-10", "VEC-15", "VEC-16", "VEC-11", "VEC-13", "VEC-14", "VEC-12", "VEC-00");
        Z1.o.S("VEC-27", "VEC-28", "VEC-24", "VEC-25", "VEC-26", "VEC-21", "VEC-22", "VEC-23", "VEC-01", "VEC-18", "VEC-17", "VEC-19", "VEC-20", "VEC-04", "VEC-00");
        f۴۳۴۴a = Z1.o.S(new f("VEC-01", "Adaptive Core Alpha", "PROPRIETARY", "Primary structural stream desync with stride slicing", "none", 772, "sni_tag", X.d.F(400), 0, null, true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095872), new f("VEC-02", "Adaptive Core Sigma", "PROPRIETARY", "Mid-label structural alignment with stride slicing", "none", 772, "mid_host", X.d.F(400), 0, null, true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095872), new f("VEC-03", "Dual-Phase Boundary", "PROPRIETARY", "Bimodal boundary pointer with forward delta offset", "none", 772, "sni_tag", null, 400, null, true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095744), new f("VEC-04", "Preamble Fusion + Stride", "PROPRIETARY", "Empty TLS 1.3 record fusion with forward stride cut", "zero0304", 772, "sni_tag", X.d.F(400), 0, null, true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095872), new f("VEC-05", "Stepped Cascade 200/400", "PROPRIETARY", "Multi-stage forward window segmentation", "none", 772, "sni_tag", Z1.o.S(200, 400), 0, null, true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095872), new f("VEC-06", "Dual-Tag Vector", "PROPRIETARY", "Dual structural header offset alignment", "none", 772, "dual", X.d.F(400), 0, null, true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095872), new f("VEC-07", "Length-Field Desync", "PROPRIETARY", "Extension list length boundary segmentation", "none", 772, "sni_len", X.d.F(400), 0, null, true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095872), new f("VEC-08", "Zero-Drift Dual Preamble", "COALESCE", "Sequence-aligned dual empty record coalescing", "2xzero", 772, "none", X.d.F(400), 0, null, true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095872), new f("VEC-09", "Atomic Mid-SNI Record Split", "COALESCE", "Single-buffer TLS record split with forward stride", "zero0304", 772, "none", X.d.F(400), 0, "1pkt_midsni", true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095360), new f("VEC-10", "Tri-Stage Structural Core", "PROPRIETARY", "Three-point extension header boundary alignment", "zero0304", 772, "triple", X.d.F(400), 0, null, true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095872), new f("VEC-11", "Micro-Fragment Header (5-16B)", "FRAGMENT", "TLS Hello micro-slicing (5-16B, 2-3ms interval)", "none", 771, "none", null, 0, null, false, 5, 16, 2, 3, 1, null, false, 0, 0, null, 2032512), new f("VEC-12", "Window-5B Multi-Flight (1-3)", "FRAGMENT", "5-byte fixed header window exhaustion across flights 1-3", "none", 771, "none", null, 0, null, false, 5, 5, 12, 20, 3, null, false, 0, 0, null, 2032512), new f("VEC-13", "Rapid TLS Fragment (12-28B)", "FRAGMENT", "Low-latency TLS Hello slicing (12-28B, 1-2ms interval)", "zero0304", 772, "none", null, 0, null, true, 12, 28, 1, 2, 1, null, false, 0, 0, null, 2032512), new f("VEC-14", "Deep Frame Fragment (24-64B)", "FRAGMENT", "Medium-chunk multi-flight TLS fragmentation (flights 1-2)", "none", 772, "none", null, 0, null, false, 24, 64, 3, 6, 2, null, false, 0, 0, null, 2032512), new f("VEC-15", "Window-Boundary 512", "PROPRIETARY", "DPI 512-byte inspection buffer edge cut", "zero0304", 772, "sni_tag", X.d.F(512), 0, null, true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095872), new f("VEC-16", "Quad-Preamble Burst", "COALESCE", "4x mixed-version empty records with single-burst flush", "4xzero", 772, "none", X.d.F(400), 0, null, true, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095872), new f("VEC-17", "Aligned Record Relay", "COALESCE", "Multi-frame record boundary alignment over single buffer flush", null, 771, null, null, 0, null, false, 0, 0, 0, 0, 0, "sni_dot_3rec", false, 1380, 0, null, 1768400), new f("VEC-18", "Adaptive Core Delta", "PROPRIETARY", "Early header pointer alignment with trailing segment split", null, 772, "cipher_pivot", null, 0, null, false, 0, 0, 0, 0, 0, null, false, 1360, 36, null, 1309584), new f("VEC-19", "Stream Window Balance", "PROPRIETARY", "Dual-frame handshake alignment with outbound stream pacing", null, 771, null, null, 0, null, false, 0, 0, 0, 0, 0, "sni_mid_2rec", true, 1360, 0, null, 1637328), new f("VEC-20", "Progressive Frame Sync", "COALESCE", "Stepped multi-record frame segmentation with tail pacing", null, 771, null, null, 0, null, false, 0, 0, 0, 0, 0, "fibonacci_7rec", false, 1380, 0, null, 1768400), new f("VEC-21", "Adaptive Core Omega", "PROPRIETARY", "Composite header boundary shift with forward window cut", null, 771, null, null, 0, null, false, 0, 0, 0, 0, 0, null, false, 1380, 0, "phantom_seam_oob", 785360), new f("VEC-22", "Dual-Window Stream Core", "PROPRIETARY", "Segmented header cell alignment with secondary window cut", null, 772, null, null, 0, null, false, 0, 0, 0, 0, 0, null, false, 1360, 0, "sni_microcell_pincer", 785360), new f("VEC-23", "Interleaved Record Sync", "COALESCE", "Alternating record header framing with forward segment split", null, 769, null, null, 0, null, false, 0, 0, 0, 0, 0, null, false, 1380, 0, "chameleon_interleave", 785360), new f("VEC-27", "Regional PMTU Guard (1180B)", "COALESCE", "RFC 4-record framing + strict <=1180B segment ceiling against provincial PMTU blackholes", null, 771, null, null, 0, null, false, 0, 0, 0, 0, 0, "rfc_dot_keyshare_4rec", false, 1180, 0, "regional_pmtu_1180", 719824), new f("VEC-28", "Anti-16KB Flow-Stall", "PROPRIETARY", "Flights 1-6 asymmetric 0x17 slicing + 920B sustained pacing against regional 16KB drops", "2xzero", 772, null, null, 0, null, true, 0, 0, 0, 0, 6, null, false, 920, 0, "anti_16kb_flow_stall", 752576), new f("VEC-24", "Record-Boundary CWND Pacer", "COALESCE", "RFC 4-record dot/KeyShare framing with Token-Bucket CWND upload pacing (No OOB)", null, 771, null, null, 0, null, false, 0, 0, 0, 0, 0, "rfc_dot_keyshare_4rec", false, 980, 0, "cwnd_token_bucket", 719824), new f("VEC-25", "Multi-Flight Asymmetric Desync", "PROPRIETARY", "Flights 1-4 asymmetric 0x17 frame slicing with 4MB RX / 96KB TX anti-stall buffer", "2xzero", 772, null, null, 0, null, true, 0, 0, 0, 0, 4, null, false, 1160, 0, "multiflight_asymmetric_0x17", 752576), new f("VEC-26", "Fast-Path Offload Bypass", "PROPRIETARY", "NIC TSO/LSO offload bypass on handshake + Zero-Copy Bulk relay after 16KB", null, 771, null, null, 0, null, false, 0, 0, 0, 0, 3, null, false, 1240, 0, "fastpath_nic_offload_bypass", 752592), new f("VEC-00", "Direct Tunnel Passthrough", "DIRECT", "Zero-mutation kernel relay for domestic tunnels and encrypted streams", "none", 771, "none", w.f۶۸۷۷h, 0, null, false, 0, 0, 0, 0, 0, null, false, 0, 0, null, 2095872));
        A a3 = new A(0, new A.h(16, listS));
        int iR = D.R(p.W(a3));
        if (iR < 16) {
            iR = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iR);
        Iterator it = a3.iterator();
        while (true) {
            B b3 = (B) it;
            if (!b3.f۶۸۳۹j.hasNext()) {
                f۴۳۴۵b = linkedHashMap;
                f۴۳۴۶c = Z1.n.u0(f۴۳۴۴a, new n());
                return;
            } else {
                z zVar = (z) b3.next();
                linkedHashMap.put((String) zVar.f۶۸۸۱b, Integer.valueOf(zVar.f۶۸۸۰a));
            }
        }
    }

    public static f a(String str) {
        Object next;
        Iterator it = f۴۳۴۴a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!p۰۷۱u2.n.p(((f) next).f۴۲۷۰a, p۰۷۱u2.g.d0(str).toString()));
        f fVar = (f) next;
        return fVar == null ? (f) Z1.n.e0(f۴۳۴۶c) : fVar;
    }
}
