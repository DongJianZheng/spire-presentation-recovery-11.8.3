package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GradientFillFormat;
import com.spire.presentation.drawing.LineFillFormat;
import com.spire.presentation.drawing.PatternFillFormat;
import com.spire.presentation.drawing.PictureFillFormat;

public class sprimz {
   private FillFormatType spr_u2020_ = FillFormatType.NONE;
   private PatternFillFormat spr_u2026_;
   private GradientFillFormat spr_u203C_;
   private PictureFillFormat spr_u201D_;
   private sprmqja spr_u2031_;

   public PatternFillFormat spr_u25A5__u2594_/* $VF was: spr▥▔ */() {
      return this.spr_u2026_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u25A5__u2593_/* $VF was: spr▥▓ */(sprefa sprefa) {
      if (sprefa != null) {
         sprefa sprefax;
         label67: {
            if (sprefa instanceof FillFormat) {
               FillFormat fillformat = (FillFormat)sprefa;
               switch (sprwhz.spr_u2031_[fillformat.spr_u00B6_.ordinal()]) {
                  case 1:

                     this.spr_u2020_ = FillFormatType.NONE;
                     sprefax = sprefa;
                     break label67;
                  case 2:
                     this.spr_u2020_ = FillFormatType.SOLID;

                     try {
                        this.spr_u2031_ = fillformat.spr_u203C_.spr_u2121__u2539_/* $VF was: spr℡┹ */();
                     } catch (Exception exception1) {
                        sprefax = sprefa;
                        exception1.printStackTrace();
                        break label67;
                     }

                     sprefax = sprefa;
                     break label67;
                  case 3:
                     this.spr_u2020_ = FillFormatType.GRADIENT;
                     this.spr_u203C_ = fillformat.getGradient();
                     sprefax = sprefa;
                     break label67;
                  case 4:
                     this.spr_u2020_ = FillFormatType.PICTURE;
                     this.spr_u201D_ = fillformat.getPictureFill();
                     sprefax = sprefa;
                     break label67;
                  case 5:
                     this.spr_u2020_ = FillFormatType.PATTERN;
                     this.spr_u2026_ = fillformat.getPattern();
               }
            }

            sprefax = sprefa;
         }

         if (!(sprefax instanceof LineFillFormat)) {
            if (sprefa instanceof sprvwq) {
               sprvwq sprvwq = (sprvwq)sprefa;
               this.spr_u25A5__u2593_/* $VF was: spr▥▓ */(sprvwq.spr_u2031_);
               if (sprvwq.spr_u201D_ != null) {
                  this.spr_u2031_ = sprvwq.spr_u201D_.spr_u224C__u00B6_/* $VF was: spr≌¶ */();
               }
            }
         } else {
            LineFillFormat linefillformat = (LineFillFormat)sprefa;
            switch (sprwhz.spr_u2031_[linefillformat.spr_u2026_.ordinal()]) {
               case 1:

                  this.spr_u2020_ = FillFormatType.NONE;
               default:
                  return;
               case 2:
                  this.spr_u2020_ = FillFormatType.SOLID;

                  try {
                     this.spr_u2031_ = linefillformat.spr_u2019_.spr_u2121__u2539_/* $VF was: spr℡┹ */();
                  } catch (Exception exception) {
                     exception.printStackTrace();
                  }
            }
         }
      }
   }

   public PictureFillFormat spr_u257E__u2539_/* $VF was: spr╾┹ */() {
      return this.spr_u201D_;
   }

   public sprimz() {
      this.spr_u2031_ = sprmqja.spr_u2031_;
   }

   public sprmqja spr_u257F__u00AC_/* $VF was: spr╿¬ */() {
      return this.spr_u2031_;
   }

   public sprimz(sprefa[] asprefa) {
      this.spr_u2031_ = sprmqja.spr_u2031_;
      sprefa[] a = asprefa;
      int i = asprefa.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprefa axx = a[ax];
         ax++;
         this.spr_u25A5__u2593_/* $VF was: spr▥▓ */(axx);
      }
   }

   public sprimz(sprefa sprefa) {
      this.spr_u2031_ = sprmqja.spr_u2031_;
      this.spr_u25A5__u2593_/* $VF was: spr▥▓ */(sprefa);
   }

   public sprimz(FillFormat fillformat) {
      this.spr_u2031_ = sprmqja.spr_u2031_;
      this.spr_u25A5__u2593_/* $VF was: spr▥▓ */(fillformat);
   }

   public GradientFillFormat spr_u203C__u253A_/* $VF was: spr‼┺ */() {
      return this.spr_u203C_;
   }

   public FillFormatType spr_u2586__u00B6_/* $VF was: spr▆¶ */() {
      return this.spr_u2020_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u232E__u2594_/* $VF was: spr⌮▔ */(sprmoz sprmoz, ActiveSlide activeslide, sprcjz sprcjz, sprodr sprodr) throws Exception {
      switch (sprwhz.spr_u2031_[this.spr_u2586__u00B6_/* $VF was: spr▆¶ */().ordinal()]) {
         case 1:
         case 6:

            sprmoz.spr_u250C__u2594_/* $VF was: spr┌▔ */(sprsqz.spr_u2020_);
         default:
            return;
         case 2:
            sprmoz.spr_u250C__u2594_/* $VF was: spr┌▔ */(sprsqz.spr_u203C_);
            sprmoz.spr_u3004__u2593_/* $VF was: spr〄▓ */(this.spr_u257F__u00AC_/* $VF was: spr╿¬ */());
            return;
         case 3:
            sprmoz.spr_u250C__u2594_/* $VF was: spr┌▔ */(sprsqz.spr_u2031_);
            this.spr_u203C__u253A_/* $VF was: spr‼┺ */().spr_u2550__u2539_/* $VF was: spr═┹ */(sprmoz, activeslide, sprcjz);
            return;
         case 4:
            sprmoz.spr_u250C__u2594_/* $VF was: spr┌▔ */(sprsqz.spr_u2019_);
            this.spr_u257E__u2539_/* $VF was: spr╾┹ */().spr_u2550__u2539_/* $VF was: spr═┹ */(sprmoz, activeslide, sprcjz);
            return;
         case 5:
            sprmoz.spr_u250C__u2594_/* $VF was: spr┌▔ */(sprsqz.spr_u2019_);
            this.spr_u25A5__u2594_/* $VF was: spr▥▔ */().spr_u244A__u2539_/* $VF was: spr⑊┹ */(sprmoz, sprcjz, sprodr);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 2 ^ 5;
      int k1 = 3 << 3 ^ 2;
      int l1 = 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }
}
