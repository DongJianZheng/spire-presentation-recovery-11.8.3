package com.spire.presentation.packages;

import java.security.SecureRandom;

public class spradf extends sprcye {
   private int[] spr_u2031_;

   @Override
   public sprcye spr_u2030__u222E_/* $VF was: spr‰∮ */(sprcye sprcye) {
      if (!(sprcye instanceof spradf)) {
         throw new ArithmeticException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */(")?<.0(\u007f3,z15+z;?931?;z0,:(\u007f\u001d\u0019rms"));
      }

      spradf spradf = (spradf)sprcye;
      if (super.spr_u2031_ != ((sprcye)spradf).spr_u2031_) {
         throw new ArithmeticException(sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001f2\u001d(\u0012|\u00175\t1\u001b(\u00194"));
      }

      int[] aint;
      int i;
      for (int j = i = (aint = sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(((spradf)sprcye).spr_u2031_)).length - 1; j >= 0; j = i) {
         int k = i;
         int l = aint[i] ^ this.spr_u2031_[i];
         i--;
         aint[k] = l;
      }

      return new spradf(super.spr_u2031_, aint);
   }

   public int[] spr_u252D__u2046_/* $VF was: spr┭⁆ */() {
      return this.spr_u2031_;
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

   public sprexe spr_u252B__u222D_/* $VF was: spr┫∭ */(sprnhf sprnhf) {
      int i = sprnhf.spr_u2528_/* $VF was: spr┨ */();
      if (super.spr_u2031_ % i != 0) {
         throw new ArithmeticException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("<51,:(,304\u007f3,z67/5,)683?"));
      }

      int j;
      int[] aint1 = new int[j = super.spr_u2031_ / i];
      boolean flag = true;
      int[] aint = aint1;
      int k = 0;

      int l;
      int i1;
      for (int l1 = l = j - 1; l1 >= 0; l1 = --l) {
         for (int i2 = i1 = sprnhf.spr_u2528_/* $VF was: spr┨ */() - 1; i2 >= 0; i2 = --i1) {
            int j1 = k >>> 5;
            int k1 = k & 31;
            if ((this.spr_u2031_[j1] >>> k1 & 1) == 1) {
               aint[l] ^= 1 << i1;
            }

            k++;
         }
      }

      return new sprexe(sprnhf, aint);
   }

   @Override
   public sprcye spr_u3180__u222D_/* $VF was: sprㆀ∭ */(sprwff sprwff) {
      int[] aint = sprwff.spr_u322F__u20E0__u2021_/* $VF was: spr㈯⃠‡ */();
      if (super.spr_u2031_ != aint.length) {
         throw new ArithmeticException(sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001f2\u001d(\u0012|\u00175\t1\u001b(\u00194"));
      }

      spradf spradf = new spradf(super.spr_u2031_);

      int i;
      for (int j = i = 0; j < aint.length; j = ++i) {
         if ((this.spr_u2031_[aint[i] >> 5] & 1 << (aint[i] & 31)) != 0) {
            spradf.spr_u2031_[i >> 5] = spradf.spr_u2031_[i >> 5] | 1 << (i & 31);
         }
      }

      return spradf;
   }

   public int spr_u2046__u2046_/* $VF was: spr⁆⁆ */(int i) {
      if (i >= super.spr_u2031_) {
         throw new IndexOutOfBoundsException();
      }

      int j = i >> 5;
      int k = i & 31;
      return (this.spr_u2031_[j] & 1 << k) >>> k;
   }

   public spradf(int i) {
      if (i < 0) {
         throw new ArithmeticException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011?8;+3)?\u007f6:48.7t"));
      }

      int[] aint = new int[(super.spr_u2031_ = i) + 31 >> 5];
      boolean flag = true;
      this.spr_u2031_ = aint;
   }

   public spradf(spradf spradf) {
      super.spr_u2031_ = ((sprcye)spradf).spr_u2031_;
      this.spr_u2031_ = sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(spradf.spr_u2031_);
   }

   public int spr_u2595__u2046_/* $VF was: spr▕⁆ */() {
      int i = 0;

      int j;
      for (int j1 = j = 0; j1 < this.spr_u2031_.length; j1 = ++j) {
         int k = this.spr_u2031_[j];

         int l;
         for (int i1 = l = 0; i1 < 32; i1 = l) {
            if ((k & 1) != 0) {
               i++;
            }

            l++;
            k >>>= 1;
         }
      }

      return i;
   }

   public spradf spr_u2587__u2046_/* $VF was: spr▇⁆ */(int i) {
      if (i > super.spr_u2031_) {
         throw new ArithmeticException(sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00132\f=\u00165\u001e|\u00169\u0014;\u000e4"));
      }

      if (i == super.spr_u2031_) {
         return new spradf(this);
      }

      spradf spradf = new spradf(i);
      int j = super.spr_u2031_ - i >> 5;
      int k = super.spr_u2031_ - i & 31;
      int l = i + 31 >> 5;
      int i1 = j;
      if (k != 0) {
         int j1;
         for (int j2 = j1 = 0; j2 < l - 1; j2 = j1) {
            int k2 = j1;
            int l1 = this.spr_u2031_[i1] >>> k | this.spr_u2031_[++i1] << 32 - k;
            j1++;
            spradf.spr_u2031_[k2] = l1;
         }

         int k1 = l - 1;
         int i2 = this.spr_u2031_[i1] >>> k;
         i1++;
         spradf.spr_u2031_[k1] = i2;
         if (i1 < this.spr_u2031_.length) {
            spradf.spr_u2031_[l - 1] = spradf.spr_u2031_[l - 1] | this.spr_u2031_[i1] << 32 - k;
            return spradf;
         }
      } else {
         System.arraycopy(this.spr_u2031_, j, spradf.spr_u2031_, 0, l);
      }

      return spradf;
   }

   public spradf spr_u2042__u2046_/* $VF was: spr⁂⁆ */(int[] aint) {
      int i = aint.length;
      if (aint[i - 1] > super.spr_u2031_) {
         throw new ArithmeticException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("31,>66>\u007f31>:\"\u007f):."));
      }

      spradf spradf = new spradf(i);

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if ((this.spr_u2031_[aint[j] >> 5] & 1 << (aint[j] & 31)) != 0) {
            spradf.spr_u2031_[j >> 5] = spradf.spr_u2031_[j >> 5] | 1 << (j & 31);
         }
      }

      return spradf;
   }

   public spradf(int i, int j, SecureRandom securerandom) {
      if (j > i) {
         throw new ArithmeticException(
            sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ".4\u001f|\u0012=\u00171\u00132\u001d|\r9\u0013;\u0012(Z5\t|\u001d.\u001f=\u000e9\b|\u000e4\u001b2Z(\u00129Z0\u001f2\u001d(\u0012|\u0015:Z*\u001f?\u000e3\br"
            )
         );
      }

      int[] aint2 = new int[(super.spr_u2031_ = i) + 31 >> 5];
      boolean flag = true;
      this.spr_u2031_ = aint2;
      int[] aint1 = new int[i];
      int l1 = 1;
      int[] aint = aint1;

      int k;
      for (int j1 = k = 0; j1 < i; j1 = k) {
         aint[k] = k++;
      }

      k = i;

      int l;
      for (int k1 = l = 0; k1 < j; k1 = l) {
         int i1 = sprfhf.spr_u258D__u2020_/* $VF was: spr▍† */(securerandom, k);
         k--;
         this.spr_u233A__u2046_/* $VF was: spr⌺⁆ */(aint[i1]);
         l1 = aint[k];
         l++;
         aint[i1] = l1;
      }
   }

   public spradf(int i, int[] aint) {
      if (i < 0) {
         throw new ArithmeticException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("4:=>.6,:z3?1=+2"));
      }

      super.spr_u2031_ = i;
      int j = i + 31 >> 5;
      if (aint.length != j) {
         throw new ArithmeticException(sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001f2\u001d(\u0012|\u00175\t1\u001b(\u00194"));
      }

      this.spr_u2031_ = sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(aint);
      int k;
      if ((k = i & 31) != 0) {
         this.spr_u2031_[j - 1] = this.spr_u2031_[j - 1] & (1 << k) - 1;
      }
   }

   @Override
   public int hashCode() {
      int i = super.spr_u2031_;
      return super.spr_u2031_ * 31 + sproze.spr_u215E__u201D_/* $VF was: spr⅞” */(this.spr_u2031_);
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      int i = super.spr_u2031_ + 7 >> 3;
      return sprfdf.spr_u21AE__u2020_/* $VF was: spr↮† */(this.spr_u2031_, i);
   }

   public spradf spr_u25A5__u2046_/* $VF was: spr▥⁆ */(int i) {
      if (i > super.spr_u2031_) {
         throw new ArithmeticException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("64);33;z3?1=+2"));
      }

      if (i == super.spr_u2031_) {
         return new spradf(this);
      }

      spradf spradf = new spradf(i);
      int j = i >> 5;
      int k;
      int l = k = i & 31;
      System.arraycopy(this.spr_u2031_, 0, spradf.spr_u2031_, 0, j);
      if (l != 0) {
         spradf.spr_u2031_[j] = this.spr_u2031_[j] & (1 << k) - 1;
      }

      return spradf;
   }

   public void spr_u233A__u2046_/* $VF was: spr⌺⁆ */(int i) {
      if (i >= super.spr_u2031_) {
         throw new IndexOutOfBoundsException();
      }

      this.spr_u2031_[i >> 5] = this.spr_u2031_[i >> 5] | 1 << (i & 31);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof spradf)) {
         return false;
      }

      spradf spradf = (spradf)object;
      return super.spr_u2031_ == ((sprcye)spradf).spr_u2031_ && sprydf.spr_u2529__u2020_/* $VF was: spr┩† */(this.spr_u2031_, spradf.spr_u2031_);
   }

   public spradf(int i, SecureRandom securerandom) {
      super.spr_u2031_ = i;
      int j;
      int[] aint1 = new int[j = i + 31 >> 5];
      boolean flag = true;
      this.spr_u2031_ = aint1;

      int k;
      for (int i1 = k = j - 1; i1 >= 0; i1 = k) {
         int[] aint = this.spr_u2031_;
         int l = k;
         int j1 = securerandom.nextInt();
         k--;
         aint[l] = j1;
      }

      if ((k = i & 31) != 0) {
         this.spr_u2031_[j - 1] = this.spr_u2031_[j - 1] & (1 << k) - 1;
      }
   }

   public spradf(int[] aint, int i) {
      this.spr_u2031_ = aint;
      super.spr_u2031_ = i;
   }

   public static spradf spr_u25A6__u2046_/* $VF was: spr▦⁆ */(int i, byte[] abyte) {
      if (i < 0) {
         throw new ArithmeticException(sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u001f;\u001b(\u0013*\u001f|\u00169\u0014;\u000e4"));
      } else {
         int j = i + 7 >> 3;
         if (abyte.length > j) {
            throw new ArithmeticException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("6:48.7z23,7>.<2"));
         } else {
            return new spradf(i, sprfdf.spr_u257E__u2020_/* $VF was: spr╾† */(abyte));
         }
      }
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();

      int i;
      for (int l = i = 0; l < super.spr_u2031_; l = ++i) {
         if (i != 0 && (i & 31) == 0) {
            stringbuffer.append(' ');
         }

         int j = i >> 5;
         int k = i & 31;
         if ((this.spr_u2031_[j] & 1 << k) == 0) {
            stringbuffer.append('0');
         } else {
            stringbuffer.append('1');
         }
      }

      return stringbuffer.toString();
   }
}
