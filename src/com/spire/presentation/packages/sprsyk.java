package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprsyk implements sprfs {
   private List spr_u2031_;

   @Override
   public void spr_u2013__uFEFF__u2014_/* $VF was: spr–﻿— */(long i, byte[] abyte) {
      long[] along = sprrzk.spr_u25A7__uFE3C_/* $VF was: spr▧︼ */();
      int j = 0;

      for (long k = i; k > 0L; k = i >>>= 1) {
         if ((i & 1L) != 0L) {
            sprrzk.spr_u2578__uFE3B_/* $VF was: spr╸︻ */(along, this.spr_u2444__u2447_/* $VF was: spr⑄⑇ */(j));
         }

         j++;
      }

      sprrzk.spr_u254B__uFE3C_/* $VF was: spr╋︼ */(along, abyte);
   }

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      long[] along = sprrzk.spr_u2553__uFE3B_/* $VF was: spr╓︻ */(abyte);
      if (this.spr_u2031_ == null || 0L == sprrzk.spr_u250D__u201D_/* $VF was: spr┍” */(along, (long[])this.spr_u2031_.get(0))) {
         this.spr_u2031_ = new ArrayList(8);
         this.spr_u2031_.add(along);
      }
   }

   private long[] spr_u2444__u2447_(int arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprsyk)(this)).spr_u2031_;
      int recoveredValue1 = ((java.util.List)(recoveredValue0)).size();
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 >= arg0) {
         java.util.List recoveredValue4 = ((com.spire.presentation.packages.sprsyk)(this)).spr_u2031_;
         java.lang.Object recoveredValue5 = ((java.util.List)(recoveredValue4)).get((int)(arg0));
         long[] recoveredValue6 = (long[])(recoveredValue5);
         long[] recoveredValue7 = (long[])(recoveredValue6);
         return (long[])(recoveredValue7);
      } else {
         java.util.List recoveredValue8 = ((com.spire.presentation.packages.sprsyk)(this)).spr_u2031_;
         java.lang.Object recoveredValue9 = ((java.util.List)(recoveredValue8)).get((int)(recoveredValue3));
         long[] recoveredValue10 = (long[])(recoveredValue9);
         long[] recoveredValue11 = (long[])(recoveredValue10);
         long[] recoveredValue12 = recoveredValue11;
         int recoveredValue13 = (int)(recoveredValue3);
         long[] recoveredValue14 = (long[])(recoveredValue12);
         looprecoveredValue15: while (true) {
            long[] recoveredValue16 = new long[2];
            long[] recoveredValue17 = recoveredValue16;
            com.spire.presentation.packages.sprrzk.spr_u25A7__u2327_((long[])(recoveredValue14), (long[])(recoveredValue17));
            java.util.List recoveredValue18 = ((com.spire.presentation.packages.sprsyk)(this)).spr_u2031_;
            int recoveredValue19 = recoveredValue13 + (1);
            boolean recoveredValue20 = ((java.util.List)(recoveredValue18)).add((java.lang.Object)(recoveredValue17));
            long[] recoveredValue21 = recoveredValue17;
            if (recoveredValue19 < arg0) {
               int recoveredValue22 = (int)(recoveredValue19);
               long[] recoveredValue23 = (long[])(recoveredValue21);
               recoveredValue13 = recoveredValue22;
               recoveredValue14 = recoveredValue23;
               continue looprecoveredValue15;
            } else {
               java.util.List recoveredValue24 = ((com.spire.presentation.packages.sprsyk)(this)).spr_u2031_;
               java.lang.Object recoveredValue25 = ((java.util.List)(recoveredValue24)).get((int)(arg0));
               long[] recoveredValue26 = (long[])(recoveredValue25);
               long[] recoveredValue27 = (long[])(recoveredValue26);
               return (long[])(recoveredValue27);
            }
         }
      }
   }
}
