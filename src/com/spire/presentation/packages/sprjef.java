package com.spire.presentation.packages;

import java.security.SecureRandom;
import java.util.Vector;

public class sprjef extends sprtbf {
   private int spr_u2020_;
   private int spr_u2026_;
   private static final int spr_u203C_ = 64;
   public int[][] spr_u201D_;
   private int spr_u2031_;

   private void spr_u2588__u2021_/* $VF was: spr█‡ */() throws RuntimeException {
      if ((super.spr_u201D_ & 7) == 0) {
         throw new RuntimeException(sprkto.spr_u2156__u201C_("\u0003-2e2=# 96>*9e3 072 w,$e3,!,$,5)2e5<w}v"));
      }
      int candidate = 0;
      int divisor = 0;
      int result = 0;
      this.spr_u2026_ = 1;
      while (result != 1) {
         candidate = this.spr_u2026_ * super.spr_u201D_ + 1;
         if (sproef.spr_u2593__u2020_(candidate)) {
            divisor = sproef.spr_uFEFF__u2014__u2020_(2, candidate);
            result = sproef.spr_u2593__u2021_(this.spr_u2026_ * super.spr_u201D_ / divisor, super.spr_u201D_);
         }
         this.spr_u2026_++;
      }
      this.spr_u2026_--;
      if (this.spr_u2026_ == 1) {
         candidate = (super.spr_u201D_ << 1) + 1;
         if (sproef.spr_u2593__u2020_(candidate)) {
            divisor = sproef.spr_uFEFF__u2014__u2020_(2, candidate);
            result = sproef.spr_u2593__u2021_((super.spr_u201D_ << 1) / divisor, super.spr_u201D_);
            if (result == 1) {
               this.spr_u2026_++;
            }
         }
      }
   }

   private int spr_u2586__u2020_/* $VF was: spr▆† */(int type, int modulus) {
      java.util.Random random = new java.util.Random();
      int value = 0;
      while (value == 0) {
         value = random.nextInt() % (modulus - 1);
         if (value < 0) value += modulus - 1;
      }
      int gcd = sproef.spr_uFEFF__u2014__u2020_(value, modulus);
      while (gcd % type != 0 || gcd == 0) {
         while (value == 0) {
            value = random.nextInt() % (modulus - 1);
            if (value < 0) value += modulus - 1;
         }
         gcd = sproef.spr_uFEFF__u2014__u2020_(value, modulus);
      }
      int power = value;
      int count = type / gcd;
      for (int k = 2; k <= count; k++) power *= value;
      return power;
   }

   private void spr_u253D__u2020_/* $VF was: spr┽† */() {
      if ((this.spr_u2026_ & 7) == 0) {
         throw new RuntimeException(sprkto.spr_u2156__u201C_("5,$-27w+\"7w#\" %e\u0010$\"6$64-2e\u0019*%(6)5$$ 9e>(')2(2+#,27#"));
      }
      int modulus = this.spr_u2026_ * super.spr_u201D_ + 1;
      int[] indices = new int[modulus];
      int factor = this.spr_u2026_ == 1 ? 1 : this.spr_u2026_ == 2 ? modulus - 1 : this.spr_u2586__u2020_(this.spr_u2026_, modulus);
      int currentFactor = 1;
      for (int outer = 0; outer < this.spr_u2026_; outer++) {
         int current = currentFactor;
         for (int bit = 0; bit < super.spr_u201D_; bit++) {
            indices[current] = bit;
            current = (current << 1) % modulus;
            if (current < 0) current += modulus;
         }
         currentFactor = factor * currentFactor % modulus;
         if (currentFactor < 0) currentFactor += modulus;
      }
      if (this.spr_u2026_ == 1) {
         for (int index = 1; index < modulus - 1; index++) {
            int row = indices[index + 1];
            int value = indices[modulus - index];
            if (this.spr_u201D_[row][0] == -1) this.spr_u201D_[row][0] = value;
            else this.spr_u201D_[row][1] = value;
         }
         int half = super.spr_u201D_ >> 1;
         for (int index = 1; index <= half; index++) {
            int low = index - 1;
            int high = half + index - 1;
            if (this.spr_u201D_[low][0] == -1) this.spr_u201D_[low][0] = high;
            else this.spr_u201D_[low][1] = high;
            if (this.spr_u201D_[high][0] == -1) this.spr_u201D_[high][0] = low;
            else this.spr_u201D_[high][1] = low;
         }
         return;
      }
      if (this.spr_u2026_ == 2) {
         for (int index = 1; index < modulus - 1; index++) {
            int row = indices[index + 1];
            int value = indices[modulus - index];
            if (this.spr_u201D_[row][0] == -1) this.spr_u201D_[row][0] = value;
            else this.spr_u201D_[row][1] = value;
         }
         return;
      }
      throw new RuntimeException(sprxaea.spr_u2156__u201C_("\u0019C\u001aTVY\u000f]\u0013\rG\r\u0019_VY\u000f]\u0013\rD\r\u001f@\u0006A\u0013@\u0013C\u0002H\u0012"));
   }

   @Override
   public void spr_u2546__u2020_/* $VF was: spr╆† */() {
      if (this.spr_u2026_ == 1) {
         super.spr_u2026_ = new spragf(super.spr_u201D_ + 1, sprxaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("7a:"));
      } else {
         if (this.spr_u2026_ == 2) {
            spragf spragfxxx = new spragf(super.spr_u201D_ + 1, sprkto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u000b\u0012"));
            spragf spragfx = new spragf(super.spr_u201D_ + 1, "X");
            int j = 1;
            spragfx.spr_u2544__u222D_/* $VF was: spr╄∭ */(spragfxxx);

            for (int i = 1; j < super.spr_u201D_; j = i) {
               spragf spragfxx = spragfxxx;
               spragfxxx = spragfx;
               spragfx = spragfx.spr_u258A__u2046_/* $VF was: spr▊⁆ */();
               i++;
               spragfx.spr_u2544__u222D_/* $VF was: spr╄∭ */(spragfxx);
            }

            super.spr_u2026_ = spragfx;
         }
      }
   }

   public int spr_u21A0__u2020_/* $VF was: spr↠† */() {
      return this.spr_u2031_;
   }

   public int spr_u3028__u2021_/* $VF was: spr〨‡ */() {
      return this.spr_u2020_;
   }

   public int[][] spr_u232C__u2020_/* $VF was: spr⌬† */(int[][] aint) {
      int[][] aint1 = new int[super.spr_u201D_][super.spr_u201D_];
      aint1 = aint;
      int[][] aint2 = new int[super.spr_u201D_][super.spr_u201D_];

      int i;
      for (int j1 = i = 0; j1 < super.spr_u201D_; j1 = i) {
         aint2[i][i++] = 1;
      }

      int j;
      for (int k = i = 0; k < super.spr_u201D_; k = ++i) {
         for (int l = j = i; l < super.spr_u201D_; l = j) {
            int[] aint3 = aint1[super.spr_u201D_ - 1 - i];
            int i1 = j;
            int k1 = aint1[i][i];
            j++;
            aint3[i1] = k1;
         }
      }

      return (int[][])null;
   }

   @Override
   public sprdcf spr_u2555__u222E_/* $VF was: spr╕∮ */(spragf spragf) {
      sprnaf sprnafx;
      int i1 = (sprnafx = new sprnaf(spragf, this)).spr_u2528_/* $VF was: spr┨ */();

      while (i1 > 1) {
         int i;
         int j;
         sprnaf candidate;
         do {
            sprfcf sprfcf = new sprfcf(this, super.spr_u2031_);
            sprnaf sprnafxx;
            (sprnafxx = new sprnaf(2, sprfcf.spr_u2591__u222D_/* $VF was: spr░∭ */(this))).spr_u251E__u222E_/* $VF was: spr┞∮ */(1, sprfcf);
            sprnaf sprnafxxx = new sprnaf(sprnafxx);

            int k;
            for (int l = k = 1; l <= super.spr_u201D_ - 1; l = k) {
               sprnaf sprnafxxxx = sprnafxxx.spr_u2579__u222E_/* $VF was: spr╹∮ */(sprnafxxx, sprnafx);
               k++;
               sprnafxxx = sprnafxxxx.spr_u253C__u222D_/* $VF was: spr┼∭ */(sprnafxx);
            }

            candidate = sprnafxxx.spr_u251C__u222D_/* $VF was: spr├∭ */(sprnafx);
            i = candidate.spr_u2528_/* $VF was: spr┨ */();
            j = sprnafx.spr_u2528_/* $VF was: spr┨ */();
         } while (i == 0 || i == j);

         i1 = (i << 1 > j ? (sprnafx = sprnafx.spr_u2556__u222E_/* $VF was: spr╖∮ */(candidate)) : (sprnafx = new sprnaf(candidate))).spr_u2528_/* $VF was: spr┨ */();
      }

      return sprnafx.spr_u2517__u2020_/* $VF was: spr┗† */(0);
   }

   @Override
   public void spr_u252A__u222E_/* $VF was: spr┪∮ */(sprtbf sprtbf) {
      if (super.spr_u201D_ != sprtbf.spr_u201D_) {
         throw new IllegalArgumentException(
            sprxaea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1kDC0D\u0013A\u0012\u0003\u0015B\u001b]\u0003Y\u0013n9o;L\u0002_\u001fUL\r4\u001cVE\u0017^VLVI\u001fK\u0010H\u0004H\u0018YVI\u0013J\u0004H\u0013\r\u0017C\u0012\r\u0002E\u0003^VN\u0017C\u0018B\u0002\r\u0014HVN\u0019[\u0013_\u0002H\u0012\r\u0002BW"
            )
         );
      }

      spragf[] aspragf1 = new spragf[super.spr_u201D_];
      boolean flag = true;
      spragf[] aspragf = aspragf1;

      int i;
      for (int k = i = 0; k < super.spr_u201D_; k = i) {
         int l1 = i;
         spragf spragf = new spragf(super.spr_u201D_);
         i++;
         aspragf[l1] = spragf;
      }

      sprdcf sprdcfx;
      while ((sprdcfx = sprtbf.spr_u2555__u222E_/* $VF was: spr╕∮ */(super.spr_u2026_)).spr_u21AE_/* $VF was: spr↮ */()) {
      }

      sprvwe[] asprvwe1 = new sprvwe[super.spr_u201D_];
      flag = true;
      sprvwe[] asprvwe = asprvwe1;
      ((Object[])asprvwe1)[0] = (sprdcf)sprdcfx.clone();

      for (int l = i = 1; l < super.spr_u201D_; l = i) {
         int k1 = i;
         sprdcf next = asprvwe[i - 1].spr_u2584__u2021_/* $VF was: spr▄‡ */();
         i++;
         ((Object[])asprvwe)[k1] = next;
      }

      int j;
      for (int i1 = i = 0; i1 < super.spr_u201D_; i1 = ++i) {
         for (int j1 = j = 0; j1 < super.spr_u201D_; j1 = ++j) {
            if (asprvwe[i].spr_u2444__u2020_/* $VF was: spr⑄† */(j)) {
               aspragf[super.spr_u201D_ - j - 1].spr_u233A__u2046_/* $VF was: spr⌺⁆ */(super.spr_u201D_ - i - 1);
            }
         }
      }

      super.spr_u203C_.addElement(sprtbf);
      super.spr_u2020_.addElement(aspragf);
      sprtbf.spr_u203C_.addElement(this);
      sprtbf.spr_u2020_.addElement(this.spr_u250D__u222E_/* $VF was: spr┍∮ */(aspragf));
   }

   public sprjef(int i, SecureRandom securerandom) throws RuntimeException {
      super(securerandom);
      if (i < 3) {
         throw new IllegalArgumentException(sprkto.spr_u2156__u201C_/* $VF was: spr⅖“ */(".w(\"6#e5 w$#e; 66#ed"));
      }

      super.spr_u201D_ = i;
      this.spr_u2020_ = super.spr_u201D_ / 64;
      this.spr_u2031_ = super.spr_u201D_ & 63;
      sprjef sprjef;
      if (this.spr_u2031_ == 0) {
         sprjef = this;
         this.spr_u2031_ = 64;
      } else {
         sprjef = this;
         this.spr_u2020_++;
      }

      sprjef.spr_u2588__u2021_/* $VF was: spr█‡ */();
      if (this.spr_u2026_ >= 3) {
         throw new RuntimeException(
            new StringBuilder()
               .insert(0, sprxaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("|y\u001eHVY\u000f]\u0013\r\u0019KVY\u001eD\u0005\r\u0010D\u0013A\u0012\r\u001f^V"))
               .append(this.spr_u2026_)
               .toString()
         );
      }

      this.spr_u201D_ = new int[super.spr_u201D_][2];

      int j;
      for (int k = j = 0; k < super.spr_u201D_; k = j) {
         this.spr_u201D_[j][0] = -1;
         int[] aint = this.spr_u201D_[j];
         j++;
         aint[1] = -1;
      }

      this.spr_u253D__u2020_/* $VF was: spr┽† */();
      this.spr_u2546__u2020_/* $VF was: spr╆† */();
      super.spr_u203C_ = new Vector();
      super.spr_u2020_ = new Vector();
   }
}
