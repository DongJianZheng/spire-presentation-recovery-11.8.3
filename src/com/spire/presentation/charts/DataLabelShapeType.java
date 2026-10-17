/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfio
 *  com.spire.presentation.packages.sprmwd
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprfio;
import com.spire.presentation.packages.sprmwd;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class DataLabelShapeType
extends recovery.build.EnumBase<DataLabelShapeType> {
    public static final /* enum */ DataLabelShapeType LeftArrowCallout;
    public static final /* enum */ DataLabelShapeType RoundedRectangle;
    private String spr_u203C_;
    public static final /* enum */ DataLabelShapeType None;
    public static final /* enum */ DataLabelShapeType DownArrowCallout;
    public static final /* enum */ DataLabelShapeType AccentCallout1;
    public static final /* enum */ DataLabelShapeType Rectangle;
    public static final /* enum */ DataLabelShapeType OvalCallout;
    public static final /* enum */ DataLabelShapeType RightArrowCallout;
    public static final /* enum */ DataLabelShapeType LineCallout1;
    public static final /* enum */ DataLabelShapeType LineCallout2;
    public static final /* enum */ DataLabelShapeType RectangularCallout;
    public static final /* enum */ DataLabelShapeType Oval;
    public static final /* enum */ DataLabelShapeType UpArrowCallout;
    private static final /* synthetic */ DataLabelShapeType[] spr_u201D_;
    public static final /* enum */ DataLabelShapeType AccentCallout2;
    public static final /* enum */ DataLabelShapeType RoundedRectangularCallout;
    private int spr_u2031_;

    public String getName() {
        return this.spr_u203C_;
    }

    private DataLabelShapeType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static DataLabelShapeType[] values() {
        return (DataLabelShapeType[])spr_u201D_.clone();
    }

    public static DataLabelShapeType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(DataLabelShapeType.class, name);
    }

    static {
        None = new DataLabelShapeType(sprfio.spr_u2156__u201C_("BObE"), 0, sprmwd.spr_u2156__u201C_("M2m8"), 0);
        Rectangle = new DataLabelShapeType(sprfio.spr_u2156__u201C_("riCxAbG`E"), 1, sprmwd.spr_u2156__u201C_("\u000ff>w<m:o8"), 1);
        RoundedRectangle = new DataLabelShapeType(sprfio.spr_u2156__u201C_("^OyNhEhriCxAbG`E"), 2, sprmwd.spr_u2156__u201C_("Q2v3g8g\u000ff>w<m:o8"), 2);
        Oval = new DataLabelShapeType(sprfio.spr_u2156__u201C_("CVmL"), 3, sprmwd.spr_u2156__u201C_("L+b1"), 3);
        RightArrowCallout = new DataLabelShapeType(sprfio.spr_u2156__u201C_("reGdTMR~O{cmL`OyT"), 4, sprmwd.spr_u2156__u201C_("\u000fj:k)B/q2t\u001eb1o2v)"), 4);
        DownArrowCallout = new DataLabelShapeType(sprfio.spr_u2156__u201C_("HO{NMR~O{cmL`OyT"), 5, sprmwd.spr_u2156__u201C_("G2t3B/q2t\u001eb1o2v)"), 5);
        LeftArrowCallout = new DataLabelShapeType(sprfio.spr_u2156__u201C_("@EjTMR~O{cmL`OyT"), 6, sprmwd.spr_u2156__u201C_("O8e)B/q2t\u001eb1o2v)"), 6);
        UpArrowCallout = new DataLabelShapeType(sprfio.spr_u2156__u201C_("YPMR~O{cmL`OyT"), 7, sprmwd.spr_u2156__u201C_("V-B/q2t\u001eb1o2v)"), 7);
        RectangularCallout = new DataLabelShapeType(sprfio.spr_u2156__u201C_("^EoTmNkU`A~cmL`OyT"), 8, sprmwd.spr_u2156__u201C_("Q8`)b3d(o<q\u001eb1o2v)"), 8);
        RoundedRectangularCallout = new DataLabelShapeType(sprfio.spr_u2156__u201C_("rcUbDiD^EoTmNkU`A~cmL`OyT"), 9, sprmwd.spr_u2156__u201C_("\u000fl(m9f9Q8`)b3d(o<q\u001eb1o2v)"), 9);
        OvalCallout = new DataLabelShapeType(sprfio.spr_u2156__u201C_("ozA`cmL`OyT"), 10, sprmwd.spr_u2156__u201C_("\u0012u<o\u001eb1o2v)"), 10);
        LineCallout1 = new DataLabelShapeType(sprfio.spr_u2156__u201C_("@IbEOA`LcUx\u0011"), 11, sprmwd.spr_u2156__u201C_("O4m8@<o1l(wl"), 11);
        LineCallout2 = new DataLabelShapeType(sprfio.spr_u2156__u201C_("@IbEOA`LcUx\u0012"), 12, sprmwd.spr_u2156__u201C_("O4m8@<o1l(wo"), 12);
        AccentCallout1 = new DataLabelShapeType(sprfio.spr_u2156__u201C_("MCoEbTOA`LcUx\u0011"), 13, sprmwd.spr_u2156__u201C_("B>`8m)@<o1l(wl"), 13);
        AccentCallout2 = new DataLabelShapeType(sprfio.spr_u2156__u201C_("MCoEbTOA`LcUx\u0012"), 14, sprmwd.spr_u2156__u201C_("\u001c`>f3w\u001eb1o2v)1}"), 14);
        DataLabelShapeType[] dataLabelShapeTypeArray = new DataLabelShapeType[15];
        dataLabelShapeTypeArray[0] = None;
        dataLabelShapeTypeArray[1] = Rectangle;
        dataLabelShapeTypeArray[2] = RoundedRectangle;
        dataLabelShapeTypeArray[3] = Oval;
        dataLabelShapeTypeArray[4] = RightArrowCallout;
        dataLabelShapeTypeArray[5] = DownArrowCallout;
        dataLabelShapeTypeArray[6] = LeftArrowCallout;
        dataLabelShapeTypeArray[7] = UpArrowCallout;
        dataLabelShapeTypeArray[8] = RectangularCallout;
        dataLabelShapeTypeArray[9] = RoundedRectangularCallout;
        dataLabelShapeTypeArray[10] = OvalCallout;
        dataLabelShapeTypeArray[11] = LineCallout1;
        dataLabelShapeTypeArray[12] = LineCallout2;
        dataLabelShapeTypeArray[13] = AccentCallout1;
        dataLabelShapeTypeArray[14] = AccentCallout2;
        spr_u201D_ = dataLabelShapeTypeArray;
    }

    public int getValue() {
        return this.spr_u2031_;
    }
}

