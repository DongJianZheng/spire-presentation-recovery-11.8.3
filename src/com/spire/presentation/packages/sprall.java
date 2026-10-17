package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprall {
   public BigInteger spr_u2026_;
   public BigInteger spr_u203C_;
   public BigInteger spr_u201D_;
   public BigInteger spr_u2031_;

   public BigInteger spr_u2154__u06E9_/* $VF was: spr⅔۩ */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u251F__u06E9_/* $VF was: spr┟۩ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2530__u06E9_/* $VF was: spr┰۩ */() {
      return this.spr_u2031_;
   }

   public BigInteger spr_u253C__u00A9_/* $VF was: spr┼© */() {
      return this.spr_u2026_;
   }

   public void spr_u250B__u06E9_/* $VF was: spr┋۩ */(BigInteger biginteger) {
      this.spr_u2031_ = biginteger;
   }

   public sprall(byte[] abyte) {
      int i = 0;
      int k = i + 4;
      int j = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
      byte[] abyte1 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, k, k + j);
      i = k + j;
      this.spr_u2031_ = new BigInteger(abyte1);
      int l = i + 4;
      j = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
      abyte1 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, l, l + j);
      i = l + j;
      this.spr_u201D_ = new BigInteger(abyte1);
      int i1 = i + 4;
      j = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
      abyte1 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i1, i1 + j);
      i = i1 + j;
      this.spr_u2026_ = new BigInteger(abyte1);
      int j1 = i + 4;
      j = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
      abyte1 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, j1, j1 + j);
      i = j1 + j;
      this.spr_u203C_ = new BigInteger(abyte1);
   }

   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      byte[] abyte;
      int i = (abyte = this.spr_u2031_.toByteArray()).length;
      byte[] abyte1;
      int j = (abyte1 = this.spr_u201D_.toByteArray()).length;
      byte[] abyte2;
      int k = (abyte2 = this.spr_u2026_.toByteArray()).length;
      byte[] abyte3;
      int l = (abyte3 = this.spr_u203C_.toByteArray()).length;
      int i1 = 0;
      byte[] abyte5 = new byte[i + j + k + l + 16];
      boolean flag = true;
      byte[] abyte4 = abyte5;
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(i, abyte4, i1);
      i1 += 4;
      System.arraycopy(abyte, 0, abyte4, i1, i);
      i1 += i;
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(j, abyte4, i1);
      i1 += 4;
      System.arraycopy(abyte1, 0, abyte4, i1, j);
      i1 += j;
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(k, abyte4, i1);
      i1 += 4;
      System.arraycopy(abyte2, 0, abyte4, i1, k);
      i1 += k;
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(l, abyte4, i1);
      i1 += 4;
      System.arraycopy(abyte3, 0, abyte4, i1, l);
      i1 += l;
      return abyte4;
   }

   public sprall(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3) {
      this.spr_u2031_ = biginteger;
      this.spr_u201D_ = biginteger1;
      this.spr_u2026_ = biginteger2;
      this.spr_u203C_ = biginteger3;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("7|xm") + this.spr_u2031_.toString());
      stringbuffer.append(new StringBuilder().insert(0, sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("o)WfE")).append(this.spr_u201D_.toString()).toString());
      stringbuffer.append(new StringBuilder().insert(0, sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("H(xm")).append(this.spr_u2026_.toString()).toString());
      stringbuffer.append(new StringBuilder().insert(0, sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0013fE")).append(this.spr_u203C_.toString()).toString());
      return stringbuffer.toString();
   }

   public void spr_u2508__u06E9_/* $VF was: spr┈۩ */(BigInteger biginteger) {
      this.spr_u201D_ = biginteger;
   }

   public void spr_u2122__u21A1_/* $VF was: spr™↡ */(BigInteger biginteger) {
      this.spr_u203C_ = biginteger;
   }

   public sprall() {
   }

   public void spr_u2449__u06E9_/* $VF was: spr⑉۩ */(BigInteger biginteger) {
      this.spr_u2026_ = biginteger;
   }
}
