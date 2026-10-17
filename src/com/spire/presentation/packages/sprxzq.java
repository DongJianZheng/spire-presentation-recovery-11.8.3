package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.TriState;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;

public class sprxzq {
   public sprlxq spr_u2018_;
   public sprcar spr_u2020_;
   public boolean spr_u2026_;
   public sprmqja spr_u203C_;
   public sproar spr_u201D_;
   public FillFormatType spr_u2031_ = FillFormatType.UN_DEFINED;

   @Override
   public int hashCode() {
      return 33794;
   }

   public boolean spr_uFE3C__u253A_/* $VF was: spr︼┺ */() {
      return this.spr_u2026_;
   }

   public FillFormatType spr_u2586__u00B6_/* $VF was: spr▆¶ */() {
      return this.spr_u2031_;
   }

   public sprmqja spr_u2553__u2539_/* $VF was: spr╓┹ */() {
      return this.spr_u203C_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2507__u253A_/* $VF was: spr┇┺ */(FillFormat fillformat, ActiveSlide activeslide, sprodr sprodr) {
      if (fillformat != null && fillformat.getFillType() != FillFormatType.UN_DEFINED) {
         FillFormatType fillformattype = fillformat.getFillType();
         sprxzq sprxzq;
         switch (sprwwq.spr_u2031_[fillformattype.ordinal()]) {
            case 2:
               sprxzq = this;


               this.spr_u203C_ = fillformat.getSolidColor().spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
               break;
            case 3:
               if (this.spr_u2031_ == fillformattype) {
                  sprxzq = this;
                  this.spr_u2018_.spr_u25A4__u2539_/* $VF was: spr▤┹ */(fillformat.getPattern(), activeslide, sprodr);
               } else {
                  sprxzq = this;
                  this.spr_u2018_.spr_u232C__u253A_/* $VF was: spr⌬┺ */(fillformat.getPattern(), activeslide, sprodr);
               }
               break;
            case 4:
               if (this.spr_u2031_ == fillformattype) {
                  sprxzq = this;
                  this.spr_u201D_.spr_u2505__u2539_/* $VF was: spr┅┹ */(fillformat.getGradient(), activeslide, sprodr);
               } else {
                  sprxzq = this;
                  this.spr_u201D_.spr_u2556__u2539_/* $VF was: spr╖┹ */(fillformat.getGradient(), activeslide, sprodr);
               }
               break;
            case 5:
               this.spr_u2020_.spr_u233A__u253A_/* $VF was: spr⌺┺ */(fillformat.getPictureFill(), activeslide, sprodr);
            case 1:
            default:
               sprxzq = this;
         }

         sprxzq.spr_u2031_ = fillformattype;
         if (fillformat.spr_u2020_ != TriState.NULL) {
            this.spr_u2026_ = fillformat.spr_u2020_ == TriState.TRUE;
         }
      }
   }

   public sprxzq(FillFormat fillformat, ActiveSlide activeslide, sprodr sprodr) {
      this();
      this.spr_u244A__u253A_/* $VF was: spr⑊┺ */(fillformat, activeslide, sprodr);
   }

   public sproar spr_u203C__u253A_/* $VF was: spr‼┺ */() {
      return this.spr_u201D_;
   }

   public sprlxq spr_u215B__u2539_/* $VF was: spr⅛┹ */() {
      return this.spr_u2018_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean equals(Object object) {
      sprxzq a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprxzq.class)) == null) {
         return super.equals(object);
      }

      if (this.spr_u2031_ != a.spr_u2031_) {
         return false;
      }

      switch (sprwwq.spr_u2031_[this.spr_u2031_.ordinal()]) {
         case 1:
         case 6:
         default:
            return true;
         case 2:

            return this.spr_u203C_.equals(a.spr_u203C_);
         case 3:
            if (this.spr_u2018_.equals(a.spr_u2018_) && this.spr_u2026_ == a.spr_u2026_) {
               return true;
            }

            return false;
         case 4:
            if (this.spr_u201D_.equals(a.spr_u201D_) && this.spr_u2026_ == a.spr_u2026_) {
               return true;
            }

            return false;
         case 5:
            return this.spr_u2020_.equals(a.spr_u2020_) && this.spr_u2026_ == a.spr_u2026_;
      }
   }

   public sprxzq() {
      this.spr_u203C_ = sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */();
      this.spr_u201D_ = new sproar();
      this.spr_u2020_ = new sprcar();
      this.spr_u2018_ = new sprlxq();
      this.spr_u2026_ = false;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u244A__u253A_/* $VF was: spr⑊┺ */(FillFormat fillformat, ActiveSlide activeslide, sprodr sprodr) {
      if (fillformat == null) {
         this.spr_u2031_ = FillFormatType.UN_DEFINED;
      } else {
         FillFormatType fillformattype = fillformat.getFillType();
         sprxzq sprxzq;
         switch (sprwwq.spr_u2031_[fillformattype.ordinal()]) {
            case 2:
               sprxzq = this;


               this.spr_u203C_ = fillformat.getSolidColor().spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
               break;
            case 3:
               sprxzq = this;
               this.spr_u2018_.spr_u232C__u253A_/* $VF was: spr⌬┺ */(fillformat.getPattern(), activeslide, sprodr);
               break;
            case 4:
               sprxzq = this;
               this.spr_u201D_.spr_u2556__u2539_/* $VF was: spr╖┹ */(fillformat.getGradient(), activeslide, sprodr);
               break;
            case 5:
               this.spr_u2020_.spr_u233A__u253A_/* $VF was: spr⌺┺ */(fillformat.getPictureFill(), activeslide, sprodr);
            case 1:
            default:
               sprxzq = this;
         }

         sprxzq.spr_u2031_ = fillformattype;
         if (fillformat.spr_u2020_ != TriState.NULL) {
            this.spr_u2026_ = fillformat.spr_u2020_ == TriState.TRUE;
         }
      }
   }

   public sprcar spr_u257E__u2539_/* $VF was: spr╾┹ */() {
      return this.spr_u2020_;
   }
}
