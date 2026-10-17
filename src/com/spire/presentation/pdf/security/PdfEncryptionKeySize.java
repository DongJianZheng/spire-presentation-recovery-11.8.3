/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.spredq
 *  com.spire.presentation.packages.spreip
 *  com.spire.presentation.packages.sprhfd
 */
package com.spire.presentation.pdf.security;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.spredq;
import com.spire.presentation.packages.spreip;
import com.spire.presentation.packages.sprhfd;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PdfEncryptionKeySize
extends recovery.build.EnumBase<PdfEncryptionKeySize> {
    private int spr_u2026_;
    private String spr_u203C_;
    private static final /* synthetic */ PdfEncryptionKeySize[] spr_u201D_;
    public static final int spr_u2031_ = 3;
    public static final /* enum */ PdfEncryptionKeySize Key_40_Bit = new PdfEncryptionKeySize(sprhfd.spr_u2156__u201C_("g\rU7\u0018Xs*E\u001c"), 0, spreip.spr_u2156__u201C_("_Dm~ \u0011Kc}U"), 1);
    public static final /* enum */ PdfEncryptionKeySize Key_128_Bit = new PdfEncryptionKeySize(sprhfd.spr_u2156__u201C_("#I\u0011sY\u001ePs*E\u001c"), 1, spreip.spr_u2156__u201C_("jqXK\u0010&\u0019Kc}U"), 2);
    public static final /* enum */ PdfEncryptionKeySize Key_256_Bit = new PdfEncryptionKeySize(sprhfd.spr_u2156__u201C_("#I\u0011sZ\u0019^s*E\u001c"), 2, spreip.spr_u2156__u201C_("jqXK\u0013!\u0017Kc}U"), 3);

    public static PdfEncryptionKeySize[] values() {
        return (PdfEncryptionKeySize[])spr_u201D_.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_u25A9__u252F_(PdfEncryptionKeySize pdfEncryptionKeySize) {
        switch (spredq.spr_u2031_[pdfEncryptionKeySize.ordinal()]) {
            case 1: {
                return sprhfd.spr_u2156__u201C_("g\rU7\u0018Xs*E\u001c");
            }
            case 2: {
                return spreip.spr_u2156__u201C_("jqXK\u0010&\u0019Kc}U");
            }
            case 3: {
                return sprhfd.spr_u2156__u201C_("#I\u0011sZ\u0019^s*E\u001c");
            }
        }
        return spreip.spr_u2156__u201C_("tzJzNcO4qpGQOwSmQ`H{O_Dmr}[q\u0001b@xTq\u000f");
    }

    private PdfEncryptionKeySize(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2026_ = value;
    }

    static {
        PdfEncryptionKeySize[] pdfEncryptionKeySizeArray = new PdfEncryptionKeySize[3];
        pdfEncryptionKeySizeArray[0] = Key_40_Bit;
        pdfEncryptionKeySizeArray[1] = Key_128_Bit;
        pdfEncryptionKeySizeArray[2] = Key_256_Bit;
        spr_u201D_ = pdfEncryptionKeySizeArray;
    }

    public static PdfEncryptionKeySize spr_u3180__u252F_(int value) {
        int a;
        PdfEncryptionKeySize[] a2 = PdfEncryptionKeySize.spr_u2551__u00AC_();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(new StringBuilder().insert(0, sprhfd.spr_u2156__u201C_("&CHD\tZ\r\f\u001cD\u0001_HZ\t@\u001dIH")).append(value).toString());
    }

    public static PdfEncryptionKeySize valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PdfEncryptionKeySize.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_u2018__u252E_(PdfEncryptionKeySize pdfEncryptionKeySize) {
        switch (spredq.spr_u2031_[pdfEncryptionKeySize.ordinal()]) {
            case 1: {
                return spreip.spr_u2156__u201C_("_Dm\u0015$c}U");
            }
            case 2: {
                return sprhfd.spr_u2156__u201C_("#I\u0011\u001dZ\u0014*E\u001c");
            }
            case 3: {
                return spreip.spr_u2156__u201C_("jqX&\u0014\"c}U");
            }
        }
        return sprhfd.spr_u2156__u201C_("=B\u0003B\u0007[\u0006\f8H\u000ei\u0006O\u001aU\u0018X\u0001C\u0006g\rU;E\u0012IHZ\t@\u001dIF");
    }

    public static PdfEncryptionKeySize spr_u322B__u20E1__u222F_(String pdfEncryptionKeySizeName) {
        if (spreip.spr_u2156__u201C_("_Dm~ \u0011Kc}U").equals(pdfEncryptionKeySizeName)) {
            return Key_40_Bit;
        }
        if (sprhfd.spr_u2156__u201C_("#I\u0011sY\u001ePs*E\u001c").equals(pdfEncryptionKeySizeName)) {
            return Key_128_Bit;
        }
        if (spreip.spr_u2156__u201C_("jqXK\u0013!\u0017Kc}U").equals(pdfEncryptionKeySizeName)) {
            return Key_256_Bit;
        }
        throw new IllegalArgumentException(sprhfd.spr_u2156__u201C_("y\u0006G\u0006C\u001fBH|\fJ-B\u000b^\u0011\\\u001cE\u0007B#I\u0011\u007f\u0001V\r\f\u0006M\u0005IF"));
    }

    public int getValue() {
        return this.spr_u2026_;
    }

    public static PdfEncryptionKeySize[] spr_u2551__u00AC_() {
        PdfEncryptionKeySize[] pdfEncryptionKeySizeArray = new PdfEncryptionKeySize[3];
        pdfEncryptionKeySizeArray[0] = Key_40_Bit;
        pdfEncryptionKeySizeArray[1] = Key_128_Bit;
        pdfEncryptionKeySizeArray[2] = Key_256_Bit;
        return pdfEncryptionKeySizeArray;
    }
}

