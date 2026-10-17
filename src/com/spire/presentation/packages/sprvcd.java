package com.spire.presentation.packages;

import java.util.Vector;

public class sprvcd implements sprfi {
   private Vector spr_u2031_;

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      int[] aint = sprdnd.spr_u2514__uFE3C_/* $VF was: spr└︼ */(abyte);
      if (this.spr_u2031_ == null || !sprzra.spr_u2447__u201D_/* $VF was: spr⑇” */(aint, (int[])this.spr_u2031_.elementAt(0))) {
         this.spr_u2031_ = new Vector(8);
         this.spr_u2031_.addElement(aint);
      }
   }

   @Override
   public void spr_u2013__uFEFF__u2014_/* $VF was: spr–﻿— */(long i, byte[] abyte) {
      int[] aint = sprdnd.spr_u2327__uFE3C_/* $VF was: spr⌧︼ */();
      int j = 0;

      for (long k = i; k > 0L; k = i >>>= 1) {
         if ((i & 1L) != 0L) {
            this.spr_u25CF__uFE3C_/* $VF was: spr●︼ */(j);
            sprdnd.spr_u3004__u2021_/* $VF was: spr〄‡ */(aint, (int[])this.spr_u2031_.elementAt(j));
         }

         j++;
      }

      sprdnd.spr_u2589__uFE3B_/* $VF was: spr▉︻ */(aint, abyte);
   }

   private void spr_u25CF__uFE3C_(int arg0) {
      java.util.Vector recoveredValue0 = ((com.spire.presentation.packages.sprvcd)(this)).spr_u2031_;
      int recoveredValue1 = ((java.util.Vector)(recoveredValue0)).size();
      int recoveredValue2 = recoveredValue1;
      if (recoveredValue1 > arg0) {
         return;
      } else {
         java.util.Vector recoveredValue3 = ((com.spire.presentation.packages.sprvcd)(this)).spr_u2031_;
         int recoveredValue4 = (recoveredValue2 - 1);
         java.lang.Object recoveredValue5 = ((java.util.Vector)(recoveredValue3)).elementAt((int)(recoveredValue4));
         int[] recoveredValue6 = (int[])(recoveredValue5);
         int[] recoveredValue7 = (int[])(recoveredValue6);
         int[] recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (int)(recoveredValue2);
         int[] recoveredValue10 = (int[])(recoveredValue8);
         looprecoveredValue11: while (true) {
            int[] recoveredValue12 = com.spire.presentation.packages.sprzra.spr_u2247__u2021_((int[])(recoveredValue10));
            int[] recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprdnd.spr_u3004__u2021_((int[])(recoveredValue13), (int[])(recoveredValue13));
            int recoveredValue14 = recoveredValue9 + (1);
            java.util.Vector recoveredValue15 = ((com.spire.presentation.packages.sprvcd)(this)).spr_u2031_;
            ((java.util.Vector)(recoveredValue15)).addElement((java.lang.Object)(recoveredValue13));
            if (recoveredValue14 <= arg0) {
               int recoveredValue16 = (int)(recoveredValue14);
               int[] recoveredValue17 = (int[])(recoveredValue13);
               recoveredValue9 = recoveredValue16;
               recoveredValue10 = recoveredValue17;
               continue looprecoveredValue11;
            } else {
               return;
            }
         }
      }
   }
}
