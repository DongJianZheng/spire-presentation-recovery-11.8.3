package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhel;
import com.spire.presentation.packages.sprhx;
import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprikl;
import com.spire.presentation.packages.spriq;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprtyba;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprohl extends sprikl implements spriq {
   public static final int[] spr_u2022_;
   private int[] spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private static final int spr_u2018_ = 32;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u00A9_ > 14) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      this.spr_u00AE_[14] = (int)(i >>> 32);
      this.spr_u00AE_[15] = (int)(i & -1L);
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprohl(this);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "SHA-256";
   }

   public static spriq spr_u258F__u2449_/* $VF was: spr▏⑉ */() {
      return new sprohl();
   }

   public sprohl(spriil spriil) {
      super(spriil);
      int[] aint = new int[64];
      boolean flag = true;
      this.spr_u00AE_ = aint;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public static spriq spr_u2526__u244A_/* $VF was: spr┦⑊ */(byte[] abyte) {
      return new sprohl(abyte);
   }

   @Override
   public byte[] spr_u322D__u20DF__uFEFF__u2014_/* $VF was: spr㈭⃟﻿— */() {
      byte[] abyte1 = new byte[52 + this.spr_u00A9_ * 4 + 1];
      boolean flag = true;
      byte[] abyte = abyte1;
      int j = 0;
      super.spr_u2153__u06E9_/* $VF was: spr⅓۩ */(abyte);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2019_, abyte, 16);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_, abyte, 20);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u00B6_, abyte, 24);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2026_, abyte, 28);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201D_, abyte, 32);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, 36);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_, abyte, 40);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201C_, abyte, 44);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u00A9_, abyte, 48);

      for (int i = 0; j != this.spr_u00A9_; j = i) {
         sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u00AE_[i], abyte, 52 + i++ * 4);
      }

      abyte[abyte.length - 1] = (byte)((sprikl)this).spr_u2020_.ordinal();
      return abyte;
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprohl sprohl = (sprohl)sprhx;
      this.spr_u2503__u2449_/* $VF was: spr┃⑉ */(sprohl);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2019_ = 1779033703;
      this.spr_u2020_ = -1150833019;
      this.spr_u00B6_ = 1013904242;
      this.spr_u2026_ = -1521486534;
      this.spr_u201D_ = 1359893119;
      this.spr_u2031_ = -1694144372;
      this.spr_u203C_ = 528734635;
      this.spr_u201C_ = 1541459225;
      this.spr_u00A9_ = 0;

      for (int i = 0; j != this.spr_u00AE_.length; j = i) {
         this.spr_u00AE_[i++] = 0;
      }
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i;
      for (int k6 = i = 16; k6 <= 63; k6 = i) {
         int[] aint = this.spr_u00AE_;
         int i7 = spr_u2103__u06E9_/* $VF was: spr℃۩ */(this.spr_u00AE_[i - 2]);
         int l6 = i;
         i7 = i7 + this.spr_u00AE_[i - 7] + spr_u25A4__u06E9_/* $VF was: spr▤۩ */(this.spr_u00AE_[i - 15]) + this.spr_u00AE_[i - 16];
         i++;
         aint[l6] = i7;
      }

      i = this.spr_u2019_;
      int j = this.spr_u2020_;
      int k = this.spr_u00B6_;
      int l = this.spr_u2026_;
      int i1 = this.spr_u201D_;
      int j1 = this.spr_u2031_;
      int k1 = this.spr_u203C_;
      int l1 = this.spr_u201C_;
      int i2 = 0;

      int j2;
      for (int k5 = j2 = 0; k5 < 8; k5 = ++j2) {
         int i5 = l1 + spr_u233C__u21A1_/* $VF was: spr⌼↡ */(i1) + spr_u2544__u06E9_/* $VF was: spr╄۩ */(i1, j1, k1) + spr_u2022_[i2] + this.spr_u00AE_[i2];
         int k3 = l + i5;
         int i6 = spr_u2592__u06E9_/* $VF was: spr▒۩ */(i);
         int j6 = spr_u2155__u06E9_/* $VF was: spr⅕۩ */(i, j, k);
         i2++;
         int j5 = i5 + i6 + j6;
         int k4 = k1 + spr_u233C__u21A1_/* $VF was: spr⌼↡ */(k3) + spr_u2544__u06E9_/* $VF was: spr╄۩ */(k3, i1, j1) + spr_u2022_[i2] + this.spr_u00AE_[i2];
         int i3 = k + k4;
         i6 = spr_u2592__u06E9_/* $VF was: spr▒۩ */(j5);
         j6 = spr_u2155__u06E9_/* $VF was: spr⅕۩ */(j5, i, j);
         i2++;
         int l4 = k4 + i6 + j6;
         int i4 = j1 + spr_u233C__u21A1_/* $VF was: spr⌼↡ */(i3) + spr_u2544__u06E9_/* $VF was: spr╄۩ */(i3, k3, i1) + spr_u2022_[i2] + this.spr_u00AE_[i2];
         int k2 = j + i4;
         i6 = spr_u2592__u06E9_/* $VF was: spr▒۩ */(l4);
         j6 = spr_u2155__u06E9_/* $VF was: spr⅕۩ */(l4, j5, i);
         i2++;
         int j4 = i4 + i6 + j6;
         i1 += spr_u233C__u21A1_/* $VF was: spr⌼↡ */(k2) + spr_u2544__u06E9_/* $VF was: spr╄۩ */(k2, i3, k3) + spr_u2022_[i2] + this.spr_u00AE_[i2];
         i += i1;
         i6 = spr_u2592__u06E9_/* $VF was: spr▒۩ */(j4);
         j6 = spr_u2155__u06E9_/* $VF was: spr⅕۩ */(j4, l4, j5);
         i2++;
         i1 += i6 + j6;
         int l3 = k3 + spr_u233C__u21A1_/* $VF was: spr⌼↡ */(i) + spr_u2544__u06E9_/* $VF was: spr╄۩ */(i, k2, i3) + spr_u2022_[i2] + this.spr_u00AE_[i2];
         l1 = j5 + l3;
         i6 = spr_u2592__u06E9_/* $VF was: spr▒۩ */(i1);
         j6 = spr_u2155__u06E9_/* $VF was: spr⅕۩ */(i1, j4, l4);
         i2++;
         l = l3 + i6 + j6;
         int j3 = i3 + spr_u233C__u21A1_/* $VF was: spr⌼↡ */(l1) + spr_u2544__u06E9_/* $VF was: spr╄۩ */(l1, i, k2) + spr_u2022_[i2] + this.spr_u00AE_[i2];
         k1 = l4 + j3;
         i6 = spr_u2592__u06E9_/* $VF was: spr▒۩ */(l);
         j6 = spr_u2155__u06E9_/* $VF was: spr⅕۩ */(l, i1, j4);
         i2++;
         k = j3 + i6 + j6;
         int l2 = k2 + spr_u233C__u21A1_/* $VF was: spr⌼↡ */(k1) + spr_u2544__u06E9_/* $VF was: spr╄۩ */(k1, l1, i) + spr_u2022_[i2] + this.spr_u00AE_[i2];
         j1 = j4 + l2;
         i6 = spr_u2592__u06E9_/* $VF was: spr▒۩ */(k);
         j6 = spr_u2155__u06E9_/* $VF was: spr⅕۩ */(k, l, i1);
         i2++;
         j = l2 + i6 + j6;
         i += spr_u233C__u21A1_/* $VF was: spr⌼↡ */(j1) + spr_u2544__u06E9_/* $VF was: spr╄۩ */(j1, k1, l1) + spr_u2022_[i2] + this.spr_u00AE_[i2];
         i1 += i;
         i6 = spr_u2592__u06E9_/* $VF was: spr▒۩ */(j);
         j6 = spr_u2155__u06E9_/* $VF was: spr⅕۩ */(j, k, l);
         i2++;
         i += i6 + j6;
      }

      this.spr_u2019_ += i;
      this.spr_u2020_ += j;
      this.spr_u00B6_ += k;
      this.spr_u2026_ += l;
      this.spr_u201D_ += i1;
      this.spr_u2031_ += j1;
      this.spr_u203C_ += k1;
      this.spr_u201C_ += l1;
      this.spr_u00A9_ = 0;

      for (int l5 = j2 = 0; l5 < 16; l5 = j2) {
         this.spr_u00AE_[j2++] = 0;
      }
   }

   public sprohl(byte[] abyte) {
      super(abyte);
      int j = 0;
      int[] aint1 = new int[64];
      boolean flag = true;
      this.spr_u00AE_ = aint1;
      this.spr_u2019_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 16);
      this.spr_u2020_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 20);
      this.spr_u00B6_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 24);
      this.spr_u2026_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 28);
      this.spr_u201D_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 32);
      this.spr_u2031_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 36);
      this.spr_u203C_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 40);
      this.spr_u201C_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 44);
      this.spr_u00A9_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 48);

      for (int i = 0; j != this.spr_u00A9_; j = i) {
         int[] aint = this.spr_u00AE_;
         int k = i;
         int l = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 52 + i * 4);
         i++;
         aint[k] = l;
      }
   }

   public static spriq spr_u2550__u2449_/* $VF was: spr═⑉ */(spriil spriil) {
      return new sprohl(spriil);
   }

   public static spriq spr_u250B__u2449_/* $VF was: spr┋⑉ */(sprgf sprgf) {
      if (sprgf instanceof sprohl) {
         return new sprohl((sprohl)sprgf);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "7\f&\f,\u001f \u001be\r,\u000e \u001a1I+\u00061I$\u001f$\u0000)\b'\u0005 I#\u00067I,\u00075\u001c1I1\u00105\fe"
                  )
               )
               .append(sprgf != null ? sprgf.getClass().getName() : "null")
               .toString()
         );
      }
   }

   public sprohl() {
      this(spriil.spr_u2020_);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2019_, abyte, i);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_, abyte, i + 4);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u00B6_, abyte, i + 8);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2026_, abyte, i + 12);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201D_, abyte, i + 16);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, i + 20);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_, abyte, i + 24);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201C_, abyte, i + 28);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 32;
   }

   @Override
   public com.spire.presentation.packages.sprxq spr_u2013__u244A_() {
      com.spire.presentation.packages.spriil recoveredValue0 = ((com.spire.presentation.packages.sprikl)(this)).spr_u2020_;
      com.spire.presentation.packages.sprxq recoveredValue1 = com.spire.presentation.packages.sprhel.spr_u2546__u2449_((com.spire.presentation.packages.sprgf)(this), (int)(256), (com.spire.presentation.packages.spriil)(recoveredValue0));
      return (com.spire.presentation.packages.sprxq)(recoveredValue1);
   }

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
      spr_u2022_ = aint;
   }

   public sprohl(sprohl sprohl) {
      super(sprohl);
      int[] aint = new int[64];
      boolean flag = true;
      this.spr_u00AE_ = aint;
      this.spr_u2503__u2449_/* $VF was: spr┃⑉ */(sprohl);
   }

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      this.spr_u00AE_[this.spr_u00A9_] = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
      if (++this.spr_u00A9_ == 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   private static int spr_u233C__u21A1_(int arg0) {
      return (arg0 >>> 6 | arg0 << 26) ^ (arg0 >>> 11 | arg0 << 21) ^ (arg0 >>> 25 | arg0 << 7);
   }

   private static int spr_u2544__u06E9_(int arg0, int arg1, int arg2) {
      return arg0 & arg1 ^ ~arg0 & arg2;
   }

   private static int spr_u2592__u06E9_(int arg0) {
      return (arg0 >>> 2 | arg0 << 30) ^ (arg0 >>> 13 | arg0 << 19) ^ (arg0 >>> 22 | arg0 << 10);
   }

   private static int spr_u2155__u06E9_(int arg0, int arg1, int arg2) {
      return arg0 & arg1 | arg2 & (arg0 ^ arg1);
   }

   private /* synthetic */ void spr_u2503__u2449_(sprohl arg0) {
        sprohl sprohl2 = arg0;
        sprohl sprohl3 = this;
        sprohl sprohl4 = arg0;
        sprohl sprohl5 = this;
        sprohl sprohl6 = arg0;
        super.spr_u250A__u2449_((sprikl)arg0);
        this.spr_u2019_ = arg0.spr_u2019_;
        this.spr_u2020_ = sprohl6.spr_u2020_;
        sprohl5.spr_u00B6_ = sprohl6.spr_u00B6_;
        sprohl5.spr_u2026_ = arg0.spr_u2026_;
        this.spr_u201D_ = sprohl4.spr_u201D_;
        sprohl3.spr_u2031_ = sprohl4.spr_u2031_;
        sprohl3.spr_u203C_ = arg0.spr_u203C_;
        this.spr_u201C_ = sprohl2.spr_u201C_;
        System.arraycopy(sprohl2.spr_u00AE_, 0, this.spr_u00AE_, 0, arg0.spr_u00AE_.length);
        this.spr_u00A9_ = arg0.spr_u00A9_;
    }

   private static int spr_u25A4__u06E9_(int arg0) {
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

   private static int spr_u2103__u06E9_(int arg0) {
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
}
