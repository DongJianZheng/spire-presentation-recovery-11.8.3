package com.spire.presentation.packages;

import java.security.SecureRandom;

public class spriuk implements spryy {
   private sprhqk spr_u2019_;
   private static final byte[] spr_u00B6_;
   private byte[] spr_u201C_;
   public sprgf spr_u2018_ = sprkkk.spr_u2500__u2446_/* $VF was: spr─⑆ */();
   private sprkpk spr_u2020_;
   private boolean spr_u2026_;
   private sprbj spr_u203C_;
   public byte[] spr_u201D_;
   private SecureRandom spr_u2031_;

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      if (!this.spr_u2026_) {
         throw new IllegalStateException(sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u000eZAG\u000fG\u0015G\u0000B\bT\u0004JAH\u000e\\AY\u0013O\u0011^\b@\u0006"));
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
         this.spr_u2031_.nextBytes(abyte2);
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
      int l = abyte4.length / this.spr_u2019_.spr_u257C_/* $VF was: spr╼ */();
      if (abyte4.length % this.spr_u2019_.spr_u257C_/* $VF was: spr╼ */() != 0) {
         throw new IllegalStateException(
            sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("<m\u0006\"\u001fw\u001ev\u001br\u001egRm\u0014\"\u0010n\u001da\u0019\"\u001eg\u001ce\u0006j")
         );
      }

      this.spr_u2019_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, this.spr_u2020_);

      int i1;
      for (int j2 = i1 = 0; j2 < l; j2 = i1) {
         int j1 = i1 * this.spr_u2019_.spr_u257C_/* $VF was: spr╼ */();
         i1++;
         this.spr_u2019_.spr_u2543_/* $VF was: spr╃ */(abyte5, j1, abyte5, j1);
      }

      abyte8 = new byte[this.spr_u201C_.length + abyte5.length];
      b0 = 1;
      byte[] abyte6 = abyte8;
      System.arraycopy(this.spr_u201C_, 0, abyte6, 0, this.spr_u201C_.length);
      System.arraycopy(abyte5, 0, abyte6, this.spr_u201C_.length, abyte5.length);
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

      sprkpk sprkpk = new sprkpk(this.spr_u203C_, spr_u00B6_);
      int l2 = 0;
      this.spr_u2019_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk);

      for (int l1 = 0; l2 < l + 1; l2 = l1) {
         int i2 = l1 * this.spr_u2019_.spr_u257C_/* $VF was: spr╼ */();
         l1++;
         this.spr_u2019_.spr_u2543_/* $VF was: spr╃ */(abyte7, i2, abyte7, i2);
      }

      return abyte7;
   }

   public spriuk() {
      byte[] abyte = new byte[20];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "RC2";
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u2026_ = (boolean)i;
      this.spr_u2019_ = new sprhqk(new sprpzk());
      sprbj sprbjx;
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk = (sprbgk)sprbj;
         this.spr_u2031_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         sprbjx = sprbj = sprbgk.spr_u25D1_/* $VF was: spr◑ */();
      } else {
         this.spr_u2031_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         sprbjx = sprbj;
      }

      if (sprbjx instanceof sprkpk) {
         this.spr_u2020_ = (sprkpk)sprbj;
         this.spr_u201C_ = this.spr_u2020_.spr_u252A_/* $VF was: spr┪ */();
         this.spr_u203C_ = this.spr_u2020_.spr_u25D1_/* $VF was: spr◑ */();
         if (!this.spr_u2026_) {
            throw new IllegalArgumentException(
               sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "+m\u0007\"\u0001j\u001dw\u001efRl\u001dvRq\u0007r\u0002n\u000b\"\u0013lRK$\"\u0014m\u0000\"\u0007l\u0005p\u0013r\u0002k\u001ce"
               )
            );
         }

         if (this.spr_u201C_ == null || this.spr_u201C_.length != 8) {
            throw new IllegalArgumentException(sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("g7\u000e\b]A@\u000eZA\u0016AA\u0002Z\u0004Z\u0012"));
         }
      } else {
         this.spr_u203C_ = sprbj;
         if (this.spr_u2026_) {
            byte[] abyte = new byte[8];
            boolean flag = true;
            this.spr_u201C_ = abyte;
            this.spr_u2031_.nextBytes(this.spr_u201C_);
            this.spr_u2020_ = new sprkpk(this.spr_u203C_, this.spr_u201C_);
         }
      }
   }

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) throws sprull {
      if (this.spr_u2026_) {
         throw new IllegalStateException(sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u000eZA]\u0004ZAH\u000e\\A[\u000fY\u0013O\u0011^\b@\u0006"));
      }

      if (abyte == null) {
         throw new sprull(sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("<w\u001enRr\u001dk\u001cv\u0017pRc\u0001\"\u0011k\u0002j\u0017p\u0006g\nv"));
      }

      if (j % this.spr_u2019_.spr_u257C_/* $VF was: spr╼ */() != 0) {
         throw new sprull(
            new StringBuilder()
               .insert(0, sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"G\u0011F\u0004\\\u0015K\u0019ZA@\u000eZAC\u0014B\u0015G\u0011B\u0004\u000e\u000eHA"))
               .append(this.spr_u2019_.spr_u257C_/* $VF was: spr╼ */())
               .toString()
         );
      }

      sprkpk sprkpk = new sprkpk(this.spr_u203C_, spr_u00B6_);
      this.spr_u2019_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprkpk);
      byte[] abyte9 = new byte[j];
      byte b0 = 1;
      byte[] abyte1 = abyte9;
      int l1 = 0;
      System.arraycopy(abyte, i, abyte1, 0, j);

      for (int k = 0; l1 < abyte1.length / this.spr_u2019_.spr_u257C_/* $VF was: spr╼ */(); l1 = k) {
         int l = k * this.spr_u2019_.spr_u257C_/* $VF was: spr╼ */();
         k++;
         this.spr_u2019_.spr_u2543_/* $VF was: spr╃ */(abyte1, l, abyte1, l);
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
      this.spr_u201C_ = abyte8;
      abyte9 = new byte[abyte4.length - 8];
      boolean flag = true;
      byte[] abyte5 = abyte9;
      System.arraycopy(abyte4, 0, this.spr_u201C_, 0, 8);
      System.arraycopy(abyte4, 8, abyte5, 0, abyte4.length - 8);
      this.spr_u2020_ = new sprkpk(this.spr_u203C_, this.spr_u201C_);
      this.spr_u2019_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, this.spr_u2020_);
      abyte9 = new byte[abyte5.length];
      flag = true;
      byte[] abyte2 = abyte9;
      System.arraycopy(abyte5, 0, abyte2, 0, abyte5.length);

      int i1;
      for (int j2 = i1 = 0; j2 < abyte2.length / this.spr_u2019_.spr_u257C_/* $VF was: spr╼ */(); j2 = i1) {
         int j1 = i1 * this.spr_u2019_.spr_u257C_/* $VF was: spr╼ */();
         i1++;
         this.spr_u2019_.spr_u2543_/* $VF was: spr╃ */(abyte2, j1, abyte2, j1);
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
         throw new sprull(
            sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "A\u001ag\u0011i\u0001w\u001f\"\u001bl\u0001k\u0016gRa\u001br\u001ag\u0000v\u0017z\u0006\"\u001bqRa\u001dp\u0000w\u0002v\u0017f"
            )
         );
      }

      if (abyte6.length - ((abyte6[0] & 255) + 1) > 7) {
         throw new sprull(
            new StringBuilder()
               .insert(0, sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u000eAAC\u0000@\u0018\u000e\u0011O\u0005\u000e\u0003W\u0015K\u0012\u000eI"))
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
      spr_u00B6_ = abyte;
   }

   private boolean spr_u222C__uFE3C_(byte[] arg0, byte[] arg1) {
      byte[] recoveredValue0 = this.spr_uFE3C__uFE3C_((byte[])(arg0));
      boolean recoveredValue1 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue0), (byte[])(arg1));
      return recoveredValue1;
   }

   private byte[] spr_uFE3C__uFE3C_(byte[] arg0) {
      byte[] recoveredValue0 = new byte[8];
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprgf recoveredValue2 = this.spr_u2018_;
      int recoveredValue3 = arg0.length;
      ((com.spire.presentation.packages.sprgf)(recoveredValue2)).spr_u2449_((byte[])(arg0), (int)(0), (int)(recoveredValue3));
      com.spire.presentation.packages.sprgf recoveredValue4 = this.spr_u2018_;
      byte[] recoveredValue5 = this.spr_u201D_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprgf)(recoveredValue4)).spr_u257E_((byte[])(recoveredValue5), (int)(0));
      byte[] recoveredValue7 = this.spr_u201D_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(8));
      return (byte[])(recoveredValue1);
   }
}
