package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.TriState;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.LineFillFormat;

public class sprlfr implements sprefa {
   public sprmqja spr_u2020_;
   public sproar spr_u2026_;
   public sprlxq spr_u203C_;
   public boolean spr_u201D_;
   public FillFormatType spr_u2031_ = FillFormatType.UN_DEFINED;

   public FillFormatType spr_u2586__u00B6_/* $VF was: spr▆¶ */() {
      return this.spr_u2031_;
   }

   public sprlfr(LineFillFormat linefillformat) {
      this();

      try {
         this.spr_u2579__u2539_/* $VF was: spr╹┹ */(linefillformat, linefillformat.getSlide(), new sprodr(0.0F, 0.0F, 0.0F));
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public boolean spr_uFE3C__u253A_/* $VF was: spr︼┺ */() {
      return this.spr_u201D_;
   }

   public sprmqja spr_u2553__u2539_/* $VF was: spr╓┹ */() {
      return this.spr_u2020_;
   }

   public sprlfr() {
      this.spr_u2020_ = sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */();
      this.spr_u2026_ = new sproar();
      this.spr_u203C_ = new sprlxq();
      this.spr_u201D_ = false;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean equals(Object object) {
      sprlfr a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprlfr.class)) == null) {
         return false;
      }

      if (this.spr_u2031_ != a.spr_u2031_) {
         return false;
      }

      switch (sprpxq.spr_u2031_[this.spr_u2031_.ordinal()]) {
         case 1:
         case 2:
         default:
            return true;
         case 3:

            return this.spr_u2020_ == a.spr_u2020_;
         case 4:
            if (this.spr_u2026_ == a.spr_u2026_ && this.spr_u201D_ == a.spr_u201D_) {
               return true;
            }

            return false;
         case 5:
            return this.spr_u203C_ == a.spr_u203C_ && this.spr_u201D_ == a.spr_u201D_;
      }
   }

   public void spr_u2543__u2539_/* $VF was: spr╃┹ */(LineFillFormat linefillformat, ActiveSlide activeslide, sprodr sprodr) {
      if (linefillformat != null) {
         if (linefillformat.spr_u2026_ != FillFormatType.UN_DEFINED) {
            this.spr_u2031_ = linefillformat.spr_u2026_;
         }

         if (linefillformat.spr_u2019_ != null) {
            this.spr_u2020_ = linefillformat.spr_u2019_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
         }

         if (linefillformat.spr_u201C_ != null) {
            this.spr_u2026_ = new sproar(linefillformat.spr_u201C_, activeslide, sprodr);
         }

         if (linefillformat.spr_u201D_ != null) {
            this.spr_u203C_ = new sprlxq(linefillformat.spr_u201D_, activeslide, sprodr);
         }

         if (linefillformat.spr_u2018_ != TriState.NULL) {
            this.spr_u201D_ = linefillformat.spr_u2018_ == TriState.TRUE;
         }
      }
   }

   public sprlfr(LineFillFormat linefillformat, ActiveSlide activeslide, sprodr sprodr) {
      this();
      this.spr_u2579__u2539_/* $VF was: spr╹┹ */(linefillformat, activeslide, sprodr);
   }

   public sprlxq spr_u203C__u250C_/* $VF was: spr‼┌ */() {
      return this.spr_u203C_;
   }

   public sproar spr_u2122__u253A_/* $VF was: spr™┺ */() {
      return this.spr_u2026_;
   }

   @Override
   public int hashCode() {
      return 33796;
   }

   public void spr_u2579__u2539_/* $VF was: spr╹┹ */(LineFillFormat linefillformat, ActiveSlide activeslide, sprodr sprodr) {
      if (linefillformat != null) {
         if (linefillformat.spr_u2026_ != FillFormatType.UN_DEFINED) {
            this.spr_u2031_ = linefillformat.spr_u2026_;
         }

         if (linefillformat.spr_u2019_ != null) {
            this.spr_u2020_ = linefillformat.spr_u2019_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
         }

         if (linefillformat.spr_u201C_ != null) {
            this.spr_u2026_ = new sproar(linefillformat.spr_u201C_, activeslide, sprodr);
         }

         if (linefillformat.spr_u201D_ != null) {
            this.spr_u203C_ = new sprlxq(linefillformat.spr_u201D_, activeslide, sprodr);
         }

         if (linefillformat.spr_u2018_ != TriState.NULL) {
            this.spr_u201D_ = linefillformat.spr_u2018_ == TriState.TRUE;
         }
      }
   }
}
