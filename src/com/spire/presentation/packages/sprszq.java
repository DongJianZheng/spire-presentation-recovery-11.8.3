package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.LineCapStyle;
import com.spire.presentation.LineDashStyleType;
import com.spire.presentation.LineEndLength;
import com.spire.presentation.LineEndType;
import com.spire.presentation.LineEndWidth;
import com.spire.presentation.LineJoinType;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.TextLineStyle;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.PenAlignmentType;

public class sprszq implements sprvba {
   private LineEndWidth spr_u2046_;
   private LineCapStyle spr_u2122_;
   private double spr_u2021_ = 0.75;
   private float[] spr_u2022_;
   private LineEndLength spr_u00AE_;
   private sprlfr spr_u00A9_;
   private LineEndType spr_u2019_;
   private LineDashStyleType spr_u00B6_ = LineDashStyleType.SOLID;
   private TextLineStyle spr_u201C_;
   private LineEndType spr_u2018_;
   private PenAlignmentType spr_u2020_;
   private LineJoinType spr_u2026_;
   private LineEndLength spr_u203C_;
   private float spr_u201D_;
   private LineEndWidth spr_u2031_;

   public LineEndType spr_u2510__u2539_/* $VF was: spr┐┹ */() {
      return this.spr_u2019_;
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprszq ? this.spr_u2508__u253A_/* $VF was: spr┈┺ */((sprszq)object) : false;
   }

   public LineEndWidth spr_u251E__u253A_/* $VF was: spr┞┺ */() {
      return this.spr_u2031_;
   }

   public TextLineStyle spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      return this.spr_u201C_;
   }

   public LineEndLength spr_u253A__u253A_/* $VF was: spr┺┺ */() {
      return this.spr_u203C_;
   }

   public PenAlignmentType spr_u2526__u00AC_/* $VF was: spr┦¬ */() {
      return this.spr_u2020_;
   }

   public sprszq(TextLineFormat textlineformat, ActiveSlide activeslide, sprodr sprodr) {
      this();
      this.spr_u2528__u253A_/* $VF was: spr┨┺ */(textlineformat, activeslide, sprodr);
   }

   public sprlfr spr_u2594__u2026_/* $VF was: spr▔… */() {
      return this.spr_u00A9_;
   }

   public boolean spr_u2508__u253A_/* $VF was: spr┈┺ */(sprszq sprszq) {
      return sprszq == null
         ? false
         : this.spr_u00A9_.equals(sprszq.spr_u00A9_)
            && spraqaa.spr_u2521__u25A5_/* $VF was: spr┡▥ */(this.spr_u2021_, sprszq.spr_u2021_)
            && this.spr_u2020_ == sprszq.spr_u2020_
            && this.spr_u201C_ == sprszq.spr_u201C_
            && this.spr_u2026_ == sprszq.spr_u2026_
            && this.spr_u2122_ == sprszq.spr_u2122_
            && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u201D_, sprszq.spr_u201D_)
            && this.spr_u2524__u2539_/* $VF was: spr┤┹ */() == sprszq.spr_u2524__u2539_/* $VF was: spr┤┹ */()
            && this.spr_u2507__u2539_/* $VF was: spr┇┹ */() == sprszq.spr_u2507__u2539_/* $VF was: spr┇┹ */()
            && this.spr_u215C__u2539_/* $VF was: spr⅜┹ */() == sprszq.spr_u215C__u2539_/* $VF was: spr⅜┹ */()
            && this.spr_u2510__u2539_/* $VF was: spr┐┹ */() == sprszq.spr_u2510__u2539_/* $VF was: spr┐┹ */()
            && this.spr_u253A__u253A_/* $VF was: spr┺┺ */() == sprszq.spr_u253A__u253A_/* $VF was: spr┺┺ */()
            && this.spr_u251E__u253A_/* $VF was: spr┞┺ */() == sprszq.spr_u251E__u253A_/* $VF was: spr┞┺ */();
   }

   public LineDashStyleType spr_u252E__u00A7_/* $VF was: spr┮§ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2506__u253A_/* $VF was: spr┆┺ */(TextLineFormat textlineformat, ActiveSlide activeslide, sprodr sprodr) {
      if (textlineformat != null) {
         TextLineFormat textlineformat1;
         label71: {
            if (textlineformat.getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
               if (this.spr_u00A9_.spr_u2031_ == textlineformat.getFillFormat().getFillType()) {
                  textlineformat1 = textlineformat;
                  this.spr_u00A9_.spr_u2579__u2539_/* $VF was: spr╹┹ */(textlineformat.getFillFormat(), activeslide, sprodr);
                  break label71;
               }

               this.spr_u00A9_ = new sprlfr(textlineformat.getFillFormat(), activeslide, sprodr);
            }

            textlineformat1 = textlineformat;
         }

         if (textlineformat1.getDashStyle() != LineDashStyleType.NONE) {
            this.spr_u00B6_ = textlineformat.getDashStyle();
         }

         if (!Double.isNaN(textlineformat.spr_u00A7_)) {
            this.spr_u2021_ = textlineformat.spr_u00A7_;
         }

         if (textlineformat.getCapStyle() != LineCapStyle.NONE) {
            this.spr_u2122_ = textlineformat.getCapStyle();
         }

         if (textlineformat.getStyle() != TextLineStyle.NONE) {
            this.spr_u201C_ = textlineformat.getStyle();
         }

         if (textlineformat.getAlignment() != PenAlignmentType.NONE) {
            this.spr_u2020_ = textlineformat.getAlignment();
         }

         if (textlineformat.getJoinStyle() != LineJoinType.NONE) {
            this.spr_u2026_ = textlineformat.getJoinStyle();
         }

         if (!Float.isNaN(textlineformat.getMiterLimit())) {
            this.spr_u201D_ = textlineformat.getMiterLimit();
         }

         if (textlineformat.getLineBeginType() != LineEndType.UN_DEFINED) {
            this.spr_u2018_ = textlineformat.getLineBeginType();
         }

         if (textlineformat.getLineEndType() != LineEndType.UN_DEFINED) {
            this.spr_u2019_ = textlineformat.getLineEndType();
         }

         if (textlineformat.getLineBeginWidth() != LineEndWidth.NONE) {
            this.spr_u2046_ = textlineformat.getLineBeginWidth();
         }

         if (textlineformat.getLineEndWidth() != LineEndWidth.NONE) {
            this.spr_u2031_ = textlineformat.getLineEndWidth();
         }

         if (textlineformat.getLineBeginLength() != LineEndLength.NONE) {
            this.spr_u00AE_ = textlineformat.getLineBeginLength();
         }

         if (textlineformat.getLineEndLength() != LineEndLength.NONE) {
            this.spr_u203C_ = textlineformat.getLineEndLength();
         }
      }
   }

   public float spr_u215B__u250B_/* $VF was: spr⅛┋ */() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return 33796;
   }

   public LineEndType spr_u2524__u2539_/* $VF was: spr┤┹ */() {
      return this.spr_u2018_;
   }

   public LineJoinType spr_u224C__u253A_/* $VF was: spr≌┺ */() {
      return this.spr_u2026_;
   }

   public sprszq() {
      this.spr_u2022_ = null;
      this.spr_u2122_ = LineCapStyle.FLAT;
      this.spr_u201C_ = TextLineStyle.SINGLE;
      this.spr_u2020_ = PenAlignmentType.CENTER;
      this.spr_u2026_ = LineJoinType.MITER;
      this.spr_u201D_ = 10.0F;
      this.spr_u2018_ = LineEndType.NONE;
      this.spr_u2019_ = LineEndType.NONE;
      this.spr_u2046_ = LineEndWidth.MEDIUM;
      this.spr_u2031_ = LineEndWidth.MEDIUM;
      this.spr_u00AE_ = LineEndLength.MEDIUM;
      this.spr_u203C_ = LineEndLength.MEDIUM;
      this.spr_u00A9_ = new sprlfr();
   }

   public double spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2021_;
   }

   public LineEndLength spr_u2507__u2539_/* $VF was: spr┇┹ */() {
      return this.spr_u00AE_;
   }

   public LineCapStyle spr_u2242__u253A_/* $VF was: spr≂┺ */() {
      return this.spr_u2122_;
   }

   public LineEndWidth spr_u215C__u2539_/* $VF was: spr⅜┹ */() {
      return this.spr_u2046_;
   }

   public void spr_u2528__u253A_/* $VF was: spr┨┺ */(TextLineFormat textlineformat, ActiveSlide activeslide, sprodr sprodr) {
      if (textlineformat == null) {
         this.spr_u00A9_ = new sprlfr();
      } else {
         this.spr_u00A9_.spr_u2579__u2539_/* $VF was: spr╹┹ */(textlineformat.getFillFormat(), activeslide, sprodr);
         this.spr_u00B6_ = textlineformat.getDashStyle();
         this.spr_u2021_ = textlineformat.spr_u00A7_;
         this.spr_u2122_ = textlineformat.getCapStyle();
         this.spr_u201C_ = textlineformat.getStyle();
         this.spr_u2020_ = textlineformat.getAlignment();
         this.spr_u2026_ = textlineformat.getJoinStyle();
         this.spr_u201D_ = textlineformat.getMiterLimit();
         this.spr_u2018_ = textlineformat.getLineBeginType();
         this.spr_u2019_ = textlineformat.getLineEndType();
         this.spr_u2046_ = textlineformat.getLineBeginWidth();
         this.spr_u2031_ = textlineformat.getLineEndWidth();
         this.spr_u00AE_ = textlineformat.getLineBeginLength();
         this.spr_u203C_ = textlineformat.getLineEndLength();
      }
   }

   public float[] spr_u258B__u2539_/* $VF was: spr▋┹ */() {
      return this.spr_u2022_;
   }
}
