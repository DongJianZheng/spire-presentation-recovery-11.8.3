package com.spire.presentation;

import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GradientFillFormat;
import com.spire.presentation.drawing.LineFillFormat;
import com.spire.presentation.drawing.PatternFillFormat;
import com.spire.presentation.drawing.PenAlignmentType;
import com.spire.presentation.drawing.SchemeColor;
import com.spire.presentation.packages.spraqaa;
import com.spire.presentation.packages.sprcjz;
import com.spire.presentation.packages.sprdcca;
import com.spire.presentation.packages.spreiba;
import com.spire.presentation.packages.sprejba;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgoca;
import com.spire.presentation.packages.sprhdba;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprjhba;
import com.spire.presentation.packages.sprjjz;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprokz;
import com.spire.presentation.packages.spronca;
import com.spire.presentation.packages.sprotaa;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprqiba;
import com.spire.presentation.packages.sprqkba;
import com.spire.presentation.packages.sprszq;
import com.spire.presentation.packages.sprtoz;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvba;
import com.spire.presentation.packages.sprvoz;
import com.spire.presentation.packages.sprvqaa;
import com.spire.presentation.packages.sprvqz;
import com.spire.presentation.packages.sprxkz;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

public class TextLineFormat implements ISlideComponent, sprvba, IChartGridLine {
   private float[] spr_u2023_;
   private LineCapStyle spr_u2013_;
   private boolean spr_uFEFF__u2014_;
   private LineEndType spr_u00AC_;
   private static String[] spr_uFE3B_;
   private static String[] spr_u203B_;
   public double spr_u00A7_;
   private LineEndLength spr_u2046_;
   private LineEndWidth spr_u2122_;
   private PenAlignmentType spr_u2021_;
   private static sprvqz spr_u2022_;
   private LineFillFormat spr_u00AE_ ;
   private float spr_u00A9_;
   private LineEndType spr_u2019_;
   private ISlideComponent spr_u00B6_;
   private LineDashStyleType spr_u201C_;
   private TextLineStyle spr_u2018_;
   private static final sprusca spr_u2020_;
   private static String[] spr_u2026_;
   private LineEndLength spr_u203C_;
   private LineEndWidth spr_u201D_;
   private LineJoinType spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      if (sprhfr == null) {
         if (this.spr_u00AE_.getSolidFillColor().getSchemeColor() == SchemeColor.BACKGROUND_1 && !(this.spr_u00B6_ instanceof Cell)) {
            this.spr_u00AE_.setFillType(FillFormatType.UN_DEFINED);
         }
      } else {
         String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
         if (!(this.spr_u00B6_ instanceof Cell) || this.spr_u00AE_.spr_u2026_ == FillFormatType.UN_DEFINED) {
            this.spr_u00AE_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
         }

         sprhfr sprhfrx;
         TextLineFormat textlineformat1;
         if ((sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u203B_, s)) == null) {
            textlineformat1 = this;
            this.spr_u201C_ = LineDashStyleType.NONE;
         } else if ("prstDash".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u201C_ = LineDashStyleType.getLineDashStyleTypeFromValue(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2022_, "val", "", LineDashStyleType.NONE.getValue()));
            textlineformat1 = this;
         } else {
            this.spr_u201C_ = LineDashStyleType.CUSTOM;
            ArrayList arraylist = new ArrayList();

            for (Object item : sprhfrx) {
               sprkgr sprkgr = (sprkgr)item;
               if ("ds".equals(sprkgr.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  sprhfr sprhfrxx = (sprhfr)sprkgr;
                  sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, sprhfrxx.spr_u2511__u253B_/* $VF was: spr┑┻ */("d", "", 100.0F) / 100.0F);
                  sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, sprhfrxx.spr_u2511__u253B_/* $VF was: spr┑┻ */("sp", "", 100.0F) / 100.0F);
               }
            }

            Float[] afloat3 = new Float[0];
            boolean flag2 = true;
            Float[] afloat = (Float[])arraylist.toArray(afloat3);
            float[] afloat2 = new float[afloat.length];
            boolean flag1 = true;
            float[] afloat1 = afloat2;

            int i;
            for (int j = i = 0; j < afloat.length; j = i) {
               int k = i;
               float f = afloat[i];
               i++;
               afloat1[k] = f;
            }

            textlineformat1 = this;
            this.spr_u2023_ = afloat1;
         }

         textlineformat1.spr_u00A7_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("w", "", Double.NaN);
         switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("cap", "", null))) {
            case 0:

               this.spr_u2013_ = LineCapStyle.FLAT;
               break;
            case 1:
               this.spr_u2013_ = LineCapStyle.ROUND;
               break;
            case 2:
               this.spr_u2013_ = LineCapStyle.SQUARE;
               break;
            default:
               this.spr_u2013_ = LineCapStyle.NONE;
         }

         switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("cmpd", "", null))) {
            case 3:

               this.spr_u2018_ = TextLineStyle.SINGLE;
               break;
            case 4:
               this.spr_u2018_ = TextLineStyle.THIN_THIN;
               break;
            case 5:
               this.spr_u2018_ = TextLineStyle.THICK_THIN;
               break;
            case 6:
               this.spr_u2018_ = TextLineStyle.THIN_THICK;
               break;
            case 7:
               this.spr_u2018_ = TextLineStyle.THICK_BETWEEN_THIN;
               break;
            default:
               this.spr_u2018_ = TextLineStyle.NONE;
         }

         sprhfr alignParent;
         switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("algn", "", null))) {
            case 8:

               this.spr_u2021_ = PenAlignmentType.CENTER;
               alignParent = sprhfr;
               break;
            case 9:
               this.spr_u2021_ = PenAlignmentType.INSET;
               alignParent = sprhfr;
               break;
            default:
               this.spr_u2021_ = PenAlignmentType.NONE;
               alignParent = sprhfr;
         }

         sprhfr joinNode = alignParent.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_uFE3B_, s);
         this.spr_u00A9_ = Float.NaN;
         if (joinNode == null) {
            this.spr_u2031_ = LineJoinType.NONE;
         } else if ("round".equals(joinNode.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u2031_ = LineJoinType.ROUND;
         } else if ("bevel".equals(joinNode.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u2031_ = LineJoinType.BEVEL;
         } else if ("miter".equals(joinNode.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u2031_ = LineJoinType.MITER;
            this.spr_u00A9_ = joinNode.spr_u2511__u253B_/* $VF was: spr┑┻ */("lim", "", Float.NaN) / 100.0F;
         }

         LineEndType[] alineendtype2 = new LineEndType[1];
         boolean flag = true;
         alineendtype2[0] = this.spr_u2019_;
         LineEndType[] alineendtype1 = alineendtype2;
         LineEndWidth[] alineendwidth2 = new LineEndWidth[1];
         flag = true;
         alineendwidth2[0] = this.spr_u201D_;
         LineEndWidth[] alineendwidth1 = alineendwidth2;
         LineEndLength[] alineendlength2 = new LineEndLength[1];
         flag = true;
         alineendlength2[0] = this.spr_u2046_;
         LineEndLength[] alineendlength1 = alineendlength2;
         this.spr_u253F__u3027_/* $VF was: spr┿〧 */(sprhfr, "headEnd", alineendtype1, alineendwidth1, alineendlength1);
         this.spr_u2019_ = alineendtype1[0];
         this.spr_u201D_ = alineendwidth1[0];
         this.spr_u2046_ = alineendlength1[0];
         LineEndType[] alineendtype3 = new LineEndType[1];
         flag = true;
         alineendtype3[0] = this.spr_u00AC_;
         LineEndType[] alineendtype = alineendtype3;
         LineEndWidth[] alineendwidth3 = new LineEndWidth[1];
         flag = true;
         alineendwidth3[0] = this.spr_u2122_;
         LineEndWidth[] alineendwidth = alineendwidth3;
         LineEndLength[] alineendlength3 = new LineEndLength[1];
         flag = true;
         alineendlength3[0] = this.spr_u203C_;
         LineEndLength[] ax = alineendlength3;
         this.spr_u253F__u3027_/* $VF was: spr┿〧 */(sprhfr, "tailEnd", alineendtype, alineendwidth, ax);
         this.spr_u00AC_ = alineendtype[0];
         this.spr_u2122_ = alineendwidth[0];
         this.spr_u203C_ = alineendlength3[0];
      }
   }

   private void spr_u253F__u3027_(sprhfr source, String localName, LineEndType[] style, LineEndWidth[] width, LineEndLength[] length) {
      String namespace = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr node = source.spr_u2120__u253A_/* $VF was: spr℠┺ */(localName, namespace);
      if (node == null) {
         style[0] = LineEndType.UN_DEFINED;
         width[0] = LineEndWidth.NONE;
         length[0] = LineEndLength.NONE;
         return;
      }
      String value = node.spr_u258A__u253B_/* $VF was: spr▊┻ */("type", "", null);
      switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(value)) {
         case 10: style[0] = LineEndType.NONE; break;
         case 11: style[0] = LineEndType.TRIANGLE_ARROW_HEAD; break;
         case 12: style[0] = LineEndType.NO_END; break;
         case 13: style[0] = LineEndType.STEALTH_ARROW; break;
         case 14: style[0] = LineEndType.DIAMOND; break;
         case 15: style[0] = LineEndType.OVAL; break;
         default: style[0] = LineEndType.UN_DEFINED;
      }
      value = node.spr_u258A__u253B_/* $VF was: spr▊┻ */("w", "", null);
      switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(value)) {
         case 16: width[0] = LineEndWidth.MEDIUM; break;
         case 17: width[0] = LineEndWidth.NARROW; break;
         case 18: width[0] = LineEndWidth.WIDE; break;
         default: width[0] = LineEndWidth.NONE;
      }
      value = node.spr_u258A__u253B_/* $VF was: spr▊┻ */("len", "", null);
      switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(value)) {
         case 16: length[0] = LineEndLength.MEDIUM; break;
         case 17: length[0] = LineEndLength.SHORT; break;
         case 18: length[0] = LineEndLength.LONG; break;
         default: length[0] = LineEndLength.NONE;
      }
   }

   private void spr_u2555__u3027_(sprhfr target, String localName, LineEndType style, LineEndWidth width, LineEndLength length) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      if (style == LineEndType.UN_DEFINED) return;
      String namespace = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr node = target.spr_u25A1__u253B_/* $VF was: spr□┻ */(localName, namespace);
      String type;
      switch (style.getValue()) {
         case 0: type = "none"; break;
         case 1: type = "triangle"; break;
         case 5: type = "arrow"; break;
         case 2: type = "stealth"; break;
         case 3: type = "diamond"; break;
         case 4: type = "oval"; break;
         default: type = null;
      }
      node.spr_u250F__u253B_/* $VF was: spr┏┻ */("type", "", type);
      if (width != null && width != LineEndWidth.NONE) node.spr_u250F__u253B_/* $VF was: spr┏┻ */("w", "", spr_u2026_[width.getValue()]);
      if (length != null && length != LineEndLength.NONE) node.spr_u250F__u253B_/* $VF was: spr┏┻ */("len", "", spr_u2026_[length.getValue()]);
   }

   public float[] spr_u258B__u2539_/* $VF was: spr▋┹ */() {
      return this.spr_u2023_;
   }

   public void spr_u2554__u253A_/* $VF was: spr╔┺ */(ISlideComponent islidecomponent) {
      this.spr_u00B6_ = islidecomponent;
   }

   public void spr_u232D__u2520_/* $VF was: spr⌭┠ */(float[] afloat) {
      this.spr_u2023_ = afloat;
   }

   static {
      String[] astring2 = new String[3];
      boolean flag = true;
      astring2[0] = "round";
      astring2[1] = "bevel";
      astring2[2] = "miter";
      spr_uFE3B_ = astring2;
      astring2 = new String[3];
      flag = true;
      astring2[0] = "sm";
      astring2[1] = "med";
      astring2[2] = "lg";
      spr_u2026_ = astring2;
      astring2 = new String[2];
      flag = true;
      astring2[0] = "prstDash";
      astring2[1] = "custDash";
      spr_u203B_ = astring2;
      String[] astring = new String[11];
      boolean flag1 = true;
      astring[0] = "solid";
      astring[1] = "dot";
      astring[2] = "dash";
      astring[3] = "lgDash";
      astring[4] = "dashDot";
      astring[5] = "lgDashDot";
      astring[6] = "lgDashDotDot";
      astring[7] = "sysDash";
      astring[8] = "sysDot";
      astring[9] = "sysDashDot";
      astring[10] = "sysDashDotDot";
      spr_u2022_ = new sprvqz(astring);
      String[] astring1 = new String[19];
      flag1 = true;
      astring1[0] = "flat";
      astring1[1] = "rnd";
      astring1[2] = "sq";
      astring1[3] = "sng";
      astring1[4] = "dbl";
      astring1[5] = "thickThin";
      astring1[6] = "thinThick";
      astring1[7] = "tri";
      astring1[8] = "ctr";
      astring1[9] = "in";
      astring1[10] = "none";
      astring1[11] = "triangle";
      astring1[12] = "arrow";
      astring1[13] = "stealth";
      astring1[14] = "diamond";
      astring1[15] = "oval";
      astring1[16] = "med";
      astring1[17] = "sm";
      astring1[18] = "lg";
      spr_u2020_ = new sprusca(astring1);
   }

   @Override
   public GradientFillFormat getGradient() {
      return this.spr_u00AE_.getGradient();
   }

   @Override
   public PatternFillFormat getPattern() {
      return this.spr_u00AE_.getPattern();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u257E__u3027_/* $VF was: spr╾〧 */(sprokz sprokz, sprcjz sprcjz) {
      if (sprokz != null && sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2501__u2594_/* $VF was: spr━▔ */() != sprjjz.spr_u2020_) {
         if (!Double.isNaN(sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u215F__u252F_/* $VF was: spr⅟┯ */())) {
            this.setWidth(sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u215F__u252F_/* $VF was: spr⅟┯ */());
         }

         this.spr_u00AE_.getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2509__u2512_/* $VF was: spr┉┒ */());
         if (!"".equals(sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u25A8__u2594_/* $VF was: spr▨▔ */())) {
            sprtoz sprtoz = sprcjz.spr_u203C_.spr_u2546__u2592_/* $VF was: spr╆▒ */(sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u25A8__u2594_/* $VF was: spr▨▔ */());
            LineEndType[] alineendtype3 = new LineEndType[1];
            boolean flag2 = true;
            alineendtype3[0] = this.spr_u2019_;
            LineEndType[] alineendtype = alineendtype3;
            LineEndLength[] alineendlength2 = new LineEndLength[1];
            flag2 = true;
            alineendlength2[0] = this.spr_u2046_;
            LineEndLength[] alineendlength = alineendlength2;
            LineEndWidth[] alineendwidth2 = new LineEndWidth[1];
            flag2 = true;
            alineendwidth2[0] = this.spr_u201D_;
            LineEndWidth[] alineendwidth = alineendwidth2;
            sprxkz.spr_u257D__u2593_/* $VF was: spr╽▓ */(
               sprtoz.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */(),
               sprtoz.spr_u06E9__u2593_/* $VF was: spr۩▓ */(),
               sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u215F__u252F_/* $VF was: spr⅟┯ */(),
               sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u25A8__u2593_/* $VF was: spr▨▓ */(),
               alineendtype,
               alineendlength,
               alineendwidth
            );
            this.spr_u2019_ = alineendtype[0];
            this.spr_u2046_ = alineendlength[0];
            this.spr_u201D_ = alineendwidth2[0];
         }

         if (!"".equals(sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2447__u2594_/* $VF was: spr⑇▔ */())) {
            sprtoz sprtoz = sprcjz.spr_u203C_.spr_u2546__u2592_/* $VF was: spr╆▒ */(sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2447__u2594_/* $VF was: spr⑇▔ */());
            LineEndType[] alineendtype2 = new LineEndType[1];
            boolean flag = true;
            alineendtype2[0] = this.spr_u00AC_;
            LineEndType[] alineendtype1 = alineendtype2;
            LineEndLength[] alineendlength3 = new LineEndLength[1];
            flag = true;
            alineendlength3[0] = this.spr_u203C_;
            LineEndLength[] alineendlength1 = alineendlength3;
            LineEndWidth[] alineendwidth3 = new LineEndWidth[1];
            flag = true;
            alineendwidth3[0] = this.spr_u2122_;
            LineEndWidth[] alineendwidth1 = alineendwidth3;
            sprxkz.spr_u257D__u2593_/* $VF was: spr╽▓ */(
               sprtoz.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */(),
               sprtoz.spr_u06E9__u2593_/* $VF was: spr۩▓ */(),
               sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u215F__u252F_/* $VF was: spr⅟┯ */(),
               sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2546__u2594_/* $VF was: spr╆▔ */(),
               alineendtype1,
               alineendlength1,
               alineendwidth1
            );
            this.spr_u00AC_ = alineendtype1[0];
            this.spr_u203C_ = alineendlength1[0];
            this.spr_u2122_ = alineendwidth3[0];
         }

         switch (sprdcca.spr_u201C_[sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2501__u2594_/* $VF was: spr━▔ */().ordinal()]) {
            case 1:

               this.spr_u00AE_.setFillType(FillFormatType.SOLID);
               this.setDashStyle(LineDashStyleType.SOLID);
               return;
            case 2:
               this.spr_u00AE_.setFillType(FillFormatType.SOLID);
               this.setDashStyle(LineDashStyleType.CUSTOM);
               sprvoz sprvoz;
               if ((sprvoz = sprcjz.spr_u203C_.spr_u2247__u2592_/* $VF was: spr≇▒ */(sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2019__u2594_/* $VF was: spr’▔ */())) != null) {
                  double d3 = 0.0;
                  double d0 = 0.0;
                  double a;
                  if ((a = sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u215F__u252F_/* $VF was: spr⅟┯ */()) == 0.0) {
                     a = 1.0;
                  }

                  sprvoz sprvozx;
                  if (sprvoz.spr_u00B6_) {
                     d0 = a / 100.0 * sprvoz.spr_u215A__u2525_/* $VF was: spr⅚┥ */() / 6.0;
                     sprvozx = sprvoz;
                  } else {
                     sprvozx = sprvoz;
                     d0 = sprvoz.spr_u215A__u2525_/* $VF was: spr⅚┥ */() / a;
                  }

                  double d2;
                  if (sprvozx.spr_u2018_) {
                     d2 = a / 100.0 * sprvoz.spr_u2583__u2592_/* $VF was: spr▃▒ */() / 6.0;
                     sprvozx = sprvoz;
                  } else {
                     sprvozx = sprvoz;
                     d2 = sprvoz.spr_u2583__u2592_/* $VF was: spr▃▒ */() / a;
                  }

                  label63: {
                     if (sprvozx.spr_u25A5__u2592_/* $VF was: spr▥▒ */() > 0) {
                        if (sprvoz.spr_u201D_) {
                           d3 = a / 100.0 * sprvoz.spr_u254B__u2592_/* $VF was: spr╋▒ */() / 6.0;
                           sprvozx = sprvoz;
                           break label63;
                        }

                        d3 = sprvoz.spr_u254B__u2592_/* $VF was: spr╋▒ */() / a;
                     }

                     sprvozx = sprvoz;
                  }

                  float[] afloat1 = new float[(sprvozx.spr_u258E__u2592_/* $VF was: spr▎▒ */() + sprvoz.spr_u25A5__u2592_/* $VF was: spr▥▒ */()) * 2];
                  boolean flag1 = true;
                  float[] afloat = afloat1;

                  int ax;
                  for (byte b1 = (byte)(ax = 0); b1 < sprvoz.spr_u258E__u2592_/* $VF was: spr▎▒ */() * 2; b1 = (byte)(ax += 2)) {
                     afloat[ax] = (float)d2;
                     afloat[ax + 1] = (float)d0;
                  }

                  for (int i = ax = sprvoz.spr_u258E__u2592_/* $VF was: spr▎▒ */() * 2; i < afloat.length; i = ax += 2) {
                     afloat[ax] = (float)d3;
                     afloat[ax + 1] = (float)d0;
                  }

                  this.spr_u2023_ = afloat;
                  return;
               }
               break;
            case 3:
               this.spr_u00AE_.setFillType(FillFormatType.NONE);
               this.setDashStyle(LineDashStyleType.SOLID);
         }
      }
   }

   @Override
   public LineEndWidth getLineEndWidth() {
      return this.spr_u2122_;
   }

   @Override
   public void setWidth(double d0) {
      this.spr_u00A7_ = spraqaa.spr_u2327__u253B_/* $VF was: spr⌧┻ */(d0, 0.0, 4096.0);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public double getWidth() {
      if (!Double.isNaN(this.spr_u00A7_)) {
         return this.spr_u00A7_;
      }

      Shape a;
      if (this.spr_u00B6_ instanceof Shape && (a = (Shape)this.spr_u00B6_) instanceof sprenr) {
         switch (sprdcca.spr_u2026_[((sprenr)a).getShapeType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:

               return 0.75;
            default:
               return 2.0;
         }
      } else {
         return 0.75;
      }
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u00B6_ != null ? this.spr_u00B6_.getSlide() : null;
   }

   @Override
   public void setJoinStyle(LineJoinType linejointype) {
      this.spr_u2031_ = linejointype;
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof TextLineFormat ? this.equals((TextLineFormat)object) : false;
   }

   @Override
   public int hashCode() {
      return 33796;
   }

   @Override
   public void setFillType(FillFormatType fillformattype) {
      this.spr_u00AE_.setFillType(fillformattype);
   }

   @Override
   public void setAlignment(PenAlignmentType penalignmenttype) {
      this.spr_u2021_ = penalignmenttype;
   }

   public boolean equals(TextLineFormat textlineformat1) {
      return textlineformat1 == null
         ? false
         : this.spr_u00AE_.equals(textlineformat1.spr_u00AE_)
            && spraqaa.spr_u2521__u25A5_/* $VF was: spr┡▥ */(this.spr_u00A7_, textlineformat1.spr_u00A7_)
            && this.spr_u2021_ == textlineformat1.spr_u2021_
            && this.spr_u2018_ == textlineformat1.spr_u2018_
            && this.spr_u2031_ == textlineformat1.spr_u2031_
            && this.spr_u2013_ == textlineformat1.spr_u2013_
            && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u00A9_, textlineformat1.spr_u00A9_)
            && this.getLineBeginType() == textlineformat1.getLineBeginType()
            && this.getLineBeginLength() == textlineformat1.getLineBeginLength()
            && this.getLineBeginWidth() == textlineformat1.getLineBeginWidth()
            && this.getLineEndType() == textlineformat1.getLineEndType()
            && this.getLineEndLength() == textlineformat1.getLineEndLength()
            && this.getLineEndWidth() == textlineformat1.getLineEndWidth();
   }

   public void spr_u2557__u3028_/* $VF was: spr╗〨 */(boolean i) {
      this.spr_uFEFF__u2014_ = (boolean)i;
   }

   @Override
   public float getMiterLimit() {
      return this.spr_u00A9_;
   }

   @Override
   public LineEndType getLineBeginType() {
      return this.spr_u2019_;
   }

   @Override
   public ColorFormat getSolidFillColor() {
      return this.spr_u00AE_.getSolidFillColor();
   }

   @Override
   public LineEndWidth getLineBeginWidth() {
      return this.spr_u201D_;
   }

   public void spr_u253B__u3028_/* $VF was: spr┻〨 */(sprszq sprszq) {
      this.spr_u00AE_.spr_u25D0__u2539_/* $VF was: spr◐┹ */(sprszq.spr_u2594__u2026_/* $VF was: spr▔… */());
      this.spr_u201C_ = sprszq.spr_u252E__u00A7_/* $VF was: spr┮§ */();
      this.spr_u00A7_ = sprszq.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      this.spr_u2013_ = sprszq.spr_u2242__u253A_/* $VF was: spr≂┺ */();
      this.spr_u2018_ = sprszq.spr_u2156__u00AE_/* $VF was: spr⅖® */();
      this.spr_u2021_ = sprszq.spr_u2526__u00AC_/* $VF was: spr┦¬ */();
      this.spr_u2031_ = sprszq.spr_u224C__u253A_/* $VF was: spr≌┺ */();
      this.spr_u00A9_ = sprszq.spr_u215B__u250B_/* $VF was: spr⅛┋ */();
      this.setLineBeginType(sprszq.spr_u2524__u2539_/* $VF was: spr┤┹ */());
      this.setLineEndType(sprszq.spr_u2510__u2539_/* $VF was: spr┐┹ */());
      this.setLineBeginWidth(sprszq.spr_u215C__u2539_/* $VF was: spr⅜┹ */());
      this.setLineEndWidth(sprszq.spr_u251E__u253A_/* $VF was: spr┞┺ */());
      this.setLineBeginLength(sprszq.spr_u2507__u2539_/* $VF was: spr┇┹ */());
      this.setLineEndLength(sprszq.spr_u253A__u253A_/* $VF was: spr┺┺ */());
   }

   private Object spr_u2154__u3027_(sprvqaa options, sprvqaa masterOptions, int key) {
      Object value = options != null ? options.spr_u25A5__u251F_().spr_u2447__u00A9_(key) : null;
      if (value == null && masterOptions != null) {
         return masterOptions.spr_u25A5__u251F_().spr_u2447__u00A9_(key);
      }
      return value;
   }

   public FillFormatType getFillType() {
      return this.spr_u00AE_.getFillType();
   }

   @Override
   public void setCapStyle(LineCapStyle linecapstyle) {
      this.spr_u2013_ = linecapstyle;
   }

   @Override
   public LineCapStyle getCapStyle() {
      return this.spr_u2013_;
   }

   public float[] spr_u2500__u250F_/* $VF was: spr─┏ */() {
      return this.spr_u2023_;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u00B6_ != null ? this.spr_u00B6_.getPresentation() : null;
   }

   @Override
   public LineDashStyleType getDashStyle() {
      return this.spr_u201C_;
   }

   @Override
   public TextLineStyle getStyle() {
      return this.spr_u2018_;
   }

   @Override
   public LineEndLength getLineEndLength() {
      return this.spr_u203C_;
   }

   

   @Override
   public void setRotateWithShape(TriState tristate) {
      this.spr_u00AE_.setRotateWithShape(tristate);
   }

   @Override
   public LineFillFormat getFillFormat() {
      return this.spr_u00AE_;
   }

   @Override
   public void setLineBeginType(LineEndType lineendtype) {
      this.spr_u2019_ = lineendtype;
   }

   @Override
   public PenAlignmentType getAlignment() {
      return this.spr_u2021_;
   }

   @Override
   public LineEndType getLineEndType() {
      return this.spr_u00AC_;
   }

   @Override
   public void setLineEndWidth(LineEndWidth lineendwidth) {
      this.spr_u2122_ = lineendwidth;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfr sprhfr, String s) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (sprhfr != null) {
         String s1 = "http://schemas.openxmlformats.org/drawingml/2006/main";
         if (this.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
            sprhfr sprhfrx = null;

            TextLineFormat textlineformat1;
            label212: {
               label204: {
                  try {
                     sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
                  } catch (IllegalAccessException illegalaccessexception6) {
                     textlineformat1 = this;
                     illegalaccessexception6.printStackTrace();
                     break label204;
                  } catch (InvocationTargetException invocationtargetexception6) {
                     textlineformat1 = this;
                     invocationtargetexception6.printStackTrace();
                     break label204;
                  } catch (InstantiationException instantiationexception6) {
                     instantiationexception6.printStackTrace();

                     textlineformat1 = this;
                     break label204;
                  }

                  textlineformat1 = this;
               }

               try {
                  textlineformat1.spr_u00AE_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
               } catch (IllegalAccessException illegalaccessexception4) {
                  textlineformat1 = this;
                  illegalaccessexception4.printStackTrace();
                  break label212;
               } catch (InvocationTargetException invocationtargetexception4) {
                  textlineformat1 = this;
                  invocationtargetexception4.printStackTrace();
                  break label212;
               } catch (InstantiationException instantiationexception4) {
                  textlineformat1 = this;
                  instantiationexception4.printStackTrace();
                  break label212;
               }

               textlineformat1 = this;
            }

            label194: {
               if (textlineformat1.spr_u201C_ != LineDashStyleType.NONE) {
                  if (this.spr_u201C_ != LineDashStyleType.CUSTOM) {
                     sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("prstDash", s1)
                        .spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2022_, "val", "", this.spr_u201C_.getValue(), LineDashStyleType.NONE.getValue());
                     break label194;
                  }

                  sprhfr dashNode = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("custDash", s1);
                  if (this.spr_u2023_ != null && this.spr_u2023_.length > 0) {
                     if ((this.spr_u2023_.length & 1) == 1) {
                        for (int index = 0; index < this.spr_u2023_.length * 2; index += 2) {
                           sprhfr dashEntry = dashNode.spr_u25A1__u253B_/* $VF was: spr□┻ */("ds", s1);
                           dashEntry.spr_u258D__u253A_/* $VF was: spr▍┺ */("d", "", this.spr_u2023_[index % this.spr_u2023_.length] * 100.0F);
                           dashEntry.spr_u258D__u253A_/* $VF was: spr▍┺ */("sp", "", this.spr_u2023_[(index + 1) % this.spr_u2023_.length] * 100.0F);
                        }
                     } else {
                        for (int index = 0; index < this.spr_u2023_.length; index += 2) {
                           sprhfr dashEntry = dashNode.spr_u25A1__u253B_/* $VF was: spr□┻ */("ds", s1);
                           dashEntry.spr_u258D__u253A_/* $VF was: spr▍┺ */("d", "", this.spr_u2023_[index] * 100.0F);
                           dashEntry.spr_u258D__u253A_/* $VF was: spr▍┺ */("sp", "", this.spr_u2023_[index + 1] * 100.0F);
                        }
                     }
                  }
               }

            }

            sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("w", "", this.spr_u00A7_, Double.NaN);
            String s2 = null;
            switch (sprdcca.spr_u201D_[this.spr_u2013_.ordinal()]) {
               case 1:

                  s2 = "flat";
                  break;
               case 2:
                  s2 = "rnd";
                  break;
               case 3:
                  s2 = "sq";
               default:
            }

            sprhfrx.spr_u250F__u253B_/* $VF was: spr┏┻ */("cap", "", s2);
            switch (sprdcca.spr_u2018_[this.spr_u2018_.ordinal()]) {
               case 1:

                  s2 = "thickThin";
                  break;
               case 2:
                  s2 = "thinThick";
                  break;
               case 3:
               default:
                  s2 = null;
                  break;
               case 4:
                  s2 = "sng";
                  break;
               case 5:
                  s2 = "dbl";
                  break;
               case 6:
                  s2 = "tri";
            }

            sprhfrx.spr_u250F__u253B_/* $VF was: spr┏┻ */("cmpd", "", s2);
            switch (sprdcca.spr_u2020_[this.spr_u2021_.ordinal()]) {
               case 1:

                  s2 = "ctr";
                  break;
               case 2:
                  s2 = "in";
                  break;
               default:
                  s2 = null;
            }

            sprhfrx.spr_u250F__u253B_/* $VF was: spr┏┻ */("algn", "", s2);
            String s3 = null;
            if (this.spr_u2031_ != null) {
               String s4;
               switch (sprdcca.spr_u203C_[this.spr_u2031_.ordinal()]) {
                  case 2:
                     s4 = "round";


                     s3 = "round";
                     break;
                  case 3:
                     s4 = s3 = "bevel";
                     break;
                  case 4:
                     s3 = "miter";
                  case 1:
                  default:
                     s4 = s3;
               }

               if (s4 != null) {
                  sprhfr joinNode = null;

                  label127: {
                     try {
                        joinNode = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */(s3, s1);
                     } catch (IllegalAccessException illegalaccessexception) {
                        textlineformat1 = this;
                        illegalaccessexception.printStackTrace();
                        break label127;
                     } catch (InvocationTargetException invocationtargetexception) {
                        textlineformat1 = this;
                        invocationtargetexception.printStackTrace();
                        break label127;
                     } catch (InstantiationException instantiationexception) {
                        textlineformat1 = this;
                        instantiationexception.printStackTrace();
                        break label127;
                     }

                     textlineformat1 = this;
                  }

                  if (textlineformat1.spr_u2031_ == LineJoinType.MITER) {
                     sprhfrx.spr_u2013__u253C_/* $VF was: spr–┼ */("lim", "", this.spr_u00A9_ * 100.0F, Float.NaN);
                  }
               }

               this.spr_u2555__u3027_/* $VF was: spr╕〧 */(sprhfrx, "headEnd", this.getLineBeginType(), this.getLineBeginWidth(), this.getLineBeginLength());
               this.spr_u2555__u3027_/* $VF was: spr╕〧 */(sprhfrx, "tailEnd", this.getLineEndType(), this.getLineEndWidth(), this.getLineEndLength());
            }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2592__u3028_/* $VF was: spr▒〨 */(sprksaa sprksaa, sprgoca sprgoca, boolean i, LineJoinType linejointype, boolean j) {
      sprvqaa sprvqaa = sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */();
      sprksaa sprksaax = null;
      sprotaa sprotaa = sprvqaa != null
         ? spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvqaa.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(769), sprotaa.class)
         : null;
      if (sprotaa != null) {
         sprksaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgoca.spr_u00B6_.spr_u2021_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprotaa.spr_u2540_/* $VF was: spr╀ */()), sprksaa.class);
      }

      sprvqaa sprvqaax = sprksaax != null ? sprksaax.spr_u215E__u25A4_/* $VF was: spr⅞▤ */() : null;
      sprotaa sprotaax = sprvqaa != null
         ? spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvqaa.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(511), sprotaa.class)
         : null;
      int k = 0;
      TextLineFormat textlineformat1;
      if (sprotaax != null) {
         long a = sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 65535L;
         sprotaa ax;
         if (sprksaax != null
            && (
                  ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                     sprksaax.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(511), sprotaa.class
                  )
               )
               != null) {
            long axx = (sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) >> 16;
            a = (ax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & ~(axx & 4294967295L) | sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & axx & 4294967295L)
               & 65535L;
         }

         this.spr_u00AE_.setFillType((a & 4294967295L & 8L) != 0L ? FillFormatType.SOLID : FillFormatType.NONE);
         this.setAlignment((a & 4294967295L & 64L) != 0L ? PenAlignmentType.INSET : PenAlignmentType.CENTER);
         textlineformat1 = this;
      } else {
         k |= 1;
         this.spr_u00AE_.setFillType(i ? FillFormatType.SOLID : FillFormatType.NONE);
         textlineformat1 = this;
      }

      if (textlineformat1.spr_u00AE_.getFillType() != FillFormatType.NONE) {
         label153: {
            try {
               this.spr_u00AE_.getSolidFillColor().spr_u2476__u2557_/* $VF was: spr⑶╗ */(sprksaa, sprksaax, 448, 449, 0L);
            } catch (Exception exception) {
               textlineformat1 = this;
               exception.printStackTrace();
               break label153;
            }

            textlineformat1 = this;
         }

         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(textlineformat1.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 459), sprotaa.class);
         this.spr_u00A7_ = sprotaax != null ? (sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) / 12700.0 : 0.75;
         k = sprotaax != null ? k : k | 2;
         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 460), sprotaa.class);
         this.spr_u00A9_ = sprotaax != null ? (float)(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) / 65536.0F : 8.0F;
         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 461), sprotaa.class);
         this.spr_u2018_ = sprotaax != null
            ? spronca.spr_u2247__u2155_/* $VF was: spr≇⅕ */(sprqkba.spr_u2538__u2593_/* $VF was: spr┸▓ */(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L))
            : TextLineStyle.SINGLE;
         k = sprotaax != null ? k : k | 4;
         if (k == 7) {
            this.spr_u00AE_.setFillType(FillFormatType.NONE);
            this.spr_u00A7_ = 0.0;
            this.spr_u2018_ = TextLineStyle.NONE;
         }

         label148: {
            if (j) {
               switch (sprdcca.spr_u2018_[this.spr_u2018_.ordinal()]) {
                  case 1:
                     textlineformat1 = this;


                     this.spr_u2018_ = TextLineStyle.THIN_THICK;
                     break label148;
                  case 2:
                     this.spr_u2018_ = TextLineStyle.THICK_THIN;
               }
            }

            textlineformat1 = this;
         }

         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(textlineformat1.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 462), sprotaa.class);
         this.spr_u201C_ = sprotaax != null
            ? spronca.spr_u25A8__u2155_/* $VF was: spr▨⅕ */(sprejba.spr_u322C__u20DD__u322E__u20DE_/* $VF was: spr㈬⃝㈮⃞ */(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L))
            : LineDashStyleType.SOLID;
         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 464), sprotaa.class);
         this.spr_u2019_ = sprotaax == null
            ? LineEndType.UN_DEFINED
            : spronca.spr_u258C__u2154_/* $VF was: spr▌⅔ */(spreiba.spr_u2327__u322D__u20DF_/* $VF was: spr⌧㈭⃟ */(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L));
         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 465), sprotaa.class);
         this.spr_u00AC_ = sprotaax == null
            ? LineEndType.UN_DEFINED
            : spronca.spr_u258C__u2154_/* $VF was: spr▌⅔ */(spreiba.spr_u2327__u322D__u20DF_/* $VF was: spr⌧㈭⃟ */(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L));
         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 466), sprotaa.class);
         this.spr_u201D_ = sprotaax == null
            ? LineEndWidth.NONE
            : spronca.spr_u2544__u2154_/* $VF was: spr╄⅔ */(sprqiba.spr_u2444__u322D__u20DF_/* $VF was: spr⑄㈭⃟ */(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L));
         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 467), sprotaa.class);
         this.spr_u2046_ = sprotaax == null
            ? LineEndLength.NONE
            : spronca.spr_uFE34__u2156_/* $VF was: spr︴⅖ */(sprhdba.spr_u3004__u322D__u20DF_/* $VF was: spr〄㈭⃟ */(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L));
         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 468), sprotaa.class);
         this.spr_u2122_ = sprotaax == null
            ? LineEndWidth.NONE
            : spronca.spr_u2544__u2154_/* $VF was: spr╄⅔ */(sprqiba.spr_u2444__u322D__u20DF_/* $VF was: spr⑄㈭⃟ */(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L));
         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 469), sprotaa.class);
         this.spr_u203C_ = sprotaax == null
            ? LineEndLength.NONE
            : spronca.spr_uFE34__u2156_/* $VF was: spr︴⅖ */(sprhdba.spr_u3004__u322D__u20DF_/* $VF was: spr〄㈭⃟ */(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L));
         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 470), sprotaa.class);
         this.spr_u2031_ = sprotaax != null
            ? spronca.spr_u2580__u2155_/* $VF was: spr▀⅕ */(sprjhba.spr_u2109__u322E__u20DE_/* $VF was: spr℉㈮⃞ */(sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L))
            : linejointype;
         sprotaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2154__u3027_/* $VF was: spr⅔〧 */(sprvqaa, sprvqaax, 471), sprotaa.class);
         this.spr_u2013_ = sprotaax != null ? ((sprotaax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) != 0L ? LineCapStyle.ROUND : LineCapStyle.FLAT) : LineCapStyle.FLAT;
      }
   }

   public void spr_u25A2__u3028_/* $VF was: spr▢〨 */(float[] afloat) {
      if ((this.spr_u2023_ = afloat) != null) {
         this.spr_u201C_ = LineDashStyleType.CUSTOM;
      }
   }

   @Override
   public void setMiterLimit(float f) {
      this.spr_u00A9_ = f;
   }

   @Override
   public void setLineEndType(LineEndType lineendtype) {
      this.spr_u00AC_ = lineendtype;
   }

   @Override
   public void setDashStyle(LineDashStyleType linedashstyletype) {
      this.spr_u201C_ = linedashstyletype;
   }

   @Override
   public LineEndLength getLineBeginLength() {
      return this.spr_u2046_;
   }

   @Override
   public void setLineEndLength(LineEndLength lineendlength) {
      this.spr_u203C_ = lineendlength;
   }

   public boolean spr_u2582__u3027_/* $VF was: spr▂〧 */() {
      return this.spr_u00AE_.spr_u2026_ != FillFormatType.UN_DEFINED
         || !Double.isNaN(this.spr_u00A7_)
         || this.spr_u2021_ != PenAlignmentType.NONE
         || this.spr_u2018_ != TextLineStyle.NONE
         || this.spr_u2031_ != LineJoinType.NONE
         || this.spr_u2013_ != LineCapStyle.NONE
         || this.spr_u201C_ != LineDashStyleType.NONE
         || !Float.isNaN(this.spr_u00A9_)
         || this.getLineBeginType() != LineEndType.UN_DEFINED
         || this.getLineBeginLength() != LineEndLength.NONE
         || this.getLineBeginWidth() != LineEndWidth.NONE
         || this.getLineEndType() != LineEndType.UN_DEFINED
         || this.getLineEndLength() != LineEndLength.NONE
         || this.getLineEndWidth() != LineEndWidth.NONE;
   }

   public boolean spr_u2512__u3028_/* $VF was: spr┒〨 */() {
      return this.spr_uFEFF__u2014_;
   }

   @Override
   public LineJoinType getJoinStyle() {
      return this.spr_u2031_;
   }

   @Override
   public void setLineBeginWidth(LineEndWidth lineendwidth) {
      this.spr_u201D_ = lineendwidth;
   }

   public void spr_u232C__u3028_/* $VF was: spr⌬〨 */(TextLineFormat textlineformat1) {
      this.spr_u00AE_.spr_uFE34__u253A_/* $VF was: spr︴┺ */(textlineformat1.spr_u00AE_);
      this.spr_u201C_ = textlineformat1.spr_u201C_;
      this.spr_u00A7_ = textlineformat1.spr_u00A7_;
      this.spr_u2013_ = textlineformat1.spr_u2013_;
      this.spr_u2018_ = textlineformat1.spr_u2018_;
      this.spr_u2021_ = textlineformat1.spr_u2021_;
      this.spr_u2031_ = textlineformat1.spr_u2031_;
      this.spr_u00A9_ = textlineformat1.spr_u00A9_;
      this.setLineBeginType(textlineformat1.getLineBeginType());
      this.setLineEndType(textlineformat1.getLineEndType());
      this.setLineBeginWidth(textlineformat1.getLineBeginWidth());
      this.setLineEndWidth(textlineformat1.getLineEndWidth());
      this.setLineBeginLength(textlineformat1.getLineBeginLength());
      this.setLineEndLength(textlineformat1.getLineEndLength());
   }

   @Override
   public void setStyle(TextLineStyle textlinestyle) {
      this.spr_u2018_ = textlinestyle;
   }

   @Override
   public TriState getRotateWithShape() {
      return this.spr_u00AE_.getRotateWithShape();
   }

   @Override
   public void setLineBeginLength(LineEndLength lineendlength) {
      this.spr_u2046_ = lineendlength;
   }


   public TextLineFormat(com.spire.presentation.ISlideComponent arg0) {
      super();
      this.spr_u00AE_ = null;
      this.spr_u00A7_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
      com.spire.presentation.LineDashStyleType recoveredValue0 = com.spire.presentation.LineDashStyleType.NONE;
      this.spr_u201C_ = recoveredValue0;
      com.spire.presentation.LineCapStyle recoveredValue1 = com.spire.presentation.LineCapStyle.NONE;
      this.spr_u2013_ = recoveredValue1;
      com.spire.presentation.TextLineStyle recoveredValue2 = com.spire.presentation.TextLineStyle.NONE;
      this.spr_u2018_ = recoveredValue2;
      com.spire.presentation.drawing.PenAlignmentType recoveredValue3 = com.spire.presentation.drawing.PenAlignmentType.NONE;
      this.spr_u2021_ = recoveredValue3;
      com.spire.presentation.LineJoinType recoveredValue4 = com.spire.presentation.LineJoinType.NONE;
      this.spr_u2031_ = recoveredValue4;
      this.spr_u00A9_ = java.lang.Float.intBitsToFloat(2143289344);
      com.spire.presentation.LineEndType recoveredValue5 = com.spire.presentation.LineEndType.UN_DEFINED;
      this.spr_u2019_ = recoveredValue5;
      com.spire.presentation.LineEndType recoveredValue6 = com.spire.presentation.LineEndType.UN_DEFINED;
      this.spr_u00AC_ = recoveredValue6;
      com.spire.presentation.LineEndWidth recoveredValue7 = com.spire.presentation.LineEndWidth.NONE;
      this.spr_u201D_ = recoveredValue7;
      com.spire.presentation.LineEndWidth recoveredValue8 = com.spire.presentation.LineEndWidth.NONE;
      this.spr_u2122_ = recoveredValue8;
      com.spire.presentation.LineEndLength recoveredValue9 = com.spire.presentation.LineEndLength.NONE;
      this.spr_u2046_ = recoveredValue9;
      com.spire.presentation.LineEndLength recoveredValue10 = com.spire.presentation.LineEndLength.NONE;
      this.spr_u203C_ = recoveredValue10;
      this.spr_u00B6_ = arg0;
      com.spire.presentation.drawing.LineFillFormat recoveredValue12 = new com.spire.presentation.drawing.LineFillFormat((com.spire.presentation.ISlideComponent)(this));
      this.spr_u00AE_ = recoveredValue12;
      return;
   }
}
