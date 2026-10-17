package com.spire.presentation.packages;

public class sprqafa extends sprshfa {
   private static final int spr_uFE34_ = 32768;
   private final int[] spr_u2042_;
   private static final int spr_u2030_ = 512;
   private static final int spr_uFE3C_ = 8388608;
   private static final int spr_u2023_ = 16;
   private static final int spr_u2013_ = 1280;
   private static final int spr_uFEFF__u2014_ = 1024;
   private static final int spr_u00AC_ = 1280;
   private int spr_uFE3B_;
   private static final int spr_u203B_ = 1536;
   private static final int spr_u00A7_ = 2048;
   private static final int spr_u2046_ = 768;
   private static final int spr_u2019_ = 256;
   private static final int spr_u00B6_ = 0;
   private static final int spr_u201D_ = 1792;

   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1;
      for (int i3 = k1 = 0; i3 < l; i3 = ++k1) {
         int l1 = i + this.spr_u00A9_ * k1;
         int i2 = k1 * j1 + i1;
         int j2 = l1;

         int k2;
         for (int l2 = k2 = 0; l2 < k; l2 = k2) {
            byte b0 = abyte[j2];
            byte b1 = abyte[++j2];
            byte b2 = abyte[++j2];
            j2++;
            j2++;
            abyte1[i2++] = (byte)(this.spr_u2042_[(b0 & 255) + 0] + this.spr_u2042_[(b1 & 255) + 256] + this.spr_u2042_[(b2 & 255) + 512] >> 16);
            abyte1[i2++] = (byte)(this.spr_u2042_[(b0 & 255) + 768] + this.spr_u2042_[(b1 & 255) + 1024] + this.spr_u2042_[(b2 & 255) + 1280] >> 16);
            int j3 = i2++;
            byte b3 = (byte)(this.spr_u2042_[(b0 & 255) + 1280] + this.spr_u2042_[(b1 & 255) + 1536] + this.spr_u2042_[(b2 & 255) + 1792] >> 16);
            k2++;
            abyte1[j3] = b3;
         }
      }
   }

      public sprqafa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      this.spr_uFE3B_ = 4;
      int[] recoveredValue1 = new int[2048];
      this.spr_u2042_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 > 255) {
            return;
         } else {
            int[] recoveredValue6 = ((com.spire.presentation.packages.sprqafa)(this)).spr_u2042_;
            int recoveredValue7 = (recoveredValue3 + 0);
            int recoveredValue8 = com.spire.presentation.packages.sprqafa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.299D));
            int recoveredValue9 = (recoveredValue8 * recoveredValue3);
            recoveredValue6[recoveredValue7] = recoveredValue9;
            int[] recoveredValue10 = ((com.spire.presentation.packages.sprqafa)(this)).spr_u2042_;
            int recoveredValue11 = (recoveredValue3 + 256);
            int recoveredValue12 = com.spire.presentation.packages.sprqafa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.587D));
            int recoveredValue13 = (recoveredValue12 * recoveredValue3);
            recoveredValue10[recoveredValue11] = recoveredValue13;
            int[] recoveredValue14 = ((com.spire.presentation.packages.sprqafa)(this)).spr_u2042_;
            int recoveredValue15 = (recoveredValue3 + 512);
            int recoveredValue16 = com.spire.presentation.packages.sprqafa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.114D));
            int recoveredValue17 = (recoveredValue16 * recoveredValue3);
            int recoveredValue18 = (recoveredValue17 + 32768);
            recoveredValue14[recoveredValue15] = recoveredValue18;
            int[] recoveredValue19 = ((com.spire.presentation.packages.sprqafa)(this)).spr_u2042_;
            int recoveredValue20 = (recoveredValue3 + 768);
            int recoveredValue21 = com.spire.presentation.packages.sprqafa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.16874D));
            int recoveredValue22 = -(recoveredValue21);
            int recoveredValue23 = (recoveredValue22 * recoveredValue3);
            recoveredValue19[recoveredValue20] = recoveredValue23;
            int[] recoveredValue24 = ((com.spire.presentation.packages.sprqafa)(this)).spr_u2042_;
            int recoveredValue25 = (recoveredValue3 + 1024);
            int recoveredValue26 = com.spire.presentation.packages.sprqafa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.33126D));
            int recoveredValue27 = -(recoveredValue26);
            int recoveredValue28 = (recoveredValue27 * recoveredValue3);
            recoveredValue24[recoveredValue25] = recoveredValue28;
            int[] recoveredValue29 = ((com.spire.presentation.packages.sprqafa)(this)).spr_u2042_;
            int recoveredValue30 = (recoveredValue3 + 1280);
            int recoveredValue31 = com.spire.presentation.packages.sprqafa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.5D));
            int recoveredValue32 = (recoveredValue31 * recoveredValue3);
            int recoveredValue33 = (recoveredValue32 + 8388608);
            int recoveredValue34 = (recoveredValue33 + 32768);
            int recoveredValue35 = (recoveredValue34 - 1);
            recoveredValue29[recoveredValue30] = recoveredValue35;
            int[] recoveredValue36 = ((com.spire.presentation.packages.sprqafa)(this)).spr_u2042_;
            int recoveredValue37 = (recoveredValue3 + 1536);
            int recoveredValue38 = com.spire.presentation.packages.sprqafa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.41869D));
            int recoveredValue39 = -(recoveredValue38);
            int recoveredValue40 = (recoveredValue39 * recoveredValue3);
            recoveredValue36[recoveredValue37] = recoveredValue40;
            int[] recoveredValue41 = ((com.spire.presentation.packages.sprqafa)(this)).spr_u2042_;
            int recoveredValue42 = (recoveredValue3 + 1792);
            int recoveredValue43 = com.spire.presentation.packages.sprqafa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.08131D));
            int recoveredValue44 = -(recoveredValue43);
            int recoveredValue45 = (recoveredValue44 * recoveredValue3);
            int recoveredValue46 = recoveredValue3 + (1);
            recoveredValue41[recoveredValue42] = recoveredValue45;
            int recoveredValue47 = (int)(recoveredValue46);
            int recoveredValue48 = (int)(recoveredValue46);
            recoveredValue3 = recoveredValue47;
            recoveredValue4 = recoveredValue48;
            continue looprecoveredValue5;
         }
      }
   }


   
       private static /* synthetic */ int spr_u253A__u00B6__uFEFF__u2014_(double arg0) {
           return (int)(arg0 * 65536.0 + 0.5);
       }
}
