/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcdh
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprifq
 *  com.spire.presentation.packages.sprzjh
 */
package com.spire.presentation.pdf.security;

import com.spire.presentation.packages.sprcdh;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprifq;
import com.spire.presentation.packages.sprzjh;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PdfConformanceLevel
extends recovery.build.EnumBase<PdfConformanceLevel> {
    public static final /* enum */ PdfConformanceLevel Pdf_A_2_A;
    public static final /* enum */ PdfConformanceLevel Pdf_A_2_U;
    public static final int spr_u2026_ = 11;
    public static final /* enum */ PdfConformanceLevel Pdf_15;
    public static final /* enum */ PdfConformanceLevel Pdf_A_3_A;
    public static final /* enum */ PdfConformanceLevel Pdf_A_3_U;
    private static final /* synthetic */ PdfConformanceLevel[] spr_u203C_;
    public static final /* enum */ PdfConformanceLevel None;
    public static final /* enum */ PdfConformanceLevel Pdf_A_2_B;
    public static final /* enum */ PdfConformanceLevel Pdf_A_1_B;
    private String spr_u201D_;
    public static final /* enum */ PdfConformanceLevel Pdf_A_1_A;
    private int spr_u2031_;
    public static final /* enum */ PdfConformanceLevel Pdf_A_3_B;
    public static final /* enum */ PdfConformanceLevel Pdf_X_1_A_2001;

    public static PdfConformanceLevel[] spr_u2551__u00AC_() {
        PdfConformanceLevel[] pdfConformanceLevelArray = new PdfConformanceLevel[11];
        pdfConformanceLevelArray[0] = None;
        pdfConformanceLevelArray[1] = Pdf_15;
        pdfConformanceLevelArray[2] = Pdf_A_1_B;
        pdfConformanceLevelArray[3] = Pdf_X_1_A_2001;
        pdfConformanceLevelArray[4] = Pdf_A_1_A;
        pdfConformanceLevelArray[5] = Pdf_A_2_B;
        pdfConformanceLevelArray[6] = Pdf_A_2_A;
        pdfConformanceLevelArray[7] = Pdf_A_2_U;
        pdfConformanceLevelArray[8] = Pdf_A_3_B;
        pdfConformanceLevelArray[9] = Pdf_A_3_A;
        pdfConformanceLevelArray[10] = Pdf_A_3_U;
        return pdfConformanceLevelArray;
    }

    private PdfConformanceLevel(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public static PdfConformanceLevel[] values() {
        return (PdfConformanceLevel[])spr_u203C_.clone();
    }

    public static PdfConformanceLevel valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PdfConformanceLevel.class, name);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_u2510__u252F_(PdfConformanceLevel pdfConformanceLevel) {
        switch (sprifq.spr_u2031_[pdfConformanceLevel.ordinal()]) {
            case 1: {
                return sprcdh.spr_u2156__u201C_("}M]G");
            }
            case 2: {
                return sprzjh.spr_u2156__u201C_("\nC<xk\u0012");
            }
            case 3: {
                return sprcdh.spr_u2156__u201C_("rWDlcl\u0013l`");
            }
            case 4: {
                return sprzjh.spr_u2156__u201C_("\nC<x\u0002xkx\u001bxh\u0017j\u0016");
            }
            case 5: {
                return sprcdh.spr_u2156__u201C_("rWDlcl\u0013lc");
            }
            case 6: {
                return sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0015\u0005e");
            }
            case 7: {
                return sprcdh.spr_u2156__u201C_("rWDlcl\u0010lc");
            }
            case 8: {
                return sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0015\u0005r");
            }
            case 9: {
                return sprcdh.spr_u2156__u201C_("rWDlcl\u0011l`");
            }
            case 10: {
                return sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0014\u0005f");
            }
            case 11: {
                return sprcdh.spr_u2156__u201C_("rWDlcl\u0011lw");
            }
        }
        return sprzjh.spr_u2156__u201C_("\u000fI1I5P4\u0007\nC<d5I<H(J;I9B\u0016B,B6\u0007,F6R?\t");
    }

    static {
        None = new PdfConformanceLevel(sprcdh.spr_u2156__u201C_("}M]G"), 0, sprzjh.spr_u2156__u201C_("\u0014H4B"), 0);
        Pdf_15 = new PdfConformanceLevel(sprcdh.spr_u2156__u201C_("cFU}\u0002\u0017"), 1, sprzjh.spr_u2156__u201C_("\nC<xk\u0012"), 1);
        Pdf_A_1_B = new PdfConformanceLevel(sprcdh.spr_u2156__u201C_("rWDlcl\u0013l`"), 2, sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0016\u0005e"), 2);
        Pdf_X_1_A_2001 = new PdfConformanceLevel(sprcdh.spr_u2156__u201C_("cFU}k}\u0002}r}\u0001\u0012\u0003\u0013"), 3, sprzjh.spr_u2156__u201C_("\nC<x\u0002xkx\u001bxh\u0017j\u0016"), 3);
        Pdf_A_1_A = new PdfConformanceLevel(sprcdh.spr_u2156__u201C_("rWDlcl\u0013lc"), 4, sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0016\u0005f"), 4);
        Pdf_A_2_B = new PdfConformanceLevel(sprcdh.spr_u2156__u201C_("rWDlcl\u0010l`"), 5, sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0015\u0005e"), 5);
        Pdf_A_2_A = new PdfConformanceLevel(sprcdh.spr_u2156__u201C_("rWDlcl\u0010lc"), 6, sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0015\u0005f"), 6);
        Pdf_A_2_U = new PdfConformanceLevel(sprcdh.spr_u2156__u201C_("rWDlcl\u0010lw"), 7, sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0015\u0005r"), 7);
        Pdf_A_3_B = new PdfConformanceLevel(sprcdh.spr_u2156__u201C_("rWDlcl\u0011l`"), 8, sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0014\u0005e"), 8);
        Pdf_A_3_A = new PdfConformanceLevel(sprcdh.spr_u2156__u201C_("rWDlcl\u0011lc"), 9, sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0014\u0005f"), 9);
        Pdf_A_3_U = new PdfConformanceLevel(sprcdh.spr_u2156__u201C_("rWDlcl\u0011lw"), 10, sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0014\u0005r"), 10);
        PdfConformanceLevel[] pdfConformanceLevelArray = new PdfConformanceLevel[11];
        pdfConformanceLevelArray[0] = None;
        pdfConformanceLevelArray[1] = Pdf_15;
        pdfConformanceLevelArray[2] = Pdf_A_1_B;
        pdfConformanceLevelArray[3] = Pdf_X_1_A_2001;
        pdfConformanceLevelArray[4] = Pdf_A_1_A;
        pdfConformanceLevelArray[5] = Pdf_A_2_B;
        pdfConformanceLevelArray[6] = Pdf_A_2_A;
        pdfConformanceLevelArray[7] = Pdf_A_2_U;
        pdfConformanceLevelArray[8] = Pdf_A_3_B;
        pdfConformanceLevelArray[9] = Pdf_A_3_A;
        pdfConformanceLevelArray[10] = Pdf_A_3_U;
        spr_u203C_ = pdfConformanceLevelArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_u2326__u252F_(PdfConformanceLevel pdfConformanceLevel) {
        switch (sprifq.spr_u2031_[pdfConformanceLevel.ordinal()]) {
            case 1: {
                return sprcdh.spr_u2156__u201C_("}M]G");
            }
            case 2: {
                return sprzjh.spr_u2156__u201C_("w>Ak\u0012");
            }
            case 3: {
                return sprcdh.spr_u2156__u201C_("rWDlc\u0002`");
            }
            case 4: {
                return sprzjh.spr_u2156__u201C_("w>A\u0005\u007fkfh\u0017j\u0016");
            }
            case 5: {
                return sprcdh.spr_u2156__u201C_("rWDlc\u0002c");
            }
            case 6: {
                return sprzjh.spr_u2156__u201C_("w>A\u0005fhe");
            }
            case 7: {
                return sprcdh.spr_u2156__u201C_("rWDlc\u0001c");
            }
            case 8: {
                return sprzjh.spr_u2156__u201C_("w>A\u0005fhr");
            }
            case 9: {
                return sprcdh.spr_u2156__u201C_("rWDlc\u0000`");
            }
            case 10: {
                return sprzjh.spr_u2156__u201C_("w>A\u0005fif");
            }
            case 11: {
                return sprcdh.spr_u2156__u201C_("rWDlc\u0000w");
            }
        }
        return sprzjh.spr_u2156__u201C_("\u000fI1I5P4\u0007\nC<d5I<H(J;I9B\u0016B,B6\u0007,F6R?\t");
    }

    public static PdfConformanceLevel spr_u2546__u252F_(int value) {
        int a;
        PdfConformanceLevel[] a2 = PdfConformanceLevel.spr_u2551__u00AC_();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(new StringBuilder().insert(0, sprcdh.spr_u2156__u201C_("l\\\u0002[CEG\u0013V[K@\u0002EC_WV\u0002")).append(value).toString());
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public static PdfConformanceLevel spr_u322B__u20E1__u222F_(String pdfConformanceLevelName) {
        if (sprzjh.spr_u2156__u201C_("\u0014H4B").equals(pdfConformanceLevelName)) {
            return None;
        }
        if (sprcdh.spr_u2156__u201C_("cFU}\u0002\u0017").equals(pdfConformanceLevelName)) {
            return Pdf_15;
        }
        if (sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0016\u0005e").equals(pdfConformanceLevelName)) {
            return Pdf_A_1_B;
        }
        if (sprcdh.spr_u2156__u201C_("cFU}k}\u0002}r}\u0001\u0012\u0003\u0013").equals(pdfConformanceLevelName)) {
            return Pdf_X_1_A_2001;
        }
        if (sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0016\u0005f").equals(pdfConformanceLevelName)) {
            return Pdf_A_1_A;
        }
        if (sprcdh.spr_u2156__u201C_("rWDlcl\u0010l`").equals(pdfConformanceLevelName)) {
            return Pdf_A_2_B;
        }
        if (sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0015\u0005f").equals(pdfConformanceLevelName)) {
            return Pdf_A_2_A;
        }
        if (sprcdh.spr_u2156__u201C_("rWDlcl\u0010lw").equals(pdfConformanceLevelName)) {
            return Pdf_A_2_U;
        }
        if (sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0014\u0005e").equals(pdfConformanceLevelName)) {
            return Pdf_A_3_B;
        }
        if (sprcdh.spr_u2156__u201C_("rWDlcl\u0011lc").equals(pdfConformanceLevelName)) {
            return Pdf_A_3_A;
        }
        if (sprzjh.spr_u2156__u201C_("w>A\u0005f\u0005\u0014\u0005r").equals(pdfConformanceLevelName)) {
            return Pdf_A_3_U;
        }
        throw new IllegalArgumentException(sprcdh.spr_u2156__u201C_("w]I]MDL\u0013rWDpM]D\\P^C]AVnVTVN\u0013LROV\f"));
    }
}

