package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.ChartRotationThreeD;
import java.security.SecureRandom;
import java.util.Vector;

public class sprbbf extends sprtbf {
   private boolean spr_u2020_;
   private int[] spr_u2026_;
   private int spr_u203C_;
   private boolean spr_u201D_ = false;
   public spragf[] spr_u2031_;

   private boolean spr_u2595__u2020_/* $VF was: spr▕† */() {
      super.spr_u2026_ = new spragf(super.spr_u201D_ + 1);
      int i = 0;
      while (true) {
         i++;
         super.spr_u2026_.spr_u3180__u2020_/* $VF was: sprㆀ† */();
         super.spr_u2026_.spr_u233A__u2046_/* $VF was: spr⌺⁆ */(super.spr_u201D_);
         super.spr_u2026_.spr_u233A__u2046_/* $VF was: spr⌺⁆ */(0);
         if (super.spr_u2026_.spr_u232D__u2042_/* $VF was: spr⌭⁂ */()) {
            return true;
         }
      }
   }

   private boolean spr_u00A9__u2020_/* spr©† */() {
      boolean found = false;
      int attempts = 0;
      super.spr_u2026_ = new spragf(super.spr_u201D_ + 1);
      super.spr_u2026_.spr_u233A__u2046_(0);
      super.spr_u2026_.spr_u233A__u2046_(super.spr_u201D_);
      for (int i = 1; i < super.spr_u201D_ && !found; ++i) {
         super.spr_u2026_.spr_u233A__u2046_(i);
         ++attempts;
         found = super.spr_u2026_.spr_u232D__u2042_();
         if (found) {
            this.spr_u201D_ = true;
            this.spr_u203C_ = i;
            return found;
         }
         super.spr_u2026_.spr_u224B__u2046_(i);
         found = super.spr_u2026_.spr_u232D__u2042_();
      }
      return found;
   }

   private boolean spr_uFE34__u2020_/* spr︴† */() {
      boolean found = false;
      int attempts = 0;
      super.spr_u2026_ = new spragf(super.spr_u201D_ + 1);
      super.spr_u2026_.spr_u233A__u2046_(0);
      super.spr_u2026_.spr_u233A__u2046_(super.spr_u201D_);
      for (int i = 1; i <= super.spr_u201D_ - 3 && !found; ++i) {
         super.spr_u2026_.spr_u233A__u2046_(i);
         for (int j = i + 1; j <= super.spr_u201D_ - 2 && !found; ++j) {
            super.spr_u2026_.spr_u233A__u2046_(j);
            for (int k = j + 1; k <= super.spr_u201D_ - 1 && !found; ++k) {
               super.spr_u2026_.spr_u233A__u2046_(k);
               if (((super.spr_u201D_ & 1) != 0) | ((i & 1) != 0) | ((j & 1) != 0) | ((k & 1) != 0)) {
                  ++attempts;
                  found = super.spr_u2026_.spr_u232D__u2042_();
                  if (found) {
                     this.spr_u2020_ = true;
                     this.spr_u2026_[0] = i;
                     this.spr_u2026_[1] = j;
                     this.spr_u2026_[2] = k;
                     return found;
                  }
               }
               super.spr_u2026_.spr_u224B__u2046_(k);
            }
            super.spr_u2026_.spr_u224B__u2046_(j);
         }
         super.spr_u2026_.spr_u224B__u2046_(i);
      }
      return found;
   }

   private void spr_u2121__u2021_/* spr℡‡ */() {
      spragf[] basis = new spragf[super.spr_u201D_ - 1];
      this.spr_u2031_ = new spragf[super.spr_u201D_];
      for (int i = 0; i < this.spr_u2031_.length; ++i) {
         this.spr_u2031_[i] = new spragf(super.spr_u201D_, sprbhi.spr_u2156__u201C_("]%U/"));
      }
      for (int i = 0; i < super.spr_u201D_ - 1; ++i) {
         basis[i] = new spragf(1, ChartRotationThreeD.spr_u2156__u201C_("hqb"))
            .spr_u252A__u2021_(super.spr_u201D_ + i).spr_u252A__u222D_(super.spr_u2026_);
      }
      for (int i = 1; i <= Math.abs(super.spr_u201D_ >> 1); ++i) {
         for (int j = 1; j <= super.spr_u201D_; ++j) {
            if (basis[super.spr_u201D_ - (i << 1)].spr_u2444__u2020_(super.spr_u201D_ - j)) {
               this.spr_u2031_[j - 1].spr_u233A__u2046_(super.spr_u201D_ - i);
            }
         }
      }
      for (int i = Math.abs(super.spr_u201D_ >> 1) + 1; i <= super.spr_u201D_; ++i) {
         this.spr_u2031_[(i << 1) - super.spr_u201D_ - 1].spr_u233A__u2046_(super.spr_u201D_ - i);
      }
   }

   public boolean spr_u257A__u2020_/* $VF was: spr╺† */() {
      return this.spr_u201D_;
   }

   public int[] spr_u21C7__u2020_/* $VF was: spr⇇† */() throws RuntimeException {
      if (!this.spr_u2020_) {
         throw new RuntimeException();
      }

      int[] aint1 = new int[3];
      boolean flag = true;
      int[] aint = aint1;
      System.arraycopy(this.spr_u2026_, 0, aint, 0, 3);
      return aint;
   }

   public void spr_u2328__u2020_/* $VF was: spr⌨† */() {
      if (!this.spr_u00A9__u2020_/* $VF was: spr©† */()) {
         if (!this.spr_uFE34__u2020_/* $VF was: spr︴† */()) {
            this.spr_u2595__u2020_/* $VF was: spr▕† */();
         }
      }
   }

   public spragf spr_u215E__u2021_/* $VF was: spr⅞‡ */(int i) {
      return new spragf(this.spr_u2031_[i]);
   }

   @Override
   public sprdcf spr_u2555__u222E_/* spr╕∮ */(spragf polynomial) {
      sprnaf source = new sprnaf(polynomial, this);
      int degree = source.spr_u2528_();
      while (degree > 1) {
         sprvwe randomElement = new sprvwe(this, super.spr_u2031_);
         sprnaf factor = new sprnaf(2, sprvwe.spr_u250A__u222E_(this));
         factor.spr_u251E__u222E_(1, randomElement);
         sprnaf power = new sprnaf(factor);
         for (int count = 1; count <= super.spr_u201D_ - 1; ++count) {
            power = power.spr_u2579__u222E_(power, source).spr_u253C__u222D_(factor);
         }
         sprnaf remainder = power.spr_u251C__u222D_(source);
         int remainderDegree = remainder.spr_u2528_();
         degree = source.spr_u2528_();
         if (remainderDegree == 0 || remainderDegree == degree) continue;
         source = remainderDegree << 1 > degree ? source.spr_u2556__u222E_(remainder) : new sprnaf(remainder);
         degree = source.spr_u2528_();
      }
      return source.spr_u2517__u2020_(0);
   }

   public sprbbf(int i, SecureRandom securerandom) {
      super(securerandom);
      this.spr_u2020_ = false;
      int[] aint = new int[3];
      boolean flag = true;
      this.spr_u2026_ = aint;
      if (i < 3) {
         throw new IllegalArgumentException(ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0007RRLS\u001fEZ\u0007^S\u001fKZFLS\u001f\u0014"));
      }

      super.spr_u201D_ = i;
      this.spr_u2546__u2020_/* $VF was: spr╆† */();
      this.spr_u2121__u2021_/* $VF was: spr℡‡ */();
      super.spr_u203C_ = new Vector();
      super.spr_u2020_ = new Vector();
   }

   public sprbbf(int i, SecureRandom securerandom, boolean j) {
      super(securerandom);
      this.spr_u2020_ = false;
      int[] aint = new int[3];
      boolean flag = true;
      this.spr_u2026_ = aint;
      if (i < 3) {
         throw new IllegalArgumentException(sprbhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("l@j\u0015t\u0014'\u0002b@f\u0014'\fb\u0001t\u0014'S"));
      }

      super.spr_u201D_ = i;
      sprbbf sprbbf;
      if (j) {
         sprbbf = this;
         this.spr_u2546__u2020_/* $VF was: spr╆† */();
      } else {
         sprbbf = this;
         this.spr_u2328__u2020_/* $VF was: spr⌨† */();
      }

      sprbbf.spr_u2121__u2021_/* $VF was: spr℡‡ */();
      super.spr_u203C_ = new Vector();
      super.spr_u2020_ = new Vector();
   }

   public int spr_u2527__u2020_/* $VF was: spr┧† */() throws RuntimeException {
      if (!this.spr_u201D_) {
         throw new RuntimeException();
      } else {
         return this.spr_u203C_;
      }
   }

   @Override
   public void spr_u2546__u2020_/* $VF was: spr╆† */() {
      if (!this.spr_u00A9__u2020_/* $VF was: spr©† */()) {
         if (!this.spr_uFE34__u2020_/* $VF was: spr︴† */()) {
            this.spr_u2595__u2020_/* $VF was: spr▕† */();
         }
      }
   }

   @Override
   public void spr_u252A__u222E_/* $VF was: spr┪∮ */(sprtbf sprtbf) {
      if (super.spr_u201D_ != sprtbf.spr_u201D_) {
         throw new IllegalArgumentException(
            ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "`y\u0015QwPKFIPJVFSaVBSC\u0011DPJORKB|h}j^SMNG\u001d\u001fe\u000e\u0007WFL\u0007^\u0007[NYAZUZIK\u0007[BXUZB\u001fFQC\u001fSWRL\u0007\\FQIPS\u001fEZ\u0007\\HIBMSZC\u001fSP\u0006"
            )
         );
      }

      if (sprtbf instanceof sprjef) {
         sprtbf.spr_u252A__u222E_(this);
         return;
      }
      int degree = super.spr_u201D_;
      spragf[] matrix = new spragf[degree];
      for (int i = 0; i < degree; ++i) matrix[i] = new spragf(degree);
      sprdcf root;
      do {
         root = sprtbf.spr_u2555__u222E_(super.spr_u2026_);
      } while (root.spr_u21AE_());
      sprdcf[] powers;
      if (root instanceof sprfcf) {
         sprfcf[] concrete = new sprfcf[degree];
         concrete[degree - 1] = sprfcf.spr_u251F__u222D_((sprjef)sprtbf);
         powers = concrete;
      } else {
         sprvwe[] concrete = new sprvwe[degree];
         concrete[degree - 1] = sprvwe.spr_u251F__u222E_((sprbbf)sprtbf);
         powers = concrete;
      }
      powers[degree - 2] = root;
      for (int i = degree - 3; i >= 0; --i) {
         powers[i] = (sprdcf)powers[i + 1].spr_u2505__uFEFF__u2014_(root);
      }
      if (sprtbf instanceof sprjef) {
         for (int i = 0; i < degree; ++i) {
            for (int j = 0; j < degree; ++j) {
               if (powers[i].spr_u2444__u2020_(degree - j - 1)) {
                  matrix[degree - j - 1].spr_u233A__u2046_(degree - i - 1);
               }
            }
         }
      } else {
         for (int i = 0; i < degree; ++i) {
            for (int j = 0; j < degree; ++j) {
               if (powers[i].spr_u2444__u2020_(j)) {
                  matrix[degree - j - 1].spr_u233A__u2046_(degree - i - 1);
               }
            }
         }
      }
      super.spr_u203C_.addElement(sprtbf);
      super.spr_u2020_.addElement(matrix);
      sprtbf.spr_u203C_.addElement(this);
      sprtbf.spr_u2020_.addElement(this.spr_u250D__u222E_(matrix));
   }

   public boolean spr_u2536__u2021_/* $VF was: spr┶‡ */() {
      return this.spr_u2020_;
   }

   public sprbbf(int i, SecureRandom securerandom, spragf spragf) throws RuntimeException {
      super(securerandom);
      this.spr_u2020_ = false;
      int[] aint = new int[3];
      boolean flag = true;
      this.spr_u2026_ = aint;
      if (i < 3) {
         throw new IllegalArgumentException(sprbhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004b\u0007u\u0005b@j\u0015t\u0014'\u0002b@f\u0014'\fb\u0001t\u0014'S"));
      }

      if (spragf.spr_u2031__u2013_/* $VF was: spr‱– */() != i + 1) {
         throw new RuntimeException();
      }

      if (!spragf.spr_u232D__u2042_/* $VF was: spr⌭⁂ */()) {
         throw new RuntimeException();
      }

      super.spr_u201D_ = i;
      super.spr_u2026_ = spragf;
      this.spr_u2121__u2021_/* $VF was: spr℡‡ */();
      int j = 2;

      int k;
      for (int l = k = 1; l < super.spr_u2026_.spr_u2031__u2013_/* $VF was: spr‱– */() - 1; l = ++k) {
         if (super.spr_u2026_.spr_u2444__u2020_/* $VF was: spr⑄† */(k)) {
            if (++j == 3) {
               this.spr_u203C_ = k;
            }

            if (j <= 5) {
               this.spr_u2026_[j - 3] = k;
            }
         }
      }

      if (j == 3) {
         this.spr_u201D_ = true;
      }

      if (j == 5) {
         this.spr_u2020_ = true;
      }

      super.spr_u203C_ = new Vector();
      super.spr_u2020_ = new Vector();
   }
}
