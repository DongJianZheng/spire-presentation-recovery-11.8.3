package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprsma extends sprula {
   private int[] spr_u2031_;

   public void spr_u233A__u2046_/* $VF was: spr⌺⁆ */(int i) {
      if (i >= super.spr_u2031_) {
         throw new IndexOutOfBoundsException();
      }

      this.spr_u2031_[i >> 5] = this.spr_u2031_[i >> 5] | 1 << (i & 31);
   }

   public sprsma spr_u2042__u2046_/* $VF was: spr⁂⁆ */(int[] aint) {
      int i = aint.length;
      if (aint[i - 1] > super.spr_u2031_) {
         throw new ArithmeticException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">W!X;P3\u0019>W3\\/\u0019$\\#"));
      }

      sprsma sprsma = new sprsma(i);

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if ((this.spr_u2031_[aint[j] >> 5] & 1 << (aint[j] & 31)) != 0) {
            sprsma.spr_u2031_[j >> 5] = sprsma.spr_u2031_[j >> 5] | 1 << (j & 31);
         }
      }

      return sprsma;
   }

   public int[] spr_u252D__u2046_/* $VF was: spr┭⁆ */() {
      return this.spr_u2031_;
   }

   public int spr_u2046__u2046_/* $VF was: spr⁆⁆ */(int i) {
      if (i >= super.spr_u2031_) {
         throw new IndexOutOfBoundsException();
      }

      int j = i >> 5;
      int k = i & 31;
      return (this.spr_u2031_[j] & 1 << k) >>> k;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprsma)) {
         return false;
      }

      sprsma sprsma = (sprsma)object;
      return this.spr_u2031_ == sprsma.spr_u2031_ && sprhva.spr_u2529__u2020_/* $VF was: spr┩† */(this.spr_u2031_, sprsma.spr_u2031_);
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

   public sprsma(int i, int j, SecureRandom securerandom) {
      if (j > i) {
         throw new ArithmeticException(
            spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("sAB\tOHJDNG@\tPLNNO]\u0007@T\t@[BHSLU\tSAFG\u0007]OL\u0007EBG@]O\tHO\u0007_BJSFU\u0007")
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
         int i1 = sprqna.spr_u258D__u2020_/* $VF was: spr▍† */(securerandom, k);
         k--;
         this.spr_u233A__u2046_/* $VF was: spr⌺⁆ */(aint[i1]);
         l1 = aint[k];
         l++;
         aint[i1] = l1;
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

   public sprsma(int i) {
      if (i < 0) {
         throw new ArithmeticException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("w2^6M>O2\u0019;\\9^#Qy"));
      }

      int[] aint = new int[(super.spr_u2031_ = i) + 31 >> 5];
      boolean flag = true;
      this.spr_u2031_ = aint;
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
   public sprula spr_u2153__u2046_/* $VF was: spr⅓⁆ */(sprkqa sprkqa) {
      int[] aint = sprkqa.spr_u322F__u20E0__u2021_/* $VF was: spr㈯⃠‡ */();
      if (super.spr_u2031_ != aint.length) {
         throw new ArithmeticException(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("EBG@]O\tJ@TDF]DA"));
      }

      sprsma sprsma = new sprsma(super.spr_u2031_);

      int i;
      for (int j = i = 0; j < aint.length; j = ++i) {
         if ((this.spr_u2031_[aint[i] >> 5] & 1 << (aint[i] & 31)) != 0) {
            sprsma.spr_u2031_[i >> 5] = sprsma.spr_u2031_[i >> 5] | 1 << (i & 31);
         }
      }

      return sprsma;
   }

   public sprsma spr_u2587__u2046_/* $VF was: spr▇⁆ */(int i) {
      if (i > super.spr_u2031_) {
         throw new ArithmeticException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("P9O6U>]wU2W0M?"));
      }

      if (i == super.spr_u2031_) {
         return new sprsma(this);
      }

      sprsma sprsma = new sprsma(i);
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
            sprsma.spr_u2031_[k2] = l1;
         }

         int k1 = l - 1;
         int i2 = this.spr_u2031_[i1] >>> k;
         i1++;
         sprsma.spr_u2031_[k1] = i2;
         if (i1 < this.spr_u2031_.length) {
            sprsma.spr_u2031_[l - 1] = sprsma.spr_u2031_[l - 1] | this.spr_u2031_[i1] << 32 - k;
            return sprsma;
         }
      } else {
         System.arraycopy(this.spr_u2031_, j, sprsma.spr_u2031_, 0, l);
      }

      return sprsma;
   }

   @Override
   public int hashCode() {
      int i = super.spr_u2031_;
      return super.spr_u2031_ * 31 + this.spr_u2031_.hashCode();
   }

   public static sprsma spr_u25A6__u2046_/* $VF was: spr▦⁆ */(int i, byte[] abyte) {
      if (i < 0) {
         throw new ArithmeticException(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("GBNF]N_B\tKLINSA"));
      } else {
         int j = i + 7 >> 3;
         if (abyte.length > j) {
            throw new ArithmeticException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\\9^#QwT>J:X#Z?"));
         } else {
            return new sprsma(i, sprpoa.spr_u257E__u2020_/* $VF was: spr╾† */(abyte));
         }
      }
   }

   @Override
   public sprula spr_u2122__u2046_/* $VF was: spr™⁆ */(sprula sprula) {
      if (!(sprula instanceof sprsma)) {
         throw new ArithmeticException(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("QLD]H[\u0007@T\tIFS\tCLA@ILC\tH_B[\u0007na\u0001\u0015\u0000"));
      }

      sprsma sprsma = (sprsma)sprula;
      if (super.spr_u2031_ != ((sprula)sprsma).spr_u2031_) {
         throw new ArithmeticException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\\9^#QwT>J:X#Z?"));
      }

      int[] aint;
      int i;
      for (int j = i = (aint = sprhva.spr_u2247__u2021_/* $VF was: spr≇‡ */(((sprsma)sprula).spr_u2031_)).length - 1; j >= 0; j = i) {
         int k = i;
         int l = aint[i] ^ this.spr_u2031_[i];
         i--;
         aint[k] = l;
      }

      return new sprsma(super.spr_u2031_, aint);
   }

   public sprsma(int i, int[] aint) {
      if (i < 0) {
         throw new ArithmeticException(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("GBNF]N_B\tKLINSA"));
      }

      super.spr_u2031_ = i;
      int j = i + 31 >> 5;
      if (aint.length != j) {
         throw new ArithmeticException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\\9^#QwT>J:X#Z?"));
      }

      this.spr_u2031_ = sprhva.spr_u2247__u2021_/* $VF was: spr≇‡ */(aint);
      int k;
      if ((k = i & 31) != 0) {
         this.spr_u2031_[j - 1] = this.spr_u2031_[j - 1] & (1 << k) - 1;
      }
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      int i = super.spr_u2031_ + 7 >> 3;
      return sprpoa.spr_u21AE__u2020_/* $VF was: spr↮† */(this.spr_u2031_, i);
   }

   public sprzta spr_u2013__u2046_/* $VF was: spr–⁆ */(sprmpa sprmpa) {
      int i = sprmpa.spr_u2528_/* $VF was: spr┨ */();
      if (super.spr_u2031_ % i != 0) {
         throw new ArithmeticException(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("DFI_B[T@HG\u0007@T\tNDWFTZNKKL"));
      }

      int j;
      int[] aint1 = new int[j = super.spr_u2031_ / i];
      boolean flag = true;
      int[] aint = aint1;
      int k = 0;

      int l;
      int i1;
      for (int l1 = l = j - 1; l1 >= 0; l1 = --l) {
         for (int i2 = i1 = sprmpa.spr_u2528_/* $VF was: spr┨ */() - 1; i2 >= 0; i2 = --i1) {
            int j1 = k >>> 5;
            int k1 = k & 31;
            if ((this.spr_u2031_[j1] >>> k1 & 1) == 1) {
               aint[l] ^= 1 << i1;
            }

            k++;
         }
      }

      return new sprzta(sprmpa, aint);
   }

   public sprsma(int i, SecureRandom securerandom) {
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

   public sprsma spr_u25A5__u2046_/* $VF was: spr▥⁆ */(int i) {
      if (i > super.spr_u2031_) {
         throw new ArithmeticException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("P9O6U>]wU2W0M?"));
      }

      if (i == super.spr_u2031_) {
         return new sprsma(this);
      }

      sprsma sprsma = new sprsma(i);
      int j = i >> 5;
      int k;
      int l = k = i & 31;
      System.arraycopy(this.spr_u2031_, 0, sprsma.spr_u2031_, 0, j);
      if (l != 0) {
         sprsma.spr_u2031_[j] = this.spr_u2031_[j] & (1 << k) - 1;
      }

      return sprsma;
   }

   public sprsma(int[] aint, int i) {
      this.spr_u2031_ = aint;
      super.spr_u2031_ = i;
   }

   public sprsma(sprsma sprsma) {
      super.spr_u2031_ = ((sprula)sprsma).spr_u2031_;
      this.spr_u2031_ = sprhva.spr_u2247__u2021_/* $VF was: spr≇‡ */(sprsma.spr_u2031_);
   }
}
