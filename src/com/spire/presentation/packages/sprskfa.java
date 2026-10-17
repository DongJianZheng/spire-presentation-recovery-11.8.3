package com.spire.presentation.packages;

public class sprskfa extends sprshfa {
   private static final int spr_u2042_ = 1280;
   private static final int spr_u2030_ = 1024;
   private static final int spr_uFE3C_ = 1280;
   private static final int spr_u2023_ = 8388608;
   private static final int spr_u2013_ = 16;
   private final int[] spr_uFEFF__u2014_;
   private static final int spr_u00AC_ = 2048;
   private static final int spr_uFE3B_ = 768;
   private static final int spr_u203B_ = 1536;
   private static final int spr_u00A7_ = 1792;
   private static final int spr_u2046_ = 0;
   private static final int spr_u2019_ = 32768;
   private static final int spr_u00B6_ = 256;
   private static final int spr_u201D_ = 512;

   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1;
      for (int i3 = k1 = 0; i3 < l; i3 = ++k1) {
         int l1 = i + this.spr_u00A9_ * k1;
         int i2 = k1 * j1 + i1;

         int j2;
         for (int l2 = j2 = 0; l2 < k; l2 = j2) {
            int k2 = j2 * ((sprshfa)this).spr_u2019_.spr_u2588__u00A7__uFEFF__u2014_/* $VF was: spr█§﻿— */() + l1;
            int j3 = abyte[k2] & 255;
            k2++;
            double d0 = 1.0 - j3 / 255.0;
            j3 = abyte[k2] & 255;
            k2++;
            double d1 = 1.0 - j3 / 255.0;
            j3 = abyte[k2] & 255;
            k2++;
            double d2 = 1.0 - j3 / 255.0;
            j3 = abyte[k2] & 255;
            k2++;
            double d3 = 1.0 - j3 / 255.0;
            byte b0 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d0) * (1.0 - d3)));
            byte b1 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d1) * (1.0 - d3)));
            byte b2 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d2) * (1.0 - d3)));
            abyte1[i2++] = (byte)(this.spr_uFEFF__u2014_[(b0 & 255) + 0] + this.spr_uFEFF__u2014_[(b1 & 255) + 256] + this.spr_uFEFF__u2014_[(b2 & 255) + 512] >> 16);
            abyte1[i2++] = (byte)(this.spr_uFEFF__u2014_[(b0 & 255) + 768] + this.spr_uFEFF__u2014_[(b1 & 255) + 1024] + this.spr_uFEFF__u2014_[(b2 & 255) + 1280] >> 16);
            j3 = i2++;
            byte b3 = (byte)(this.spr_uFEFF__u2014_[(b0 & 255) + 1280] + this.spr_uFEFF__u2014_[(b1 & 255) + 1536] + this.spr_uFEFF__u2014_[(b2 & 255) + 1792] >> 16);
            j2++;
            abyte1[j3] = b3;
         }
      }
   }

      public sprskfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      int[] recoveredValue1 = new int[2048];
      this.spr_uFEFF__u2014_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 > 255) {
            return;
         } else {
            int[] recoveredValue6 = ((com.spire.presentation.packages.sprskfa)(this)).spr_uFEFF__u2014_;
            int recoveredValue7 = (recoveredValue3 + 0);
            int recoveredValue8 = com.spire.presentation.packages.sprskfa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.299D));
            int recoveredValue9 = (recoveredValue8 * recoveredValue3);
            recoveredValue6[recoveredValue7] = recoveredValue9;
            int[] recoveredValue10 = ((com.spire.presentation.packages.sprskfa)(this)).spr_uFEFF__u2014_;
            int recoveredValue11 = (recoveredValue3 + 256);
            int recoveredValue12 = com.spire.presentation.packages.sprskfa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.587D));
            int recoveredValue13 = (recoveredValue12 * recoveredValue3);
            recoveredValue10[recoveredValue11] = recoveredValue13;
            int[] recoveredValue14 = ((com.spire.presentation.packages.sprskfa)(this)).spr_uFEFF__u2014_;
            int recoveredValue15 = (recoveredValue3 + 512);
            int recoveredValue16 = com.spire.presentation.packages.sprskfa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.114D));
            int recoveredValue17 = (recoveredValue16 * recoveredValue3);
            int recoveredValue18 = (recoveredValue17 + 32768);
            recoveredValue14[recoveredValue15] = recoveredValue18;
            int[] recoveredValue19 = ((com.spire.presentation.packages.sprskfa)(this)).spr_uFEFF__u2014_;
            int recoveredValue20 = (recoveredValue3 + 768);
            int recoveredValue21 = com.spire.presentation.packages.sprskfa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.16874D));
            int recoveredValue22 = -(recoveredValue21);
            int recoveredValue23 = (recoveredValue22 * recoveredValue3);
            recoveredValue19[recoveredValue20] = recoveredValue23;
            int[] recoveredValue24 = ((com.spire.presentation.packages.sprskfa)(this)).spr_uFEFF__u2014_;
            int recoveredValue25 = (recoveredValue3 + 1024);
            int recoveredValue26 = com.spire.presentation.packages.sprskfa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.33126D));
            int recoveredValue27 = -(recoveredValue26);
            int recoveredValue28 = (recoveredValue27 * recoveredValue3);
            recoveredValue24[recoveredValue25] = recoveredValue28;
            int[] recoveredValue29 = ((com.spire.presentation.packages.sprskfa)(this)).spr_uFEFF__u2014_;
            int recoveredValue30 = (recoveredValue3 + 1280);
            int recoveredValue31 = com.spire.presentation.packages.sprskfa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.5D));
            int recoveredValue32 = (recoveredValue31 * recoveredValue3);
            int recoveredValue33 = (recoveredValue32 + 8388608);
            int recoveredValue34 = (recoveredValue33 + 32768);
            int recoveredValue35 = (recoveredValue34 - 1);
            recoveredValue29[recoveredValue30] = recoveredValue35;
            int[] recoveredValue36 = ((com.spire.presentation.packages.sprskfa)(this)).spr_uFEFF__u2014_;
            int recoveredValue37 = (recoveredValue3 + 1536);
            int recoveredValue38 = com.spire.presentation.packages.sprskfa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.41869D));
            int recoveredValue39 = -(recoveredValue38);
            int recoveredValue40 = (recoveredValue39 * recoveredValue3);
            recoveredValue36[recoveredValue37] = recoveredValue40;
            int[] recoveredValue41 = ((com.spire.presentation.packages.sprskfa)(this)).spr_uFEFF__u2014_;
            int recoveredValue42 = (recoveredValue3 + 1792);
            int recoveredValue43 = com.spire.presentation.packages.sprskfa.spr_u253A__u00B6__uFEFF__u2014_((double)(0.08131D));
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
