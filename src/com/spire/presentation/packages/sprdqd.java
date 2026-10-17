package com.spire.presentation.packages;

public class sprdqd {
   public static void spr_u252B__u21A0_/* $VF was: spr┫↠ */(String s, String s1) {
      sprtzd sprtzd = new sprtzd(s);
      spraud.spr_u201D_.spr_u232C__u21A0_/* $VF was: spr⌬↠ */(sprtzd, s1);
   }

   public static void spr_u258F__u21A1_/* $VF was: spr▏↡ */(String s, String s1) {
      sprtzd sprtzd = new sprtzd(s);
      spraud.spr_u201D_.spr_u2532__u21A1_/* $VF was: spr┲↡ */(sprtzd, s1);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 2;
      int l1 = 5 << 3;
      int i2 = 1 << 3 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
