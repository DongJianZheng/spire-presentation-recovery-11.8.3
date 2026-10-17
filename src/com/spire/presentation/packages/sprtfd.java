package com.spire.presentation.packages;


import com.spire.presentation.packages.sprehd;
import com.spire.presentation.packages.sprjl;
import com.spire.presentation.packages.sprrj;
import com.spire.presentation.packages.sprtsa;
public class sprtfd extends sprehd implements sprjl {
   private int[] spr_u2022_;
   private int spr_u00AE_;
   public static final int[] spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private static final int spr_u201D_ = 32;
   private int spr_u2031_;

   static {
      int[] aint = new int[64];
      boolean flag = true;
      aint[0] = 1116352408;
      aint[1] = 1899447441;
      aint[2] = -1245643825;
      aint[3] = -373957723;
      aint[4] = 961987163;
      aint[5] = 1508970993;
      aint[6] = -1841331548;
      aint[7] = -1424204075;
      aint[8] = -670586216;
      aint[9] = 310598401;
      aint[10] = 607225278;
      aint[11] = 1426881987;
      aint[12] = 1925078388;
      aint[13] = -2132889090;
      aint[14] = -1680079193;
      aint[15] = -1046744716;
      aint[16] = -459576895;
      aint[17] = -272742522;
      aint[18] = 264347078;
      aint[19] = 604807628;
      aint[20] = 770255983;
      aint[21] = 1249150122;
      aint[22] = 1555081692;
      aint[23] = 1996064986;
      aint[24] = -1740746414;
      aint[25] = -1473132947;
      aint[26] = -1341970488;
      aint[27] = -1084653625;
      aint[28] = -958395405;
      aint[29] = -710438585;
      aint[30] = 113926993;
      aint[31] = 338241895;
      aint[32] = 666307205;
      aint[33] = 773529912;
      aint[34] = 1294757372;
      aint[35] = 1396182291;
      aint[36] = 1695183700;
      aint[37] = 1986661051;
      aint[38] = -2117940946;
      aint[39] = -1838011259;
      aint[40] = -1564481375;
      aint[41] = -1474664885;
      aint[42] = -1035236496;
      aint[43] = -949202525;
      aint[44] = -778901479;
      aint[45] = -694614492;
      aint[46] = -200395387;
      aint[47] = 275423344;
      aint[48] = 430227734;
      aint[49] = 506948616;
      aint[50] = 659060556;
      aint[51] = 883997877;
      aint[52] = 958139571;
      aint[53] = 1322822218;
      aint[54] = 1537002063;
      aint[55] = 1747873779;
      aint[56] = 1955562222;
      aint[57] = 2024104815;
      aint[58] = -2067236844;
      aint[59] = -1933114872;
      aint[60] = -1866530822;
      aint[61] = -1538233109;
      aint[62] = -1090935817;
      aint[63] = -965641998;
      spr_u00A9_ = aint;
   }

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      int j = abyte[i] << 24 | (abyte[++i] & 255) << 16 | (abyte[++i] & 255) << 8 | abyte[++i] & 255;
      this.spr_u2022_[this.spr_u2018_] = j;
      if (++this.spr_u2018_ == 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprtfd sprtfd = (sprtfd)sprrj;
      this.spr_u2023__u06E9_/* $VF was: spr‣۩ */(sprtfd);
   }

   @Override
   public byte[] spr_u322D__u20DF__uFEFF__u2014_/* $VF was: spr㈭⃟﻿— */() {
      byte[] abyte1 = new byte[52 + this.spr_u2018_ * 4];
      boolean flag = true;
      byte[] abyte = abyte1;
      int j = 0;
      super.spr_u2153__u06E9_/* $VF was: spr⅓۩ */(abyte);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u00AE_, abyte, 16);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201C_, abyte, 20);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_, abyte, 24);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2019_, abyte, 28);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_, abyte, 32);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u00B6_, abyte, 36);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, 40);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2026_, abyte, 44);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2018_, abyte, 48);

      for (int i = 0; j != this.spr_u2018_; j = i) {
         sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2022_[i], abyte, 52 + i++ * 4);
      }

      return abyte;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u00AE_ = 1779033703;
      this.spr_u201C_ = -1150833019;
      this.spr_u2020_ = 1013904242;
      this.spr_u2019_ = -1521486534;
      this.spr_u203C_ = 1359893119;
      this.spr_u00B6_ = -1694144372;
      this.spr_u2031_ = 528734635;
      this.spr_u2026_ = 1541459225;
      this.spr_u2018_ = 0;

      for (int i = 0; j != this.spr_u2022_.length; j = i) {
         this.spr_u2022_[i++] = 0;
      }
   }

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u2018_ > 14) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      this.spr_u2022_[14] = (int)(i >>> 32);
      this.spr_u2022_[15] = (int)(i & -1L);
   }

   public sprtfd(sprtfd sprtfd) {
      super(sprtfd);
      int[] aint = new int[64];
      boolean flag = true;
      this.spr_u2022_ = aint;
      this.spr_u2023__u06E9_/* $VF was: spr‣۩ */(sprtfd);
   }

   public sprtfd(byte[] abyte) {
      super(abyte);
      int j = 0;
      int[] aint1 = new int[64];
      boolean flag = true;
      this.spr_u2022_ = aint1;
      this.spr_u00AE_ = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 16);
      this.spr_u201C_ = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 20);
      this.spr_u2020_ = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 24);
      this.spr_u2019_ = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 28);
      this.spr_u203C_ = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 32);
      this.spr_u00B6_ = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 36);
      this.spr_u2031_ = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 40);
      this.spr_u2026_ = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 44);
      this.spr_u2018_ = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 48);

      for (int i = 0; j != this.spr_u2018_; j = i) {
         int[] aint = this.spr_u2022_;
         int k = i;
         int l = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 52 + i * 4);
         i++;
         aint[k] = l;
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "SHA-256";
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u00AE_, abyte, i);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201C_, abyte, i + 4);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_, abyte, i + 8);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2019_, abyte, i + 12);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_, abyte, i + 16);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u00B6_, abyte, i + 20);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, i + 24);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2026_, abyte, i + 28);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 32;
   }

   public sprtfd() {
      int[] aint = new int[64];
      boolean flag = true;
      this.spr_u2022_ = aint;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i;
      for (int k6 = i = 16; k6 <= 63; k6 = i) {
         int[] aint = this.spr_u2022_;
         int l6 = i;
         int i7 = this.spr_u2103__u06E9_/* $VF was: spr℃۩ */(this.spr_u2022_[i - 2]) + this.spr_u2022_[i - 7] + this.spr_u25A4__u06E9_/* $VF was: spr▤۩ */(this.spr_u2022_[i - 15]) + this.spr_u2022_[i - 16];
         i++;
         aint[l6] = i7;
      }

      i = this.spr_u00AE_;
      int j = this.spr_u201C_;
      int k = this.spr_u2020_;
      int l = this.spr_u2019_;
      int i1 = this.spr_u203C_;
      int j1 = this.spr_u00B6_;
      int k1 = this.spr_u2031_;
      int l1 = this.spr_u2026_;
      int i2 = 0;

      int j2;
      for (int k5 = j2 = 0; k5 < 8; k5 = ++j2) {
         int i5 = l1 + this.spr_u233C__u21A1_/* $VF was: spr⌼↡ */(i1) + this.spr_u2544__u06E9_/* $VF was: spr╄۩ */(i1, j1, k1) + spr_u00A9_[i2] + this.spr_u2022_[i2];
         int k3 = l + i5;
         int i6 = this.spr_u2592__u06E9_/* $VF was: spr▒۩ */(i);
         int j6 = this.spr_u2155__u06E9_/* $VF was: spr⅕۩ */(i, j, k);
         i2++;
         int j5 = i5 + i6 + j6;
         int k4 = k1 + this.spr_u233C__u21A1_/* $VF was: spr⌼↡ */(k3) + this.spr_u2544__u06E9_/* $VF was: spr╄۩ */(k3, i1, j1) + spr_u00A9_[i2] + this.spr_u2022_[i2];
         int i3 = k + k4;
         i6 = this.spr_u2592__u06E9_/* $VF was: spr▒۩ */(j5);
         j6 = this.spr_u2155__u06E9_/* $VF was: spr⅕۩ */(j5, i, j);
         i2++;
         int l4 = k4 + i6 + j6;
         int i4 = j1 + this.spr_u233C__u21A1_/* $VF was: spr⌼↡ */(i3) + this.spr_u2544__u06E9_/* $VF was: spr╄۩ */(i3, k3, i1) + spr_u00A9_[i2] + this.spr_u2022_[i2];
         int k2 = j + i4;
         i6 = this.spr_u2592__u06E9_/* $VF was: spr▒۩ */(l4);
         j6 = this.spr_u2155__u06E9_/* $VF was: spr⅕۩ */(l4, j5, i);
         i2++;
         int j4 = i4 + i6 + j6;
         i1 += this.spr_u233C__u21A1_/* $VF was: spr⌼↡ */(k2) + this.spr_u2544__u06E9_/* $VF was: spr╄۩ */(k2, i3, k3) + spr_u00A9_[i2] + this.spr_u2022_[i2];
         i += i1;
         i6 = this.spr_u2592__u06E9_/* $VF was: spr▒۩ */(j4);
         j6 = this.spr_u2155__u06E9_/* $VF was: spr⅕۩ */(j4, l4, j5);
         i2++;
         i1 += i6 + j6;
         int l3 = k3 + this.spr_u233C__u21A1_/* $VF was: spr⌼↡ */(i) + this.spr_u2544__u06E9_/* $VF was: spr╄۩ */(i, k2, i3) + spr_u00A9_[i2] + this.spr_u2022_[i2];
         l1 = j5 + l3;
         i6 = this.spr_u2592__u06E9_/* $VF was: spr▒۩ */(i1);
         j6 = this.spr_u2155__u06E9_/* $VF was: spr⅕۩ */(i1, j4, l4);
         i2++;
         l = l3 + i6 + j6;
         int j3 = i3 + this.spr_u233C__u21A1_/* $VF was: spr⌼↡ */(l1) + this.spr_u2544__u06E9_/* $VF was: spr╄۩ */(l1, i, k2) + spr_u00A9_[i2] + this.spr_u2022_[i2];
         k1 = l4 + j3;
         i6 = this.spr_u2592__u06E9_/* $VF was: spr▒۩ */(l);
         j6 = this.spr_u2155__u06E9_/* $VF was: spr⅕۩ */(l, i1, j4);
         i2++;
         k = j3 + i6 + j6;
         int l2 = k2 + this.spr_u233C__u21A1_/* $VF was: spr⌼↡ */(k1) + this.spr_u2544__u06E9_/* $VF was: spr╄۩ */(k1, l1, i) + spr_u00A9_[i2] + this.spr_u2022_[i2];
         j1 = j4 + l2;
         i6 = this.spr_u2592__u06E9_/* $VF was: spr▒۩ */(k);
         j6 = this.spr_u2155__u06E9_/* $VF was: spr⅕۩ */(k, l, i1);
         i2++;
         j = l2 + i6 + j6;
         i += this.spr_u233C__u21A1_/* $VF was: spr⌼↡ */(j1) + this.spr_u2544__u06E9_/* $VF was: spr╄۩ */(j1, k1, l1) + spr_u00A9_[i2] + this.spr_u2022_[i2];
         i1 += i;
         i6 = this.spr_u2592__u06E9_/* $VF was: spr▒۩ */(j);
         j6 = this.spr_u2155__u06E9_/* $VF was: spr⅕۩ */(j, k, l);
         i2++;
         i += i6 + j6;
      }

      this.spr_u00AE_ += i;
      this.spr_u201C_ += j;
      this.spr_u2020_ += k;
      this.spr_u2019_ += l;
      this.spr_u203C_ += i1;
      this.spr_u00B6_ += j1;
      this.spr_u2031_ += k1;
      this.spr_u2026_ += l1;
      this.spr_u2018_ = 0;

      for (int l5 = j2 = 0; l5 < 16; l5 = j2) {
         this.spr_u2022_[j2++] = 0;
      }
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprtfd(this);
   }

   private int spr_u233C__u21A1_(int arg0) {
      return (arg0 >>> 6 | arg0 << 26) ^ (arg0 >>> 11 | arg0 << 21) ^ (arg0 >>> 25 | arg0 << 7);
   }

   private int spr_u2544__u06E9_(int arg0, int arg1, int arg2) {
      return arg0 & arg1 ^ ~arg0 & arg2;
   }

   private int spr_u2592__u06E9_(int arg0) {
      return (arg0 >>> 2 | arg0 << 30) ^ (arg0 >>> 13 | arg0 << 19) ^ (arg0 >>> 22 | arg0 << 10);
   }

   private int spr_u2155__u06E9_(int arg0, int arg1, int arg2) {
      return arg0 & arg1 ^ arg0 & arg2 ^ arg1 & arg2;
   }

   private /* synthetic */ void spr_u2023__u06E9_(sprtfd arg0) {
        sprtfd sprtfd2 = arg0;
        sprtfd sprtfd3 = this;
        sprtfd sprtfd4 = arg0;
        sprtfd sprtfd5 = this;
        sprtfd sprtfd6 = arg0;
        super.spr_u2519__u21A1_((sprehd)arg0);
        this.spr_u00AE_ = arg0.spr_u00AE_;
        this.spr_u201C_ = sprtfd6.spr_u201C_;
        sprtfd5.spr_u2020_ = sprtfd6.spr_u2020_;
        sprtfd5.spr_u2019_ = arg0.spr_u2019_;
        this.spr_u203C_ = sprtfd4.spr_u203C_;
        sprtfd3.spr_u00B6_ = sprtfd4.spr_u00B6_;
        sprtfd3.spr_u2031_ = arg0.spr_u2031_;
        this.spr_u2026_ = sprtfd2.spr_u2026_;
        System.arraycopy(sprtfd2.spr_u2022_, 0, this.spr_u2022_, 0, arg0.spr_u2022_.length);
        this.spr_u2018_ = arg0.spr_u2018_;
    }

   private int spr_u2103__u06E9_(int arg0) {
      int recoveredValue0 = (arg0 >>> 17);
      int recoveredValue1 = (arg0 << 15);
      int recoveredValue2 = (recoveredValue0 | recoveredValue1);
      int recoveredValue3 = (arg0 >>> 19);
      int recoveredValue4 = (arg0 << 13);
      int recoveredValue5 = (recoveredValue3 | recoveredValue4);
      int recoveredValue6 = (recoveredValue2 ^ recoveredValue5);
      int recoveredValue7 = (arg0 >>> 10);
      int recoveredValue8 = (recoveredValue6 ^ recoveredValue7);
      return (int)(recoveredValue8);
   }

   private int spr_u25A4__u06E9_(int arg0) {
      int recoveredValue0 = (arg0 >>> 7);
      int recoveredValue1 = (arg0 << 25);
      int recoveredValue2 = (recoveredValue0 | recoveredValue1);
      int recoveredValue3 = (arg0 >>> 18);
      int recoveredValue4 = (arg0 << 14);
      int recoveredValue5 = (recoveredValue3 | recoveredValue4);
      int recoveredValue6 = (recoveredValue2 ^ recoveredValue5);
      int recoveredValue7 = (arg0 >>> 3);
      int recoveredValue8 = (recoveredValue6 ^ recoveredValue7);
      return (int)(recoveredValue8);
   }
}
