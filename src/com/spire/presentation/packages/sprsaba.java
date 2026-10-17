package com.spire.presentation.packages;

public class sprsaba extends sprrzaa implements sprgca {
   private byte[] spr_u2031_ = null;

   public void spr_u2527__u322F__u20E0_/* $VF was: spr┧㈯⃠ */(int i, sprdaba sprdaba, sprwvn sprwvn) {
      if (i >= 0) {
         int[] aint = sprdaba.spr_uFEFF__u2014__u322F__u20E0_/* $VF was: spr﻿—㈯⃠ */(i);
         int j = ((sprxiba)sprwvn.get(0)).spr_u2534__u00AE_/* $VF was: spr┴® */().length;
         byte[] abyte = new byte[aint.length * j];
         boolean flag = true;
         this.spr_u2031_ = abyte;

         int a;
         for (int l = a = 0; l < aint.length; l = a) {
            System.arraycopy(((sprxiba)sprwvn.get(aint[a])).spr_u2534__u00AE_/* $VF was: spr┴® */(), 0, this.spr_u2031_, a++ * j, j);
         }
      }
   }

   public sprsaba(int i) {
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2026_ = 2;
   }

   public byte spr_u257A__u2529_/* $VF was: spr╺┩ */(int i, byte j) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(i);
      if (i > this.spr_u00B6_ - 1) {
         this.spr_u00B6_ = i + 1;
      }

      this.spr_u2591__u322C__u20DD_/* $VF was: spr░㈬⃝ */(i);
      byte a = this.spr_u2031_[i];
      this.spr_u2031_[i] = (byte)j;
      return a;
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   public sprsaba() {
      this(10);
   }

   public byte[] spr_u252D__u322C__u20DD_/* $VF was: spr┭㈬⃝ */() {
      byte[] abyte1 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] a = abyte1;
      System.arraycopy(this.spr_u2031_, 0, a, 0, this.spr_u00B6_);
      return a;
   }

   public boolean spr_u2476__u322C__u20DD_/* $VF was: spr⑶㈬⃝ */(byte[] abyte) {
      int a = abyte.length;
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u00B6_ + a);
      System.arraycopy(abyte, 0, this.spr_u2031_, this.spr_u00B6_, a);
      this.spr_u00B6_ += a;
      return a != 0;
   }

   @Override
   public int spr_u2042__u2122_/* $VF was: spr⁂™ */(int i) {
      return (int)Math.ceil((double)this.spr_u00B6_ / i);
   }

   public sprsaba(int i, sprdaba sprdaba, sprpea sprpea) {
      this.spr_u232C__u322C__u20DD_/* $VF was: spr⌬㈬⃝ */(i, sprdaba, sprpea);
      this.spr_u2026_ = 2;
   }

   public boolean spr_u2557__u2529_/* $VF was: spr╗┩ */(byte i) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u00B6_ + 1);
      this.spr_u2031_[this.spr_u00B6_++] = (byte)i;
      return true;
   }

   public void spr_u25A1__u322C__u20DD_/* $VF was: spr□㈬⃝ */(int i, byte j) {
      if (i <= this.spr_u00B6_ && i >= 0) {
         this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u00B6_ + 1);
         System.arraycopy(this.spr_u2031_, i, this.spr_u2031_, i + 1, this.spr_u00B6_ - i);
         this.spr_u2031_[i] = (byte)j;
         this.spr_u00B6_++;
      } else {
         throw new IndexOutOfBoundsException(
            new StringBuilder()
               .insert(0, sprcez.spr_u2156__u201C_/* $VF was: spr⅖“ */("<d\u0011o\r0U"))
               .append(i)
               .append(sprsmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ape9L5\fp"))
               .append(this.spr_u00B6_)
               .toString()
         );
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      byte[] abyte = new byte[10];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u00B6_ = 0;
   }

   @Override
   public sprwvn spr_u2247__u2122_/* $VF was: spr≇™ */(int i) {
      sprwvn sprwvn = new sprwvn();
      int j = 0;

      do {
         byte[] abyte1 = new byte[i];
         boolean flag = true;
         byte[] a = abyte1;
         spraqaa.spr_u222F__u25A4_/* $VF was: spr∯▤ */(a, (byte)((byte)sprljba.spr_u2026_.spr_u2540_/* $VF was: spr╀ */() & 0xFF));
         int k = j + i < this.spr_u00B6_ ? i : this.spr_u00B6_ - j;
         System.arraycopy(this.spr_u2031_, j, a, 0, k);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, new sprxiba(a));
         j += i;
      } while (j < this.spr_u00B6_);

      return sprwvn;
   }

   public sprsaba(String s) {
      this(10);
      this.spr_u251D__u322C__u20DD_/* $VF was: spr┝㈬⃝ */(s);
   }

   public byte spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2591__u322C__u20DD_/* $VF was: spr░㈬⃝ */(i);
      return this.spr_u2031_[i];
   }

   public void spr_u232C__u322C__u20DD_/* $VF was: spr⌬㈬⃝ */(int i, sprdaba sprdaba, sprpea sprpea) {
      int[] aint = sprdaba.spr_uFEFF__u2014__u322F__u20E0_/* $VF was: spr﻿—㈯⃠ */(i);
      int j = sprpea.spr_u250B__u2122_/* $VF was: spr┋™ */(0).spr_u2534__u00AE_/* $VF was: spr┴® */().length;
      byte[] abyte = new byte[aint.length * j];
      boolean flag = true;
      this.spr_u2031_ = abyte;

      int a;
      for (int l = a = 0; l < aint.length; l = a) {
         System.arraycopy(sprpea.spr_u250B__u2122_/* $VF was: spr┋™ */(aint[a]).spr_u2534__u00AE_/* $VF was: spr┴® */(), 0, this.spr_u2031_, a++ * j, j);
      }
   }

   private void spr_u2591__u322C__u20DD_(int i) {
      if (i >= this.spr_u00B6_) {
         throw new IndexOutOfBoundsException(new StringBuilder().insert(0, sprcez.spr_u2156__u201C_("<d\u0011o\r0U")).append(i).append(sprsmr.spr_u2156__u201C_("\u001ape9L5\fp")).append(this.spr_u00B6_).toString());
      }
   }
   private void spr_u2031__u2510_(int i) {
      int length = this.spr_u2031_.length;
      if (i > length) {
         byte[] old = this.spr_u2031_;
         int size = length * 3 / 2 + 1;
         if (size < i) size = i;
         byte[] next = new byte[size];
         System.arraycopy(this.spr_u2031_, 0, next, 0, this.spr_u2031_.length);
         this.spr_u2031_ = next;
      }
   }
}
