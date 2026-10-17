package com.spire.presentation.packages;

@sprtea
public class spraxo {
   private sprdsp spr_u201D_;
   private spromp spr_u2031_ = new spromp();

   public Object spr_u253C__u250D_/* $VF was: spr┼┍ */(int i) {
      return this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 5;
      int l1 = 4 << 4;
      int i2 = 3 << 3 ^ 2 ^ 5;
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

   public spraxo() {
      this.spr_u201D_ = new sprdsp();
   }

   public boolean spr_u2523__u2511_/* $VF was: spr┣┑ */(byte[] abyte, sprtqo sprtqo) {
      return this.spr_u201D_.spr_u252B__u2529_/* $VF was: spr┫┩ */(this.spr_u2583__u2511_/* $VF was: spr▃┑ */(abyte, sprtqo));
   }

   public void spr_u232D__u2511_/* $VF was: spr⌭┑ */(byte[] abyte, sprtqo sprtqo, Object object) {
      this.spr_u201D_.spr_u222F__u2506_/* $VF was: spr∯┆ */(this.spr_u2583__u2511_/* $VF was: spr▃┑ */(abyte, sprtqo), object);
   }

   public Object spr_u2583__u250D_/* $VF was: spr▃┍ */(byte[] abyte, sprtqo sprtqo) {
      return this.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(this.spr_u2583__u2511_/* $VF was: spr▃┑ */(abyte, sprtqo));
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   private int spr_u2583__u2511_(byte[] arg0, sprtqo arg1) {
      return spr_u2511__u2511_(this.spr_u257C__u2511_(arg0), arg1);
   }

   private int spr_u257C__u2511_(byte[] arg0) {
      com.spire.presentation.packages.spromp recoveredValue0 = this.spr_u2031_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.spromp)(recoveredValue0)).spr_u215F__u00AC_((java.lang.Object)(arg0));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         int recoveredValue2 = com.spire.presentation.packages.spraxo.spr_u251D__u2511_((byte[])(arg0));
         int recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.spromp recoveredValue4 = this.spr_u2031_;
         ((com.spire.presentation.packages.spromp)(recoveredValue4)).spr_u222C__u2522_((java.lang.Object)(arg0), (int)(recoveredValue3));
         return (int)(recoveredValue3);
      } else {
         com.spire.presentation.packages.spromp recoveredValue5 = this.spr_u2031_;
         int recoveredValue6 = ((com.spire.presentation.packages.spromp)(recoveredValue5)).spr_u2580__u2521_((java.lang.Object)(arg0));
         return (int)(recoveredValue6);
      }
   }

   private static int spr_u2511__u2511_(int arg0, com.spire.presentation.packages.sprtqo arg1) {
      if (arg1 == null) {
         int recoveredValue0 = 0;
         int recoveredValue1 = (arg0 * 397);
         int recoveredValue2 = (recoveredValue1 ^ recoveredValue0);
         return (int)(recoveredValue2);
      } else {
         boolean recoveredValue3 = ((com.spire.presentation.packages.sprtqo)(arg1)).spr_u25A2__u251B_();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            int recoveredValue4 = 0;
            int recoveredValue5 = (arg0 * 397);
            int recoveredValue6 = (recoveredValue5 ^ recoveredValue4);
            return (int)(recoveredValue6);
         } else {
            int recoveredValue7 = ((com.spire.presentation.packages.sprtqo)(arg1)).hashCode();
            int recoveredValue8 = recoveredValue7;
            int recoveredValue9 = (arg0 * 397);
            int recoveredValue10 = (recoveredValue9 ^ recoveredValue8);
            return (int)(recoveredValue10);
         }
      }
   }

   private static int spr_u251D__u2511_(byte[] arg0) {
      com.spire.presentation.packages.sprlzia recoveredValue0 = com.spire.presentation.packages.sprsfp.spr_u252C__u2528_((byte[])(arg0));
      int recoveredValue1 = ((com.spire.presentation.packages.sprlzia)(recoveredValue0)).hashCode();
      return (int)(recoveredValue1);
   }
}
