package com.spire.presentation.packages;

public final class sprltq {
   private int spr_u2031_;

   public static sprltq spr_u2533__u252C_/* $VF was: spr┳┬ */(int i) {
      sprltq sprltq = new sprltq();
      sprltq.spr_u2031_ = (i & 65535 & 0xFF) << 8 | (i & 65535) >> 8;
      return sprltq;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = (3 ^ 5) << 4 ^ 3;
      int i2 = (3 ^ 5) << 4 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 2;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static int spr_u258D__u252C_/* $VF was: spr▍┬ */(sprltq sprltq) {
      return sprltq.spr_u2031_;
   }
}
