package com.spire.presentation.packages;

import com.spire.presentation.LocaleFonts;
import com.spire.presentation.ParagraphEx;

public final class spruhca {
   private ParagraphEx spr_u203C_;
   public byte[] spr_u201D_;
   public int[] spr_u2031_;

   public spruhca(ParagraphEx paragraphex) {
      this.spr_u203C_ = paragraphex;
      int[] aint = new int[paragraphex.getTextRanges().getCount()];
      boolean flag = true;
      this.spr_u2031_ = aint;
      this.spr_u2506__u322F__u20E0_/* $VF was: spr┆㈯⃠ */();
   }

   public ParagraphEx spr_u2550__u3027_/* $VF was: spr═〧 */() {
      return this.spr_u203C_;
   }

   public void spr_u2506__u322F__u20E0_/* $VF was: spr┆㈯⃠ */() {
      if (this.spr_u203C_.getTextRanges().getCount() >= 1) {
         StringBuilder stringbuilder = new StringBuilder();

         int a;
         for (int i2 = a = 0; i2 < this.spr_u203C_.getTextRanges().getCount(); i2 = a) {
            stringbuilder.append(this.spr_u203C_.getTextRanges().get(a++).spr_u2531__u3180_/* $VF was: spr┱ㆀ */());
         }

         if ((a = stringbuilder.length()) >= 1) {
            byte[] abyte2 = new byte[a];
            boolean flag1 = true;
            this.spr_u201D_ = abyte2;
            sprnqaa[] asprnqaa1 = new sprnqaa[a];
            boolean flag = true;
            sprnqaa[] asprnqaa = asprnqaa1;
            int j = 0;

            int ax;
            for (int k1 = ax = 0; k1 < this.spr_u203C_.getTextRanges().getCount(); k1 = ++ax) {
               this.spr_u2031_[ax] = j;
               int axx = this.spr_u203C_.getTextRanges().get(ax).spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length();
               int i1 = LocaleFonts.spr_u2018__u2157_/* $VF was: spr‘⅗ */(this.spr_u203C_.getTextRanges().get(ax).getFormat().getLanguage()) == sprftca.COMPLEX_SCRIPT ? 1 : 0;
               int j1 = i1 != 0 ? 3 : 0;

               for (int l1 = axx; l1 > 0; l1 = axx) {
                  asprnqaa[j] = sprtyaa.spr_u2506__u25A4_/* $VF was: spr┆▤ */(stringbuilder.charAt(j));
                  axx--;
                  this.spr_u201D_[j] = (byte)j1;
                  j++;
               }
            }

            byte[][] abyte1 = new byte[1][];
            flag = true;
            abyte1[0] = this.spr_u201D_;
            byte[][] abyte = abyte1;
            sprtyaa.spr_u2519__u25A5_/* $VF was: spr┙▥ */(asprnqaa, abyte);
            this.spr_u201D_ = abyte[0];
            abyte[0] = this.spr_u201D_;
            sprtyaa.spr_u2510__u25A5_/* $VF was: spr┐▥ */(stringbuilder.toString(), abyte);
            this.spr_u201D_ = abyte[0];
         }
      }
   }
}
