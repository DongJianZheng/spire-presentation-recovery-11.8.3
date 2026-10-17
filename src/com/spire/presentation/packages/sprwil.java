package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhel;
import com.spire.presentation.packages.sprhx;
import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprikl;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprvu;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprwil extends sprikl implements sprvu {
   private int spr_u2022_;
   private static final int spr_u00AE_ = -899497514;
   private static final int spr_u00A9_ = 1518500249;
   private static final int spr_u2019_ = 20;
   private int[] spr_u00B6_;
   private static final int spr_u201C_ = -1894007588;
   private static final int spr_u2018_ = 1859775393;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_ = 1732584193;
      this.spr_u2026_ = -271733879;
      this.spr_u2031_ = -1732584194;
      this.spr_u203C_ = 271733878;
      this.spr_u2020_ = -1009589776;
      this.spr_u2022_ = 0;

      for (int i = 0; j != this.spr_u00B6_.length; j = i) {
         this.spr_u00B6_[i++] = 0;
      }
   }

   @Override
   public com.spire.presentation.packages.sprxq spr_u2013__u244A_() {
      com.spire.presentation.packages.spriil recoveredValue0 = ((com.spire.presentation.packages.sprikl)(this)).spr_u2020_;
      com.spire.presentation.packages.sprxq recoveredValue1 = com.spire.presentation.packages.sprhel.spr_u2546__u2449_((com.spire.presentation.packages.sprgf)(this), (int)(128), (com.spire.presentation.packages.spriil)(recoveredValue0));
      return (com.spire.presentation.packages.sprxq)(recoveredValue1);
   }

   public sprwil(sprwil sprwil) {
      super(sprwil);
      int[] aint = new int[80];
      boolean flag = true;
      this.spr_u00B6_ = aint;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
      this.spr_u2122__u2449_/* $VF was: spr™⑉ */(sprwil);
   }

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u2022_ > 14) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      this.spr_u00B6_[14] = (int)(i >>> 32);
      this.spr_u00B6_[15] = (int)i;
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 20;
   }

   @Override
   public byte[] spr_u322D__u20DF__uFEFF__u2014_/* $VF was: spr㈭⃟﻿— */() {
      byte[] abyte1 = new byte[40 + this.spr_u2022_ * 4 + 1];
      boolean flag = true;
      byte[] abyte = abyte1;
      int j = 0;
      super.spr_u2153__u06E9_/* $VF was: spr⅓۩ */(abyte);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201D_, abyte, 16);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2026_, abyte, 20);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, 24);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_, abyte, 28);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_, abyte, 32);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2022_, abyte, 36);

      for (int i = 0; j != this.spr_u2022_; j = i) {
         sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u00B6_[i], abyte, 40 + i++ * 4);
      }

      abyte[abyte.length - 1] = (byte)((sprikl)this).spr_u2020_.ordinal();
      return abyte;
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i;
      for (int j7 = i = 16; j7 < 80; j7 = i) {
         int j = this.spr_u00B6_[i - 3] ^ this.spr_u00B6_[i - 8] ^ this.spr_u00B6_[i - 14] ^ this.spr_u00B6_[i - 16];
         int k7 = i;
         int l7 = j << 1 | j >>> 31;
         i++;
         this.spr_u00B6_[k7] = l7;
      }

      i = this.spr_u201D_;
      int l1 = this.spr_u2026_;
      int k = this.spr_u2031_;
      int l = this.spr_u203C_;
      int i1 = this.spr_u2020_;
      int j1 = 0;

      int k1;
      for (int i5 = k1 = 0; i5 < 4; i5 = k1) {
         int j6 = (i << 5 | i >>> 27) + this.spr_u3004__u06E9_/* $VF was: spr〄۩ */(l1, k, l) + this.spr_u00B6_[j1];
         j1++;
         int i4 = i1 + j6 + 1518500249;
         int i2 = l1 << 30 | l1 >>> 2;
         j6 = (i4 << 5 | i4 >>> 27) + this.spr_u3004__u06E9_/* $VF was: spr〄۩ */(i, i2, k) + this.spr_u00B6_[j1];
         j1++;
         int i3 = l + j6 + 1518500249;
         i = i << 30 | i >>> 2;
         j6 = (i3 << 5 | i3 >>> 27) + this.spr_u3004__u06E9_/* $VF was: spr〄۩ */(i4, i, i2) + this.spr_u00B6_[j1];
         j1++;
         k += j6 + 1518500249;
         i1 = i4 << 30 | i4 >>> 2;
         j6 = (k << 5 | k >>> 27) + this.spr_u3004__u06E9_/* $VF was: spr〄۩ */(i3, i1, i) + this.spr_u00B6_[j1];
         j1++;
         l1 = i2 + j6 + 1518500249;
         l = i3 << 30 | i3 >>> 2;
         j6 = (l1 << 5 | l1 >>> 27) + this.spr_u3004__u06E9_/* $VF was: spr〄۩ */(k, l, i1) + this.spr_u00B6_[j1];
         j1++;
         i += j6 + 1518500249;
         i5 = k << 30;
         k1++;
         k = i5 | k >>> 2;
      }

      for (int j5 = k1 = 0; j5 < 4; j5 = k1) {
         int k6 = (i << 5 | i >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(l1, k, l) + this.spr_u00B6_[j1];
         j1++;
         int j4 = i1 + k6 + 1859775393;
         int j2 = l1 << 30 | l1 >>> 2;
         k6 = (j4 << 5 | j4 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(i, j2, k) + this.spr_u00B6_[j1];
         j1++;
         int j3 = l + k6 + 1859775393;
         i = i << 30 | i >>> 2;
         k6 = (j3 << 5 | j3 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(j4, i, j2) + this.spr_u00B6_[j1];
         j1++;
         k += k6 + 1859775393;
         i1 = j4 << 30 | j4 >>> 2;
         k6 = (k << 5 | k >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(j3, i1, i) + this.spr_u00B6_[j1];
         j1++;
         l1 = j2 + k6 + 1859775393;
         l = j3 << 30 | j3 >>> 2;
         k6 = (l1 << 5 | l1 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(k, l, i1) + this.spr_u00B6_[j1];
         j1++;
         i += k6 + 1859775393;
         j5 = k << 30;
         k1++;
         k = j5 | k >>> 2;
      }

      for (int k5 = k1 = 0; k5 < 4; k5 = k1) {
         int l6 = (i << 5 | i >>> 27) + this.spr_u2532__u06E9_/* $VF was: spr┲۩ */(l1, k, l) + this.spr_u00B6_[j1];
         j1++;
         int k4 = i1 + l6 + -1894007588;
         int k2 = l1 << 30 | l1 >>> 2;
         l6 = (k4 << 5 | k4 >>> 27) + this.spr_u2532__u06E9_/* $VF was: spr┲۩ */(i, k2, k) + this.spr_u00B6_[j1];
         j1++;
         int k3 = l + l6 + -1894007588;
         i = i << 30 | i >>> 2;
         l6 = (k3 << 5 | k3 >>> 27) + this.spr_u2532__u06E9_/* $VF was: spr┲۩ */(k4, i, k2) + this.spr_u00B6_[j1];
         j1++;
         k += l6 + -1894007588;
         i1 = k4 << 30 | k4 >>> 2;
         l6 = (k << 5 | k >>> 27) + this.spr_u2532__u06E9_/* $VF was: spr┲۩ */(k3, i1, i) + this.spr_u00B6_[j1];
         j1++;
         l1 = k2 + l6 + -1894007588;
         l = k3 << 30 | k3 >>> 2;
         l6 = (l1 << 5 | l1 >>> 27) + this.spr_u2532__u06E9_/* $VF was: spr┲۩ */(k, l, i1) + this.spr_u00B6_[j1];
         j1++;
         i += l6 + -1894007588;
         k5 = k << 30;
         k1++;
         k = k5 | k >>> 2;
      }

      for (int l5 = k1 = 0; l5 <= 3; l5 = k1) {
         int i7 = (i << 5 | i >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(l1, k, l) + this.spr_u00B6_[j1];
         j1++;
         int l4 = i1 + i7 + -899497514;
         int l2 = l1 << 30 | l1 >>> 2;
         i7 = (l4 << 5 | l4 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(i, l2, k) + this.spr_u00B6_[j1];
         j1++;
         int l3 = l + i7 + -899497514;
         i = i << 30 | i >>> 2;
         i7 = (l3 << 5 | l3 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(l4, i, l2) + this.spr_u00B6_[j1];
         j1++;
         k += i7 + -899497514;
         i1 = l4 << 30 | l4 >>> 2;
         i7 = (k << 5 | k >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(l3, i1, i) + this.spr_u00B6_[j1];
         j1++;
         l1 = l2 + i7 + -899497514;
         l = l3 << 30 | l3 >>> 2;
         i7 = (l1 << 5 | l1 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(k, l, i1) + this.spr_u00B6_[j1];
         j1++;
         i += i7 + -899497514;
         l5 = k << 30;
         k1++;
         k = l5 | k >>> 2;
      }

      this.spr_u201D_ += i;
      this.spr_u2026_ += l1;
      this.spr_u2031_ += k;
      this.spr_u203C_ += l;
      this.spr_u2020_ += i1;
      this.spr_u2022_ = 0;

      for (int i6 = k1 = 0; i6 < 16; i6 = k1) {
         this.spr_u00B6_[k1++] = 0;
      }
   }

   public sprwil(byte[] abyte) {
      super(abyte);
      int j = 0;
      int[] aint1 = new int[80];
      boolean flag = true;
      this.spr_u00B6_ = aint1;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
      this.spr_u201D_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 16);
      this.spr_u2026_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 20);
      this.spr_u2031_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 24);
      this.spr_u203C_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 28);
      this.spr_u2020_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 32);
      this.spr_u2022_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 36);

      for (int i = 0; j != this.spr_u2022_; j = i) {
         int[] aint = this.spr_u00B6_;
         int k = i;
         int l = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 40 + i * 4);
         i++;
         aint[k] = l;
      }
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprwil(this);
   }

   public sprwil(spriil spriil) {
      super(spriil);
      int[] aint = new int[80];
      boolean flag = true;
      this.spr_u00B6_ = aint;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprwil() {
      this(spriil.spr_u2020_);
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprwil sprwilx;
      sprwil sprwilx__local259_14 = sprwilx = (sprwil)sprhx;
      super.spr_u250A__u2449_/* $VF was: spr┊⑉ */(sprwilx__local259_14);
      this.spr_u2122__u2449_/* $VF was: spr™⑉ */(sprwilx__local259_14);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201D_, abyte, i);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2026_, abyte, i + 4);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, i + 8);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_, abyte, i + 12);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_, abyte, i + 16);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 20;
   }

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      this.spr_u00B6_[this.spr_u2022_] = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
      if (++this.spr_u2022_ == 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "SHA-1";
   }

   private int spr_u3004__u06E9_(int a, int b, int c) {
      return (a & b) | (~a & c);
   }

   private int spr_u2504__u21A1_(int a, int b, int c) {
      return a ^ b ^ c;
   }

   private int spr_u2532__u06E9_(int a, int b, int c) {
      return (a & b) | (a & c) | (b & c);
   }

   private /* synthetic */ void spr_u2122__u2449_(sprwil arg0) {
        sprwil sprwil2 = arg0;
        sprwil sprwil3 = this;
        sprwil sprwil4 = arg0;
        this.spr_u201D_ = arg0.spr_u201D_;
        this.spr_u2026_ = sprwil4.spr_u2026_;
        sprwil3.spr_u2031_ = sprwil4.spr_u2031_;
        sprwil3.spr_u203C_ = arg0.spr_u203C_;
        this.spr_u2020_ = sprwil2.spr_u2020_;
        System.arraycopy(sprwil2.spr_u00B6_, 0, this.spr_u00B6_, 0, arg0.spr_u00B6_.length);
        this.spr_u2022_ = arg0.spr_u2022_;
    }
}
