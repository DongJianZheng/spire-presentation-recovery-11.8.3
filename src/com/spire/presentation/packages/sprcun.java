package com.spire.presentation.packages;

import java.util.Hashtable;

@sprtea
public class sprcun {
   private sprdsp spr_u201D_;
   private Hashtable<byte[], Integer> spr_u2031_ = new Hashtable<>();

   public Object spr_u253C__u250D_/* $VF was: spr┼┍ */(int i) {
      return this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
   }

   public Object spr_u2583__u250D_/* $VF was: spr▃┍ */(byte[] abyte, sprtqo sprtqo) {
      return this.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(this.spr_u2583__u2511_/* $VF was: spr▃┑ */(abyte, sprtqo));
   }

   public void spr_u232D__u2511_/* $VF was: spr⌭┑ */(byte[] abyte, sprtqo sprtqo, Object object) {
      this.spr_u201D_.spr_u222F__u2506_/* $VF was: spr∯┆ */(this.spr_u2583__u2511_/* $VF was: spr▃┑ */(abyte, sprtqo), object);
   }

   public sprcun() {
      this.spr_u201D_ = new sprdsp();
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   public boolean spr_u2523__u2511_/* $VF was: spr┣┑ */(byte[] abyte, sprtqo sprtqo) {
      return this.spr_u201D_.spr_u252B__u2529_/* $VF was: spr┫┩ */(this.spr_u2583__u2511_/* $VF was: spr▃┑ */(abyte, sprtqo));
   }

   private int spr_u2583__u2511_(byte[] arg0, sprtqo arg1) {
      return spr_u2511__u2511_(this.spr_u257C__u2511_(arg0), arg1);
   }

   private int spr_u257C__u2511_(byte[] arg0) {
      java.util.Hashtable recoveredValue0 = this.spr_u2031_;
      boolean recoveredValue1 = ((java.util.Hashtable)(recoveredValue0)).containsKey((java.lang.Object)(arg0));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         int recoveredValue2 = com.spire.presentation.packages.sprcun.spr_u251D__u2511_((byte[])(arg0));
         int recoveredValue3 = recoveredValue2;
         java.util.Hashtable recoveredValue4 = this.spr_u2031_;
         java.lang.Integer recoveredValue5 = java.lang.Integer.valueOf((int)(recoveredValue3));
         java.lang.Object recoveredValue6 = ((java.util.Hashtable)(recoveredValue4)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue5));
         return (int)(recoveredValue3);
      } else {
         java.util.Hashtable recoveredValue7 = this.spr_u2031_;
         java.lang.Object recoveredValue8 = ((java.util.Hashtable)(recoveredValue7)).get((java.lang.Object)(arg0));
         java.lang.Integer recoveredValue9 = (java.lang.Integer)(recoveredValue8);
         java.lang.String recoveredValue10 = ((java.lang.Integer)(recoveredValue9)).toString();
         int recoveredValue11 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue10));
         return (int)(recoveredValue11);
      }
   }

   private static int spr_u251D__u2511_(byte[] arg0) {
      com.spire.presentation.packages.sprlzia recoveredValue0 = com.spire.presentation.packages.sprsfp.spr_u252C__u2528_((byte[])(arg0));
      int recoveredValue1 = ((com.spire.presentation.packages.sprlzia)(recoveredValue0)).hashCode();
      return (int)(recoveredValue1);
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
}
