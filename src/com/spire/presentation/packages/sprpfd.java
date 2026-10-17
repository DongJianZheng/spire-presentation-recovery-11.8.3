package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprpfd {
   public BigInteger spr_u2026_;
   public BigInteger spr_u203C_;
   public BigInteger spr_u201D_;
   public BigInteger spr_u2031_;

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append(sprsrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u001dl\f") + this.spr_u203C_.toString());
      stringbuffer.append(new StringBuilder().insert(0, sprqxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("a:YuK")).append(this.spr_u2031_.toString()).toString());
      stringbuffer.append(new StringBuilder().insert(0, sprsrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\Il\f")).append(this.spr_u2026_.toString()).toString());
      stringbuffer.append(new StringBuilder().insert(0, sprqxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u001duK")).append(this.spr_u201D_.toString()).toString());
      return stringbuffer.toString();
   }

   public sprpfd() {
   }

   public sprpfd(byte[] abyte) {
      int i = 0;
      byte[] abyte7 = new byte[4];
      boolean flag4 = true;
      byte[] abyte1 = abyte7;
      System.arraycopy(abyte, i, abyte1, 0, 4);
      int j;
      byte[] abyte6 = new byte[j = this.spr_u21A0__u06E9_/* $VF was: spr↠۩ */(abyte1)];
      i += 4;
      boolean flag3 = true;
      byte[] abyte2 = abyte6;
      System.arraycopy(abyte, i, abyte2, 0, j);
      i += j;
      this.spr_u203C_ = new BigInteger(abyte2);
      System.arraycopy(abyte, i, abyte1, 0, 4);
      byte[] abyte5 = new byte[j = this.spr_u21A0__u06E9_/* $VF was: spr↠۩ */(abyte1)];
      i += 4;
      boolean flag2 = true;
      abyte2 = abyte5;
      System.arraycopy(abyte, i, abyte2, 0, j);
      i += j;
      this.spr_u2031_ = new BigInteger(abyte2);
      System.arraycopy(abyte, i, abyte1, 0, 4);
      byte[] abyte4 = new byte[j = this.spr_u21A0__u06E9_/* $VF was: spr↠۩ */(abyte1)];
      i += 4;
      boolean flag1 = true;
      abyte2 = abyte4;
      System.arraycopy(abyte, i, abyte2, 0, j);
      i += j;
      this.spr_u2026_ = new BigInteger(abyte2);
      System.arraycopy(abyte, i, abyte1, 0, 4);
      byte[] abyte3 = new byte[j = this.spr_u21A0__u06E9_/* $VF was: spr↠۩ */(abyte1)];
      i += 4;
      boolean flag = true;
      abyte2 = abyte3;
      System.arraycopy(abyte, i, abyte2, 0, j);
      i += j;
      this.spr_u201D_ = new BigInteger(abyte2);
   }

   public void spr_u2449__u06E9_/* $VF was: spr⑉۩ */(BigInteger biginteger) {
      this.spr_u2026_ = biginteger;
   }

   public void spr_u250B__u06E9_/* $VF was: spr┋۩ */(BigInteger biginteger) {
      this.spr_u203C_ = biginteger;
   }

   public BigInteger spr_u2154__u06E9_/* $VF was: spr⅔۩ */() {
      return this.spr_u201D_;
   }

   public sprpfd(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3) {
      this.spr_u203C_ = biginteger;
      this.spr_u2031_ = biginteger1;
      this.spr_u2026_ = biginteger2;
      this.spr_u201D_ = biginteger3;
   }

   public void spr_u2508__u06E9_/* $VF was: spr┈۩ */(BigInteger biginteger) {
      this.spr_u2031_ = biginteger;
   }

   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      byte[] abyte;
      int i = (abyte = this.spr_u203C_.toByteArray()).length;
      byte[] abyte1;
      int j = (abyte1 = this.spr_u2031_.toByteArray()).length;
      byte[] abyte2;
      int k = (abyte2 = this.spr_u2026_.toByteArray()).length;
      byte[] abyte3;
      int l = (abyte3 = this.spr_u201D_.toByteArray()).length;
      int i1 = 0;
      byte[] abyte5 = new byte[i + j + k + l + 16];
      boolean flag = true;
      byte[] abyte4 = abyte5;
      byte[] abyte8 = this.spr_u222B__u06E9_/* $VF was: spr∫۩ */(i);
      i1 += 4;
      System.arraycopy(abyte8, 0, abyte4, 0, 4);
      System.arraycopy(abyte, 0, abyte4, i1, i);
      i1 += i;
      byte[] abyte7 = this.spr_u222B__u06E9_/* $VF was: spr∫۩ */(j);
      int j1 = i1 + 4;
      System.arraycopy(abyte7, 0, abyte4, i1, 4);
      System.arraycopy(abyte1, 0, abyte4, j1, j);
      i1 = j1 + j;
      byte[] abyte6 = this.spr_u222B__u06E9_/* $VF was: spr∫۩ */(k);
      int k1 = i1 + 4;
      System.arraycopy(abyte6, 0, abyte4, i1, 4);
      System.arraycopy(abyte2, 0, abyte4, k1, k);
      i1 = k1 + k;
      System.arraycopy(this.spr_u222B__u06E9_/* $VF was: spr∫۩ */(l), 0, abyte4, i1, 4);
      i1 += 4;
      System.arraycopy(abyte3, 0, abyte4, i1, l);
      return abyte4;
   }

   public void spr_u2122__u21A1_/* $VF was: spr™↡ */(BigInteger biginteger) {
      this.spr_u201D_ = biginteger;
   }

   public BigInteger spr_u2530__u06E9_/* $VF was: spr┰۩ */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u253C__u00A9_/* $VF was: spr┼© */() {
      return this.spr_u2026_;
   }

   public BigInteger spr_u251F__u06E9_/* $VF was: spr┟۩ */() {
      return this.spr_u2031_;
   }

   private int spr_u21A0__u06E9_(byte[] arg0) {
      if (arg0.length != 4) {
         return -1;
      } else {
         int var2 = 0;

         int var3;
         for(int var10000 = var3 = 3; var10000 >= 0; var10000 = var3) {
            byte var10001 = arg0[var3];
            int var10002 = (3 - var3) * 8;
            --var3;
            var2 += var10001 << var10002;
         }

         return var2;
      }
   }

   private byte[] spr_u222B__u06E9_(int arg0) {
      byte[] var10000 = new byte[4];
      byte var10002 = 1;
      byte[] var2 = var10000;

      int var3;
      for(int var4 = var3 = 0; var4 < 4; var4 = var3) {
         int var10001 = 3 - var3;
         var10002 = (byte)(arg0 >>> var3 * 8);
         ++var3;
         var2[var10001] = var10002;
      }

      return var2;
   }
}
