/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprfsz
 *  com.spire.presentation.packages.sprybo
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprfsz;
import com.spire.presentation.packages.sprybo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ChartType
extends recovery.build.EnumBase<ChartType> {
    public static final /* enum */ ChartType STOCK_HIGH_LOW_CLOSE;
    public static final /* enum */ ChartType COLUMN_STACKED;
    public static final /* enum */ ChartType PIE_OF_PIE;
    public static final /* enum */ ChartType PYRAMID_100_PERCENT_STACKED;
    public static final /* enum */ ChartType CYLINDER_CLUSTERED;
    public static final /* enum */ ChartType SCATTER_STRAIGHT_LINES_AND_MARKERS;
    public static final /* enum */ ChartType AREA_3_D_STACKED;
    public static final /* enum */ ChartType LINE_MARKERS_100_PERCENT_STACKED;
    public static final /* enum */ ChartType LINE_STACKED;
    public static final /* enum */ ChartType PYRAMID_STACKED;
    public static final /* enum */ ChartType RADAR_MARKERS;
    public static final /* enum */ ChartType SURFACE_3_D;
    public static final /* enum */ ChartType RADAR_FILLED;
    public static final /* enum */ ChartType STOCK_OPEN_HIGH_LOW_CASE;
    public static final /* enum */ ChartType CONE_STACKED_HORIZONTAL;
    public static final /* enum */ ChartType STOCK_VOLUME_OPEN_HIGH_LOW_CASE;
    public static final /* enum */ ChartType DOUGHNUT_EXPLODED;
    public static final /* enum */ ChartType COLUMN_CLUSTERED;
    public static final /* enum */ ChartType CONE_CLUSTERED;
    public static final /* enum */ ChartType DOUGHNUT;
    private static final /* synthetic */ ChartType[] spr_u203C_;
    public static final /* enum */ ChartType AREA_STACKED;
    public static final /* enum */ ChartType PYRAMID_STACKED_HORIZONTAL;
    public static final /* enum */ ChartType COLUMN_3_D_100_PERCENT_STACKED;
    public static final /* enum */ ChartType PYRAMID_CLUSTERED_HORIZONTAL;
    public static final /* enum */ ChartType HISTOGRAM;
    public static final /* enum */ ChartType BUBBLE_3_D;
    public static final /* enum */ ChartType CYLINDER_PERCENTS_STACKED_HORIZONTAL;
    public static final /* enum */ ChartType LINE;
    public static final /* enum */ ChartType LINE_100_PERCENT_STACKED;
    public static final /* enum */ ChartType SCATTER_SMOOTH_LINES;
    public static final /* enum */ ChartType PIE_BAR;
    public static final /* enum */ ChartType TREE_MAP;
    public static final /* enum */ ChartType MAP;
    public static final /* enum */ ChartType PIE_3_D;
    public static final /* enum */ ChartType BAR_CLUSTERED;
    public static final /* enum */ ChartType SCATTER_STRAIGHT_LINES;
    public static final /* enum */ ChartType CYLINDER_100_PERCENT_STACKED;
    public static final /* enum */ ChartType AREA_3_D;
    public static final /* enum */ ChartType RADAR;
    public static final /* enum */ ChartType PARETO;
    public static final /* enum */ ChartType FUNNEL;
    public static final /* enum */ ChartType COLUMN_3_D_CLUSTERED;
    public static final /* enum */ ChartType PYRAMID_PERCENTS_STACKED_HORIZONTAL;
    public static final /* enum */ ChartType WATER_FALL;
    public static final /* enum */ ChartType BAR_STACKED;
    public static final /* enum */ ChartType CYLINDER_STACKED_HORIZONTAL;
    public static final /* enum */ ChartType COLUMN_3_D_STACKED;
    public static final /* enum */ ChartType CYLINDER_STACKED;
    public static final /* enum */ ChartType PYRAMID_3_D_CLUSTERED;
    public static final /* enum */ ChartType COLUMN_100_PERCENT_STACKED;
    public static final /* enum */ ChartType STOCK_VOLUME_HIGH_LOW_CASE;
    public static final /* enum */ ChartType PIE_3_D_EXPLODED;
    public static final /* enum */ ChartType SURFACE_3_D_NO_COLOR;
    public static final /* enum */ ChartType BAR_3_D_CLUSTERED;
    public static final /* enum */ ChartType CONE_3_D_CLUSTERED;
    public static final /* enum */ ChartType CONTOUR;
    public static final /* enum */ ChartType CONE_100_PERCENT_STACKED;
    public static final /* enum */ ChartType CONE_STACKED;
    public static final /* enum */ ChartType AREA_100_PERCENT_STACKED;
    public static final /* enum */ ChartType BUBBLE;
    public static final /* enum */ ChartType AREA_3_D_100_PERCENT_STACKED;
    public static final /* enum */ ChartType CYLINDER_3_D_CLUSTERED;
    public static final /* enum */ ChartType BAR_3_D_STACKED;
    private int spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ ChartType PIE;
    public static final /* enum */ ChartType PYRAMID_CLUSTERED;
    public static final /* enum */ ChartType SCATTER_SMOOTH_LINES_AND_MARKERS;
    public static final /* enum */ ChartType BOX_AND_WHISKER;
    public static final /* enum */ ChartType BAR_3_D_100_PERCENT_STACKED;
    public static final /* enum */ ChartType CYLINDER_CLUSTERED_HORIZONTAL;
    public static final /* enum */ ChartType LINE_MARKERS;
    public static final /* enum */ ChartType CONTOUR_NO_COLOR;
    public static final /* enum */ ChartType PIE_EXPLODED;
    public static final /* enum */ ChartType LINE_MARKERS_STACKED;
    public static final /* enum */ ChartType CONE_CLUSTERED_HORIZONTAL;
    public static final /* enum */ ChartType BAR_100_PERCENT_STACKED;
    public static final /* enum */ ChartType CONE_PERCENTS_STACKED_HORIZONTAL;
    public static final /* enum */ ChartType AREA;
    public static final /* enum */ ChartType COLUMN_3_D;
    public static final /* enum */ ChartType SUN_BURST;
    public static final /* enum */ ChartType SCATTER_MARKERS;
    public static final /* enum */ ChartType LINE_3_D;

    public void spr_u224C__u252C_(int value) {
        this.spr_u201D_ = value;
    }

    static {
        COLUMN_CLUSTERED = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0011S\u0010H\u0002E\u0011S\u000eR\u0018T\u0018B"), 0, sprfsz.spr_u2156__u201C_("mVBLCWqzBL]MKKK]"), 0);
        COLUMN_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0011S\u0010H\u0002U\tG\u001eM\u0018B"), 1, sprfsz.spr_u2156__u201C_("mVBLCWqjZXMRK]"), 1);
        COLUMN_100_PERCENT_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0011S\u0010H\u00027m6\u0002V\u0018T\u001eC\u0013R\u0002U\tG\u001eM\u0018B"), 2, sprfsz.spr_u2156__u201C_("mVBLCWq\b\u001e\tqiKKM\\@MqjZXMRK]"), 2);
        COLUMN_3_D_CLUSTERED = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0011S\u0010H\u00025\u0002B\u0002E\u0011S\u000eR\u0018T\u0018B"), 3, sprfsz.spr_u2156__u201C_("mVBLCWq\nq}qzBL]MKKK]"), 3);
        COLUMN_3_D_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0011S\u0010H\u00025\u0002B\u0002U\tG\u001eM\u0018B"), 4, sprfsz.spr_u2156__u201C_("mVBLCWq\nq}qjZXMRK]"), 4);
        COLUMN_3_D_100_PERCENT_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0011S\u0010H\u00025\u0002B\u00027m6\u0002V\u0018T\u001eC\u0013R\u0002U\tG\u001eM\u0018B"), 5, sprfsz.spr_u2156__u201C_("mVBLCWq\nq}q\b\u001e\tqiKKM\\@MqjZXMRK]"), 5);
        COLUMN_3_D = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0011S\u0010H\u00025\u0002B"), 6, sprfsz.spr_u2156__u201C_("mVBLCWq\nq}"), 6);
        CYLINDER_CLUSTERED = new ChartType(sprybo.spr_u2156__u201C_("\u001e_\u0011O\u0013B\u0018T\u0002E\u0011S\u000eR\u0018T\u0018B"), 7, sprfsz.spr_u2156__u201C_("m@BP@]KKqzBL]MKKK]"), 7);
        CYLINDER_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001e_\u0011O\u0013B\u0018T\u0002U\tG\u001eM\u0018B"), 8, sprfsz.spr_u2156__u201C_("m@BP@]KKqjZXMRK]"), 8);
        CYLINDER_100_PERCENT_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001e_\u0011O\u0013B\u0018T\u00027m6\u0002V\u0018T\u001eC\u0013R\u0002U\tG\u001eM\u0018B"), 9, sprfsz.spr_u2156__u201C_("m@BP@]KKq\b\u001e\tqiKKM\\@MqjZXMRK]"), 9);
        CYLINDER_3_D_CLUSTERED = new ChartType(sprybo.spr_u2156__u201C_("\u001e_\u0011O\u0013B\u0018T\u00025\u0002B\u0002E\u0011S\u000eR\u0018T\u0018B"), 10, sprfsz.spr_u2156__u201C_("m@BP@]KKq\nq}qzBL]MKKK]"), 10);
        CONE_CLUSTERED = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0013C\u0002E\u0011S\u000eR\u0018T\u0018B"), 11, sprfsz.spr_u2156__u201C_("mV@\\qzBL]MKKK]"), 11);
        CONE_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0013C\u0002U\tG\u001eM\u0018B"), 12, sprfsz.spr_u2156__u201C_("mV@\\qjZXMRK]"), 12);
        CONE_100_PERCENT_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0013C\u00027m6\u0002V\u0018T\u001eC\u0013R\u0002U\tG\u001eM\u0018B"), 13, sprfsz.spr_u2156__u201C_("mV@\\q\b\u001e\tqiKKM\\@MqjZXMRK]"), 13);
        CONE_3_D_CLUSTERED = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0013C\u00025\u0002B\u0002E\u0011S\u000eR\u0018T\u0018B"), 14, sprfsz.spr_u2156__u201C_("mV@\\q\nq}qzBL]MKKK]"), 14);
        PYRAMID_CLUSTERED = new ChartType(sprybo.spr_u2156__u201C_("V\u0004T\u001cK\u0014B\u0002E\u0011S\u000eR\u0018T\u0018B"), 15, sprfsz.spr_u2156__u201C_("iWKOTG]qzBL]MKKK]"), 15);
        PYRAMID_STACKED = new ChartType(sprybo.spr_u2156__u201C_("V\u0004T\u001cK\u0014B\u0002U\tG\u001eM\u0018B"), 16, sprfsz.spr_u2156__u201C_("iWKOTG]qjZXMRK]"), 16);
        PYRAMID_100_PERCENT_STACKED = new ChartType(sprybo.spr_u2156__u201C_("V\u0004T\u001cK\u0014B\u00027m6\u0002V\u0018T\u001eC\u0013R\u0002U\tG\u001eM\u0018B"), 17, sprfsz.spr_u2156__u201C_("iWKOTG]q\b\u001e\tqiKKM\\@MqjZXMRK]"), 17);
        PYRAMID_3_D_CLUSTERED = new ChartType(sprybo.spr_u2156__u201C_("V\u0004T\u001cK\u0014B\u00025\u0002B\u0002E\u0011S\u000eR\u0018T\u0018B"), 18, sprfsz.spr_u2156__u201C_("iWKOTG]q\nq}qzBL]MKKK]"), 18);
        LINE = new ChartType(sprybo.spr_u2156__u201C_("\u0011O\u0013C"), 19, sprfsz.spr_u2156__u201C_("bP@\\"), 19);
        LINE_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u0011O\u0013C\u0002U\tG\u001eM\u0018B"), 20, sprfsz.spr_u2156__u201C_("bP@\\qjZXMRK]"), 20);
        LINE_100_PERCENT_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u0011O\u0013C\u00027m6\u0002V\u0018T\u001eC\u0013R\u0002U\tG\u001eM\u0018B"), 21, sprfsz.spr_u2156__u201C_("bP@\\q\b\u001e\tqiKKM\\@MqjZXMRK]"), 21);
        LINE_MARKERS = new ChartType(sprybo.spr_u2156__u201C_("\u0011O\u0013C\u0002K\u001cT\u0016C\u000fU"), 22, sprfsz.spr_u2156__u201C_("bP@\\qtOKE\\\\J"), 22);
        LINE_MARKERS_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u0011O\u0013C\u0002K\u001cT\u0016C\u000fU\u0002U\tG\u001eM\u0018B"), 23, sprfsz.spr_u2156__u201C_("bP@\\qtOKE\\\\JqjZXMRK]"), 23);
        LINE_MARKERS_100_PERCENT_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u0011O\u0013C\u0002K\u001cT\u0016C\u000fU\u00027m6\u0002V\u0018T\u001eC\u0013R\u0002U\tG\u001eM\u0018B"), 24, sprfsz.spr_u2156__u201C_("bP@\\qtOKE\\\\Jq\b\u001e\tqiKKM\\@MqjZXMRK]"), 24);
        LINE_3_D = new ChartType(sprybo.spr_u2156__u201C_("\u0011O\u0013C\u00025\u0002B"), 25, sprfsz.spr_u2156__u201C_("bP@\\q\nq}"), 25);
        PIE = new ChartType(sprybo.spr_u2156__u201C_("V\u0014C"), 26, sprfsz.spr_u2156__u201C_("iG\\"), 26);
        PIE_3_D = new ChartType(sprybo.spr_u2156__u201C_("V\u0014C\u00025\u0002B"), 27, sprfsz.spr_u2156__u201C_("iG\\q\nq}"), 27);
        PIE_OF_PIE = new ChartType(sprybo.spr_u2156__u201C_("\rO\u0018Y\u0012@\u0002V\u0014C"), 28, sprfsz.spr_u2156__u201C_("~PKfa_qiG\\"), 28);
        PIE_EXPLODED = new ChartType(sprybo.spr_u2156__u201C_("\rO\u0018Y\u0018^\rJ\u0012B\u0018B"), 29, sprfsz.spr_u2156__u201C_("~PKfkA^UA]K]"), 29);
        PIE_3_D_EXPLODED = new ChartType(sprybo.spr_u2156__u201C_("\rO\u0018YnY\u0019Y\u0018^\rJ\u0012B\u0018B"), 30, sprfsz.spr_u2156__u201C_("~PKf\u001dfjfkA^UA]K]"), 30);
        PIE_BAR = new ChartType(sprybo.spr_u2156__u201C_("V\u0014C\u0002D\u001cT"), 31, sprfsz.spr_u2156__u201C_("iG\\q{OK"), 31);
        BAR_100_PERCENT_STACKED = new ChartType(sprybo.spr_u2156__u201C_("D\u001cT\u00027m6\u0002V\u0018T\u001eC\u0013R\u0002U\tG\u001eM\u0018B"), 32, sprfsz.spr_u2156__u201C_("{OKq\b\u001e\tqiKKM\\@MqjZXMRK]"), 32);
        BAR_3_D_CLUSTERED = new ChartType(sprybo.spr_u2156__u201C_("D\u001cT\u00025\u0002B\u0002E\u0011S\u000eR\u0018T\u0018B"), 33, sprfsz.spr_u2156__u201C_("{OKq\nq}qzBL]MKKK]"), 33);
        BAR_CLUSTERED = new ChartType(sprybo.spr_u2156__u201C_("D\u001cT\u0002E\u0011S\u000eR\u0018T\u0018B"), 34, sprfsz.spr_u2156__u201C_("{OKqzBL]MKKK]"), 34);
        BAR_STACKED = new ChartType(sprybo.spr_u2156__u201C_("D\u001cT\u0002U\tG\u001eM\u0018B"), 35, sprfsz.spr_u2156__u201C_("{OKqjZXMRK]"), 35);
        BAR_3_D_STACKED = new ChartType(sprybo.spr_u2156__u201C_("D\u001cT\u00025\u0002B\u0002U\tG\u001eM\u0018B"), 36, sprfsz.spr_u2156__u201C_("{OKq\nq}qjZXMRK]"), 36);
        BAR_3_D_100_PERCENT_STACKED = new ChartType(sprybo.spr_u2156__u201C_("D\u001cT\u00025\u0002B\u00027m6\u0002V\u0018T\u001eC\u0013R\u0002U\tG\u001eM\u0018B"), 37, sprfsz.spr_u2156__u201C_("{OKq\nq}q\b\u001e\tqiKKM\\@MqjZXMRK]"), 37);
        CYLINDER_CLUSTERED_HORIZONTAL = new ChartType(sprybo.spr_u2156__u201C_("E\u0004J\u0014H\u0019C\u000fY\u001eJ\bU\tC\u000fC\u0019Y\u0015I\u000fO\u0007I\u0013R\u001cJ"), 38, sprfsz.spr_u2156__u201C_("zWUGWJ\\\\fmU[JZ\\\\\\JffV\\PTV@MOU"), 38);
        CYLINDER_STACKED_HORIZONTAL = new ChartType(sprybo.spr_u2156__u201C_("E\u0004J\u0014H\u0019C\u000fY\u000eR\u001cE\u0016C\u0019Y\u0015I\u000fO\u0007I\u0013R\u001cJ"), 39, sprfsz.spr_u2156__u201C_("zWUGWJ\\\\f}MOZE\\JffV\\PTV@MOU"), 39);
        CYLINDER_PERCENTS_STACKED_HORIZONTAL = new ChartType(sprybo.spr_u2156__u201C_("\u001e_\u0011O\u0013B\u0018T\u0002V\u0018T\u001eC\u0013R\u000eY\u000eR\u001cE\u0016C\u0019Y\u0015I\u000fO\u0007I\u0013R\u001cJ"), 40, sprfsz.spr_u2156__u201C_("m@BP@]KKqiKKM\\@M]f}MOZE\\JffV\\PTV@MOU"), 40);
        CONE_CLUSTERED_HORIZONTAL = new ChartType(sprybo.spr_u2156__u201C_("E\u0012H\u0018Y\u001eJ\bU\tC\u000fC\u0019Y\u0015I\u000fO\u0007I\u0013R\u001cJ"), 41, sprfsz.spr_u2156__u201C_("zAWKfmU[JZ\\\\\\JffV\\PTV@MOU"), 41);
        CONE_STACKED_HORIZONTAL = new ChartType(sprybo.spr_u2156__u201C_("E\u0012H\u0018Y\u000eR\u001cE\u0016C\u0019Y\u0015I\u000fO\u0007I\u0013R\u001cJ"), 42, sprfsz.spr_u2156__u201C_("zAWKf}MOZE\\JffV\\PTV@MOU"), 42);
        CONE_PERCENTS_STACKED_HORIZONTAL = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0013C\u0002V\u0018T\u001eC\u0013R\u000eY\u000eR\u001cE\u0016C\u0019Y\u0015I\u000fO\u0007I\u0013R\u001cJ"), 43, sprfsz.spr_u2156__u201C_("mV@\\qiKKM\\@M]f}MOZE\\JffV\\PTV@MOU"), 43);
        PYRAMID_CLUSTERED_HORIZONTAL = new ChartType(sprybo.spr_u2156__u201C_("\r_\u000fG\u0010O\u0019Y\u001eJ\bU\tC\u000fC\u0019Y\u0015I\u000fO\u0007I\u0013R\u001cJ"), 44, sprfsz.spr_u2156__u201C_("~@\\XCPJfmU[JZ\\\\\\JffV\\PTV@MOU"), 44);
        PYRAMID_STACKED_HORIZONTAL = new ChartType(sprybo.spr_u2156__u201C_("\r_\u000fG\u0010O\u0019Y\u000eR\u001cE\u0016C\u0019Y\u0015I\u000fO\u0007I\u0013R\u001cJ"), 45, sprfsz.spr_u2156__u201C_("~@\\XCPJf}MOZE\\JffV\\PTV@MOU"), 45);
        PYRAMID_PERCENTS_STACKED_HORIZONTAL = new ChartType(sprybo.spr_u2156__u201C_("V\u0004T\u001cK\u0014B\u0002V\u0018T\u001eC\u0013R\u000eY\u000eR\u001cE\u0016C\u0019Y\u0015I\u000fO\u0007I\u0013R\u001cJ"), 46, sprfsz.spr_u2156__u201C_("iWKOTG]qiKKM\\@M]f}MOZE\\JffV\\PTV@MOU"), 46);
        AREA = new ChartType(sprybo.spr_u2156__u201C_("\u001cT\u0018G"), 47, sprfsz.spr_u2156__u201C_("oKKX"), 47);
        AREA_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001cT\u0018G\u0002U\tG\u001eM\u0018B"), 48, sprfsz.spr_u2156__u201C_("oKKXqjZXMRK]"), 48);
        AREA_100_PERCENT_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001cT\u0018G\u00027m6\u0002V\u0018T\u001eC\u0013R\u0002U\tG\u001eM\u0018B"), 49, sprfsz.spr_u2156__u201C_("oKKXq\b\u001e\tqiKKM\\@MqjZXMRK]"), 49);
        AREA_3_D = new ChartType(sprybo.spr_u2156__u201C_("\u001cT\u0018G\u00025\u0002B"), 50, sprfsz.spr_u2156__u201C_("oKKXq\nq}"), 50);
        AREA_3_D_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001cT\u0018G\u00025\u0002B\u0002U\tG\u001eM\u0018B"), 51, sprfsz.spr_u2156__u201C_("oKKXq\nq}qjZXMRK]"), 51);
        AREA_3_D_100_PERCENT_STACKED = new ChartType(sprybo.spr_u2156__u201C_("\u001cT\u0018G\u00025\u0002B\u00027m6\u0002V\u0018T\u001eC\u0013R\u0002U\tG\u001eM\u0018B"), 52, sprfsz.spr_u2156__u201C_("oKKXq\nq}q\b\u001e\tqiKKM\\@MqjZXMRK]"), 52);
        SCATTER_MARKERS = new ChartType(sprybo.spr_u2156__u201C_("U\u001eG\tR\u0018T\u0002K\u001cT\u0016C\u000fU"), 53, sprfsz.spr_u2156__u201C_("jMXZMKKqtOKE\\\\J"), 53);
        SCATTER_SMOOTH_LINES_AND_MARKERS = new ChartType(sprybo.spr_u2156__u201C_("\u000eE\u001cR\tC\u000fY\u000eK\u0012I\tN\u0002J\u0014H\u0018U\u0002G\u0013B\u0002K\u001cT\u0016C\u000fU"), 54, sprfsz.spr_u2156__u201C_("}ZOMZ\\\\f}TAVZQquGWKJqx@]qtOKE\\\\J"), 54);
        SCATTER_SMOOTH_LINES = new ChartType(sprybo.spr_u2156__u201C_("\u000eE\u001cR\tC\u000fY\u000eK\u0012I\tN\u0002J\u0014H\u0018U"), 55, sprfsz.spr_u2156__u201C_("}ZOMZ\\\\f}TAVZQquGWKJ"), 55);
        SCATTER_STRAIGHT_LINES_AND_MARKERS = new ChartType(sprybo.spr_u2156__u201C_("\u000eE\u001cR\tC\u000fY\u000eR\u000fG\u0014A\u0015R\u0002J\u0014H\u0018U\u0002G\u0013B\u0002K\u001cT\u0016C\u000fU"), 56, sprfsz.spr_u2156__u201C_("}ZOMZ\\\\f}M\\XG^FMquGWKJqx@]qtOKE\\\\J"), 56);
        SCATTER_STRAIGHT_LINES = new ChartType(sprybo.spr_u2156__u201C_("\u000eE\u001cR\tC\u000fY\u000eR\u000fG\u0014A\u0015R\u0002J\u0014H\u0018U"), 57, sprfsz.spr_u2156__u201C_("}ZOMZ\\\\f}M\\XG^FMquGWKJ"), 57);
        STOCK_HIGH_LOW_CLOSE = new ChartType(sprybo.spr_u2156__u201C_("\u000eR\u0012E\u0016Y\u0015O\u001aN\u0002J\u0012Q\u0002E\u0011I\u000eC"), 58, sprfsz.spr_u2156__u201C_("}MAZEffPIQquANqzBV]\\"), 58);
        STOCK_OPEN_HIGH_LOW_CASE = new ChartType(sprybo.spr_u2156__u201C_("\u000eR\u0012E\u0016Y\u0012V\u0018H\u0002N\u0014A\u0015Y\u0011I\nY\u001eG\u000eC"), 59, sprfsz.spr_u2156__u201C_("}MAZEfaIKWqqG^FfbVYfmX]\\"), 59);
        STOCK_VOLUME_HIGH_LOW_CASE = new ChartType(sprybo.spr_u2156__u201C_("\u000eR\u0012E\u0016Y\u000bI\u0011S\u0010C\u0002N\u0014A\u0015Y\u0011I\nY\u001eG\u000eC"), 60, sprfsz.spr_u2156__u201C_("}MAZEfxVBLC\\qqG^FfbVYfmX]\\"), 60);
        STOCK_VOLUME_OPEN_HIGH_LOW_CASE = new ChartType(sprybo.spr_u2156__u201C_("U\tI\u001eM\u0002P\u0012J\bK\u0018Y\u0012V\u0018H\u0002N\u0014A\u0015Y\u0011I\nY\u001eG\u000eC"), 61, sprfsz.spr_u2156__u201C_("jZVMRqoAU[TKfaIKWqqG^FfbVYfmX]\\"), 61);
        SURFACE_3_D = new ChartType(sprybo.spr_u2156__u201C_("U\bT\u001bG\u001eC\u00025\u0002B"), 62, sprfsz.spr_u2156__u201C_("j[KHXM\\q\nq}"), 62);
        SURFACE_3_D_NO_COLOR = new ChartType(sprybo.spr_u2156__u201C_("\u000eS\u000f@\u001cE\u0018YnY\u0019Y\u0013I\u0002E\u0012J\u0012T"), 63, sprfsz.spr_u2156__u201C_("}L\\_OZKf\u001dfjf`VqzAUAK"), 63);
        CONTOUR = new ChartType(sprybo.spr_u2156__u201C_("E\u0012H\tI\bT"), 64, sprfsz.spr_u2156__u201C_("zAWZV[K"), 64);
        CONTOUR_NO_COLOR = new ChartType(sprybo.spr_u2156__u201C_("\u001eI\u0013R\u0012S\u000fY\u0013I\u0002E\u0012J\u0012T"), 65, sprfsz.spr_u2156__u201C_("mV@MAL\\f`VqzAUAK"), 65);
        DOUGHNUT = new ChartType(sprybo.spr_u2156__u201C_("\u0019I\bA\u0015H\bR"), 66, sprfsz.spr_u2156__u201C_("jV[^FW[M"), 66);
        DOUGHNUT_EXPLODED = new ChartType(sprybo.spr_u2156__u201C_("B\u0012S\u001aN\u0013S\tY\u0018^\rJ\u0012B\u0018B"), 67, sprfsz.spr_u2156__u201C_("}ALIQ@LZfkA^UA]K]"), 67);
        BUBBLE = new ChartType(sprybo.spr_u2156__u201C_("\u001fS\u001fD\u0011C"), 68, sprfsz.spr_u2156__u201C_("lLL[B\\"), 68);
        BUBBLE_3_D = new ChartType(sprybo.spr_u2156__u201C_("\u001fS\u001fD\u0011C\u00025\u0002B"), 69, sprfsz.spr_u2156__u201C_("lLL[B\\q\nq}"), 69);
        RADAR = new ChartType(sprybo.spr_u2156__u201C_("T\u001cB\u001cT"), 70, sprfsz.spr_u2156__u201C_("kO]OK"), 70);
        RADAR_MARKERS = new ChartType(sprybo.spr_u2156__u201C_("T\u001cB\u001cT\u0002K\u001cT\u0016C\u000fU"), 71, sprfsz.spr_u2156__u201C_("kO]OKqtOKE\\\\J"), 71);
        RADAR_FILLED = new ChartType(sprybo.spr_u2156__u201C_("\u000fG\u0019G\u000fY\u001bO\u0011J\u0018B"), 72, sprfsz.spr_u2156__u201C_("|XJX\\fhPBUK]"), 72);
        FUNNEL = new ChartType(sprybo.spr_u2156__u201C_("\u001bS\u0013H\u0018J"), 73, sprfsz.spr_u2156__u201C_("hL@WKU"), 73);
        WATER_FALL = new ChartType(sprybo.spr_u2156__u201C_("\nG\tC\u000fY\u001bG\u0011J"), 74, sprfsz.spr_u2156__u201C_("yXZ\\\\fhXBU"), 74);
        BOX_AND_WHISKER = new ChartType(sprybo.spr_u2156__u201C_("D\u0012^\u0002G\u0013B\u0002Q\u0015O\u000eM\u0018T"), 75, sprfsz.spr_u2156__u201C_("{AAqx@]qnFP]RKK"), 75);
        HISTOGRAM = new ChartType(sprybo.spr_u2156__u201C_("N\u0014U\tI\u001aT\u001cK"), 76, sprfsz.spr_u2156__u201C_("qGJZVIKOT"), 76);
        PARETO = new ChartType(sprybo.spr_u2156__u201C_("\rG\u000fC\tI"), 77, sprfsz.spr_u2156__u201C_("~X\\\\ZV"), 77);
        TREE_MAP = new ChartType(sprybo.spr_u2156__u201C_("\tT\u0018C\u0002K\u001cV"), 78, sprfsz.spr_u2156__u201C_("zKK\\qtOI"), 78);
        SUN_BURST = new ChartType(sprybo.spr_u2156__u201C_("U\bH\u0002D\bT\u000eR"), 79, sprfsz.spr_u2156__u201C_("}L@{[K]M"), 79);
        MAP = new ChartType(sprybo.spr_u2156__u201C_("K\u001cV"), 80, "Map", 80);
        ChartType[] chartTypeArray = new ChartType[81];
        chartTypeArray[0] = COLUMN_CLUSTERED;
        chartTypeArray[1] = COLUMN_STACKED;
        chartTypeArray[2] = COLUMN_100_PERCENT_STACKED;
        chartTypeArray[3] = COLUMN_3_D_CLUSTERED;
        chartTypeArray[4] = COLUMN_3_D_STACKED;
        chartTypeArray[5] = COLUMN_3_D_100_PERCENT_STACKED;
        chartTypeArray[6] = COLUMN_3_D;
        chartTypeArray[7] = CYLINDER_CLUSTERED;
        chartTypeArray[8] = CYLINDER_STACKED;
        chartTypeArray[9] = CYLINDER_100_PERCENT_STACKED;
        chartTypeArray[10] = CYLINDER_3_D_CLUSTERED;
        chartTypeArray[11] = CONE_CLUSTERED;
        chartTypeArray[12] = CONE_STACKED;
        chartTypeArray[13] = CONE_100_PERCENT_STACKED;
        chartTypeArray[14] = CONE_3_D_CLUSTERED;
        chartTypeArray[15] = PYRAMID_CLUSTERED;
        chartTypeArray[16] = PYRAMID_STACKED;
        chartTypeArray[17] = PYRAMID_100_PERCENT_STACKED;
        chartTypeArray[18] = PYRAMID_3_D_CLUSTERED;
        chartTypeArray[19] = LINE;
        chartTypeArray[20] = LINE_STACKED;
        chartTypeArray[21] = LINE_100_PERCENT_STACKED;
        chartTypeArray[22] = LINE_MARKERS;
        chartTypeArray[23] = LINE_MARKERS_STACKED;
        chartTypeArray[24] = LINE_MARKERS_100_PERCENT_STACKED;
        chartTypeArray[25] = LINE_3_D;
        chartTypeArray[26] = PIE;
        chartTypeArray[27] = PIE_3_D;
        chartTypeArray[28] = PIE_OF_PIE;
        chartTypeArray[29] = PIE_EXPLODED;
        chartTypeArray[30] = PIE_3_D_EXPLODED;
        chartTypeArray[31] = PIE_BAR;
        chartTypeArray[32] = BAR_100_PERCENT_STACKED;
        chartTypeArray[33] = BAR_3_D_CLUSTERED;
        chartTypeArray[34] = BAR_CLUSTERED;
        chartTypeArray[35] = BAR_STACKED;
        chartTypeArray[36] = BAR_3_D_STACKED;
        chartTypeArray[37] = BAR_3_D_100_PERCENT_STACKED;
        chartTypeArray[38] = CYLINDER_CLUSTERED_HORIZONTAL;
        chartTypeArray[39] = CYLINDER_STACKED_HORIZONTAL;
        chartTypeArray[40] = CYLINDER_PERCENTS_STACKED_HORIZONTAL;
        chartTypeArray[41] = CONE_CLUSTERED_HORIZONTAL;
        chartTypeArray[42] = CONE_STACKED_HORIZONTAL;
        chartTypeArray[43] = CONE_PERCENTS_STACKED_HORIZONTAL;
        chartTypeArray[44] = PYRAMID_CLUSTERED_HORIZONTAL;
        chartTypeArray[45] = PYRAMID_STACKED_HORIZONTAL;
        chartTypeArray[46] = PYRAMID_PERCENTS_STACKED_HORIZONTAL;
        chartTypeArray[47] = AREA;
        chartTypeArray[48] = AREA_STACKED;
        chartTypeArray[49] = AREA_100_PERCENT_STACKED;
        chartTypeArray[50] = AREA_3_D;
        chartTypeArray[51] = AREA_3_D_STACKED;
        chartTypeArray[52] = AREA_3_D_100_PERCENT_STACKED;
        chartTypeArray[53] = SCATTER_MARKERS;
        chartTypeArray[54] = SCATTER_SMOOTH_LINES_AND_MARKERS;
        chartTypeArray[55] = SCATTER_SMOOTH_LINES;
        chartTypeArray[56] = SCATTER_STRAIGHT_LINES_AND_MARKERS;
        chartTypeArray[57] = SCATTER_STRAIGHT_LINES;
        chartTypeArray[58] = STOCK_HIGH_LOW_CLOSE;
        chartTypeArray[59] = STOCK_OPEN_HIGH_LOW_CASE;
        chartTypeArray[60] = STOCK_VOLUME_HIGH_LOW_CASE;
        chartTypeArray[61] = STOCK_VOLUME_OPEN_HIGH_LOW_CASE;
        chartTypeArray[62] = SURFACE_3_D;
        chartTypeArray[63] = SURFACE_3_D_NO_COLOR;
        chartTypeArray[64] = CONTOUR;
        chartTypeArray[65] = CONTOUR_NO_COLOR;
        chartTypeArray[66] = DOUGHNUT;
        chartTypeArray[67] = DOUGHNUT_EXPLODED;
        chartTypeArray[68] = BUBBLE;
        chartTypeArray[69] = BUBBLE_3_D;
        chartTypeArray[70] = RADAR;
        chartTypeArray[71] = RADAR_MARKERS;
        chartTypeArray[72] = RADAR_FILLED;
        chartTypeArray[73] = FUNNEL;
        chartTypeArray[74] = WATER_FALL;
        chartTypeArray[75] = BOX_AND_WHISKER;
        chartTypeArray[76] = HISTOGRAM;
        chartTypeArray[77] = PARETO;
        chartTypeArray[78] = TREE_MAP;
        chartTypeArray[79] = SUN_BURST;
        chartTypeArray[80] = MAP;
        spr_u203C_ = chartTypeArray;
    }

    public static ChartType[] values() {
        return (ChartType[])spr_u203C_.clone();
    }

    public String getName() {
        return this.spr_u2031_;
    }

    private ChartType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public static ChartType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ChartType.class, name);
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static ChartType getChartTypeFromValue(int value) {
        int a;
        ChartType[] a2 = ChartType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprfsz.spr_u2156__u201C_("`V\u000eQOOK\u0019ZQGJ\u000eJWTLVBVI@z@^\\"));
    }

    public void spr_u2503__u00AC_(String name) {
        this.spr_u2031_ = name;
    }
}

