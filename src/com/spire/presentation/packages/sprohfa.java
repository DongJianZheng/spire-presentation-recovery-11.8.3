package com.spire.presentation.packages;

public abstract class sprohfa extends sprshfa {
   public final sprvna spr_u00A7_;
   public final int spr_u2046_;
   public final int spr_u2019_;
   public final int spr_u00B6_;
   public final int spr_u201D_;
   private byte[][] spr_u2031_;

      public sprohfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6, com.spire.presentation.packages.sprvna arg7) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      if (!(arg7 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue4 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprdwk.spr_u2156__u201C_((java.lang.String)(("\\^ZCLT\u007fPCT[EJ"))))));
         throw recoveredValue4;
      }
      this.spr_u00A7_ = arg7;
      int recoveredValue5 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
      double recoveredValue6 = (double)(recoveredValue5);
      double recoveredValue7 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(2.0D), (double)(recoveredValue6));
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (recoveredValue8 - 1);
      this.spr_u201D_ = recoveredValue9;
      int recoveredValue10 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
      int recoveredValue11 = (8 / recoveredValue10);
      this.spr_u00B6_ = recoveredValue11;
      int recoveredValue12 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
      int recoveredValue13 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
      int recoveredValue14 = (recoveredValue12 / recoveredValue13);
      this.spr_u2046_ = recoveredValue14;
      int recoveredValue15 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
      int recoveredValue16 = (recoveredValue15 / 8);
      this.spr_u2019_ = recoveredValue16;
      return;
   }


   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u251F__u201C__uFEFF__u2014_/* $VF was: spr┟“﻿— */(spr_u258D__u2019__uFEFF__u2014_/* $VF was: spr▍’﻿— */(this.spr_u00A7_, this.spr_u2018_).spr_u2557__u2019_/* $VF was: spr╗’ */());
      }

      int k1;
      for (int k4 = k1 = 0; k4 < l; k4 = k1) {
         int l1;
         int i2 = ((l1 = j + k * this.spr_u2018_) - 1) / 8;
         int j2 = j / 8;
         int k2 = i2 - j2 + 1;
         int l2 = j;
         int i3 = j % 8 / this.spr_u2018_ * this.spr_u2019_;
         int j3 = 0;

         int k3;
         for (int j4 = k3 = 0; j4 < k2; j4 = k3) {
            byte[] abyte2 = this.spr_u2031_[abyte[k3 + this.spr_u00A9_ * k1 + i] & 0xFF];
            int l3;
            int i4 = (l3 = (sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */((l2 + 8) / 8 * 8, l1) - l2) / this.spr_u2018_) * this.spr_u2019_;
            System.arraycopy(abyte2, i3, abyte1, i1 + j3, i4);
            l2 += l3 * this.spr_u2018_;
            i3 = 0;
            k3++;
            j3 += i4;
         }

         k1++;
         i1 += j1;
      }
   }

   public abstract byte[][] spr_u251F__u201C__uFEFF__u2014_/* $VF was: spr┟“﻿— */(int[] aint);
}
