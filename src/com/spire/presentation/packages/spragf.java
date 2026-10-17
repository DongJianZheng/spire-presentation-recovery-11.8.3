package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Random;

public class spragf {
   private static final int[] spr_u00B6_;
   private static final int[] spr_u201C_;
   private static final short[] spr_u2018_;
   private static final boolean[] spr_u2020_;
   private int[] spr_u2026_;
   private int spr_u203C_;
   private static Random spr_u201D_ = new Random();
   private int spr_u2031_;

   public void spr_u2525__u2046_/* $VF was: spr┥⁆ */() {
      int j = 0;
      this.spr_u2031_--;
      this.spr_u203C_ = (this.spr_u2031_ - 1 >>> 5) + 1;

      for (int i = 0; j <= this.spr_u203C_ - 2; j = i) {
         this.spr_u2026_[i] = this.spr_u2026_[i] >>> 1;
         int k = i;
         int l = this.spr_u2026_[i] | this.spr_u2026_[i + 1] << 31;
         i++;
         this.spr_u2026_[k] = l;
      }

      this.spr_u2026_[this.spr_u203C_ - 1] = this.spr_u2026_[this.spr_u203C_ - 1] >>> 1;
      if ((this.spr_u2031_ & 31) == 0) {
         this.spr_u2026_[this.spr_u203C_ - 1] = this.spr_u2026_[this.spr_u203C_ - 1] | this.spr_u2026_[this.spr_u203C_] << 31;
      }
   }

   public void spr_u252E__u222E_/* $VF was: spr┮∮ */(Random random) {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         int[] aint = this.spr_u2026_;
         int k = i;
         int l = random.nextInt();
         i++;
         aint[k] = l;
      }

      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
   }

   public boolean spr_u232D__u2042_/* $VF was: spr⌭⁂ */() {
      if (this.spr_u21AE_/* $VF was: spr↮ */()) {
         return false;
      }

      spragf spragfxxx;
      spragf spragfx = spragfxxx = new spragf(this);
      spragfx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      int i = spragfx.spr_u2031_ - 1;
      spragf spragfxx = new spragf(spragfxxx.spr_u2031_, "X");

      int j;
      for (int k = j = 1; k <= i >> 1; k = ++j) {
         spragfxx.spr_u2585__u2020_/* $VF was: spr▅† */();
         spragfxx = spragfxx.spr_u252A__u222D_/* $VF was: spr┪∭ */(spragfxxx);
         spragf spragfcheck;
         if ((spragfcheck = spragfxx.spr_u246B__u222E_/* $VF was: spr⑫∮ */(new spragf(32, "X"))).spr_u21AE_/* $VF was: spr↮ */()) {
            return false;
         }

         if (!spragfxxx.spr_u2476__u222E_/* $VF was: spr⑶∮ */(spragfcheck).spr_u224C_/* $VF was: spr≌ */()) {
            return false;
         }
      }

      return true;
   }

   public void spr_u2156__u222D_/* $VF was: spr⅖∭ */(spragf spragf, int i) {
      if (i == 0) {
         this.spr_u2544__u222D_/* $VF was: spr╄∭ */(spragf);
      } else {
         this.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(spragf.spr_u2031_ + i);
         int k = i >>> 5;

         int j;
         for (int l = j = spragf.spr_u203C_ - 1; l >= 0; l = j) {
            if (j + k + 1 < this.spr_u203C_ && (i & 31) != 0) {
               this.spr_u2026_[j + k + 1] = this.spr_u2026_[j + k + 1] ^ spragf.spr_u2026_[j] >>> 32 - (i & 31);
            }

            int i1 = j + k;
            int j1 = this.spr_u2026_[j + k] ^ spragf.spr_u2026_[j] << (i & 31);
            j--;
            this.spr_u2026_[i1] = j1;
         }
      }
   }

   public spragf spr_u3020__u222D_/* $VF was: spr〠∭ */(spragf spragf) {
      int i;
      this.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(i = Math.max(this.spr_u2031_, spragf.spr_u2031_));
      spragf.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(i);
      return this.spr_u2446__u222E_/* $VF was: spr⑆∮ */(spragf);
   }

   public spragf spr_u2013__u222E_/* $VF was: spr–∮ */(spragf spragf) {
      spragf spragfx = new spragf(Math.max(this.spr_u2031_, spragf.spr_u2031_) << 1);
      spragf[] aspragf1 = new spragf[32];
      boolean flag = true;
      spragf[] aspragf = aspragf1;
      int l = 1;
      boolean flag1 = false;
      aspragf[0] = new spragf(this);

      for (int i = 1; l <= 31; l = i) {
         int l1 = i;
         spragf spragfxx = aspragf[i - 1].spr_u258A__u2046_/* $VF was: spr▊⁆ */();
         i++;
         aspragf[l1] = spragfxx;
      }

      int k;
      for (int i1 = k = 0; i1 < spragf.spr_u203C_; i1 = ++k) {
         int j;
         for (int j1 = j = 0; j1 <= 31; j1 = ++j) {
            if ((spragf.spr_u2026_[k] & spr_u201C_[j]) != 0) {
               spragfx.spr_u252F__u222E_/* $VF was: spr┯∮ */(aspragf[j]);
            }
         }

         for (int k1 = j = 0; k1 <= 31; k1 = j) {
            aspragf[j++].spr_u2046__u2042_/* $VF was: spr⁆⁂ */();
         }
      }

      return spragfx;
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof spragf) {
         spragf spragf = (spragf)object;
         if (this.spr_u2031_ != spragf.spr_u2031_) {
            return false;
         }

         int i;
         for (int j = i = 0; j < this.spr_u203C_; j = ++i) {
            if (this.spr_u2026_[i] != spragf.spr_u2026_[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public spragf(int i, String s) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint = new int[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = j;
      if (s.equalsIgnoreCase(sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000K\bA"))) {
         this.spr_u2530__u2020_/* $VF was: spr┰† */();
      } else if (s.equalsIgnoreCase(sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("L=F"))) {
         this.spr_u25A5__u2021_/* $VF was: spr▥‡ */();
      } else if (s.equalsIgnoreCase(sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bO\u0014J\u0015C"))) {
         this.spr_u3180__u2020_/* $VF was: sprㆀ† */();
      } else if (s.equalsIgnoreCase("X")) {
         this.spr_u2526__u2046_/* $VF was: spr┦⁆ */();
      } else if (s.equalsIgnoreCase(sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("B?O"))) {
         this.spr_u232E__u2046_/* $VF was: spr⌮⁆ */();
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f|(a(4zI\u001c<\na6w4a7g;bzy;}zm;b6k>./}3`=."))
               .append(s)
               .append(sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Sb\u0000#\u0005b\u001fv\u0016\""))
               .toString()
         );
      }
   }

   public void spr_u252F__u222E_/* $VF was: spr┯∮ */(spragf spragf) {
      int i;
      for (int j = i = 0; j < Math.min(this.spr_u203C_, spragf.spr_u203C_); j = i) {
         int k = i;
         int l = this.spr_u2026_[i] ^ spragf.spr_u2026_[i];
         i++;
         this.spr_u2026_[k] = l;
      }

      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
   }

   public spragf(int i, BigInteger biginteger) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint = new int[this.spr_u203C_];
      boolean flag1 = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = j;
      byte[] abyte;
      if ((abyte = biginteger.toByteArray())[0] == 0) {
         byte[] abyte2 = new byte[abyte.length - 1];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(abyte, 1, abyte1, 0, abyte1.length);
         abyte = abyte1;
      }

      int j1 = abyte.length & 3;
      int l = (abyte.length - 1 >> 2) + 1;

      int k;
      for (int k1 = k = 0; k1 < j1; k1 = k) {
         int l2 = l - 1;
         int j2 = this.spr_u2026_[l - 1] | (abyte[k] & 255) << (j1 - 1 - k << 3);
         k++;
         this.spr_u2026_[l2] = j2;
      }

      int i1 = 0;

      for (int l1 = k = 0; l1 <= abyte.length - 4 >> 2; l1 = k) {
         i1 = abyte.length - 1 - (k << 2);
         this.spr_u2026_[k] = abyte[i1] & 255;
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[i1 - 1] << 8 & 0xFF00;
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[i1 - 2] << 16 & 0xFF0000;
         int i2 = k;
         int k2 = this.spr_u2026_[k] | abyte[i1 - 3] << 24 & 0xFF000000;
         k++;
         this.spr_u2026_[i2] = k2;
      }

      if ((this.spr_u2031_ & 31) != 0) {
         this.spr_u2026_[this.spr_u203C_ - 1] = this.spr_u2026_[this.spr_u203C_ - 1] & spr_u00B6_[this.spr_u2031_ & 31];
      }

      this.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
   }

   public boolean spr_u21A1__u222E_/* $VF was: spr↡∮ */(spragf spragf) throws RuntimeException {
      boolean flag = false;
      if (this.spr_u2031_ != spragf.spr_u2031_) {
         throw new RuntimeException();
      }

      int i;
      for (int k = i = 0; k < this.spr_u203C_; k = i) {
         int j = this.spr_u2026_[i] & spragf.spr_u2026_[i];
         boolean flag1;
         boolean flag2 = (flag1 = flag ^ spr_u2020_[j & 0xFF]) ^ spr_u2020_[j >>> 8 & 0xFF] ^ spr_u2020_[j >>> 16 & 0xFF];
         int l = j >>> 24 & 0xFF;
         i++;
         flag = flag2 ^ spr_u2020_[l];
      }

      return flag;
   }

   public void spr_u232E__u2046_/* $VF was: spr⌮⁆ */() {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         this.spr_u2026_[i++] = -1;
      }

      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
   }

   public boolean spr_u2444__u2020_/* $VF was: spr⑄† */(int i) {
      if (i < 0) {
         throw new RuntimeException();
      } else {
         return i > this.spr_u2031_ - 1 ? false : (this.spr_u2026_[i >>> 5] & spr_u201C_[i & 31]) != 0;
      }
   }

   public spragf spr_u252A__u2021_/* $VF was: spr┪‡ */(int i) {
      spragf spragf = new spragf(this.spr_u2031_ + i, this.spr_u2026_);
      if (i >= 32) {
         spragf.spr_u2021__u2046_/* $VF was: spr‡⁆ */(i >>> 5);
      }

      int j;
      if ((j = i & 31) != 0) {
         int k;
         for (int l = k = spragf.spr_u203C_ - 1; l >= 1; l = k) {
            spragf.spr_u2026_[k] = spragf.spr_u2026_[k] << j;
            int i1 = k;
            int j1 = spragf.spr_u2026_[k] | spragf.spr_u2026_[k - 1] >>> 32 - j;
            k--;
            spragf.spr_u2026_[i1] = j1;
         }

         spragf.spr_u2026_[0] = spragf.spr_u2026_[0] << j;
      }

      return spragf;
   }

   public spragf spr_u252A__u222D_/* $VF was: spr┪∭ */(spragf spragf) throws RuntimeException {
      spragf spragfx = new spragf(this);
      spragf spragfxx;
      if ((spragfxx = new spragf(spragf)).spr_u21AE_/* $VF was: spr↮ */()) {
         throw new RuntimeException();
      }

      spragfx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      spragfxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      if (spragfx.spr_u2031_ < spragfxx.spr_u2031_) {
         return spragfx;
      }

      int i;
      for (int j = i = spragfx.spr_u2031_ - spragfxx.spr_u2031_; j >= 0; j = i = spragfx.spr_u2031_ - spragfxx.spr_u2031_) {
         spragf spragfxxx = spragfxx.spr_u252A__u2021_/* $VF was: spr┪‡ */(i);
         spragfx.spr_u2540__u222D_/* $VF was: spr╀∭ */(spragfxxx);
         spragfx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      }

      return spragfx;
   }

   public void spr_u2540__u222D_/* $VF was: spr╀∭ */(spragf spragf) {
      this.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(spragf.spr_u2031_);
      this.spr_u252F__u222E_/* $VF was: spr┯∮ */(spragf);
   }

   public int spr_u2046__u2046_/* $VF was: spr⁆⁆ */(int i) {
      if (i < 0) {
         throw new RuntimeException();
      } else if (i > this.spr_u2031_ - 1) {
         return 0;
      } else {
         return (this.spr_u2026_[i >>> 5] & spr_u201C_[i & 31]) != 0 ? 1 : 0;
      }
   }

   public void spr_u2551__u2020_/* $VF was: spr║† */() {
      if (!this.spr_u21AE_/* $VF was: spr↮ */()) {
         int[] aint1 = new int[this.spr_u203C_ << 1];
         boolean flag = true;
         int[] aint = aint1;

         int i;
         for (int i1 = i = this.spr_u203C_ - 1; i1 >= 0; i1 = --i) {
            int j = this.spr_u2026_[i];
            byte b0 = 1;

            int k;
            for (int l = k = 0; l < 16; l = k) {
               if ((j & 1) != 0) {
                  aint[i << 1] = aint[i << 1] | b0;
               }

               if ((j & 65536) != 0) {
                  aint[(i << 1) + 1] = aint[(i << 1) + 1] | b0;
               }

               b0 <<= 2;
               k++;
               j >>>= 1;
            }
         }

         this.spr_u2026_ = null;
         this.spr_u2026_ = aint;
         this.spr_u203C_ = aint.length;
         this.spr_u2031_ = (this.spr_u2031_ << 1) - 1;
      }
   }

   public void spr_u3180__u2020_/* $VF was: sprㆀ† */() {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         int[] aint = this.spr_u2026_;
         int k = i;
         int l = spr_u201D_.nextInt();
         i++;
         aint[k] = l;
      }

      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
   }

   public void spr_u233A__u2046_/* $VF was: spr⌺⁆ */(int i) throws RuntimeException {
      if (i >= 0 && i <= this.spr_u2031_ - 1) {
         this.spr_u2026_[i >>> 5] = this.spr_u2026_[i >>> 5] | spr_u201C_[i & 31];
      } else {
         throw new RuntimeException();
      }
   }

   public spragf(int i, byte[] abyte) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint = new int[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = j;
      int i1 = Math.min((abyte.length - 1 >> 2) + 1, this.spr_u203C_);

      int k;
      for (int l1 = k = 0; l1 < i1 - 1; l1 = k) {
         int l = abyte.length - (k << 2) - 1;
         this.spr_u2026_[k] = abyte[l] & 255;
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[l - 1] << 8 & 0xFF00;
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[l - 2] << 16 & 0xFF0000;
         int i2 = k;
         int j2 = this.spr_u2026_[k] | abyte[l - 3] << 24 & 0xFF000000;
         k++;
         this.spr_u2026_[i2] = j2;
      }

      k = i1 - 1;
      int j1;
      int k1 = j1 = abyte.length - (k << 2) - 1;
      this.spr_u2026_[k] = abyte[j1] & 255;
      if (k1 > 0) {
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[j1 - 1] << 8 & 0xFF00;
      }

      if (j1 > 1) {
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[j1 - 2] << 16 & 0xFF0000;
      }

      if (j1 > 2) {
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[j1 - 3] << 24 & 0xFF000000;
      }

      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
      this.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
   }

   public spragf spr_u258F__u222D_/* $VF was: spr▏∭ */(spragf spragf) {
      int j = Math.min(this.spr_u203C_, spragf.spr_u203C_);
      spragf spragfx;
      if (this.spr_u2031_ >= spragf.spr_u2031_) {
         spragfx = new spragf(this);

         int i;
         for (int k1 = i = 0; k1 < j; k1 = i) {
            int l1 = i;
            int i2 = spragfx.spr_u2026_[i] ^ spragf.spr_u2026_[i];
            i++;
            spragfx.spr_u2026_[l1] = i2;
         }
      } else {
         spragfx = new spragf(spragf);

         int k;
         for (int l = k = 0; l < j; l = k) {
            int i1 = k;
            int j1 = spragfx.spr_u2026_[k] ^ this.spr_u2026_[k];
            k++;
            spragfx.spr_u2026_[i1] = j1;
         }
      }

      spragfx.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
      return spragfx;
   }

   public void spr_u2542__u2020_/* $VF was: spr╂† */() {
      this.spr_u3020__u2020_/* $VF was: spr〠† */(0);
   }

   public spragf spr_u246B__u222E_/* $VF was: spr⑫∮ */(spragf spragf) {
      return this.spr_u258F__u222D_/* $VF was: spr▏∭ */(spragf);
   }

   public void spr_u3020__u2020_/* $VF was: spr〠† */(int i) throws RuntimeException {
      if (i >= 0 && i <= this.spr_u2031_ - 1) {
         this.spr_u2026_[i >>> 5] = this.spr_u2026_[i >>> 5] ^ spr_u201C_[i & 31];
      } else {
         throw new RuntimeException();
      }
   }

   public void spr_u2046__u2042_/* $VF was: spr⁆⁂ */() {
      this.spr_u203C_++;
      this.spr_u2031_ += 32;
      if (this.spr_u203C_ > this.spr_u2026_.length) {
         int[] aint1 = new int[this.spr_u203C_];
         boolean flag = true;
         int[] aint = aint1;
         System.arraycopy(this.spr_u2026_, 0, aint, 1, this.spr_u203C_ - 1);
         this.spr_u2026_ = null;
         this.spr_u2026_ = aint;
      } else {
         int i;
         for (int j = i = this.spr_u203C_ - 1; j >= 1; j = i) {
            int k = i;
            int l = this.spr_u2026_[i - 1];
            i--;
            this.spr_u2026_[k] = l;
         }

         this.spr_u2026_[0] = 0;
      }
   }

   public spragf spr_u2476__u222E_/* $VF was: spr⑶∮ */(spragf spragf) throws RuntimeException {
      if (this.spr_u21AE_/* $VF was: spr↮ */() && spragf.spr_u21AE_/* $VF was: spr↮ */()) {
         throw new ArithmeticException(sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018a.fza*k(o4j).5hzi9jzk+{;bzt?|5 "));
      }

      if (this.spr_u21AE_/* $VF was: spr↮ */()) {
         return new spragf(spragf);
      }

      if (spragf.spr_u21AE_/* $VF was: spr↮ */()) {
         return new spragf(this);
      }

      spragf spragfx = new spragf(this);
      spragf spragfxx;
      spragf spragfxxx = spragfxx = new spragf(spragf);

      while (!spragfxxx.spr_u21AE_/* $VF was: spr↮ */()) {
         spragf spragfxxxx = spragfx.spr_u252A__u222D_/* $VF was: spr┪∭ */(spragfxx);
         spragfx = spragfxx;
         spragfxxx = spragfxx = spragfxxxx;
      }

      return spragfx;
   }

   public BigInteger spr_u222E_/* $VF was: spr∮ */() {
      if (this.spr_u2031_ != 0 && !this.spr_u21AE_/* $VF was: spr↮ */()) {
         return new BigInteger(1, this.spr_u21C7_/* $VF was: spr⇇ */());
      }

      byte[] abyte = new byte[0];
      boolean flag = true;
      return new BigInteger(0, abyte);
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_ + sproze.spr_u215E__u201D_/* $VF was: spr⅞” */(this.spr_u2026_);
   }

   public spragf spr_u25A6__u222D_/* $VF was: spr▦∭ */(spragf spragf) {
      return this.spr_u258F__u222D_/* $VF was: spr▏∭ */(spragf);
   }

   public boolean spr_u224C_/* $VF was: spr≌ */() {
      int i;
      for (int j = i = 1; j < this.spr_u203C_; j = ++i) {
         if (this.spr_u2026_[i] != 0) {
            return false;
         }
      }

      return this.spr_u2026_[0] == 1;
   }

   public spragf[] spr_u257E__u222E_/* $VF was: spr╾∮ */(spragf spragf) throws RuntimeException {
      spragf[] aspragf1 = new spragf[2];
      boolean flag = true;
      spragf[] aspragf = aspragf1;
      spragf spragfx = new spragf(this.spr_u2031_);
      spragf spragfxx = new spragf(this);
      spragf spragfxxx;
      if ((spragfxxx = new spragf(spragf)).spr_u21AE_/* $VF was: spr↮ */()) {
         throw new RuntimeException();
      }

      spragfxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      spragfxxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      if (spragfxx.spr_u2031_ < spragfxxx.spr_u2031_) {
         boolean flag1 = false;
         aspragf[0] = new spragf(0);
         aspragf[1] = spragfxx;
         return aspragf;
      }

      int i = spragfxx.spr_u2031_ - spragfxxx.spr_u2031_;
      int j = i;
      spragfx.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(i + 1);

      while (j >= 0) {
         spragf spragfxxxx = spragfxxx.spr_u252A__u2021_/* $VF was: spr┪‡ */(i);
         spragfxx.spr_u2540__u222D_/* $VF was: spr╀∭ */(spragfxxxx);
         spragfxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
         spragfx.spr_u3020__u2020_/* $VF was: spr〠† */(i);
         j = i = spragfxx.spr_u2031_ - spragfxxx.spr_u2031_;
      }

      aspragf[0] = spragfx;
      aspragf[1] = spragfxx;
      return aspragf;
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u2031_;
   }

   public void spr_u2526__u2046_/* $VF was: spr┦⁆ */() {
      int i;
      for (int j = i = 1; j < this.spr_u203C_; j = i) {
         this.spr_u2026_[i++] = 0;
      }

      this.spr_u2026_[0] = 2;
   }

   public void spr_u2013__u2042_/* $VF was: spr–⁂ */(int i, int[] aint) {
      int k = i >>> 5;
      int k1 = 32 - (i & 31);
      int l = i - aint[0] >>> 5;
      int l1 = 32 - (i - aint[0] & 31);
      int i1 = i - aint[1] >>> 5;
      int i2 = 32 - (i - aint[1] & 31);
      int j1 = i - aint[2] >>> 5;
      int j2 = 32 - (i - aint[2] & 31);
      int l2 = (i << 1) - 2 >>> 5;
      int i3 = k;

      int j;
      for (int k3 = j = l2; k3 > i3; k3 = j) {
         long k2 = this.spr_u2026_[j] & 4294967295L;
         this.spr_u2026_[j - k - 1] = this.spr_u2026_[j - k - 1] ^ (int)(k2 << k1);
         this.spr_u2026_[j - k] = (int)(this.spr_u2026_[j - k] ^ k2 >>> 32 - k1);
         this.spr_u2026_[j - l - 1] = this.spr_u2026_[j - l - 1] ^ (int)(k2 << l1);
         this.spr_u2026_[j - l] = (int)(this.spr_u2026_[j - l] ^ k2 >>> 32 - l1);
         this.spr_u2026_[j - i1 - 1] = this.spr_u2026_[j - i1 - 1] ^ (int)(k2 << i2);
         this.spr_u2026_[j - i1] = (int)(this.spr_u2026_[j - i1] ^ k2 >>> 32 - i2);
         this.spr_u2026_[j - j1 - 1] = this.spr_u2026_[j - j1 - 1] ^ (int)(k2 << j2);
         this.spr_u2026_[j - j1] = (int)(this.spr_u2026_[j - j1] ^ k2 >>> 32 - j2);
         this.spr_u2026_[j--] = 0;
      }

      long j3 = this.spr_u2026_[i3] & 4294967295L & 4294967295L << (i & 31);
      this.spr_u2026_[0] = (int)(this.spr_u2026_[0] ^ j3 >>> 32 - k1);
      if (i3 - l - 1 >= 0) {
         this.spr_u2026_[i3 - l - 1] = this.spr_u2026_[i3 - l - 1] ^ (int)(j3 << l1);
      }

      this.spr_u2026_[i3 - l] = (int)(this.spr_u2026_[i3 - l] ^ j3 >>> 32 - l1);
      if (i3 - i1 - 1 >= 0) {
         this.spr_u2026_[i3 - i1 - 1] = this.spr_u2026_[i3 - i1 - 1] ^ (int)(j3 << i2);
      }

      this.spr_u2026_[i3 - i1] = (int)(this.spr_u2026_[i3 - i1] ^ j3 >>> 32 - i2);
      if (i3 - j1 - 1 >= 0) {
         this.spr_u2026_[i3 - j1 - 1] = this.spr_u2026_[i3 - j1 - 1] ^ (int)(j3 << j2);
      }

      this.spr_u2026_[i3 - j1] = (int)(this.spr_u2026_[i3 - j1] ^ j3 >>> 32 - j2);
      this.spr_u2026_[i3] = this.spr_u2026_[i3] & spr_u00B6_[i & 31];
      this.spr_u203C_ = (i - 1 >>> 5) + 1;
      this.spr_u2031_ = i;
   }

   public void spr_u25A5__u2021_/* $VF was: spr▥‡ */() {
      int i;
      for (int j = i = 1; j < this.spr_u203C_; j = i) {
         this.spr_u2026_[i++] = 0;
      }

      this.spr_u2026_[0] = 1;
   }

   public void spr_u2544__u222D_/* $VF was: spr╄∭ */(spragf spragf) {
      this.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(spragf.spr_u2031_);
      this.spr_u252F__u222E_/* $VF was: spr┯∮ */(spragf);
   }

   public spragf spr_u2512__u222E_/* $VF was: spr┒∮ */(spragf spragf) throws RuntimeException {
      spragf spragfx = new spragf(this.spr_u2031_);
      spragf spragfxx = new spragf(this);
      spragf spragfxxx;
      if ((spragfxxx = new spragf(spragf)).spr_u21AE_/* $VF was: spr↮ */()) {
         throw new RuntimeException();
      }

      spragfxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      spragfxxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      if (spragfxx.spr_u2031_ < spragfxxx.spr_u2031_) {
         return new spragf(0);
      }

      int i = spragfxx.spr_u2031_ - spragfxxx.spr_u2031_;
      int j = i;
      spragfx.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(i + 1);

      while (j >= 0) {
         spragf spragfxxxx = spragfxxx.spr_u252A__u2021_/* $VF was: spr┪‡ */(i);
         spragfxx.spr_u2540__u222D_/* $VF was: spr╀∭ */(spragfxxxx);
         spragfxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
         spragfx.spr_u3020__u2020_/* $VF was: spr〠† */(i);
         j = i = spragfxx.spr_u2031_ - spragfxxx.spr_u2031_;
      }

      return spragfx;
   }

   public spragf(int i, Random random) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint = new int[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = j;
      this.spr_u252E__u222E_/* $VF was: spr┮∮ */(random);
   }

   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      if (this.spr_u2031_ == 0) {
         return true;
      }

      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = ++i) {
         if (this.spr_u2026_[i] != 0) {
            return false;
         }
      }

      return true;
   }

   public spragf spr_u25A7__u2046_/* $VF was: spr▧⁆ */() {
      spragf spragf = new spragf(this.spr_u2031_ - 1);
      int j = 0;
      System.arraycopy(this.spr_u2026_, 0, spragf.spr_u2026_, 0, spragf.spr_u203C_);

      for (int i = 0; j <= spragf.spr_u203C_ - 2; j = i) {
         spragf.spr_u2026_[i] = spragf.spr_u2026_[i] >>> 1;
         int k = i;
         int l = spragf.spr_u2026_[i] | spragf.spr_u2026_[i + 1] << 31;
         i++;
         spragf.spr_u2026_[k] = l;
      }

      spragf.spr_u2026_[spragf.spr_u203C_ - 1] = spragf.spr_u2026_[spragf.spr_u203C_ - 1] >>> 1;
      if (spragf.spr_u203C_ < this.spr_u203C_) {
         spragf.spr_u2026_[spragf.spr_u203C_ - 1] = spragf.spr_u2026_[spragf.spr_u203C_ - 1] | this.spr_u2026_[spragf.spr_u203C_] << 31;
      }

      return spragf;
   }

   public String spr_u2243_/* $VF was: spr≃ */(int i) {
      char[] achar1 = new char[16];
      boolean flag = true;
      achar1[0] = '0';
      achar1[1] = '1';
      achar1[2] = '2';
      achar1[3] = '3';
      achar1[4] = '4';
      achar1[5] = '5';
      achar1[6] = '6';
      achar1[7] = '7';
      achar1[8] = '8';
      achar1[9] = '9';
      achar1[10] = 'a';
      achar1[11] = 'b';
      achar1[12] = 'c';
      achar1[13] = 'd';
      achar1[14] = 'e';
      achar1[15] = 'f';
      char[] achar = achar1;
      String[] astring1 = new String[16];
      flag = true;
      astring1[0] = sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("C3C3");
      astring1[1] = sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("j>j?");
      astring1[2] = sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("C3B3");
      astring1[3] = sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("j>k?");
      astring1[4] = sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("C2C3");
      astring1[5] = sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("j?j?");
      astring1[6] = sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("C2B3");
      astring1[7] = sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("j?k?");
      astring1[8] = "1000";
      astring1[9] = sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("B3C2");
      astring1[10] = sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("k>k>");
      astring1[11] = sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("B3B2");
      astring1[12] = sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("k?j>");
      astring1[13] = sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("B2C2");
      astring1[14] = sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("k?k>");
      astring1[15] = sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("B2B2");
      String[] astring = astring1;
      String s = new String();
      int j;
      if (i == 16) {
         for (int k = j = this.spr_u203C_ - 1; k >= 0; k = j) {
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 28 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 24 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 20 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 16 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 12 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 8 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 4 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] & 15]).toString();
            StringBuilder stringbuilder = new StringBuilder().insert(0, s);
            j--;
            s = stringbuilder.append(" ").toString();
         }
      } else {
         for (int l = j = this.spr_u203C_ - 1; l >= 0; l = j) {
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 28 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 24 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 20 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 16 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 12 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 8 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 4 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] & 15]).toString();
            StringBuilder stringbuilder1 = new StringBuilder().insert(0, s);
            j--;
            s = stringbuilder1.append(" ").toString();
         }
      }

      return s;
   }

   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      int i;
      int j = (i = (this.spr_u2031_ - 1 >> 3) + 1) & 3;
      byte[] abyte1 = new byte[i];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int l;
      for (int j1 = l = 0; j1 < i >> 2; j1 = l) {
         int k;
         int i2 = k = i - (l << 2) - 1;
         abyte[k] = (byte)(this.spr_u2026_[l] & 0xFF);
         abyte[k - 1] = (byte)((this.spr_u2026_[l] & 0xFF00) >>> 8);
         abyte[k - 2] = (byte)((this.spr_u2026_[l] & 0xFF0000) >>> 16);
         i2 -= 3;
         b0 = (byte)((this.spr_u2026_[l] & 0xFF000000) >>> 24);
         l++;
         abyte[i2] = b0;
      }

      for (int k1 = l = 0; k1 < j; k1 = l) {
         int i1 = j - l - 1 << 3;
         int l1 = l;
         b0 = (byte)((this.spr_u2026_[this.spr_u203C_ - 1] & 255 << i1) >>> i1);
         l++;
         abyte[l1] = b0;
      }

      return abyte;
   }

   public void spr_u2535__u2046_/* $VF was: spr┵⁆ */() {
      if ((this.spr_u2031_ & 31) == 0) {
         this.spr_u2031_++;
         this.spr_u203C_++;
         if (this.spr_u203C_ > this.spr_u2026_.length) {
            int[] aint1 = new int[this.spr_u203C_];
            boolean flag = true;
            int[] aint = aint1;
            System.arraycopy(this.spr_u2026_, 0, aint, 0, this.spr_u2026_.length);
            this.spr_u2026_ = null;
            this.spr_u2026_ = aint;
         }

         int i;
         for (int k1 = i = this.spr_u203C_ - 1; k1 >= 1; k1 = i) {
            this.spr_u2026_[i] = this.spr_u2026_[i] | this.spr_u2026_[i - 1] >>> 31;
            int l = i - 1;
            int l1 = this.spr_u2026_[i - 1] << 1;
            i--;
            this.spr_u2026_[l] = l1;
         }
      } else {
         this.spr_u2031_++;

         int j;
         for (int k = j = this.spr_u203C_ - 1; k >= 1; k = j) {
            this.spr_u2026_[j] = this.spr_u2026_[j] << 1;
            int i1 = j;
            int j1 = this.spr_u2026_[j] | this.spr_u2026_[j - 1] >>> 31;
            j--;
            this.spr_u2026_[i1] = j1;
         }

         this.spr_u2026_[0] = this.spr_u2026_[0] << 1;
      }
   }

   public spragf spr_u2556__u2021_/* $VF was: spr╖‡ */() {
      spragf spragf = new spragf(this);
      spragf.spr_u2542__u2020_/* $VF was: spr╂† */();
      return spragf;
   }

   public void spr_u21A1__u2046_/* $VF was: spr↡⁆ */(int i) {
      if (this.spr_u2031_ < i) {
         int j = ((this.spr_u2031_ = i) - 1 >>> 5) + 1;
         if (this.spr_u203C_ < j) {
            if (this.spr_u2026_.length < j) {
               int[] aint1 = new int[j];
               boolean flag = true;
               int[] aint = aint1;
               System.arraycopy(this.spr_u2026_, 0, aint, 0, this.spr_u203C_);
               this.spr_u203C_ = j;
               this.spr_u2026_ = null;
               this.spr_u2026_ = aint1;
            } else {
               int k;
               for (int l = k = this.spr_u203C_; l < j; l = k) {
                  this.spr_u2026_[k++] = 0;
               }

               this.spr_u203C_ = j;
            }
         }
      }
   }

   public void spr_u224B__u2046_/* $VF was: spr≋⁆ */(int i) throws RuntimeException {
      if (i < 0) {
         throw new RuntimeException();
      }

      if (i <= this.spr_u2031_ - 1) {
         this.spr_u2026_[i >>> 5] = this.spr_u2026_[i >>> 5] & ~spr_u201C_[i & 31];
      }
   }

   static {
      boolean[] aint = new boolean[256];
      boolean flag = true;
      aint[0] = false;
      aint[1] = true;
      aint[2] = true;
      aint[3] = false;
      aint[4] = true;
      aint[5] = false;
      aint[6] = false;
      aint[7] = true;
      aint[8] = true;
      aint[9] = false;
      aint[10] = false;
      aint[11] = true;
      aint[12] = false;
      aint[13] = true;
      aint[14] = true;
      aint[15] = false;
      aint[16] = true;
      aint[17] = false;
      aint[18] = false;
      aint[19] = true;
      aint[20] = false;
      aint[21] = true;
      aint[22] = true;
      aint[23] = false;
      aint[24] = false;
      aint[25] = true;
      aint[26] = true;
      aint[27] = false;
      aint[28] = true;
      aint[29] = false;
      aint[30] = false;
      aint[31] = true;
      aint[32] = true;
      aint[33] = false;
      aint[34] = false;
      aint[35] = true;
      aint[36] = false;
      aint[37] = true;
      aint[38] = true;
      aint[39] = false;
      aint[40] = false;
      aint[41] = true;
      aint[42] = true;
      aint[43] = false;
      aint[44] = true;
      aint[45] = false;
      aint[46] = false;
      aint[47] = true;
      aint[48] = false;
      aint[49] = true;
      aint[50] = true;
      aint[51] = false;
      aint[52] = true;
      aint[53] = false;
      aint[54] = false;
      aint[55] = true;
      aint[56] = true;
      aint[57] = false;
      aint[58] = false;
      aint[59] = true;
      aint[60] = false;
      aint[61] = true;
      aint[62] = true;
      aint[63] = false;
      aint[64] = true;
      aint[65] = false;
      aint[66] = false;
      aint[67] = true;
      aint[68] = false;
      aint[69] = true;
      aint[70] = true;
      aint[71] = false;
      aint[72] = false;
      aint[73] = true;
      aint[74] = true;
      aint[75] = false;
      aint[76] = true;
      aint[77] = false;
      aint[78] = false;
      aint[79] = true;
      aint[80] = false;
      aint[81] = true;
      aint[82] = true;
      aint[83] = false;
      aint[84] = true;
      aint[85] = false;
      aint[86] = false;
      aint[87] = true;
      aint[88] = true;
      aint[89] = false;
      aint[90] = false;
      aint[91] = true;
      aint[92] = false;
      aint[93] = true;
      aint[94] = true;
      aint[95] = false;
      aint[96] = false;
      aint[97] = true;
      aint[98] = true;
      aint[99] = false;
      aint[100] = true;
      aint[101] = false;
      aint[102] = false;
      aint[103] = true;
      aint[104] = true;
      aint[105] = false;
      aint[106] = false;
      aint[107] = true;
      aint[108] = false;
      aint[109] = true;
      aint[110] = true;
      aint[111] = false;
      aint[112] = true;
      aint[113] = false;
      aint[114] = false;
      aint[115] = true;
      aint[116] = false;
      aint[117] = true;
      aint[118] = true;
      aint[119] = false;
      aint[120] = false;
      aint[121] = true;
      aint[122] = true;
      aint[123] = false;
      aint[124] = true;
      aint[125] = false;
      aint[126] = false;
      aint[127] = true;
      aint[128] = true;
      aint[129] = false;
      aint[130] = false;
      aint[131] = true;
      aint[132] = false;
      aint[133] = true;
      aint[134] = true;
      aint[135] = false;
      aint[136] = false;
      aint[137] = true;
      aint[138] = true;
      aint[139] = false;
      aint[140] = true;
      aint[141] = false;
      aint[142] = false;
      aint[143] = true;
      aint[144] = false;
      aint[145] = true;
      aint[146] = true;
      aint[147] = false;
      aint[148] = true;
      aint[149] = false;
      aint[150] = false;
      aint[151] = true;
      aint[152] = true;
      aint[153] = false;
      aint[154] = false;
      aint[155] = true;
      aint[156] = false;
      aint[157] = true;
      aint[158] = true;
      aint[159] = false;
      aint[160] = false;
      aint[161] = true;
      aint[162] = true;
      aint[163] = false;
      aint[164] = true;
      aint[165] = false;
      aint[166] = false;
      aint[167] = true;
      aint[168] = true;
      aint[169] = false;
      aint[170] = false;
      aint[171] = true;
      aint[172] = false;
      aint[173] = true;
      aint[174] = true;
      aint[175] = false;
      aint[176] = true;
      aint[177] = false;
      aint[178] = false;
      aint[179] = true;
      aint[180] = false;
      aint[181] = true;
      aint[182] = true;
      aint[183] = false;
      aint[184] = false;
      aint[185] = true;
      aint[186] = true;
      aint[187] = false;
      aint[188] = true;
      aint[189] = false;
      aint[190] = false;
      aint[191] = true;
      aint[192] = false;
      aint[193] = true;
      aint[194] = true;
      aint[195] = false;
      aint[196] = true;
      aint[197] = false;
      aint[198] = false;
      aint[199] = true;
      aint[200] = true;
      aint[201] = false;
      aint[202] = false;
      aint[203] = true;
      aint[204] = false;
      aint[205] = true;
      aint[206] = true;
      aint[207] = false;
      aint[208] = true;
      aint[209] = false;
      aint[210] = false;
      aint[211] = true;
      aint[212] = false;
      aint[213] = true;
      aint[214] = true;
      aint[215] = false;
      aint[216] = false;
      aint[217] = true;
      aint[218] = true;
      aint[219] = false;
      aint[220] = true;
      aint[221] = false;
      aint[222] = false;
      aint[223] = true;
      aint[224] = true;
      aint[225] = false;
      aint[226] = false;
      aint[227] = true;
      aint[228] = false;
      aint[229] = true;
      aint[230] = true;
      aint[231] = false;
      aint[232] = false;
      aint[233] = true;
      aint[234] = true;
      aint[235] = false;
      aint[236] = true;
      aint[237] = false;
      aint[238] = false;
      aint[239] = true;
      aint[240] = false;
      aint[241] = true;
      aint[242] = true;
      aint[243] = false;
      aint[244] = true;
      aint[245] = false;
      aint[246] = false;
      aint[247] = true;
      aint[248] = true;
      aint[249] = false;
      aint[250] = false;
      aint[251] = true;
      aint[252] = false;
      aint[253] = true;
      aint[254] = true;
      aint[255] = false;
      spr_u2020_ = (boolean[])aint;
      short[] ashort = new short[256];
      flag = true;
      ashort[0] = 0;
      ashort[1] = 1;
      ashort[2] = 4;
      ashort[3] = 5;
      ashort[4] = 16;
      ashort[5] = 17;
      ashort[6] = 20;
      ashort[7] = 21;
      ashort[8] = 64;
      ashort[9] = 65;
      ashort[10] = 68;
      ashort[11] = 69;
      ashort[12] = 80;
      ashort[13] = 81;
      ashort[14] = 84;
      ashort[15] = 85;
      ashort[16] = 256;
      ashort[17] = 257;
      ashort[18] = 260;
      ashort[19] = 261;
      ashort[20] = 272;
      ashort[21] = 273;
      ashort[22] = 276;
      ashort[23] = 277;
      ashort[24] = 320;
      ashort[25] = 321;
      ashort[26] = 324;
      ashort[27] = 325;
      ashort[28] = 336;
      ashort[29] = 337;
      ashort[30] = 340;
      ashort[31] = 341;
      ashort[32] = 1024;
      ashort[33] = 1025;
      ashort[34] = 1028;
      ashort[35] = 1029;
      ashort[36] = 1040;
      ashort[37] = 1041;
      ashort[38] = 1044;
      ashort[39] = 1045;
      ashort[40] = 1088;
      ashort[41] = 1089;
      ashort[42] = 1092;
      ashort[43] = 1093;
      ashort[44] = 1104;
      ashort[45] = 1105;
      ashort[46] = 1108;
      ashort[47] = 1109;
      ashort[48] = 1280;
      ashort[49] = 1281;
      ashort[50] = 1284;
      ashort[51] = 1285;
      ashort[52] = 1296;
      ashort[53] = 1297;
      ashort[54] = 1300;
      ashort[55] = 1301;
      ashort[56] = 1344;
      ashort[57] = 1345;
      ashort[58] = 1348;
      ashort[59] = 1349;
      ashort[60] = 1360;
      ashort[61] = 1361;
      ashort[62] = 1364;
      ashort[63] = 1365;
      ashort[64] = 4096;
      ashort[65] = 4097;
      ashort[66] = 4100;
      ashort[67] = 4101;
      ashort[68] = 4112;
      ashort[69] = 4113;
      ashort[70] = 4116;
      ashort[71] = 4117;
      ashort[72] = 4160;
      ashort[73] = 4161;
      ashort[74] = 4164;
      ashort[75] = 4165;
      ashort[76] = 4176;
      ashort[77] = 4177;
      ashort[78] = 4180;
      ashort[79] = 4181;
      ashort[80] = 4352;
      ashort[81] = 4353;
      ashort[82] = 4356;
      ashort[83] = 4357;
      ashort[84] = 4368;
      ashort[85] = 4369;
      ashort[86] = 4372;
      ashort[87] = 4373;
      ashort[88] = 4416;
      ashort[89] = 4417;
      ashort[90] = 4420;
      ashort[91] = 4421;
      ashort[92] = 4432;
      ashort[93] = 4433;
      ashort[94] = 4436;
      ashort[95] = 4437;
      ashort[96] = 5120;
      ashort[97] = 5121;
      ashort[98] = 5124;
      ashort[99] = 5125;
      ashort[100] = 5136;
      ashort[101] = 5137;
      ashort[102] = 5140;
      ashort[103] = 5141;
      ashort[104] = 5184;
      ashort[105] = 5185;
      ashort[106] = 5188;
      ashort[107] = 5189;
      ashort[108] = 5200;
      ashort[109] = 5201;
      ashort[110] = 5204;
      ashort[111] = 5205;
      ashort[112] = 5376;
      ashort[113] = 5377;
      ashort[114] = 5380;
      ashort[115] = 5381;
      ashort[116] = 5392;
      ashort[117] = 5393;
      ashort[118] = 5396;
      ashort[119] = 5397;
      ashort[120] = 5440;
      ashort[121] = 5441;
      ashort[122] = 5444;
      ashort[123] = 5445;
      ashort[124] = 5456;
      ashort[125] = 5457;
      ashort[126] = 5460;
      ashort[127] = 5461;
      ashort[128] = 16384;
      ashort[129] = 16385;
      ashort[130] = 16388;
      ashort[131] = 16389;
      ashort[132] = 16400;
      ashort[133] = 16401;
      ashort[134] = 16404;
      ashort[135] = 16405;
      ashort[136] = 16448;
      ashort[137] = 16449;
      ashort[138] = 16452;
      ashort[139] = 16453;
      ashort[140] = 16464;
      ashort[141] = 16465;
      ashort[142] = 16468;
      ashort[143] = 16469;
      ashort[144] = 16640;
      ashort[145] = 16641;
      ashort[146] = 16644;
      ashort[147] = 16645;
      ashort[148] = 16656;
      ashort[149] = 16657;
      ashort[150] = 16660;
      ashort[151] = 16661;
      ashort[152] = 16704;
      ashort[153] = 16705;
      ashort[154] = 16708;
      ashort[155] = 16709;
      ashort[156] = 16720;
      ashort[157] = 16721;
      ashort[158] = 16724;
      ashort[159] = 16725;
      ashort[160] = 17408;
      ashort[161] = 17409;
      ashort[162] = 17412;
      ashort[163] = 17413;
      ashort[164] = 17424;
      ashort[165] = 17425;
      ashort[166] = 17428;
      ashort[167] = 17429;
      ashort[168] = 17472;
      ashort[169] = 17473;
      ashort[170] = 17476;
      ashort[171] = 17477;
      ashort[172] = 17488;
      ashort[173] = 17489;
      ashort[174] = 17492;
      ashort[175] = 17493;
      ashort[176] = 17664;
      ashort[177] = 17665;
      ashort[178] = 17668;
      ashort[179] = 17669;
      ashort[180] = 17680;
      ashort[181] = 17681;
      ashort[182] = 17684;
      ashort[183] = 17685;
      ashort[184] = 17728;
      ashort[185] = 17729;
      ashort[186] = 17732;
      ashort[187] = 17733;
      ashort[188] = 17744;
      ashort[189] = 17745;
      ashort[190] = 17748;
      ashort[191] = 17749;
      ashort[192] = 20480;
      ashort[193] = 20481;
      ashort[194] = 20484;
      ashort[195] = 20485;
      ashort[196] = 20496;
      ashort[197] = 20497;
      ashort[198] = 20500;
      ashort[199] = 20501;
      ashort[200] = 20544;
      ashort[201] = 20545;
      ashort[202] = 20548;
      ashort[203] = 20549;
      ashort[204] = 20560;
      ashort[205] = 20561;
      ashort[206] = 20564;
      ashort[207] = 20565;
      ashort[208] = 20736;
      ashort[209] = 20737;
      ashort[210] = 20740;
      ashort[211] = 20741;
      ashort[212] = 20752;
      ashort[213] = 20753;
      ashort[214] = 20756;
      ashort[215] = 20757;
      ashort[216] = 20800;
      ashort[217] = 20801;
      ashort[218] = 20804;
      ashort[219] = 20805;
      ashort[220] = 20816;
      ashort[221] = 20817;
      ashort[222] = 20820;
      ashort[223] = 20821;
      ashort[224] = 21504;
      ashort[225] = 21505;
      ashort[226] = 21508;
      ashort[227] = 21509;
      ashort[228] = 21520;
      ashort[229] = 21521;
      ashort[230] = 21524;
      ashort[231] = 21525;
      ashort[232] = 21568;
      ashort[233] = 21569;
      ashort[234] = 21572;
      ashort[235] = 21573;
      ashort[236] = 21584;
      ashort[237] = 21585;
      ashort[238] = 21588;
      ashort[239] = 21589;
      ashort[240] = 21760;
      ashort[241] = 21761;
      ashort[242] = 21764;
      ashort[243] = 21765;
      ashort[244] = 21776;
      ashort[245] = 21777;
      ashort[246] = 21780;
      ashort[247] = 21781;
      ashort[248] = 21824;
      ashort[249] = 21825;
      ashort[250] = 21828;
      ashort[251] = 21829;
      ashort[252] = 21840;
      ashort[253] = 21841;
      ashort[254] = 21844;
      ashort[255] = 21845;
      spr_u2018_ = ashort;
      int[] aint2 = new int[33];
      flag = true;
      aint2[0] = 0;
      aint2[1] = 1;
      aint2[2] = 3;
      aint2[3] = 7;
      aint2[4] = 15;
      aint2[5] = 31;
      aint2[6] = 63;
      aint2[7] = 127;
      aint2[8] = 255;
      aint2[9] = 511;
      aint2[10] = 1023;
      aint2[11] = 2047;
      aint2[12] = 4095;
      aint2[13] = 8191;
      aint2[14] = 16383;
      aint2[15] = 32767;
      aint2[16] = 65535;
      aint2[17] = 131071;
      aint2[18] = 262143;
      aint2[19] = 524287;
      aint2[20] = 1048575;
      aint2[21] = 2097151;
      aint2[22] = 4194303;
      aint2[23] = 8388607;
      aint2[24] = 16777215;
      aint2[25] = 33554431;
      aint2[26] = 67108863;
      aint2[27] = 134217727;
      aint2[28] = 268435455;
      aint2[29] = 536870911;
      aint2[30] = 1073741823;
      aint2[31] = Integer.MAX_VALUE;
      aint2[32] = -1;
      spr_u00B6_ = aint2;
      spr_u201C_ = new int[]{
      1,
      2,
      4,
      8,
      16,
      32,
      64,
      128,
      256,
      512,
      1024,
      2048,
      4096,
      8192,
      16384,
      32768,
      65536,
      131072,
      262144,
      524288,
      1048576,
      2097152,
      4194304,
      8388608,
      16777216,
      33554432,
      67108864,
      134217728,
      268435456,
      536870912,
      1073741824,
      Integer.MIN_VALUE,
      0
   };
   }

   public spragf(spragf spragf) {
      this.spr_u2031_ = spragf.spr_u2031_;
      this.spr_u203C_ = spragf.spr_u203C_;
      this.spr_u2026_ = sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(spragf.spr_u2026_);
   }

   public spragf spr_u258A__u2046_/* $VF was: spr▊⁆ */() {
      spragf spragf;
      int i;
      for (int j = i = (spragf = new spragf(this.spr_u2031_ + 1, this.spr_u2026_)).spr_u203C_ - 1; j >= 1; j = i) {
         spragf.spr_u2026_[i] = spragf.spr_u2026_[i] << 1;
         int k = i;
         int l = spragf.spr_u2026_[i] | spragf.spr_u2026_[i - 1] >>> 31;
         i--;
         spragf.spr_u2026_[k] = l;
      }

      spragf.spr_u2026_[0] = spragf.spr_u2026_[0] << 1;
      return spragf;
   }

   public void spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */() {
      spragf spragf = this;

      int i;
      for (i = this.spr_u203C_ - 1; spragf.spr_u2026_[i] == 0 && i > 0; i--) {
         spragf = this;
      }

      int k = this.spr_u2026_[i];
      int j = 0;

      for (int l = k; l != 0; l = k) {
         j++;
         k >>>= 1;
      }

      this.spr_u2031_ = (i << 5) + j;
      this.spr_u203C_ = i + 1;
   }

   public int[] spr_u25A4__u2046_/* $VF was: spr▤⁆ */() {
      int[] aint1 = new int[this.spr_u203C_];
      boolean flag = true;
      int[] aint = aint1;
      System.arraycopy(this.spr_u2026_, 0, aint, 0, this.spr_u203C_);
      return aint;
   }

   public spragf(int i) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint = new int[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = j;
   }

   public void spr_u2530__u2020_/* $VF was: spr┰† */() {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         this.spr_u2026_[i++] = 0;
      }
   }

   public void spr_u2585__u2020_/* $VF was: spr▅† */() {
      if (!this.spr_u21AE_/* $VF was: spr↮ */()) {
         if (this.spr_u2026_.length >= this.spr_u203C_ << 1) {
            int j;
            for (int l = j = this.spr_u203C_ - 1; l >= 0; l = j) {
               this.spr_u2026_[(j << 1) + 1] = spr_u2018_[(this.spr_u2026_[j] & 0xFF0000) >>> 16] | spr_u2018_[(this.spr_u2026_[j] & 0xFF000000) >>> 24] << 16;
               int i1 = j << 1;
               int j1 = spr_u2018_[this.spr_u2026_[j] & 0xFF] | spr_u2018_[(this.spr_u2026_[j] & 0xFF00) >>> 8] << 16;
               j--;
               this.spr_u2026_[i1] = j1;
            }

            this.spr_u203C_ <<= 1;
            this.spr_u2031_ = (this.spr_u2031_ << 1) - 1;
         } else {
            int[] aint1 = new int[this.spr_u203C_ << 1];
            int l1 = 1;
            int[] aint = aint1;

            int i;
            for (int k = i = 0; k < this.spr_u203C_; k = i) {
               aint[i << 1] = spr_u2018_[this.spr_u2026_[i] & 0xFF] | spr_u2018_[(this.spr_u2026_[i] & 0xFF00) >>> 8] << 16;
               int k1 = (i << 1) + 1;
               l1 = spr_u2018_[(this.spr_u2026_[i] & 0xFF0000) >>> 16] | spr_u2018_[(this.spr_u2026_[i] & 0xFF000000) >>> 24] << 16;
               i++;
               aint[k1] = l1;
            }

            this.spr_u2026_ = null;
            this.spr_u2026_ = aint;
            this.spr_u203C_ <<= 1;
            this.spr_u2031_ = (this.spr_u2031_ << 1) - 1;
         }
      }
   }

   public spragf(int i, int[] aint) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint1 = new int[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aint1;
      this.spr_u2031_ = j;
      int k = Math.min(this.spr_u203C_, aint.length);
      System.arraycopy(aint, 0, this.spr_u2026_, 0, k);
      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
   }

   public void spr_u2541__u2046_/* $VF was: spr╁⁆ */(int i, int j) {
      int l = i >>> 5;
      int j1 = 32 - (i & 31);
      int i1 = i - j >>> 5;
      int k1 = 32 - (i - j & 31);
      int i2 = (i << 1) - 2 >>> 5;
      int j2 = l;

      int k;
      for (int l2 = k = i2; l2 > j2; l2 = k) {
         long l1 = this.spr_u2026_[k] & 4294967295L;
         this.spr_u2026_[k - l - 1] = this.spr_u2026_[k - l - 1] ^ (int)(l1 << j1);
         this.spr_u2026_[k - l] = (int)(this.spr_u2026_[k - l] ^ l1 >>> 32 - j1);
         this.spr_u2026_[k - i1 - 1] = this.spr_u2026_[k - i1 - 1] ^ (int)(l1 << k1);
         this.spr_u2026_[k - i1] = (int)(this.spr_u2026_[k - i1] ^ l1 >>> 32 - k1);
         this.spr_u2026_[k--] = 0;
      }

      long k2 = this.spr_u2026_[j2] & 4294967295L & 4294967295L << (i & 31);
      this.spr_u2026_[0] = (int)(this.spr_u2026_[0] ^ k2 >>> 32 - j1);
      if (j2 - i1 - 1 >= 0) {
         this.spr_u2026_[j2 - i1 - 1] = this.spr_u2026_[j2 - i1 - 1] ^ (int)(k2 << k1);
      }

      this.spr_u2026_[j2 - i1] = (int)(this.spr_u2026_[j2 - i1] ^ k2 >>> 32 - k1);
      this.spr_u2026_[j2] = this.spr_u2026_[j2] & spr_u00B6_[i & 31];
      this.spr_u203C_ = (i - 1 >>> 5) + 1;
      this.spr_u2031_ = i;
   }

   @Override
   public Object clone() {
      return new spragf(this);
   }


   private void spr_u2021__u2046_(int arg0) {
      if (this.spr_u203C_ <= this.spr_u2026_.length) {
         int var2;
         for (int var10000 = var2 = this.spr_u203C_ - 1; var10000 >= arg0; var10000 = var2) {
            int var10001 = var2;
            int var10002 = this.spr_u2026_[var2 - arg0];
            var2--;
            this.spr_u2026_[var10001] = var10002;
         }

         for (int var5 = var2 = 0; var5 < arg0; var5 = var2) {
            this.spr_u2026_[var2++] = 0;
         }
      } else {
         int[] var10003 = new int[this.spr_u203C_];
         boolean var10005 = true;
         int[] var4 = var10003;
         System.arraycopy(this.spr_u2026_, 0, var4, arg0, this.spr_u203C_ - arg0);
         this.spr_u2026_ = null;
         this.spr_u2026_ = var4;
      }
   }

   private void spr_u233B__u2046_() {
      if ((this.spr_u2031_ & 31) != 0) {
         this.spr_u2026_[this.spr_u203C_ - 1] = this.spr_u2026_[this.spr_u203C_ - 1] & spr_u00B6_[this.spr_u2031_ & 31];
      }
   }

   private spragf spr_u251F__u2046_(int arg0) {
      int var2 = Math.min(arg0, this.spr_u203C_ - arg0);
      spragf var3 = new spragf(var2 << 5);
      if (this.spr_u203C_ >= arg0) {
         System.arraycopy(this.spr_u2026_, arg0, var3.spr_u2026_, 0, var2);
      }

      return var3;
   }

   private static int[] spr_u2582__u2046_(int arg0, int arg1) {
      int[] var10000 = new int[2];
      boolean var10002 = true;
      int[] var2 = var10000;
      if (arg0 != 0 && arg1 != 0) {
         long var3;
         var3 = (var3 = arg1) & 4294967295L;
         long var6 = 0L;

         int var5;
         for (int var9 = var5 = 1; var9 <= 32; var9 = var5) {
            if ((arg0 & spr_u201C_[var5 - 1]) != 0) {
               var6 ^= var3;
            }

            var5++;
            var3 <<= 1;
         }

         var2[1] = (int)(var6 >>> 32);
         var2[0] = (int)(var6 & 4294967295L);
         return var2;
      } else {
         return var2;
      }
   }

   private static int[] spr_u2543__u2046_(int[] arg0, int[] arg1) {
      int[] var10000 = new int[8];
      boolean var10002 = true;
      int[] var2 = var10000;
      var10000 = new int[2];
      var10002 = true;
      int[] var3 = var10000;
      System.arraycopy(arg0, 0, var3, 0, Math.min(2, arg0.length));
      var10000 = new int[2];
      var10002 = true;
      int[] var4 = var10000;
      if (arg0.length > 2) {
         System.arraycopy(arg0, 2, var4, 0, Math.min(2, arg0.length - 2));
      }

      var10000 = new int[2];
      var10002 = true;
      int[] var5 = var10000;
      System.arraycopy(arg1, 0, var5, 0, Math.min(2, arg1.length));
      var10000 = new int[2];
      var10002 = true;
      int[] var6 = var10000;
      if (arg1.length > 2) {
         System.arraycopy(arg1, 2, var6, 0, Math.min(2, arg1.length - 2));
      }

      label51: {
         if (var4[1] == 0 && var6[1] == 0) {
            if (var4[0] != 0 || var6[0] != 0) {
               var10000 = var4;
               int[] var8 = spr_u2582__u2046_(var4[0], var6[0]);
               var2[5] ^= var8[1];
               var2[4] ^= var8[0];
               var2[3] ^= var8[1];
               var2[2] ^= var8[0];
               break label51;
            }
         } else {
            int[] var7 = spr_u203B__u2046_(var4, var6);
            var2[7] ^= var7[3];
            var2[6] ^= var7[2];
            var2[5] ^= var7[1] ^ var7[3];
            var2[4] ^= var7[0] ^ var7[2];
            var2[3] ^= var7[1];
            var2[2] ^= var7[0];
         }

         var10000 = var4;
      }

      var10000[0] ^= var3[0];
      var4[1] ^= var3[1];
      var6[0] ^= var5[0];
      var6[1] ^= var5[1];
      if (var4[1] == 0 && var6[1] == 0) {
         int[] var10 = spr_u2582__u2046_(var4[0], var6[0]);
         var10000 = var3;
         var2[3] ^= var10[1];
         var2[2] ^= var10[0];
      } else {
         int[] var9 = spr_u203B__u2046_(var4, var6);
         var10000 = var3;
         var2[5] ^= var9[3];
         var2[4] ^= var9[2];
         var2[3] ^= var9[1];
         var2[2] ^= var9[0];
      }

      if (var10000[1] == 0 && var5[1] == 0) {
         int[] var12 = spr_u2582__u2046_(var3[0], var5[0]);
         var2[3] ^= var12[1];
         var2[2] ^= var12[0];
         var2[1] ^= var12[1];
         var2[0] ^= var12[0];
         return var2;
      } else {
         int[] var11 = spr_u203B__u2046_(var3, var5);
         var2[5] ^= var11[3];
         var2[4] ^= var11[2];
         var2[3] ^= var11[1] ^ var11[3];
         var2[2] ^= var11[0] ^ var11[2];
         var2[1] ^= var11[1];
         var2[0] ^= var11[0];
         return var2;
      }
   }

   private spragf spr_u25D0__u2046_(int arg0) {
      spragf var2 = new spragf(arg0 << 5);
      System.arraycopy(this.spr_u2026_, 0, var2.spr_u2026_, 0, Math.min(arg0, this.spr_u203C_));
      return var2;
   }

   private static int[] spr_u222D__u2046_(int[] arg0, int[] arg1) {
      int[] var10000 = new int[16];
      boolean var10002 = true;
      int[] var2 = var10000;
      var10000 = new int[4];
      var10002 = true;
      int[] var3 = var10000;
      System.arraycopy(arg0, 0, var3, 0, Math.min(4, arg0.length));
      var10000 = new int[4];
      var10002 = true;
      int[] var4 = var10000;
      if (arg0.length > 4) {
         System.arraycopy(arg0, 4, var4, 0, Math.min(4, arg0.length - 4));
      }

      var10000 = new int[4];
      var10002 = true;
      int[] var5 = var10000;
      System.arraycopy(arg1, 0, var5, 0, Math.min(4, arg1.length));
      var10000 = new int[4];
      var10002 = true;
      int[] var6 = var10000;
      if (arg1.length > 4) {
         System.arraycopy(arg1, 4, var6, 0, Math.min(4, arg1.length - 4));
      }

      label49: {
         if (var4[3] == 0 && var4[2] == 0 && var6[3] == 0 && var6[2] == 0) {
            if (var4[1] != 0 || var6[1] != 0) {
               var10000 = var4;
               int[] var10 = spr_u203B__u2046_(var4, var6);
               var2[11] ^= var10[3];
               var2[10] ^= var10[2];
               var2[9] ^= var10[1];
               var2[8] ^= var10[0];
               var2[7] ^= var10[3];
               var2[6] ^= var10[2];
               var2[5] ^= var10[1];
               var2[4] ^= var10[0];
               break label49;
            }

            if (var4[0] != 0 || var6[0] != 0) {
               var10000 = var4;
               int[] var9 = spr_u2582__u2046_(var4[0], var6[0]);
               var2[9] ^= var9[1];
               var2[8] ^= var9[0];
               var2[5] ^= var9[1];
               var2[4] ^= var9[0];
               break label49;
            }
         } else {
            int[] var7 = spr_u2543__u2046_(var4, var6);
            var2[15] ^= var7[7];
            var2[14] ^= var7[6];
            var2[13] ^= var7[5];
            var2[12] ^= var7[4];
            var2[11] ^= var7[3] ^ var7[7];
            var2[10] ^= var7[2] ^ var7[6];
            var2[9] ^= var7[1] ^ var7[5];
            var2[8] ^= var7[0] ^ var7[4];
            var2[7] ^= var7[3];
            var2[6] ^= var7[2];
            var2[5] ^= var7[1];
            var2[4] ^= var7[0];
         }

         var10000 = var4;
      }

      var10000[0] ^= var3[0];
      var4[1] ^= var3[1];
      var4[2] ^= var3[2];
      var4[3] ^= var3[3];
      var6[0] ^= var5[0];
      var6[1] ^= var5[1];
      var6[2] ^= var5[2];
      var6[3] ^= var5[3];
      int[] var11 = spr_u2543__u2046_(var4, var6);
      var2[11] ^= var11[7];
      var2[10] ^= var11[6];
      var2[9] ^= var11[5];
      var2[8] ^= var11[4];
      var2[7] ^= var11[3];
      var2[6] ^= var11[2];
      var2[5] ^= var11[1];
      var2[4] ^= var11[0];
      int[] var8 = spr_u2543__u2046_(var3, var5);
      var2[11] ^= var8[7];
      var2[10] ^= var8[6];
      var2[9] ^= var8[5];
      var2[8] ^= var8[4];
      var2[7] ^= var8[3] ^ var8[7];
      var2[6] ^= var8[2] ^ var8[6];
      var2[5] ^= var8[1] ^ var8[5];
      var2[4] ^= var8[0] ^ var8[4];
      var2[3] ^= var8[3];
      var2[2] ^= var8[2];
      var2[1] ^= var8[1];
      var2[0] ^= var8[0];
      return var2;
   }

   private static int[] spr_u203B__u2046_(int[] arg0, int[] arg1) {
      int[] var10000 = new int[4];
      boolean var10002 = true;
      int[] var2 = var10000;
      int var3 = arg0[0];
      int var4 = 0;
      if (arg0.length > 1) {
         var4 = arg0[1];
      }

      int var5 = arg1[0];
      int var6 = 0;
      if (arg1.length > 1) {
         var6 = arg1[1];
      }

      if (var4 != 0 || var6 != 0) {
         int[] var7 = spr_u2582__u2046_(var4, var6);
         var2[3] ^= var7[1];
         var2[2] ^= var7[0] ^ var7[1];
         var2[1] ^= var7[0];
      }

      int[] var9 = spr_u2582__u2046_(var3 ^ var4, var5 ^ var6);
      var2[2] ^= var9[1];
      var2[1] ^= var9[0];
      int[] var8 = spr_u2582__u2046_(var3, var5);
      var2[2] ^= var8[1];
      var2[1] ^= var8[0] ^ var8[1];
      var2[0] ^= var8[0];
      return var2;
   }

   private static int[] spr_u2533__u2046_(int[] arg0, int[] arg1) {
      int[] var10000 = new int[32];
      boolean var10002 = true;
      int[] var2 = var10000;
      var10000 = new int[8];
      var10002 = true;
      int[] var3 = var10000;
      System.arraycopy(arg0, 0, var3, 0, Math.min(8, arg0.length));
      var10000 = new int[8];
      var10002 = true;
      int[] var4 = var10000;
      if (arg0.length > 8) {
         System.arraycopy(arg0, 8, var4, 0, Math.min(8, arg0.length - 8));
      }

      var10000 = new int[8];
      var10002 = true;
      int[] var5 = var10000;
      System.arraycopy(arg1, 0, var5, 0, Math.min(8, arg1.length));
      var10000 = new int[8];
      var10002 = true;
      int[] var6 = var10000;
      if (arg1.length > 8) {
         System.arraycopy(arg1, 8, var6, 0, Math.min(8, arg1.length - 8));
      }

      int[] var7 = spr_u222D__u2046_(var4, var6);
      var2[31] ^= var7[15];
      var2[30] ^= var7[14];
      var2[29] ^= var7[13];
      var2[28] ^= var7[12];
      var2[27] ^= var7[11];
      var2[26] ^= var7[10];
      var2[25] ^= var7[9];
      var2[24] ^= var7[8];
      var2[23] ^= var7[7] ^ var7[15];
      var2[22] ^= var7[6] ^ var7[14];
      var2[21] ^= var7[5] ^ var7[13];
      var2[20] ^= var7[4] ^ var7[12];
      var2[19] ^= var7[3] ^ var7[11];
      var2[18] ^= var7[2] ^ var7[10];
      var2[17] ^= var7[1] ^ var7[9];
      var2[16] ^= var7[0] ^ var7[8];
      var2[15] ^= var7[7];
      var2[14] ^= var7[6];
      var2[13] ^= var7[5];
      var2[12] ^= var7[4];
      var2[11] ^= var7[3];
      var2[10] ^= var7[2];
      var2[9] ^= var7[1];
      var2[8] ^= var7[0];
      var4[0] ^= var3[0];
      var4[1] ^= var3[1];
      var4[2] ^= var3[2];
      var4[3] ^= var3[3];
      var4[4] ^= var3[4];
      var4[5] ^= var3[5];
      var4[6] ^= var3[6];
      var4[7] ^= var3[7];
      var6[0] ^= var5[0];
      var6[1] ^= var5[1];
      var6[2] ^= var5[2];
      var6[3] ^= var5[3];
      var6[4] ^= var5[4];
      var6[5] ^= var5[5];
      var6[6] ^= var5[6];
      var6[7] ^= var5[7];
      int[] var8 = spr_u222D__u2046_(var4, var6);
      var2[23] ^= var8[15];
      var2[22] ^= var8[14];
      var2[21] ^= var8[13];
      var2[20] ^= var8[12];
      var2[19] ^= var8[11];
      var2[18] ^= var8[10];
      var2[17] ^= var8[9];
      var2[16] ^= var8[8];
      var2[15] ^= var8[7];
      var2[14] ^= var8[6];
      var2[13] ^= var8[5];
      var2[12] ^= var8[4];
      var2[11] ^= var8[3];
      var2[10] ^= var8[2];
      var2[9] ^= var8[1];
      var2[8] ^= var8[0];
      int[] var9 = spr_u222D__u2046_(var3, var5);
      var2[23] ^= var9[15];
      var2[22] ^= var9[14];
      var2[21] ^= var9[13];
      var2[20] ^= var9[12];
      var2[19] ^= var9[11];
      var2[18] ^= var9[10];
      var2[17] ^= var9[9];
      var2[16] ^= var9[8];
      var2[15] ^= var9[7] ^ var9[15];
      var2[14] ^= var9[6] ^ var9[14];
      var2[13] ^= var9[5] ^ var9[13];
      var2[12] ^= var9[4] ^ var9[12];
      var2[11] ^= var9[3] ^ var9[11];
      var2[10] ^= var9[2] ^ var9[10];
      var2[9] ^= var9[1] ^ var9[9];
      var2[8] ^= var9[0] ^ var9[8];
      var2[7] ^= var9[7];
      var2[6] ^= var9[6];
      var2[5] ^= var9[5];
      var2[4] ^= var9[4];
      var2[3] ^= var9[3];
      var2[2] ^= var9[2];
      var2[1] ^= var9[1];
      var2[0] ^= var9[0];
      return var2;
   }

   private spragf spr_u2446__u222E_(spragf arg0) {
      spragf var2 = new spragf(this.spr_u2031_ << 1);
      if (this.spr_u2031_ <= 32) {
         var2.spr_u2026_ = spr_u2582__u2046_(this.spr_u2026_[0], arg0.spr_u2026_[0]);
         return var2;
      } else if (this.spr_u2031_ <= 64) {
         var2.spr_u2026_ = spr_u203B__u2046_(this.spr_u2026_, arg0.spr_u2026_);
         return var2;
      } else if (this.spr_u2031_ <= 128) {
         var2.spr_u2026_ = spr_u2543__u2046_(this.spr_u2026_, arg0.spr_u2026_);
         return var2;
      } else if (this.spr_u2031_ <= 256) {
         var2.spr_u2026_ = spr_u222D__u2046_(this.spr_u2026_, arg0.spr_u2026_);
         return var2;
      } else if (this.spr_u2031_ <= 512) {
         var2.spr_u2026_ = spr_u2533__u2046_(this.spr_u2026_, arg0.spr_u2026_);
         return var2;
      } else {
         int var3 = sproef.spr_u258E__u2020_(this.spr_u2031_ - 1);
         int var11;
         spragf var4 = this.spr_u25D0__u2046_(((var11 = spr_u201C_[var3]) - 1 >> 5) + 1);
         spragf var5 = this.spr_u251F__u2046_((var11 - 1 >> 5) + 1);
         spragf var6 = arg0.spr_u25D0__u2046_((var11 - 1 >> 5) + 1);
         spragf var7 = arg0.spr_u251F__u2046_((var11 - 1 >> 5) + 1);
         spragf var8 = var5.spr_u2446__u222E_(var7);
         spragf var9 = var4.spr_u2446__u222E_(var6);
         var4.spr_u2544__u222D_(var5);
         var6.spr_u2544__u222D_(var7);
         spragf var10 = var4.spr_u2446__u222E_(var6);
         var2.spr_u2156__u222D_(var8, var11 << 1);
         var2.spr_u2156__u222D_(var8, var11);
         var2.spr_u2156__u222D_(var10, var11);
         var2.spr_u2156__u222D_(var9, var11);
         var2.spr_u2544__u222D_(var9);
         return var2;
      }
   }
}
