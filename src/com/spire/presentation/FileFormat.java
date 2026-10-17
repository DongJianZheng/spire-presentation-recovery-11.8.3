package com.spire.presentation;

import recovery.build.EnumBase;
import com.spire.presentation.packages.sprfto;
import com.spire.presentation.packages.sprrrd;

/** JVM enum reconstructed with explicit name initialization; see tools/member-name-map.json. */
public final class FileFormat extends EnumBase<FileFormat> {
    public static final FileFormat TIFF;
    public static final FileFormat DPS;
    public static final FileFormat WMV;
    public static final FileFormat PPSX_2013;
    public static final FileFormat PPS;
    public static final FileFormat MP4;
    public static final FileFormat PDF;
    public static final FileFormat PPTX_2010;
    public static final FileFormat Markdown;
    public static final FileFormat PPTX_2016;
    public static final FileFormat POTX;
    public static final FileFormat PPT;
    private static final FileFormat[] spr_u2026_;
    public static final FileFormat PPSX_2007;
    public static final FileFormat DPT;
    public static final FileFormat PPTX_2013;
    public static final FileFormat OFD;
    private String spr_u203C_;
    public static final FileFormat PPSX_2016;
    public static final FileFormat PPTX_2007;
    public static final FileFormat spr_u201D_;
    public static final FileFormat PPSX_2019;
    public static final FileFormat ODP;
    private int spr_u2031_;
    public static final FileFormat PPTX_2019;
    public static final FileFormat PPSX_2010;
    public static final FileFormat AUTO;
    public static final FileFormat XPS;
    public static final FileFormat PPTM;
    public static final FileFormat HTML;

    static {
        AUTO = new FileFormat(sprfto.spr_u2156__u201C_("E\u0004P\u001e"), 0, sprrrd.spr_u2156__u201C_("\u0002?7%"), 0);
        PPT = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0005"), 1, sprrrd.spr_u2156__u201C_("\u001a\u0013\u001e"), 1);
        PPTX_2007 = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0005\\\u000e6a4f"), 2, sprrrd.spr_u2156__u201C_("\u001a3>;\u0015qzs}"), 2);
        PPTX_2010 = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0005\\\u000e6a5a"), 3, sprrrd.spr_u2156__u201C_("\u001a3>;\u0015qzrz"), 3);
        PPTX_2013 = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0005\\\u000e6a5b"), 4, sprrrd.spr_u2156__u201C_("\u001a3>;\u0015qzry"), 4);
        PPSX_2007 = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0002\\\u000e6a4f"), 5, sprrrd.spr_u2156__u201C_("\u001a39;\u0015qzs}"), 5);
        PPSX_2010 = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0002\\\u000e6a5a"), 6, sprrrd.spr_u2156__u201C_("\u001a39;\u0015qzrz"), 6);
        PPSX_2013 = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0002\\\u000e6a5b"), 7, sprrrd.spr_u2156__u201C_("\u001a39;\u0015qzry"), 7);
        PPS = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0002"), 8, sprrrd.spr_u2156__u201C_("\u001a\u0013\u0019"), 8);
        ODP = new FileFormat(sprfto.spr_u2156__u201C_("\u001e@\u0001"), 9, sprrrd.spr_u2156__u201C_("\u0005\u0007\u001a"), 9);
        HTML = new FileFormat(sprfto.spr_u2156__u201C_("L\u0005I\u001d"), 10, sprrrd.spr_u2156__u201C_("\u000b>.&"), 10);
        TIFF = new FileFormat(sprfto.spr_u2156__u201C_("P\u0018B\u0017"), 11, sprrrd.spr_u2156__u201C_("\u0017#%,"), 11);
        XPS = new FileFormat(sprfto.spr_u2156__u201C_("\tT\u0002"), 12, sprrrd.spr_u2156__u201C_("\u0012\u0013\u0019"), 12);
        PDF = new FileFormat(sprfto.spr_u2156__u201C_("\u0001@\u0017"), 13, sprrrd.spr_u2156__u201C_("\u001a\u0007\f"), 13);
        POTX = new FileFormat(sprfto.spr_u2156__u201C_("T\u001eP\t"), 14, sprrrd.spr_u2156__u201C_("\u0013\u0005\u0017\u0012"), 14);
        PPTX_2016 = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0005\\\u000e6a5g"), 15, sprrrd.spr_u2156__u201C_("\u001a3>;\u0015qzr|"), 15);
        PPTX_2019 = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0005\\\u000e6a5h"), 16, sprrrd.spr_u2156__u201C_("\u001a3>;\u0015qzrs"), 16);
        PPSX_2016 = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0002\\\u000e6a5g"), 17, sprrrd.spr_u2156__u201C_("\u001a39;\u0015qzr|"), 17);
        DPS = new FileFormat(sprfto.spr_u2156__u201C_("\u0015T\u0002"), 18, sprrrd.spr_u2156__u201C_("\u000e\u0013\u0019"), 18);
        DPT = new FileFormat(sprfto.spr_u2156__u201C_("\u0015T\u0005"), 19, sprrrd.spr_u2156__u201C_("\u000e\u0013\u001e"), 19);
        OFD = new FileFormat("OFD", 20, "OFD", 20);
        PPTM = new FileFormat(sprfto.spr_u2156__u201C_("T\u0001P\u001c"), 21, sprrrd.spr_u2156__u201C_("\u0013\u001a\u0017\u0007"), 21);
        spr_u201D_ = new FileFormat(sprfto.spr_u2156__u201C_("\u0002R\u0016"), 22, sprrrd.spr_u2156__u201C_("\u0019\u0015\r"), 22);
        PPSX_2019 = new FileFormat(sprfto.spr_u2156__u201C_("\u0001T\u0002\\\u000e6a5h"), 23, sprrrd.spr_u2156__u201C_("\u001a39;\u0015qzrs"), 23);
        Markdown = new FileFormat(sprfto.spr_u2156__u201C_("I0v:`>s?"), 24, sprrrd.spr_u2156__u201C_("\u000e+1!'%4$"), 24);
        MP4 = new FileFormat(sprfto.spr_u2156__u201C_("\u001cTe"), 25, sprrrd.spr_u2156__u201C_("'3~"), 25);
        WMV = new FileFormat(sprfto.spr_u2156__u201C_("\u0006I\u0007"), 26, sprrrd.spr_u2156__u201C_("=.<"), 26);
        spr_u2026_ = new FileFormat[]{AUTO, PPT, PPTX_2007, PPTX_2010, PPTX_2013, PPSX_2007, PPSX_2010, PPSX_2013, PPS, ODP, HTML, TIFF, XPS, PDF, POTX, PPTX_2016, PPTX_2019, PPSX_2016, DPS, DPT, OFD, PPTM, spr_u201D_, PPSX_2019, Markdown, MP4, WMV};
    }

    private FileFormat(String enumName, int ordinal, String spr_u203C_, int spr_u2031_) {
        super(enumName, ordinal);
        this.spr_u203C_ = spr_u203C_;
        this.spr_u2031_ = spr_u2031_;
    }

    public int getValue() { return this.spr_u2031_; }
    public String getName() { return this.spr_u203C_; }
    public static FileFormat[] values() { return spr_u2026_.clone(); }
    public static FileFormat valueOf(String name) { return EnumBase.valueOf(FileFormat.class, name); }
}
