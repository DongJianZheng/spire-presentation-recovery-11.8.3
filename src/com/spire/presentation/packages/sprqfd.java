package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbgo;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprgnd;
import com.spire.presentation.packages.sprigd;
import com.spire.presentation.packages.sprlsa;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruc;
public class sprqfd implements spruc {
   private byte[] spr_u00AE_;
   private static final byte spr_u00A9_ = -121;
   private byte[] spr_u2019_;
   private int spr_u00B6_;
   private byte[] spr_u201C_;
   private static final byte spr_u2018_ = 27;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private sprff spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public void spr_u25A2__uFE3C_/* $VF was: spr▢︼ */(sprt sprt) {
      if (sprt != null && !(sprt instanceof sprnld)) {
         throw new IllegalArgumentException(sprlsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u000e# b.-''c--.:b3'1/*60b(':b7-c &b0'7l"));
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j < 0) {
         throw new IllegalArgumentException(sprbgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("z<WzM}Q<O8\u0019<\u00193\\:X)P+\\}P3I(M}U8W:M5\u0018"));
      }

      int k;
      int l = (k = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */()) - this.spr_u2020_;
      if (j > l) {
         System.arraycopy(abyte, i, this.spr_u2031_, this.spr_u2020_, l);
         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, this.spr_u00AE_, 0);
         this.spr_u2020_ = 0;
         j -= l;
         i += l;

         for (int i1 = j; i1 > k; i1 = j) {
            this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte, i, this.spr_u00AE_, 0);
            j -= k;
            i += k;
         }
      }

      System.arraycopy(abyte, i, this.spr_u2031_, this.spr_u2020_, j);
      this.spr_u2020_ += j;
   }

   public sprqfd(sprff sprff, int i) {
      if (i % 8 != 0) {
         throw new IllegalArgumentException(sprlsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0003\u0000b0+9'c/617b!'c/6.7+3.&b,$cz"));
      }

      if (i > sprff.spr_u257C_/* $VF was: spr╼ */() * 8) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprbgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010x\u001e\u0019.P'\\}T(J)\u0019?\\}U8J.\u00192K}\\,L<U}M2\u0019"))
               .append(sprff.spr_u257C_/* $VF was: spr╼ */() * 8)
               .toString()
         );
      }

      if (sprff.spr_u257C_/* $VF was: spr╼ */() != 8 && sprff.spr_u257C_/* $VF was: spr╼ */() != 16) {
         throw new IllegalArgumentException(sprlsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001.,!(b0+9'c/617b!'c'*6+'1buvc-1brp{b!+71"));
      }

      this.spr_u203C_ = new sprgnd(sprff);
      this.spr_u00B6_ = i / 8;
      byte[] abyte2 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u00AE_ = abyte2;
      byte[] abyte1 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2031_ = abyte1;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2020_ = 0;
   }

   public sprqfd(sprff sprff) {
      this(sprff, sprff.spr_u257C_/* $VF was: spr╼ */() * 8);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         this.spr_u2031_[i++] = 0;
      }

      this.spr_u2020_ = 0;
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      int j = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte1;
      if (this.spr_u2020_ == j) {
         abyte1 = this.spr_u2019_;
      } else {
         new sprigd().spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(this.spr_u2031_, this.spr_u2020_);
         abyte1 = this.spr_u2026_;
      }

      int k;
      for (int l = k = 0; l < this.spr_u00AE_.length; l = k) {
         int i1 = k;
         byte b0 = (byte)(this.spr_u2031_[k] ^ abyte1[k]);
         k++;
         this.spr_u2031_[i1] = b0;
      }

      this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, this.spr_u00AE_, 0);
      System.arraycopy(this.spr_u00AE_, 0, abyte, i, this.spr_u00B6_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u00B6_;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u00B6_;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2020_ == this.spr_u2031_.length) {
         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, this.spr_u00AE_, 0);
         this.spr_u2020_ = 0;
      }

      this.spr_u2031_[this.spr_u2020_++] = (byte)i;
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      this.spr_u25A2__uFE3C_/* $VF was: spr▢︼ */(sprt);
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
      byte[] abyte = new byte[this.spr_u201D_.length];
      boolean flag = true;
      this.spr_u201C_ = abyte;
      this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u201C_, 0);
      this.spr_u2019_ = spr_u222F__uFE3C_/* $VF was: spr∯︼ */(this.spr_u201C_);
      this.spr_u2026_ = spr_u222F__uFE3C_/* $VF was: spr∯︼ */(this.spr_u2019_);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   private static byte[] spr_u222F__uFE3C_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = com.spire.presentation.packages.sprqfd.spr_u25A4__uFE3B_((byte[])(arg0), (byte[])(recoveredValue2));
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = arg0.length;
      if (recoveredValue5 != 16) {
         int recoveredValue6 = (255 & 27);
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = arg0.length;
         int recoveredValue9 = (recoveredValue8 - 1);
         byte recoveredValue10 = recoveredValue2[recoveredValue9];
         int recoveredValue11 = (1 - recoveredValue4);
         int recoveredValue12 = (recoveredValue11 << 3);
         int recoveredValue13 = (recoveredValue7 >>> recoveredValue12);
         int recoveredValue14 = (recoveredValue10 ^ recoveredValue13);
         byte recoveredValue15 = (byte)(recoveredValue14);
         recoveredValue2[recoveredValue9] = recoveredValue15;
         return (byte[])(recoveredValue2);
      } else {
         int recoveredValue16 = (255 & -121);
         int recoveredValue17 = recoveredValue16;
         int recoveredValue18 = arg0.length;
         int recoveredValue19 = (recoveredValue18 - 1);
         byte recoveredValue20 = recoveredValue2[recoveredValue19];
         int recoveredValue21 = (1 - recoveredValue4);
         int recoveredValue22 = (recoveredValue21 << 3);
         int recoveredValue23 = (recoveredValue17 >>> recoveredValue22);
         int recoveredValue24 = (recoveredValue20 ^ recoveredValue23);
         byte recoveredValue25 = (byte)(recoveredValue24);
         recoveredValue2[recoveredValue19] = recoveredValue25;
         return (byte[])(recoveredValue2);
      }
   }

   private static int spr_u25A4__uFE3B_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue2);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = recoveredValue3 + (-1);
         if (recoveredValue6 < 0) {
            return (int)(recoveredValue4);
         } else {
            byte recoveredValue7 = arg0[recoveredValue6];
            int recoveredValue8 = (recoveredValue7 & 255);
            int recoveredValue9 = recoveredValue8;
            int recoveredValue10 = (recoveredValue9 << 1);
            int recoveredValue11 = (recoveredValue10 | recoveredValue4);
            byte recoveredValue12 = (byte)(recoveredValue11);
            arg1[recoveredValue6] = recoveredValue12;
            int recoveredValue13 = (recoveredValue9 >>> 7);
            int recoveredValue14 = (recoveredValue13 & 1);
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (int)(recoveredValue6);
            int recoveredValue17 = (int)(recoveredValue15);
            recoveredValue3 = recoveredValue16;
            recoveredValue4 = recoveredValue17;
            continue looprecoveredValue5;
         }
      }
   }
}
