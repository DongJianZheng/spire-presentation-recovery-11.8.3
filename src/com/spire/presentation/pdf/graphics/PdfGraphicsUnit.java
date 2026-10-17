/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprmpp
 *  com.spire.presentation.packages.sprrze
 */
package com.spire.presentation.pdf.graphics;

import com.spire.presentation.packages.sprmpp;
import com.spire.presentation.packages.sprrze;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PdfGraphicsUnit
extends recovery.build.EnumBase<PdfGraphicsUnit> {
    public static final /* enum */ PdfGraphicsUnit Pica;
    private int spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ PdfGraphicsUnit Centimeter;
    public static final /* enum */ PdfGraphicsUnit Millimeter;
    public static final /* enum */ PdfGraphicsUnit Inch;
    private static final /* synthetic */ PdfGraphicsUnit[] spr_u2031_;
    public static final /* enum */ PdfGraphicsUnit Document;
    public static final /* enum */ PdfGraphicsUnit Point;
    public static final /* enum */ PdfGraphicsUnit Pixel;

    public int getValue() {
        return this.spr_u203C_;
    }

    private PdfGraphicsUnit(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        Centimeter = new PdfGraphicsUnit(sprrze.spr_u2156__u201C_("uJX[_BS[S]"), 0, sprmpp.spr_u2156__u201C_("?'\u00126\u0015/\u00196\u00190"), 0);
        Pica = new PdfGraphicsUnit(sprrze.spr_u2156__u201C_("fFUN"), 1, sprmpp.spr_u2156__u201C_(",+\u001f#"), 1);
        Pixel = new PdfGraphicsUnit(sprrze.spr_u2156__u201C_("\u007f_WSC"), 2, sprmpp.spr_u2156__u201C_("\u0012\u0015:\u0019."), 2);
        Point = new PdfGraphicsUnit(sprrze.spr_u2156__u201C_("\u007fYFX["), 3, sprmpp.spr_u2156__u201C_("\u0012\u0013+\u00126"), 3);
        Inch = new PdfGraphicsUnit(sprrze.spr_u2156__u201C_("\u007fAUG"), 4, sprmpp.spr_u2156__u201C_("5,\u001f*"), 4);
        Document = new PdfGraphicsUnit(sprrze.spr_u2156__u201C_("r@UZ[JX["), 5, sprmpp.spr_u2156__u201C_("8-\u001f7\u0011'\u00126"), 5);
        Millimeter = new PdfGraphicsUnit(sprrze.spr_u2156__u201C_("{FZC_BS[S]"), 6, sprmpp.spr_u2156__u201C_("1+\u0010.\u0015/\u00196\u00190"), 6);
        PdfGraphicsUnit[] pdfGraphicsUnitArray = new PdfGraphicsUnit[7];
        pdfGraphicsUnitArray[0] = Centimeter;
        pdfGraphicsUnitArray[1] = Pica;
        pdfGraphicsUnitArray[2] = Pixel;
        pdfGraphicsUnitArray[3] = Point;
        pdfGraphicsUnitArray[4] = Inch;
        pdfGraphicsUnitArray[5] = Document;
        pdfGraphicsUnitArray[6] = Millimeter;
        spr_u2031_ = pdfGraphicsUnitArray;
    }

    public static PdfGraphicsUnit[] values() {
        return (PdfGraphicsUnit[])spr_u2031_.clone();
    }

    public static PdfGraphicsUnit valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PdfGraphicsUnit.class, name);
    }

    public String getName() {
        return this.spr_u201D_;
    }
}

