package com.spire.presentation.packages;

public class sprhyk implements sprvv {
   public byte spr_u2020_ = 0;
   public byte spr_u2026_;
   public byte[] spr_u203C_;
   public byte[] spr_u201D_ = null;
   public byte[] spr_u2031_;

   public void spr_u00A7__uFE3C_/* $VF was: spr§︼ */(byte[] abyte, byte[] abyte1) {
      int k1 = this.spr_u2026_ = 0;
      byte[] abyte2 = new byte[256];
      boolean flag = true;
      this.spr_u201D_ = abyte2;

      for (int i = 0; k1 < 256; k1 = i) {
         int l1 = i;
         byte b2 = (byte)i;
         i++;
         this.spr_u201D_[l1] = b2;
      }

      int j;
      for (int k = j = 0; k < 768; k = j) {
         this.spr_u2026_ = this.spr_u201D_[this.spr_u2026_ + this.spr_u201D_[j & 0xFF] + abyte[j % abyte.length] & 0xFF];
         byte b0 = this.spr_u201D_[j & 0xFF];
         this.spr_u201D_[j & 0xFF] = this.spr_u201D_[this.spr_u2026_ & 0xFF];
         int i1 = this.spr_u2026_ & 255;
         j++;
         this.spr_u201D_[i1] = b0;
      }

      for (int l = j = 0; l < 768; l = j) {
         this.spr_u2026_ = this.spr_u201D_[this.spr_u2026_ + this.spr_u201D_[j & 0xFF] + abyte1[j % abyte1.length] & 0xFF];
         byte b1 = this.spr_u201D_[j & 0xFF];
         this.spr_u201D_[j & 0xFF] = this.spr_u201D_[this.spr_u2026_ & 0xFF];
         int j1 = this.spr_u2026_ & 255;
         j++;
         this.spr_u201D_[j1] = b1;
      }

      this.spr_u2020_ = 0;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u00A7__uFE3C_/* $VF was: spr§︼ */(this.spr_u2031_, this.spr_u203C_);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprkpk);
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdtd.spr_u2156__u201C_((java.lang.String)(("}E{K\u000baEa_([iYiFm_mY{\u000be^{_(BfHd^lN(Jf\u000bA}"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprkpk recoveredValue5 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(arg1));
      com.spire.presentation.packages.sprkpk recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprbj recoveredValue7 = ((com.spire.presentation.packages.sprkpk)(recoveredValue5)).spr_u25D1_();
      boolean recoveredValue8 = ((java.lang.Object)(recoveredValue7) instanceof com.spire.presentation.packages.sprtpk);
      if (!((recoveredValue8 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprreha.spr_u2156__u201C_((java.lang.String)(("\u000f!\t/y\u00057\u0005-L)\r+\r4\t-\t+\u001fy\u0001,\u001f-L0\u0002:\u0000,\b<L8L2\t "))))));
         throw recoveredValue12;
      }
      com.spire.presentation.packages.sprbj recoveredValue13 = ((com.spire.presentation.packages.sprkpk)(recoveredValue6)).spr_u25D1_();
      com.spire.presentation.packages.sprtpk recoveredValue14 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(recoveredValue13));
      com.spire.presentation.packages.sprtpk recoveredValue15 = recoveredValue14;
      byte[] recoveredValue16 = ((com.spire.presentation.packages.sprkpk)(recoveredValue6)).spr_u252A_();
      ((com.spire.presentation.packages.sprhyk)(this)).spr_u203C_ = recoveredValue16;
      byte[] recoveredValue17 = ((com.spire.presentation.packages.sprhyk)(this)).spr_u203C_;
      if (recoveredValue17 == null) {
         java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdtd.spr_u2156__u201C_((java.lang.String)(("^fXh(YmZ}BzN{\u000b9\u000b|D(\u001c>\u0013(Iq_mX(Dn\u000bA}"))))));
         throw recoveredValue21;
      } else {
         byte[] recoveredValue22 = ((com.spire.presentation.packages.sprhyk)(this)).spr_u203C_;
         int recoveredValue23 = recoveredValue22.length;
         if (recoveredValue23 < 1) {
            java.lang.IllegalArgumentException recoveredValue27 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdtd.spr_u2156__u201C_((java.lang.String)(("^fXh(YmZ}BzN{\u000b9\u000b|D(\u001c>\u0013(Iq_mX(Dn\u000bA}"))))));
            throw recoveredValue27;
         } else {
            byte[] recoveredValue28 = ((com.spire.presentation.packages.sprhyk)(this)).spr_u203C_;
            int recoveredValue29 = recoveredValue28.length;
            if (!(recoveredValue29 <= 768)) {
               java.lang.IllegalArgumentException recoveredValue33 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdtd.spr_u2156__u201C_((java.lang.String)(("^fXh(YmZ}BzN{\u000b9\u000b|D(\u001c>\u0013(Iq_mX(Dn\u000bA}"))))));
               throw recoveredValue33;
            }
            byte[] recoveredValue34 = ((com.spire.presentation.packages.sprtpk)(recoveredValue15)).spr_u2447_();
            ((com.spire.presentation.packages.sprhyk)(this)).spr_u2031_ = recoveredValue34;
            byte[] recoveredValue35 = ((com.spire.presentation.packages.sprhyk)(this)).spr_u2031_;
            byte[] recoveredValue36 = ((com.spire.presentation.packages.sprhyk)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprhyk)(this)).spr_u00A7__uFE3C_((byte[])(recoveredValue35), (byte[])(recoveredValue36));
            java.lang.String recoveredValue38;
            byte[] recoveredValue39;
            int recoveredValue40;
            int recoveredValue47;
            com.spire.presentation.packages.spriil recoveredValue48;
            com.spire.presentation.packages.sprfdl recoveredValue49 = new com.spire.presentation.packages.sprfdl((switch (0) { default -> {
               recoveredValue38 = ((com.spire.presentation.packages.sprhyk)(this)).spr_u2589_();
               recoveredValue39 = ((com.spire.presentation.packages.sprhyk)(this)).spr_u2031_;
               recoveredValue40 = recoveredValue39.length;
               joinrecoveredValue41: {
      if (recoveredValue40 < 32) {
               byte[] recoveredValue42 = ((com.spire.presentation.packages.sprhyk)(this)).spr_u2031_;
               int recoveredValue43 = recoveredValue42.length;
               int recoveredValue44 = (recoveredValue43 * 8);
               recoveredValue47 = (int)(recoveredValue44);
               break joinrecoveredValue41;
            } else {
               recoveredValue47 = (int)(256);
               break joinrecoveredValue41;
            }
            }
               recoveredValue48 = com.spire.presentation.packages.sprlrk.spr_u251C__u2446_((boolean)(arg0));
               yield (java.lang.String)(recoveredValue38);
            } }), (int)(recoveredValue47), (java.lang.Object)(arg1), (com.spire.presentation.packages.spriil)(recoveredValue48));
            com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue49));
            return;
         }
      }
   }

   public sprhyk() {
      this.spr_u2026_ = 0;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0014<\u001a");
   }

   @Override
   public byte spr_u2536_/* $VF was: spr┶ */(byte i) {
      this.spr_u2026_ = this.spr_u201D_[this.spr_u2026_ + this.spr_u201D_[this.spr_u2020_ & 0xFF] & 0xFF];
      byte b0 = this.spr_u201D_[this.spr_u201D_[this.spr_u201D_[this.spr_u2026_ & 0xFF] & 0xFF] + 1 & 0xFF];
      byte b1 = this.spr_u201D_[this.spr_u2020_ & 0xFF];
      this.spr_u201D_[this.spr_u2020_ & 0xFF] = this.spr_u201D_[this.spr_u2026_ & 0xFF];
      this.spr_u201D_[this.spr_u2026_ & 0xFF] = b1;
      this.spr_u2020_ = (byte)(this.spr_u2020_ + 1 & 0xFF);
      return (byte)(i ^ b0);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (i + j > abyte.length) {
         throw new sprddl(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("aEx^|\u000bj^nMmY(_gD(X`Dz_"));
      }

      if (k + j > abyte1.length) {
         throw new sprwjl(sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u0019-\u001c,\u0018y\u000e,\n?\t+L-\u00036L*\u00046\u001e-"));
      }

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         this.spr_u2026_ = this.spr_u201D_[this.spr_u2026_ + this.spr_u201D_[this.spr_u2020_ & 0xFF] & 0xFF];
         byte b0 = this.spr_u201D_[this.spr_u201D_[this.spr_u201D_[this.spr_u2026_ & 0xFF] & 0xFF] + 1 & 0xFF];
         byte b1 = this.spr_u201D_[this.spr_u2020_ & 0xFF];
         this.spr_u201D_[this.spr_u2020_ & 0xFF] = this.spr_u201D_[this.spr_u2026_ & 0xFF];
         this.spr_u201D_[this.spr_u2026_ & 0xFF] = b1;
         this.spr_u2020_ = (byte)(this.spr_u2020_ + 1 & 0xFF);
         int j1 = l + k;
         byte b2 = (byte)(abyte[l + i] ^ b0);
         l++;
         abyte1[j1] = b2;
      }

      return j;
   }
}
