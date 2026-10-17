package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprtjd implements spryn {
   private static final byte[] spr_u2019_;
   private sprnjd spr_u00B6_;
   public byte[] spr_u201C_;
   private sprgnd spr_u2018_;
   private sprt spr_u2020_;
   private SecureRandom spr_u2026_;
   private boolean spr_u203C_;
   public sprlc spr_u201D_ = new sprlid();
   private byte[] spr_u2031_;

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      if (!this.spr_u203C_) {
         throw new IllegalStateException(sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0015/Z2\u00142\u000e2\u001b7\u0013!\u001f?Z=\u0015)Z,\b:\n+\u00135\u001d"));
      }

      int k;
      if ((k = j + 1) % 8 != 0) {
         k += 8 - k % 8;
      }

      byte[] abyte8 = new byte[k];
      byte b0 = 1;
      byte[] abyte1 = abyte8;
      abyte1[0] = (byte)j;
      System.arraycopy(abyte, i, abyte1, 1, j);
      abyte8 = new byte[abyte1.length - j - 1];
      b0 = 1;
      byte[] abyte2 = abyte8;
      if (abyte8.length > 0) {
         this.spr_u2026_.nextBytes(abyte2);
         System.arraycopy(abyte2, 0, abyte1, j + 1, abyte2.length);
      }

      byte[] abyte3 = this.spr_uFE3C__uFE3C_/* $VF was: spr︼︼ */(abyte1);
      abyte8 = new byte[abyte1.length + abyte3.length];
      b0 = 1;
      byte[] abyte4 = abyte8;
      System.arraycopy(abyte1, 0, abyte4, 0, abyte1.length);
      System.arraycopy(abyte3, 0, abyte4, abyte1.length, abyte3.length);
      abyte8 = new byte[abyte4.length];
      b0 = 1;
      byte[] abyte5 = abyte8;
      System.arraycopy(abyte4, 0, abyte5, 0, abyte4.length);
      int l = abyte4.length / this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */();
      if (abyte4.length % this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */() != 0) {
         throw new IllegalStateException(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F/|`e5d4a0d%(/n`j,g#c`d%f'|("));
      }

      this.spr_u2018_.spr_u2510_/* $VF was: spr┐ */(true, this.spr_u00B6_);

      int i1;
      for (int j2 = i1 = 0; j2 < l; j2 = i1) {
         int j1 = i1 * this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */();
         i1++;
         this.spr_u2018_.spr_u2543_/* $VF was: spr╃ */(abyte5, j1, abyte5, j1);
      }

      abyte8 = new byte[this.spr_u2031_.length + abyte5.length];
      b0 = 1;
      byte[] abyte6 = abyte8;
      System.arraycopy(this.spr_u2031_, 0, abyte6, 0, this.spr_u2031_.length);
      System.arraycopy(abyte5, 0, abyte6, this.spr_u2031_.length, abyte5.length);
      abyte8 = new byte[abyte6.length];
      b0 = 1;
      byte[] abyte7 = abyte8;

      int k1;
      for (int k2 = k1 = 0; k2 < abyte6.length; k2 = k1) {
         int i3 = k1;
         b0 = abyte6[abyte6.length - (k1 + 1)];
         k1++;
         abyte7[i3] = b0;
      }

      sprnjd sprnjd = new sprnjd(this.spr_u2020_, spr_u2019_);
      int l2 = 0;
      this.spr_u2018_.spr_u2510_/* $VF was: spr┐ */(true, sprnjd);

      for (int l1 = 0; l2 < l + 1; l2 = l1) {
         int i2 = l1 * this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */();
         l1++;
         this.spr_u2018_.spr_u2543_/* $VF was: spr╃ */(abyte7, i2, abyte7, i2);
      }

      return abyte7;
   }

   public sprtjd() {
      byte[] abyte = new byte[20];
      boolean flag = true;
      this.spr_u201C_ = abyte;
   }

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) throws sprpjd {
      if (this.spr_u203C_) {
         throw new IllegalStateException(sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0015/Z(\u001f/Z=\u0015)Z.\u0014,\b:\n+\u00135\u001d"));
      }

      if (abyte == null) {
         throw new sprpjd(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F5d,(0g)f4m2(!{`k)x(m2|%p4"));
      }

      if (j % this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */() != 0) {
         throw new sprpjd(
            new StringBuilder()
               .insert(0, sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("92\n3\u001f)\u000e>\u0002/Z5\u0015/Z6\u000f7\u000e2\n7\u001f{\u0015=Z"))
               .append(this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */())
               .toString()
         );
      }

      sprnjd sprnjd = new sprnjd(this.spr_u2020_, spr_u2019_);
      this.spr_u2018_.spr_u2510_/* $VF was: spr┐ */(false, sprnjd);
      byte[] abyte9 = new byte[j];
      byte b0 = 1;
      byte[] abyte1 = abyte9;
      int l1 = 0;
      System.arraycopy(abyte, i, abyte1, 0, j);

      for (int k = 0; l1 < abyte1.length / this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */(); l1 = k) {
         int l = k * this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */();
         k++;
         this.spr_u2018_.spr_u2543_/* $VF was: spr╃ */(abyte1, l, abyte1, l);
      }

      abyte9 = new byte[abyte1.length];
      b0 = 1;
      byte[] abyte4 = abyte9;

      int k1;
      for (int i2 = k1 = 0; i2 < abyte1.length; i2 = k1) {
         int k2 = k1;
         b0 = abyte1[abyte1.length - (k1 + 1)];
         k1++;
         abyte4[k2] = b0;
      }

      byte[] abyte8 = new byte[8];
      boolean flag1 = true;
      this.spr_u2031_ = abyte8;
      abyte9 = new byte[abyte4.length - 8];
      boolean flag = true;
      byte[] abyte5 = abyte9;
      System.arraycopy(abyte4, 0, this.spr_u2031_, 0, 8);
      System.arraycopy(abyte4, 8, abyte5, 0, abyte4.length - 8);
      this.spr_u00B6_ = new sprnjd(this.spr_u2020_, this.spr_u2031_);
      this.spr_u2018_.spr_u2510_/* $VF was: spr┐ */(false, this.spr_u00B6_);
      abyte9 = new byte[abyte5.length];
      flag = true;
      byte[] abyte2 = abyte9;
      System.arraycopy(abyte5, 0, abyte2, 0, abyte5.length);

      int i1;
      for (int j2 = i1 = 0; j2 < abyte2.length / this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */(); j2 = i1) {
         int j1 = i1 * this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */();
         i1++;
         this.spr_u2018_.spr_u2543_/* $VF was: spr╃ */(abyte2, j1, abyte2, j1);
      }

      abyte9 = new byte[abyte2.length - 8];
      flag = true;
      byte[] abyte6 = abyte9;
      abyte9 = new byte[8];
      flag = true;
      byte[] abyte7 = abyte9;
      System.arraycopy(abyte2, 0, abyte6, 0, abyte2.length - 8);
      System.arraycopy(abyte2, abyte2.length - 8, abyte7, 0, 8);
      if (!this.spr_u222C__uFE3C_/* $VF was: spr∬︼ */(abyte6, abyte7)) {
         throw new sprpjd(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003`%k+{5e`a.{)l%(#a0`%z4m8|`a3(#g2z5x4m$"));
      }

      if (abyte6.length - ((abyte6[0] & 255) + 1) > 7) {
         throw new sprpjd(
            new StringBuilder()
               .insert(0, sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u00154Z6\u001b5\u0003{\n:\u001e{\u0018\"\u000e>\t{R"))
               .append(abyte6.length - ((abyte6[0] & 255) + 1))
               .append(")")
               .toString()
         );
      }

      abyte8 = new byte[abyte6[0]];
      flag1 = true;
      byte[] abyte3 = abyte8;
      System.arraycopy(abyte6, 1, abyte3, 0, abyte3.length);
      return abyte3;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "RC2";
   }

   static {
      byte[] abyte = new byte[8];
      boolean flag = true;
      abyte[0] = 74;
      abyte[1] = -35;
      abyte[2] = -94;
      abyte[3] = 44;
      abyte[4] = 121;
      abyte[5] = -24;
      abyte[6] = 33;
      abyte[7] = 5;
      spr_u2019_ = abyte;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u203C_ = (boolean)i;
      this.spr_u2018_ = new sprgnd(new sprsmd());
      sprt sprtx;
      if (sprt instanceof spraed) {
         spraed spraed = (spraed)sprt;
         this.spr_u2026_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         sprtx = sprt = spraed.spr_u25D1_/* $VF was: spr◑ */();
      } else {
         this.spr_u2026_ = new SecureRandom();
         sprtx = sprt;
      }

      if (sprtx instanceof sprnjd) {
         this.spr_u00B6_ = (sprnjd)sprt;
         this.spr_u2031_ = this.spr_u00B6_.spr_u252A_/* $VF was: spr┪ */();
         this.spr_u2020_ = this.spr_u00B6_.spr_u25D1_/* $VF was: spr◑ */();
         if (!this.spr_u203C_) {
            throw new IllegalArgumentException(
               sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0002\u0015.Z(\u00124\u000f7\u001e{\u00144\u000e{\t.\n+\u0016\"Z:\u0014{3\rZ=\u0015)Z.\u0014,\b:\n+\u00135\u001d"
               )
            );
         }

         if (this.spr_u2031_ == null || this.spr_u2031_.length != 8) {
            throw new IllegalArgumentException(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0016(){`f/|`0`g#|%|3"));
         }
      } else {
         this.spr_u2020_ = sprt;
         if (this.spr_u203C_) {
            byte[] abyte = new byte[8];
            boolean flag = true;
            this.spr_u2031_ = abyte;
            this.spr_u2026_.nextBytes(this.spr_u2031_);
            this.spr_u00B6_ = new sprnjd(this.spr_u2020_, this.spr_u2031_);
         }
      }
   }

   private boolean spr_u222C__uFE3C_(byte[] arg0, byte[] arg1) {
      byte[] recoveredValue0 = this.spr_uFE3C__uFE3C_((byte[])(arg0));
      boolean recoveredValue1 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue0), (byte[])(arg1));
      return recoveredValue1;
   }

   private byte[] spr_uFE3C__uFE3C_(byte[] arg0) {
      byte[] recoveredValue0 = new byte[8];
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprlc recoveredValue2 = this.spr_u201D_;
      int recoveredValue3 = arg0.length;
      ((com.spire.presentation.packages.sprlc)(recoveredValue2)).spr_u2449_((byte[])(arg0), (int)(0), (int)(recoveredValue3));
      com.spire.presentation.packages.sprlc recoveredValue4 = this.spr_u201D_;
      byte[] recoveredValue5 = this.spr_u201C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprlc)(recoveredValue4)).spr_u257E_((byte[])(recoveredValue5), (int)(0));
      byte[] recoveredValue7 = this.spr_u201C_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(8));
      return (byte[])(recoveredValue1);
   }
}
