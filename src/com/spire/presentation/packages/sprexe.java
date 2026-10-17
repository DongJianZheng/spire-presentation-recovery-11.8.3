package com.spire.presentation.packages;

public class sprexe extends sprcye {
   private sprnhf spr_u201D_;
   private int[] spr_u2031_;

   public sprnhf spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode() * 31 + sproze.spr_u215E__u201D_/* $VF was: spr⅞” */(this.spr_u2031_);
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte b0 = 8;
      int i = 1;

      for (sprexe sprexe = this; sprexe.spr_u201D_.spr_u2528_/* $VF was: spr┨ */() > b0; i++) {
         b0 += 8;
         sprexe = this;
      }

      byte[] abyte1 = new byte[this.spr_u2031_.length * i];
      byte b3 = 1;
      byte[] abyte = abyte1;
      i = 0;

      int j;
      byte b1;
      for (int k = j = 0; k < this.spr_u2031_.length; k = ++j) {
         for (byte b2 = b1 = 0; b2 < b0; b2 = b1) {
            int l = i++;
            b3 = (byte)(this.spr_u2031_[j] >>> b1);
            b1 += 8;
            abyte[l] = b3;
         }
      }

      return abyte;
   }

   public sprexe(sprexe sprexe) {
      this.spr_u201D_ = new sprnhf(sprexe.spr_u201D_);
      super.spr_u2031_ = ((sprcye)sprexe).spr_u2031_;
      this.spr_u2031_ = sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(sprexe.spr_u2031_);
   }

   public sprexe(sprnhf sprnhf, int[] aint) {
      this.spr_u201D_ = sprnhf;
      super.spr_u2031_ = aint.length;

      int i;
      for (int j = i = aint.length - 1; j >= 0; j = --i) {
         if (!sprnhf.spr_u250B__u2046_/* $VF was: spr┋⁆ */(aint[i])) {
            throw new ArithmeticException(
               sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bX(Y(Z9\u0014,F?U4\u0014$GmZ\"@mG=Q.]+](Pm[;Q?\u00149\\(\u0014*];Q#\u0014+]#]9QmR$Q!Pc")
            );
         }
      }

      this.spr_u2031_ = sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(aint);
   }

   public int[] spr_u2242__u2046_/* $VF was: spr≂⁆ */() {
      return sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2031_);
   }

   @Override
   public sprcye spr_u2030__u222E_/* $VF was: spr‰∮ */(sprcye sprcye) {
      throw new RuntimeException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("40.\u007f32*3?2?1.:>"));
   }

   public sprexe(sprnhf sprnhf, byte[] abyte) {
      super();
      sprnhf sprnhfx = sprnhf;
      this.spr_u201D_ = new sprnhf(sprnhf);
      byte b0 = 8;

      int i;
      for (i = 1; sprnhfx.spr_u2528_/* $VF was: spr┨ */() > b0; i++) {
         b0 += 8;
         sprnhfx = sprnhf;
      }

      if (abyte.length % i != 0) {
         throw new IllegalArgumentException(
            sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("v4@(\u0014,F?U4\u0014$GmZ\"@mU#\u0014(Z.[)Q)\u0014;Q.@\"Fm[;Q?\u00149\\(\u0014*];Q#\u0014+]#]9QmR$Q!Pc")
         );
      }

      super.spr_u2031_ = abyte.length / i;
      int[] aint = new int[super.spr_u2031_];
      boolean flag = true;
      this.spr_u2031_ = aint;
      i = 0;

      int j;
      for (int k = j = 0; k < this.spr_u2031_.length; k = ++j) {
         byte b1;
         for (byte b2 = b1 = 0; b2 < b0; b2 = b1) {
            int l = this.spr_u2031_[j];
            int j1 = abyte[i] & 255;
            i++;
            int i1 = l | j1 << b1;
            b1 += 8;
            this.spr_u2031_[j] = i1;
         }

         if (!sprnhf.spr_u250B__u2046_/* $VF was: spr┋⁆ */(this.spr_u2031_[j])) {
            throw new IllegalArgumentException(
               sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d#+?\u007f;-(>#\u007f3,z15+z>4\u007f?190>:>\u007f,:9+5-z0,:(\u007f.7?\u007f=6,:4\u007f<646.:z93:6;t")
            );
         }
      }
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      int i;
      for (int j = i = this.spr_u2031_.length - 1; j >= 0; j = --i) {
         if (this.spr_u2031_[i] != 0) {
            return false;
         }
      }

      return true;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();

      int i;
      for (int j1 = i = 0; j1 < this.spr_u2031_.length; j1 = i) {
         int j;
         for (int i1 = j = 0; i1 < this.spr_u201D_.spr_u2528_/* $VF was: spr┨ */(); i1 = ++j) {
            int k = j & 31;
            int l = 1 << k;
            if ((this.spr_u2031_[i] & l) != 0) {
               stringbuffer.append('1');
            } else {
               stringbuffer.append('0');
            }
         }

         i++;
         stringbuffer.append(' ');
      }

      return stringbuffer.toString();
   }

   @Override
   public sprcye spr_u3180__u222D_/* $VF was: sprㆀ∭ */(sprwff sprwff) {
      int[] aint = sprwff.spr_u322F__u20E0__u2021_/* $VF was: spr㈯⃠‡ */();
      if (super.spr_u2031_ != aint.length) {
         throw new ArithmeticException(sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("=Q?Y8@,@$[#\u0014>]7QmU#PmB(W9[?\u0014>]7QmY$G U9W%"));
      }

      int[] aint2 = new int[super.spr_u2031_];
      int l = 1;
      int[] aint1 = aint2;

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         int k = i;
         l = this.spr_u2031_[aint[i]];
         i++;
         aint1[k] = l;
      }

      return new sprexe(this.spr_u201D_, aint1);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprexe)) {
         return false;
      }

      sprexe sprexe = (sprexe)object;
      return !this.spr_u201D_.equals(sprexe.spr_u201D_) ? false : sprydf.spr_u2529__u2020_/* $VF was: spr┩† */(this.spr_u2031_, sprexe.spr_u2031_);
   }
}
