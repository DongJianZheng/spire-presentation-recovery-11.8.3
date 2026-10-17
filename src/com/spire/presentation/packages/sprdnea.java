package com.spire.presentation.packages;

public final class sprdnea {
   private static final int[] spr_u2020_;
   private static final int[] spr_u2026_;
   private static final int[] spr_u203C_;
   private static final int[] spr_u201D_;
   private static final int[] spr_u2031_;

   static {
      int[] aint = new int[256];
      boolean flag = true;
      spr_u2026_ = aint;
      aint = new int[256];
      flag = true;
      spr_u201D_ = aint;
      aint = new int[256];
      flag = true;
      spr_u203C_ = aint;
      aint = new int[256];
      flag = true;
      spr_u2020_ = aint;
      aint = new int[256];
      flag = true;
      spr_u2031_ = aint;
      spr_u2520__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┠﻿—﻿— */();
   }

   
       public static /* synthetic */ int[] spr_u2584__u2022_() {
           return spr_u2031_;
       }

   public static int[] spr_u2587__uFE3B_() {
      return spr_u2026_;
   }

   public static int[] spr_u2519__uFE3C_() {
      int[] recoveredValue0 = com.spire.presentation.packages.sprdnea.spr_u2020_;
      return (int[])(recoveredValue0);
   }

   public static int[] spr_u258A__u2031_() {
      int[] recoveredValue0 = com.spire.presentation.packages.sprdnea.spr_u203C_;
      return (int[])(recoveredValue0);
   }

   public static int[] spr_u2503__uFEFF__u2014__uFEFF__u2014_() {
      int[] recoveredValue0 = com.spire.presentation.packages.sprdnea.spr_u201D_;
      return (int[])(recoveredValue0);
   }

   private static void spr_u2520__uFEFF__u2014__uFEFF__u2014_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = -128;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 > 255) {
            return;
         } else {
            int[] recoveredValue6 = com.spire.presentation.packages.sprdnea.spr_u2026_;
            int recoveredValue7 = (104597 * recoveredValue3);
            int recoveredValue8 = (recoveredValue7 + 32768);
            int recoveredValue9 = (recoveredValue8 >> 16);
            recoveredValue6[recoveredValue2] = recoveredValue9;
            int[] recoveredValue10 = com.spire.presentation.packages.sprdnea.spr_u201D_;
            int recoveredValue11 = (132201 * recoveredValue3);
            int recoveredValue12 = (recoveredValue11 + 32768);
            int recoveredValue13 = (recoveredValue12 >> 16);
            recoveredValue10[recoveredValue2] = recoveredValue13;
            int[] recoveredValue14 = com.spire.presentation.packages.sprdnea.spr_u203C_;
            int recoveredValue15 = (-53279 * recoveredValue3);
            recoveredValue14[recoveredValue2] = recoveredValue15;
            int[] recoveredValue16 = com.spire.presentation.packages.sprdnea.spr_u2020_;
            int recoveredValue17 = (-25674 * recoveredValue3);
            int recoveredValue18 = (recoveredValue17 + 32768);
            recoveredValue16[recoveredValue2] = recoveredValue18;
            int[] recoveredValue19 = com.spire.presentation.packages.sprdnea.spr_u2031_;
            int recoveredValue20 = (recoveredValue2 - 16);
            int recoveredValue21 = (76309 * recoveredValue20);
            int recoveredValue22 = (recoveredValue21 + 32768);
            int recoveredValue23 = (recoveredValue22 >> 16);
            int recoveredValue24 = recoveredValue2 + (1);
            recoveredValue19[recoveredValue2] = recoveredValue23;
            int recoveredValue25 = recoveredValue3 + (1);
            int recoveredValue26 = (int)(recoveredValue24);
            int recoveredValue27 = (int)(recoveredValue25);
            int recoveredValue28 = (int)(recoveredValue24);
            recoveredValue2 = recoveredValue26;
            recoveredValue3 = recoveredValue27;
            recoveredValue4 = recoveredValue28;
            continue looprecoveredValue5;
         }
      }
   }
}
