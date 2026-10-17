package com.spire.presentation.packages;

public class sprwxaa {
   public static byte[] spr_u2021__u258D_/* $VF was: spr‡▍ */(byte[] abyte) {
      try {
         sprfwaa a;
         if ((a = new sprfwaa(abyte, 0)).spr_u00A9_ == 0) {
            a.spr_u00A9_ = ((a.spr_u00AE_ * a.spr_u00B6_ + 31 & -32) >> 3) * Math.abs(a.spr_u2019_);
         }

         if (a.spr_u2026_ == 0 && a.spr_u00B6_ < 16) {
            a.spr_u2026_ = 1 << a.spr_u00B6_;
         }

         sproqaa sproqaa = new sproqaa(null);
         int i = 14;
         int j = a.spr_u2018_ + a.spr_u2026_ * 4 + a.spr_u00A9_;
         char[] achar = new char[2];
         boolean flag1 = true;
         achar[0] = 'B';
         achar[1] = 'M';
         sproqaa.spr_u2020_ = achar;
         sproqaa.spr_u2031_ = i + j;
         sproqaa.spr_u2026_ = i + a.spr_u2018_ + a.spr_u2026_ * 4;
         byte[] abyte2 = new byte[sproqaa.spr_u2031_];
         boolean flag = true;
         byte[] ax = abyte2;
         sproqaa.spr_u2019__u258D_/* $VF was: spr’▍ */(abyte2, 0);
         System.arraycopy(abyte, 0, ax, i, j);
         return ax;
      } catch (Exception exception) {
         spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
         return null;
      }
   }
}
