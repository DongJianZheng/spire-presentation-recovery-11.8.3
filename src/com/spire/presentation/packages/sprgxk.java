package com.spire.presentation.packages;

public class sprgxk extends sprsrk {
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private boolean spr_u2026_;
   private byte[] spr_u203C_;
   private sprmr spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u2026_ = true;
      if (sprbj instanceof sprkpk) {
         sprkpk sprkpk;
         byte[] abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */();
         int j = this.spr_u2018_.length - abyte.length;
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2018_, (byte)0);
         System.arraycopy(abyte, 0, this.spr_u2018_, j, abyte.length);
         if ((sprbj = sprkpk.spr_u25D1_/* $VF was: spr◑ */()) != null) {
            this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
         }

         this.spr_u2504_/* $VF was: spr┄ */();
      } else {
         throw new IllegalArgumentException(
            sprphaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007=\u00182\u0002:\ns\u001e2\u001c2\u00036\u001a6\u001cs\u001e2\u001d \u000b7")
         );
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */()).append(sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u001b\b\u0004\u0019")).toString();
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      if (abyte.length - i < this.spr_u257C_/* $VF was: spr╼ */()) {
         throw new sprddl(sprphaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007=\u001e&\u001as\f&\b5\u000b!N'\u0001<N \u0006<\u001c'"));
      }

      if (abyte1.length - j < this.spr_u257C_/* $VF was: spr╼ */()) {
         throw new sprwjl(sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$%? >$k2>6-59p??$p88$\"?"));
      }

      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u257C_/* $VF was: spr╼ */(), abyte1, j);
      return this.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u2026_) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u2031_, 0);
      }

      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2020_ = 0;
   }

   @Override
   public byte spr_u00A7__u06E9_(byte arg0) {
      int recoveredValue0 = this.spr_u2020_;
      if (recoveredValue0 != 0) {
         byte[] recoveredValue1 = this.spr_u203C_;
         int recoveredValue2 = this.spr_u2020_;
         int recoveredValue3 = (recoveredValue2 + 1);
         this.spr_u2020_ = recoveredValue3;
         byte recoveredValue4 = recoveredValue1[recoveredValue2];
         int recoveredValue5 = (recoveredValue4 ^ arg0);
         byte recoveredValue6 = (byte)(recoveredValue5);
         byte recoveredValue7 = recoveredValue6;
         int recoveredValue8 = this.spr_u2020_;
         byte[] recoveredValue9 = this.spr_u2031_;
         int recoveredValue10 = recoveredValue9.length;
         if (recoveredValue8 != recoveredValue10) {
            return (byte)(recoveredValue7);
         } else {
            this.spr_u2020_ = 0;
            return (byte)(recoveredValue7);
         }
      } else {
         this.spr_u257A__u2447_((int)(0));
         this.spr_u2514__u2447_();
         com.spire.presentation.packages.sprmr recoveredValue11 = this.spr_u201D_;
         byte[] recoveredValue12 = this.spr_u2031_;
         byte[] recoveredValue13 = this.spr_u203C_;
         int recoveredValue14 = ((com.spire.presentation.packages.sprmr)(recoveredValue11)).spr_u2543_((byte[])(recoveredValue12), (int)(0), (byte[])(recoveredValue13), (int)(0));
         byte[] recoveredValue15 = this.spr_u203C_;
         int recoveredValue16 = this.spr_u2020_;
         int recoveredValue17 = (recoveredValue16 + 1);
         this.spr_u2020_ = recoveredValue17;
         byte recoveredValue18 = recoveredValue15[recoveredValue16];
         int recoveredValue19 = (recoveredValue18 ^ arg0);
         byte recoveredValue20 = (byte)(recoveredValue19);
         return (byte)(recoveredValue20);
      }
   }

   public sprgxk(sprmr sprmr) {
      super(sprmr);
      this.spr_u201D_ = sprmr;
      byte[] abyte2 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u2018_ = abyte2;
      byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2031_ = abyte1;
      byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   private void spr_u2514__u2447_() {
      return;
   }

   private void spr_u257A__u2447_(int arg0) {
      int recoveredValue0 = arg0;
      int recoveredValue1 = (int)(recoveredValue0);
      looprecoveredValue2: while (true) {
         byte[] recoveredValue3 = ((com.spire.presentation.packages.sprgxk)(this)).spr_u2031_;
         int recoveredValue4 = recoveredValue3.length;
         if (recoveredValue1 >= recoveredValue4) {
            return;
         } else {
            byte[] recoveredValue5 = ((com.spire.presentation.packages.sprgxk)(this)).spr_u2031_;
            int recoveredValue6 = recoveredValue1 + (1);
            byte recoveredValue7 = recoveredValue5[recoveredValue1];
            int recoveredValue8 = (recoveredValue7 + 1);
            byte recoveredValue9 = (byte)(recoveredValue8);
            recoveredValue5[recoveredValue1] = recoveredValue9;
            if (recoveredValue9 == 0) {
               int recoveredValue10 = (int)(recoveredValue6);
               recoveredValue1 = recoveredValue10;
               continue looprecoveredValue2;
            } else {
               return;
            }
         }
      }
   }
}
