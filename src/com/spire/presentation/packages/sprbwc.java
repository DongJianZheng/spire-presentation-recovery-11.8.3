package com.spire.presentation.packages;


import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprtj;
public class sprbwc implements sprtj {
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private static long spr_u2026_ = 10L;
   private sprlc spr_u203C_;
   private long spr_u201D_;
   private long spr_u2031_;

   @Override
   public void spr_u250C__uFEFF__u2014_/* $VF was: spr┌﻿— */(byte[] abyte, int i, int j) {
      synchronized (this) {
         int k = 0;
         this.spr_u2449__uFE34_/* $VF was: spr⑉︴ */();
         int l = i + j;

         int i1;
         for (int j1 = i1 = i; j1 != l; j1 = i1) {
            if (k == this.spr_u2020_.length) {
               this.spr_u2449__uFE34_/* $VF was: spr⑉︴ */();
               k = 0;
            }

            int k1 = i1;
            byte b0 = this.spr_u2020_[k];
            k++;
            i1++;
            abyte[k1] = b0;
         }
      }
   }

   @Override
   public void spr_u2120_/* $VF was: spr℠ */(byte[] abyte) {
      this.spr_u250C__uFEFF__u2014_/* $VF was: spr┌﻿— */(abyte, 0, abyte.length);
   }

   @Override
   public void spr_u2580__uFEFF__u2014_/* $VF was: spr▀﻿— */(long i) {
      synchronized (this) {
         this.spr_u257F__uFE34_/* $VF was: spr╿︴ */(i);
         this.spr_u2535__uFE34_/* $VF was: spr┵︴ */(this.spr_u2018_);
         this.spr_u2545__uFE3B_/* $VF was: spr╅︻ */(this.spr_u2018_);
      }
   }

   @Override
   public void spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(byte[] abyte) {
      synchronized (this) {
         this.spr_u2535__uFE34_/* $VF was: spr┵︴ */(abyte);
         this.spr_u2535__uFE34_/* $VF was: spr┵︴ */(this.spr_u2018_);
         this.spr_u2545__uFE3B_/* $VF was: spr╅︻ */(this.spr_u2018_);
      }
   }

   public sprbwc(sprlc sprlc) {
      this.spr_u203C_ = sprlc;
      byte[] abyte1 = new byte[sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      this.spr_u2018_ = abyte1;
      this.spr_u201D_ = 1L;
      byte[] abyte = new byte[sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u2031_ = 1L;
   }

   private void spr_u2535__uFE34_(byte[] arg0) {
      this.spr_u203C_.spr_u2449_(arg0, 0, arg0.length);
   }

   private void spr_u2449__uFE34_() {
      long recoveredValue0 = this.spr_u2031_;
      long recoveredValue1 = (recoveredValue0 + 1L);
      this.spr_u2031_ = recoveredValue1;
      this.spr_u257F__uFE34_((long)(recoveredValue0));
      byte[] recoveredValue2 = this.spr_u2020_;
      this.spr_u2535__uFE34_((byte[])(recoveredValue2));
      byte[] recoveredValue3 = this.spr_u2018_;
      this.spr_u2535__uFE34_((byte[])(recoveredValue3));
      byte[] recoveredValue4 = this.spr_u2020_;
      this.spr_u2545__uFE3B_((byte[])(recoveredValue4));
      long recoveredValue5 = this.spr_u2031_;
      long recoveredValue6 = com.spire.presentation.packages.sprbwc.spr_u2026_;
      long recoveredValue7 = (recoveredValue5 % recoveredValue6);
      int recoveredValue8 = (recoveredValue7 > 0L ? 1 : recoveredValue7 == 0L ? 0 : -1);
      if (recoveredValue8 != 0) {
         return;
      } else {
         this.spr_u2523__uFE34_();
         return;
      }
   }

   private /* synthetic */ void spr_u2545__uFE3B_(byte[] arg0) {
        this.spr_u203C_.spr_u257E_(arg0, 0);
    }

   private void spr_u2523__uFE34_() {
      byte[] recoveredValue0 = this.spr_u2018_;
      this.spr_u2535__uFE34_((byte[])(recoveredValue0));
      long recoveredValue2 = this.spr_u201D_;
      long recoveredValue3 = (recoveredValue2 + 1L);
      this.spr_u201D_ = recoveredValue3;
      this.spr_u257F__uFE34_((long)(recoveredValue2));
      byte[] recoveredValue6 = this.spr_u2018_;
      this.spr_u2545__uFE3B_((byte[])(recoveredValue6));
      return;
   }

   private void spr_u257F__uFE34_(long arg0) {
      int recoveredValue0 = 0;
      long recoveredValue1 = (long)(arg0);
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 == 8) {
            return;
         } else {
            com.spire.presentation.packages.sprlc recoveredValue5 = ((com.spire.presentation.packages.sprbwc)(this)).spr_u203C_;
            int recoveredValue6 = (int)(recoveredValue1);
            byte recoveredValue7 = (byte)(recoveredValue6);
            ((com.spire.presentation.packages.sprlc)(recoveredValue5)).spr_u244A_((byte)(recoveredValue7));
            int recoveredValue8 = recoveredValue2 + (1);
            long recoveredValue9 = (recoveredValue1 >>> 8);
            long recoveredValue10 = recoveredValue9;
            long recoveredValue11 = (long)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue8);
            int recoveredValue13 = (int)(recoveredValue8);
            recoveredValue1 = recoveredValue11;
            recoveredValue2 = recoveredValue12;
            recoveredValue3 = recoveredValue13;
            continue looprecoveredValue4;
         }
      }
   }
}
