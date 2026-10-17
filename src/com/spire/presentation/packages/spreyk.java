package com.spire.presentation.packages;

public class spreyk implements spraq {
   private byte[] spr_u00AE_;
   private byte spr_u00A9_;
   private byte spr_u2019_;
   private byte spr_u00B6_;
   private byte spr_u201C_;
   private byte spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private byte spr_u201D_ = 0;
   private byte spr_u2031_;

   public spreyk() {
      this.spr_u203C_ = null;
      this.spr_u2031_ = 0;
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      if (!(sprbj instanceof sprkpk)) {
         throw new IllegalArgumentException(
            sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0016m\u0018\u0010\u0016|\u0018\u001d\u0012S2I{M:O:P>I>O(\u001d6H(I{T5^7H?X{\\5\u001d\u0012k")
         );
      }

      sprkpk sprkpk;
      sprtpk sprtpk = (sprtpk)(sprkpk = (sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
      if (!(sprkpk.spr_u25D1_/* $VF was: spr◑ */() instanceof sprtpk)) {
         throw new IllegalArgumentException(spruqb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fC\u0019MdC\bMiG'g=.9o;o$k=k;}ic<}=. `*b<j,.(.\"k0"));
      }

      this.spr_u2026_ = sprkpk.spr_u252A_/* $VF was: spr┪ */();
      if (this.spr_u2026_ != null && this.spr_u2026_.length >= 1 && this.spr_u2026_.length <= 768) {
         this.spr_u00AE_ = sprtpk.spr_u2447_/* $VF was: spr⑇ */();
         this.spr_u2504_/* $VF was: spr┄ */();
      } else {
         throw new IllegalArgumentException(sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rp\u000b~vp\u001a~{O>L.T)X(\u001dj\u001d/R{\nm\u0005{_\"I>N{R=\u001d\u0012k"));
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprddl, IllegalStateException {
      if (i + j > abyte.length) {
         throw new sprddl(spruqb.spr_u2156__u201C_/* $VF was: spr⅖“ */("g'~<zil<h/k;.=a&.:f&|="));
      }

      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = i + k;
         k++;
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i1]);
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rp\u000b~vp\u001a~");
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      this.spr_u2031_ = this.spr_u203C_[this.spr_u2031_ + this.spr_u203C_[this.spr_u201D_ & 0xFF] & 0xFF];
      byte b0 = (byte)(i ^ this.spr_u203C_[this.spr_u203C_[this.spr_u203C_[this.spr_u2031_ & 0xFF] & 0xFF] + 1 & 0xFF]);
      this.spr_u201C_ = this.spr_u203C_[this.spr_u201C_ + this.spr_u2019_ & 0xFF];
      this.spr_u2019_ = this.spr_u203C_[this.spr_u2019_ + this.spr_u00B6_ & 0xFF];
      this.spr_u00B6_ = this.spr_u203C_[this.spr_u00B6_ + this.spr_u00A9_ & 0xFF];
      this.spr_u00A9_ = this.spr_u203C_[this.spr_u00A9_ + this.spr_u2031_ + b0 & 0xFF];
      this.spr_u2020_[this.spr_u2018_ & 31] = (byte)(this.spr_u2020_[this.spr_u2018_ & 31] ^ this.spr_u00A9_);
      this.spr_u2020_[this.spr_u2018_ + 1 & 31] = (byte)(this.spr_u2020_[this.spr_u2018_ + 1 & 31] ^ this.spr_u00B6_);
      this.spr_u2020_[this.spr_u2018_ + 2 & 31] = (byte)(this.spr_u2020_[this.spr_u2018_ + 2 & 31] ^ this.spr_u2019_);
      this.spr_u2020_[this.spr_u2018_ + 3 & 31] = (byte)(this.spr_u2020_[this.spr_u2018_ + 3 & 31] ^ this.spr_u201C_);
      this.spr_u2018_ = (byte)(this.spr_u2018_ + 4 & 31);
      byte b1 = this.spr_u203C_[this.spr_u201D_ & 0xFF];
      this.spr_u203C_[this.spr_u201D_ & 0xFF] = this.spr_u203C_[this.spr_u2031_ & 0xFF];
      this.spr_u203C_[this.spr_u2031_ & 0xFF] = b1;
      this.spr_u201D_ = (byte)(this.spr_u201D_ + 1 & 0xFF);
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return 20;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      int j;
      for (int l1 = j = 1; l1 < 25; l1 = j) {
         this.spr_u2031_ = this.spr_u203C_[this.spr_u2031_ + this.spr_u203C_[this.spr_u201D_ & 0xFF] & 0xFF];
         this.spr_u201C_ = this.spr_u203C_[this.spr_u201C_ + this.spr_u2019_ + j & 0xFF];
         this.spr_u2019_ = this.spr_u203C_[this.spr_u2019_ + this.spr_u00B6_ + j & 0xFF];
         this.spr_u00B6_ = this.spr_u203C_[this.spr_u00B6_ + this.spr_u00A9_ + j & 0xFF];
         this.spr_u00A9_ = this.spr_u203C_[this.spr_u00A9_ + this.spr_u2031_ + j & 0xFF];
         this.spr_u2020_[this.spr_u2018_ & 31] = (byte)(this.spr_u2020_[this.spr_u2018_ & 31] ^ this.spr_u00A9_);
         this.spr_u2020_[this.spr_u2018_ + 1 & 31] = (byte)(this.spr_u2020_[this.spr_u2018_ + 1 & 31] ^ this.spr_u00B6_);
         this.spr_u2020_[this.spr_u2018_ + 2 & 31] = (byte)(this.spr_u2020_[this.spr_u2018_ + 2 & 31] ^ this.spr_u2019_);
         this.spr_u2020_[this.spr_u2018_ + 3 & 31] = (byte)(this.spr_u2020_[this.spr_u2018_ + 3 & 31] ^ this.spr_u201C_);
         this.spr_u2018_ = (byte)(this.spr_u2018_ + 4 & 31);
         byte b0 = this.spr_u203C_[this.spr_u201D_ & 0xFF];
         this.spr_u203C_[this.spr_u201D_ & 0xFF] = this.spr_u203C_[this.spr_u2031_ & 0xFF];
         this.spr_u203C_[this.spr_u2031_ & 0xFF] = b0;
         int i2 = this.spr_u201D_ + 1;
         j++;
         this.spr_u201D_ = (byte)(i2 & 0xFF);
      }

      for (int l = j = 0; l < 768; l = j) {
         this.spr_u2031_ = this.spr_u203C_[this.spr_u2031_ + this.spr_u203C_[j & 0xFF] + this.spr_u2020_[j & 31] & 0xFF];
         byte b2 = this.spr_u203C_[j & 0xFF];
         this.spr_u203C_[j & 0xFF] = this.spr_u203C_[this.spr_u2031_ & 0xFF];
         int j1 = this.spr_u2031_ & 255;
         j++;
         this.spr_u203C_[j1] = b2;
      }

      byte[] abyte2 = new byte[20];
      boolean flag = true;
      byte[] abyte1 = abyte2;

      int k;
      for (int i1 = k = 0; i1 < 20; i1 = k) {
         this.spr_u2031_ = this.spr_u203C_[this.spr_u2031_ + this.spr_u203C_[k & 0xFF] & 0xFF];
         abyte1[k] = this.spr_u203C_[this.spr_u203C_[this.spr_u203C_[this.spr_u2031_ & 0xFF] & 0xFF] + 1 & 0xFF];
         byte b1 = this.spr_u203C_[k & 0xFF];
         this.spr_u203C_[k & 0xFF] = this.spr_u203C_[this.spr_u2031_ & 0xFF];
         int k1 = this.spr_u2031_ & 255;
         k++;
         this.spr_u203C_[k1] = b1;
      }

      System.arraycopy(abyte1, 0, abyte, i, abyte1.length);
      this.spr_u2504_/* $VF was: spr┄ */();
      return abyte1.length;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u00A7__uFE3C_/* $VF was: spr§︼ */(this.spr_u00AE_, this.spr_u2026_);
      this.spr_u2018_ = this.spr_u00A9_ = this.spr_u00B6_ = this.spr_u2019_ = this.spr_u201C_ = this.spr_u201D_ = 0;
      int j = 0;
      byte[] abyte = new byte[32];
      boolean flag = true;
      this.spr_u2020_ = abyte;

      for (int i = 0; j < 32; j = i) {
         this.spr_u2020_[i++] = 0;
      }
   }

   private void spr_u00A7__uFE3C_(byte[] arg0, byte[] arg1) {
      ((com.spire.presentation.packages.spreyk)(this)).spr_u2031_ = (byte)(0);
      byte[] recoveredValue0 = new byte[256];
      ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_ = recoveredValue0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 >= 256) {
            int recoveredValue5 = 0;
            int recoveredValue6 = (int)(recoveredValue5);
            int recoveredValue7 = (int)(0);
            looprecoveredValue8: while (true) {
               if (recoveredValue7 >= 768) {
                  int recoveredValue9 = 0;
                  int recoveredValue10 = (int)(recoveredValue9);
                  int recoveredValue11 = (int)(0);
                  looprecoveredValue12: while (true) {
                     if (recoveredValue11 >= 768) {
                        ((com.spire.presentation.packages.spreyk)(this)).spr_u201D_ = (byte)(0);
                        return;
                     } else {
                        byte[] recoveredValue13 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                        byte recoveredValue14 = ((com.spire.presentation.packages.spreyk)(this)).spr_u2031_;
                        byte[] recoveredValue15 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                        int recoveredValue16 = (recoveredValue10 & 255);
                        byte recoveredValue17 = recoveredValue15[recoveredValue16];
                        int recoveredValue18 = (recoveredValue14 + recoveredValue17);
                        int recoveredValue19 = arg1.length;
                        int recoveredValue20 = (recoveredValue10 % recoveredValue19);
                        byte recoveredValue21 = arg1[recoveredValue20];
                        int recoveredValue22 = (recoveredValue18 + recoveredValue21);
                        int recoveredValue23 = (recoveredValue22 & 255);
                        byte recoveredValue24 = recoveredValue13[recoveredValue23];
                        ((com.spire.presentation.packages.spreyk)(this)).spr_u2031_ = recoveredValue24;
                        byte[] recoveredValue25 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                        int recoveredValue26 = (recoveredValue10 & 255);
                        byte recoveredValue27 = recoveredValue25[recoveredValue26];
                        byte recoveredValue28 = recoveredValue27;
                        byte[] recoveredValue29 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                        int recoveredValue30 = (recoveredValue10 & 255);
                        byte[] recoveredValue31 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                        byte recoveredValue32 = ((com.spire.presentation.packages.spreyk)(this)).spr_u2031_;
                        int recoveredValue33 = (recoveredValue32 & 255);
                        byte recoveredValue34 = recoveredValue31[recoveredValue33];
                        recoveredValue29[recoveredValue30] = recoveredValue34;
                        byte[] recoveredValue35 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                        byte recoveredValue36 = ((com.spire.presentation.packages.spreyk)(this)).spr_u2031_;
                        int recoveredValue37 = (recoveredValue36 & 255);
                        int recoveredValue38 = recoveredValue10 + (1);
                        recoveredValue35[recoveredValue37] = recoveredValue28;
                        int recoveredValue39 = (int)(recoveredValue38);
                        int recoveredValue40 = (int)(recoveredValue38);
                        recoveredValue10 = recoveredValue39;
                        recoveredValue11 = recoveredValue40;
                        continue looprecoveredValue12;
                     }
                  }
               } else {
                  byte[] recoveredValue41 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                  byte recoveredValue42 = ((com.spire.presentation.packages.spreyk)(this)).spr_u2031_;
                  byte[] recoveredValue43 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                  int recoveredValue44 = (recoveredValue6 & 255);
                  byte recoveredValue45 = recoveredValue43[recoveredValue44];
                  int recoveredValue46 = (recoveredValue42 + recoveredValue45);
                  int recoveredValue47 = arg0.length;
                  int recoveredValue48 = (recoveredValue6 % recoveredValue47);
                  byte recoveredValue49 = arg0[recoveredValue48];
                  int recoveredValue50 = (recoveredValue46 + recoveredValue49);
                  int recoveredValue51 = (recoveredValue50 & 255);
                  byte recoveredValue52 = recoveredValue41[recoveredValue51];
                  ((com.spire.presentation.packages.spreyk)(this)).spr_u2031_ = recoveredValue52;
                  byte[] recoveredValue53 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                  int recoveredValue54 = (recoveredValue6 & 255);
                  byte recoveredValue55 = recoveredValue53[recoveredValue54];
                  byte recoveredValue56 = recoveredValue55;
                  byte[] recoveredValue57 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                  int recoveredValue58 = (recoveredValue6 & 255);
                  byte[] recoveredValue59 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                  byte recoveredValue60 = ((com.spire.presentation.packages.spreyk)(this)).spr_u2031_;
                  int recoveredValue61 = (recoveredValue60 & 255);
                  byte recoveredValue62 = recoveredValue59[recoveredValue61];
                  recoveredValue57[recoveredValue58] = recoveredValue62;
                  byte[] recoveredValue63 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
                  byte recoveredValue64 = ((com.spire.presentation.packages.spreyk)(this)).spr_u2031_;
                  int recoveredValue65 = (recoveredValue64 & 255);
                  int recoveredValue66 = recoveredValue6 + (1);
                  recoveredValue63[recoveredValue65] = recoveredValue56;
                  int recoveredValue67 = (int)(recoveredValue66);
                  int recoveredValue68 = (int)(recoveredValue66);
                  recoveredValue6 = recoveredValue67;
                  recoveredValue7 = recoveredValue68;
                  continue looprecoveredValue8;
               }
            }
         } else {
            byte[] recoveredValue69 = ((com.spire.presentation.packages.spreyk)(this)).spr_u203C_;
            byte recoveredValue70 = (byte)(recoveredValue2);
            int recoveredValue71 = recoveredValue2 + (1);
            recoveredValue69[recoveredValue2] = recoveredValue70;
            int recoveredValue72 = (int)(recoveredValue71);
            int recoveredValue73 = (int)(recoveredValue71);
            recoveredValue2 = recoveredValue72;
            recoveredValue3 = recoveredValue73;
            continue looprecoveredValue4;
         }
      }
   }
}
