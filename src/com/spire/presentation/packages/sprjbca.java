package com.spire.presentation.packages;

import com.spire.presentation.LineCapStyle;
import com.spire.presentation.LineDashStyleType;
import com.spire.presentation.LineEndLength;
import com.spire.presentation.LineEndType;
import com.spire.presentation.LineEndWidth;
import com.spire.presentation.LineJoinType;
import com.spire.presentation.RectangleAlignment;
import com.spire.presentation.TextLineStyle;
import com.spire.presentation.VerticalTextType;
import com.spire.presentation.charts.ChartBaseUnitType;
import com.spire.presentation.charts.ChartCrossesType;
import com.spire.presentation.charts.ChartDataLabelPosition;
import com.spire.presentation.charts.ChartDisplayUnitType;
import com.spire.presentation.charts.ChartLegendPositionType;
import com.spire.presentation.charts.ChartMarkerType;
import com.spire.presentation.charts.ChartShapeType;
import com.spire.presentation.charts.ChartType;
import com.spire.presentation.charts.TickLabelPositionType;
import com.spire.presentation.charts.TickMarkType;
import com.spire.presentation.charts.TrendlineSimpleType;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GradientShapeType;
import com.spire.presentation.drawing.GradientStyle;
import com.spire.presentation.drawing.PatternFillType;
import com.spire.presentation.drawing.PictureFillType;

// $VF: synthetic class
public class sprjbca {
   public static final int[] spr_u2042_;
   public static final int[] spr_u2030_;
   public static final int[] spr_uFE3C_;
   public static final int[] spr_u2023_;
   public static final int[] spr_u2013_;
   public static final int[] spr_uFEFF__u2014_;
   public static final int[] spr_u00AC_;
   public static final int[] spr_uFE3B_;
   public static final int[] spr_u203B_;
   public static final int[] spr_u00A7_;
   public static final int[] spr_u2046_;
   public static final int[] spr_u2122_;
   public static final int[] spr_u2021_;
   public static final int[] spr_u2022_;
   public static final int[] spr_u00AE_;
   public static final int[] spr_u00A9_;
   public static final int[] spr_u2019_;
   public static final int[] spr_u00B6_;
   public static final int[] spr_u201C_;
   public static final int[] spr_u2018_;
   public static final int[] spr_u2020_;
   public static final int[] spr_u2026_;
   public static final int[] spr_u203C_;
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[ChartDataLabelPosition.values().length];
      boolean flag = true;
      spr_u2021_ = aint;

      try {
         spr_u2021_[ChartDataLabelPosition.BEST_FIT.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror201) {
      }

      try {
         spr_u2021_[ChartDataLabelPosition.CENTER.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror200) {
      }

      try {
         spr_u2021_[ChartDataLabelPosition.INSIDE_END.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror199) {
      }

      try {
         spr_u2021_[ChartDataLabelPosition.INSIDE_BASE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror198) {
      }

      try {
         spr_u2021_[ChartDataLabelPosition.OUTSIDE_END.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror197) {
      }

      try {
         spr_u2021_[ChartDataLabelPosition.LEFT.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror196) {
      }

      try {
         spr_u2021_[ChartDataLabelPosition.RIGHT.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror195) {
      }

      try {
         spr_u2021_[ChartDataLabelPosition.TOP.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror194) {
      }

      try {
         spr_u2021_[ChartDataLabelPosition.BOTTOM.ordinal()] = 9;
      } catch (NoSuchFieldError nosuchfielderror193) {
      }

      aint = new int[VerticalTextType.values().length];
      flag = true;
      spr_u00A9_ = aint;

      try {
         spr_u00A9_[VerticalTextType.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror192) {
      }

      try {
         spr_u00A9_[VerticalTextType.HORIZONTAL.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror191) {
      }

      try {
         spr_u00A9_[VerticalTextType.VERTICAL.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror190) {
      }

      try {
         spr_u00A9_[VerticalTextType.VERTICAL_270.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror189) {
      }

      try {
         spr_u00A9_[VerticalTextType.WORD_ART_VERTICAL.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror188) {
      }

      try {
         spr_u00A9_[VerticalTextType.EAST_ASIAN_VERTICAL.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror187) {
      }

      try {
         spr_u00A9_[VerticalTextType.MONGOLIAN_VERTICAL.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror186) {
      }

      try {
         spr_u00A9_[VerticalTextType.WORD_ART_VERTICAL_RIGHT_TO_LEFT.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror185) {
      }

      aint = new int[ChartCrossesType.values().length];
      flag = true;
      spr_u2023_ = aint;

      try {
         spr_u2023_[ChartCrossesType.MAXIMUM.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror184) {
      }

      try {
         spr_u2023_[ChartCrossesType.AXIS_CROSSES_AT_ZERO.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror183) {
      }

      try {
         spr_u2023_[ChartCrossesType.CUSTOM.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror182) {
      }

      aint = new int[TickMarkType.values().length];
      flag = true;
      spr_u2030_ = aint;

      try {
         spr_u2030_[TickMarkType.TICK_MARK_CROSS.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror181) {
      }

      try {
         spr_u2030_[TickMarkType.TICK_MARK_INSIDE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror180) {
      }

      try {
         spr_u2030_[TickMarkType.TICK_MARK_NONE.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror179) {
      }

      try {
         spr_u2030_[TickMarkType.TICK_MARK_OUTSIDE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror178) {
      }

      aint = new int[TickLabelPositionType.values().length];
      flag = true;
      spr_u2026_ = aint;

      try {
         spr_u2026_[TickLabelPositionType.TICK_LABEL_POSITION_HIGH.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror177) {
      }

      try {
         spr_u2026_[TickLabelPositionType.TICK_LABEL_POSITION_LOW.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror176) {
      }

      try {
         spr_u2026_[TickLabelPositionType.TICK_LABEL_POSITION_NEXT_TO_AXIS.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror175) {
      }

      try {
         spr_u2026_[TickLabelPositionType.TICK_LABEL_POSITION_NONE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror174) {
      }

      aint = new int[ChartBaseUnitType.values().length];
      flag = true;
      spr_uFE3B_ = aint;

      try {
         spr_uFE3B_[ChartBaseUnitType.DAYS.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror173) {
      }

      try {
         spr_uFE3B_[ChartBaseUnitType.MONTHS.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror172) {
      }

      try {
         spr_uFE3B_[ChartBaseUnitType.YEARS.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror171) {
      }

      aint = new int[ChartDisplayUnitType.values().length];
      flag = true;
      spr_u2013_ = aint;

      try {
         spr_u2013_[ChartDisplayUnitType.BILLIONS.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror170) {
      }

      try {
         spr_u2013_[ChartDisplayUnitType.HUNDREDS.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror169) {
      }

      try {
         spr_u2013_[ChartDisplayUnitType.MILLIONS.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror168) {
      }

      try {
         spr_u2013_[ChartDisplayUnitType.THOUSANDS.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror167) {
      }

      try {
         spr_u2013_[ChartDisplayUnitType.TRILLIONS.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror166) {
      }

      try {
         spr_u2013_[ChartDisplayUnitType.PERCENTAGE.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror165) {
      }

      aint = new int[ChartMarkerType.values().length];
      flag = true;
      spr_u201C_ = aint;

      try {
         spr_u201C_[ChartMarkerType.CIRCLE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror164) {
      }

      try {
         spr_u201C_[ChartMarkerType.DASH.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror163) {
      }

      try {
         spr_u201C_[ChartMarkerType.DIAMOND.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror162) {
      }

      try {
         spr_u201C_[ChartMarkerType.DOT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror161) {
      }

      try {
         spr_u201C_[ChartMarkerType.NONE.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror160) {
      }

      try {
         spr_u201C_[ChartMarkerType.SQUARE.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror159) {
      }

      try {
         spr_u201C_[ChartMarkerType.TRIANGLE.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror158) {
      }

      try {
         spr_u201C_[ChartMarkerType.STAR.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror157) {
      }

      try {
         spr_u201C_[ChartMarkerType.X.ordinal()] = 9;
      } catch (NoSuchFieldError nosuchfielderror156) {
      }

      try {
         spr_u201C_[ChartMarkerType.UN_DEFINED.ordinal()] = 10;
      } catch (NoSuchFieldError nosuchfielderror155) {
      }

      try {
         spr_u201C_[ChartMarkerType.PICTURE.ordinal()] = 11;
      } catch (NoSuchFieldError nosuchfielderror154) {
      }

      aint = new int[TrendlineSimpleType.values().length];
      flag = true;
      spr_uFE3C_ = aint;

      try {
         spr_uFE3C_[TrendlineSimpleType.LINEAR.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror153) {
      }

      try {
         spr_uFE3C_[TrendlineSimpleType.EXPONENTIAL.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror152) {
      }

      try {
         spr_uFE3C_[TrendlineSimpleType.LOGARITHMIC.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror151) {
      }

      try {
         spr_uFE3C_[TrendlineSimpleType.MOVING_AVERAGE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror150) {
      }

      try {
         spr_uFE3C_[TrendlineSimpleType.POLYNOMIAL.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror149) {
      }

      try {
         spr_uFE3C_[TrendlineSimpleType.POWER.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror148) {
      }

      aint = new int[LineJoinType.values().length];
      flag = true;
      spr_u2019_ = aint;

      try {
         spr_u2019_[LineJoinType.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror147) {
      }

      try {
         spr_u2019_[LineJoinType.ROUND.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror146) {
      }

      try {
         spr_u2019_[LineJoinType.BEVEL.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror145) {
      }

      try {
         spr_u2019_[LineJoinType.MITER.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror144) {
      }

      aint = new int[TextLineStyle.values().length];
      flag = true;
      spr_u00A7_ = aint;

      try {
         spr_u00A7_[TextLineStyle.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror143) {
      }

      try {
         spr_u00A7_[TextLineStyle.SINGLE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror142) {
      }

      try {
         spr_u00A7_[TextLineStyle.THIN_THIN.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror141) {
      }

      try {
         spr_u00A7_[TextLineStyle.THIN_THICK.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror140) {
      }

      try {
         spr_u00A7_[TextLineStyle.THICK_THIN.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror139) {
      }

      try {
         spr_u00A7_[TextLineStyle.THICK_BETWEEN_THIN.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror138) {
      }

      aint = new int[LineDashStyleType.values().length];
      flag = true;
      spr_u2046_ = aint;

      try {
         spr_u2046_[LineDashStyleType.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror137) {
      }

      try {
         spr_u2046_[LineDashStyleType.SOLID.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror136) {
      }

      try {
         spr_u2046_[LineDashStyleType.DOT.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror135) {
      }

      try {
         spr_u2046_[LineDashStyleType.DASH.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror134) {
      }

      try {
         spr_u2046_[LineDashStyleType.LARGE_DASH.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror133) {
      }

      try {
         spr_u2046_[LineDashStyleType.DASH_DOT.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror132) {
      }

      try {
         spr_u2046_[LineDashStyleType.LARGE_DASH_DOT.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror131) {
      }

      try {
         spr_u2046_[LineDashStyleType.LARGE_DASH_DOT_DOT.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror130) {
      }

      try {
         spr_u2046_[LineDashStyleType.SYSTEM_DASH.ordinal()] = 9;
      } catch (NoSuchFieldError nosuchfielderror129) {
      }

      try {
         spr_u2046_[LineDashStyleType.SYSTEM_DOT.ordinal()] = 10;
      } catch (NoSuchFieldError nosuchfielderror128) {
      }

      try {
         spr_u2046_[LineDashStyleType.SYSTEM_DASH_DOT.ordinal()] = 11;
      } catch (NoSuchFieldError nosuchfielderror127) {
      }

      try {
         spr_u2046_[LineDashStyleType.SYSTEM_DASH_DOT_DOT.ordinal()] = 12;
      } catch (NoSuchFieldError nosuchfielderror126) {
      }

      try {
         spr_u2046_[LineDashStyleType.CUSTOM.ordinal()] = 13;
      } catch (NoSuchFieldError nosuchfielderror125) {
      }

      aint = new int[GradientStyle.values().length];
      flag = true;
      spr_u203C_ = aint;

      try {
         spr_u203C_[GradientStyle.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror124) {
      }

      try {
         spr_u203C_[GradientStyle.FROM_CORNER_1.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror123) {
      }

      try {
         spr_u203C_[GradientStyle.FROM_CORNER_2.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror122) {
      }

      try {
         spr_u203C_[GradientStyle.FROM_CORNER_3.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror121) {
      }

      try {
         spr_u203C_[GradientStyle.FROM_CORNER_4.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror120) {
      }

      try {
         spr_u203C_[GradientStyle.FROM_CENTER.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror119) {
      }

      aint = new int[PatternFillType.values().length];
      flag = true;
      spr_u2018_ = aint;

      try {
         spr_u2018_[PatternFillType.UN_DEFINED.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror118) {
      }

      try {
         spr_u2018_[PatternFillType.NONE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror117) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_05.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror116) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_10.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror115) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_20.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror114) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_25.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror113) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_30.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror112) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_40.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror111) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_50.ordinal()] = 9;
      } catch (NoSuchFieldError nosuchfielderror110) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_60.ordinal()] = 10;
      } catch (NoSuchFieldError nosuchfielderror109) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_70.ordinal()] = 11;
      } catch (NoSuchFieldError nosuchfielderror108) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_75.ordinal()] = 12;
      } catch (NoSuchFieldError nosuchfielderror107) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_80.ordinal()] = 13;
      } catch (NoSuchFieldError nosuchfielderror106) {
      }

      try {
         spr_u2018_[PatternFillType.PERCENT_90.ordinal()] = 14;
      } catch (NoSuchFieldError nosuchfielderror105) {
      }

      try {
         spr_u2018_[PatternFillType.DARK_HORIZONTAL.ordinal()] = 15;
      } catch (NoSuchFieldError nosuchfielderror104) {
      }

      try {
         spr_u2018_[PatternFillType.DARK_VERTICAL.ordinal()] = 16;
      } catch (NoSuchFieldError nosuchfielderror103) {
      }

      try {
         spr_u2018_[PatternFillType.DARK_DOWNWARD_DIAGONAL.ordinal()] = 17;
      } catch (NoSuchFieldError nosuchfielderror102) {
      }

      try {
         spr_u2018_[PatternFillType.DARK_UPWARD_DIAGONAL.ordinal()] = 18;
      } catch (NoSuchFieldError nosuchfielderror101) {
      }

      try {
         spr_u2018_[PatternFillType.SMALL_CHECKER_BOARD.ordinal()] = 19;
      } catch (NoSuchFieldError nosuchfielderror100) {
      }

      try {
         spr_u2018_[PatternFillType.TRELLIS.ordinal()] = 20;
      } catch (NoSuchFieldError nosuchfielderror99) {
      }

      try {
         spr_u2018_[PatternFillType.LIGHT_HORIZONTAL.ordinal()] = 21;
      } catch (NoSuchFieldError nosuchfielderror98) {
      }

      try {
         spr_u2018_[PatternFillType.LIGHT_VERTICAL.ordinal()] = 22;
      } catch (NoSuchFieldError nosuchfielderror97) {
      }

      try {
         spr_u2018_[PatternFillType.LIGHT_DOWNWARD_DIAGONAL.ordinal()] = 23;
      } catch (NoSuchFieldError nosuchfielderror96) {
      }

      try {
         spr_u2018_[PatternFillType.LIGHT_UPWARD_DIAGONAL.ordinal()] = 24;
      } catch (NoSuchFieldError nosuchfielderror95) {
      }

      try {
         spr_u2018_[PatternFillType.SMALL_GRID.ordinal()] = 25;
      } catch (NoSuchFieldError nosuchfielderror94) {
      }

      try {
         spr_u2018_[PatternFillType.DOTTED_DIAMOND.ordinal()] = 26;
      } catch (NoSuchFieldError nosuchfielderror93) {
      }

      try {
         spr_u2018_[PatternFillType.WIDE_DOWNWARD_DIAGONAL.ordinal()] = 27;
      } catch (NoSuchFieldError nosuchfielderror92) {
      }

      try {
         spr_u2018_[PatternFillType.WIDE_UPWARD_DIAGONAL.ordinal()] = 28;
      } catch (NoSuchFieldError nosuchfielderror91) {
      }

      try {
         spr_u2018_[PatternFillType.DASHED_UPWARD_DIAGONAL.ordinal()] = 29;
      } catch (NoSuchFieldError nosuchfielderror90) {
      }

      try {
         spr_u2018_[PatternFillType.DASHED_DOWNWARD_DIAGONAL.ordinal()] = 30;
      } catch (NoSuchFieldError nosuchfielderror89) {
      }

      try {
         spr_u2018_[PatternFillType.NARROW_VERTICAL.ordinal()] = 31;
      } catch (NoSuchFieldError nosuchfielderror88) {
      }

      try {
         spr_u2018_[PatternFillType.NARROW_HORIZONTAL.ordinal()] = 32;
      } catch (NoSuchFieldError nosuchfielderror87) {
      }

      try {
         spr_u2018_[PatternFillType.DASHED_VERTICAL.ordinal()] = 33;
      } catch (NoSuchFieldError nosuchfielderror86) {
      }

      try {
         spr_u2018_[PatternFillType.DASHED_HORIZONTAL.ordinal()] = 34;
      } catch (NoSuchFieldError nosuchfielderror85) {
      }

      try {
         spr_u2018_[PatternFillType.LARGE_CONFETTI.ordinal()] = 35;
      } catch (NoSuchFieldError nosuchfielderror84) {
      }

      try {
         spr_u2018_[PatternFillType.LARGE_GRID.ordinal()] = 36;
      } catch (NoSuchFieldError nosuchfielderror83) {
      }

      try {
         spr_u2018_[PatternFillType.HORIZONTAL_BRICK.ordinal()] = 37;
      } catch (NoSuchFieldError nosuchfielderror82) {
      }

      try {
         spr_u2018_[PatternFillType.LARGE_CHECKER_BOARD.ordinal()] = 38;
      } catch (NoSuchFieldError nosuchfielderror81) {
      }

      try {
         spr_u2018_[PatternFillType.SMALL_CONFETTI.ordinal()] = 39;
      } catch (NoSuchFieldError nosuchfielderror80) {
      }

      try {
         spr_u2018_[PatternFillType.ZIGZAG.ordinal()] = 40;
      } catch (NoSuchFieldError nosuchfielderror79) {
      }

      try {
         spr_u2018_[PatternFillType.SOLID_DIAMOND.ordinal()] = 41;
      } catch (NoSuchFieldError nosuchfielderror78) {
      }

      try {
         spr_u2018_[PatternFillType.DIAGONAL_BRICK.ordinal()] = 42;
      } catch (NoSuchFieldError nosuchfielderror77) {
      }

      try {
         spr_u2018_[PatternFillType.OUTLINED_DIAMOND.ordinal()] = 43;
      } catch (NoSuchFieldError nosuchfielderror76) {
      }

      try {
         spr_u2018_[PatternFillType.PLAID.ordinal()] = 44;
      } catch (NoSuchFieldError nosuchfielderror75) {
      }

      try {
         spr_u2018_[PatternFillType.SPHERE.ordinal()] = 45;
      } catch (NoSuchFieldError nosuchfielderror74) {
      }

      try {
         spr_u2018_[PatternFillType.WEAVE.ordinal()] = 46;
      } catch (NoSuchFieldError nosuchfielderror73) {
      }

      try {
         spr_u2018_[PatternFillType.DOTTED_GRID.ordinal()] = 47;
      } catch (NoSuchFieldError nosuchfielderror72) {
      }

      try {
         spr_u2018_[PatternFillType.DIVOT.ordinal()] = 48;
      } catch (NoSuchFieldError nosuchfielderror71) {
      }

      try {
         spr_u2018_[PatternFillType.SHINGLE.ordinal()] = 49;
      } catch (NoSuchFieldError nosuchfielderror70) {
      }

      try {
         spr_u2018_[PatternFillType.WAVE.ordinal()] = 50;
      } catch (NoSuchFieldError nosuchfielderror69) {
      }

      try {
         spr_u2018_[PatternFillType.HORIZONTAL.ordinal()] = 51;
      } catch (NoSuchFieldError nosuchfielderror68) {
      }

      try {
         spr_u2018_[PatternFillType.VERTICAL.ordinal()] = 52;
      } catch (NoSuchFieldError nosuchfielderror67) {
      }

      try {
         spr_u2018_[PatternFillType.CROSS.ordinal()] = 53;
      } catch (NoSuchFieldError nosuchfielderror66) {
      }

      try {
         spr_u2018_[PatternFillType.DOWNWARD_DIAGONAL.ordinal()] = 54;
      } catch (NoSuchFieldError nosuchfielderror65) {
      }

      try {
         spr_u2018_[PatternFillType.UPWARD_DIAGONAL.ordinal()] = 55;
      } catch (NoSuchFieldError nosuchfielderror64) {
      }

      try {
         spr_u2018_[PatternFillType.DIAGONAL_CROSS.ordinal()] = 56;
      } catch (NoSuchFieldError nosuchfielderror63) {
      }

      aint = new int[ChartLegendPositionType.values().length];
      flag = true;
      spr_u00AE_ = aint;

      try {
         spr_u00AE_[ChartLegendPositionType.BOTTOM.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror62) {
      }

      try {
         spr_u00AE_[ChartLegendPositionType.LEFT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror61) {
      }

      try {
         spr_u00AE_[ChartLegendPositionType.RIGHT.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror60) {
      }

      try {
         spr_u00AE_[ChartLegendPositionType.TOP.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror59) {
      }

      try {
         spr_u00AE_[ChartLegendPositionType.TOP_RIGHT.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror58) {
      }

      try {
         spr_u00AE_[ChartLegendPositionType.NONE.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror57) {
      }

      aint = new int[LineEndWidth.values().length];
      flag = true;
      spr_u2020_ = aint;

      try {
         spr_u2020_[LineEndWidth.MEDIUM.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror56) {
      }

      try {
         spr_u2020_[LineEndWidth.NARROW.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror55) {
      }

      try {
         spr_u2020_[LineEndWidth.WIDE.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror54) {
      }

      try {
         spr_u2020_[LineEndWidth.NONE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror53) {
      }

      aint = new int[LineEndLength.values().length];
      flag = true;
      spr_u2122_ = aint;

      try {
         spr_u2122_[LineEndLength.LONG.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror52) {
      }

      try {
         spr_u2122_[LineEndLength.MEDIUM.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror51) {
      }

      try {
         spr_u2122_[LineEndLength.SHORT.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror50) {
      }

      try {
         spr_u2122_[LineEndLength.NONE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror49) {
      }

      aint = new int[LineEndType.values().length];
      flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[LineEndType.OVAL.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror48) {
      }

      try {
         spr_u201D_[LineEndType.DIAMOND.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror47) {
      }

      try {
         spr_u201D_[LineEndType.STEALTH_ARROW.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror46) {
      }

      try {
         spr_u201D_[LineEndType.NO_END.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror45) {
      }

      try {
         spr_u201D_[LineEndType.NONE.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror44) {
      }

      try {
         spr_u201D_[LineEndType.TRIANGLE_ARROW_HEAD.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror43) {
      }

      try {
         spr_u201D_[LineEndType.UN_DEFINED.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror42) {
      }

      aint = new int[LineCapStyle.values().length];
      flag = true;
      spr_u2042_ = aint;

      try {
         spr_u2042_[LineCapStyle.FLAT.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror41) {
      }

      try {
         spr_u2042_[LineCapStyle.ROUND.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror40) {
      }

      try {
         spr_u2042_[LineCapStyle.SQUARE.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror39) {
      }

      try {
         spr_u2042_[LineCapStyle.NONE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror38) {
      }

      aint = new int[GradientShapeType.values().length];
      flag = true;
      spr_u203B_ = aint;

      try {
         spr_u203B_[GradientShapeType.LINEAR.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror37) {
      }

      try {
         spr_u203B_[GradientShapeType.RECTANGLE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror36) {
      }

      try {
         spr_u203B_[GradientShapeType.RADIAL.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror35) {
      }

      try {
         spr_u203B_[GradientShapeType.PATH.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror34) {
      }

      try {
         spr_u203B_[GradientShapeType.NONE.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror33) {
      }

      aint = new int[RectangleAlignment.values().length];
      flag = true;
      spr_u2022_ = aint;

      try {
         spr_u2022_[RectangleAlignment.BOTTOM.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror32) {
      }

      try {
         spr_u2022_[RectangleAlignment.BOTTOM_LEFT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror31) {
      }

      try {
         spr_u2022_[RectangleAlignment.BOTTOM_RIGHT.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror30) {
      }

      try {
         spr_u2022_[RectangleAlignment.CENTER.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror29) {
      }

      try {
         spr_u2022_[RectangleAlignment.LEFT.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror28) {
      }

      try {
         spr_u2022_[RectangleAlignment.NONE.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror27) {
      }

      try {
         spr_u2022_[RectangleAlignment.RIGHT.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror26) {
      }

      try {
         spr_u2022_[RectangleAlignment.TOP.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror25) {
      }

      try {
         spr_u2022_[RectangleAlignment.TOP_LEFT.ordinal()] = 9;
      } catch (NoSuchFieldError nosuchfielderror24) {
      }

      try {
         spr_u2022_[RectangleAlignment.TOP_RIGHT.ordinal()] = 10;
      } catch (NoSuchFieldError nosuchfielderror23) {
      }

      aint = new int[PictureFillType.values().length];
      flag = true;
      spr_u00B6_ = aint;

      try {
         spr_u00B6_[PictureFillType.STRETCH.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror22) {
      }

      try {
         spr_u00B6_[PictureFillType.TILE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror21) {
      }

      aint = new int[FillFormatType.values().length];
      flag = true;
      spr_u00AC_ = aint;

      try {
         spr_u00AC_[FillFormatType.SOLID.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror20) {
      }

      try {
         spr_u00AC_[FillFormatType.GRADIENT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror19) {
      }

      try {
         spr_u00AC_[FillFormatType.PATTERN.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror18) {
      }

      try {
         spr_u00AC_[FillFormatType.PICTURE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror17) {
      }

      try {
         spr_u00AC_[FillFormatType.UN_DEFINED.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror16) {
      }

      try {
         spr_u00AC_[FillFormatType.GROUP.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror15) {
      }

      try {
         spr_u00AC_[FillFormatType.NONE.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror14) {
      }

      aint = new int[ChartShapeType.values().length];
      flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[ChartShapeType.PYRAMID.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror13) {
      }

      try {
         spr_u2031_[ChartShapeType.BOX.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror12) {
      }

      try {
         spr_u2031_[ChartShapeType.CONE.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror11) {
      }

      try {
         spr_u2031_[ChartShapeType.CONE_TO_MAX.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror10) {
      }

      try {
         spr_u2031_[ChartShapeType.CYLINDER.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror9) {
      }

      try {
         spr_u2031_[ChartShapeType.PYRAMID_TO_MAXIMUM.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      aint = new int[ChartType.values().length];
      flag = true;
      spr_uFEFF__u2014_ = aint;

      try {
         spr_uFEFF__u2014_[ChartType.FUNNEL.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         spr_uFEFF__u2014_[ChartType.HISTOGRAM.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         spr_uFEFF__u2014_[ChartType.PARETO.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_uFEFF__u2014_[ChartType.WATER_FALL.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_uFEFF__u2014_[ChartType.TREE_MAP.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_uFEFF__u2014_[ChartType.SUN_BURST.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_uFEFF__u2014_[ChartType.BOX_AND_WHISKER.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_uFEFF__u2014_[ChartType.MAP.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
