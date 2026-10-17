package com.spire.presentation.packages;

public class sprnaf {
   private sprdcf[] spr_u201D_;
   private int spr_u2031_;

   private sprnaf(int count) {
      super();
      this.spr_u2031_ = count;
      this.spr_u201D_ = new sprdcf[this.spr_u2031_];
   }

   public sprnaf(sprnaf sprnaf) {
      sprdcf[] asprdcf1 = new sprdcf[sprnaf.spr_u2031_];
      boolean flag = true;
      this.spr_u201D_ = asprdcf1;
      int k = 0;
      this.spr_u2031_ = sprnaf.spr_u2031_;

      for (int i = 0; k < this.spr_u2031_; k = i) {
         sprdcf[] asprdcf = this.spr_u201D_;
         int j = i;
         sprdcf sprdcf = (sprdcf)sprnaf.spr_u201D_[i].clone();
         i++;
         asprdcf[j] = sprdcf;
      }
   }

   public final int spr_u2528_/* $VF was: spr┨ */() {
      int i;
      for (int j = i = this.spr_u2031_ - 1; j >= 0; j = --i) {
         if (!this.spr_u201D_[i].spr_u21AE_/* $VF was: spr↮ */()) {
            return i;
         }
      }

      return -1;
   }

   public final void spr_u2535__u2021_/* $VF was: spr┵‡ */(int i) {
      if (i > this.spr_u2031_) {
         sprdcf[] asprdcf1 = new sprdcf[i];
         boolean flag = true;
         sprdcf[] asprdcf = asprdcf1;
         System.arraycopy(this.spr_u201D_, 0, asprdcf, 0, this.spr_u2031_);
         sprtbf sprtbf = this.spr_u201D_[0].spr_u2580__u2020_/* $VF was: spr▀† */();
         int j;
         if (this.spr_u201D_[0] instanceof sprvwe) {
            for (int k = j = this.spr_u2031_; k < i; k = j) {
               int j1 = j;
               sprvwe sprvwe = com.spire.presentation.packages.sprvwe.spr_u250A__u222E_/* $VF was: spr┊∮ */((sprbbf)sprtbf);
               j++;
               asprdcf[j1] = sprvwe;
            }
         } else if (this.spr_u201D_[0] instanceof sprfcf) {
            for (int l = j = this.spr_u2031_; l < i; l = j) {
               int i1 = j;
               sprfcf sprfcf = com.spire.presentation.packages.sprfcf.spr_u2591__u222D_/* $VF was: spr░∭ */((sprjef)sprtbf);
               j++;
               asprdcf[i1] = sprfcf;
            }
         }

         this.spr_u2031_ = i;
         this.spr_u201D_ = asprdcf;
      }
   }

   public final sprdcf spr_u2517__u2020_/* $VF was: spr┗† */(int i) {
      return this.spr_u201D_[i];
   }

   @Override
   public int hashCode() {
      return this.spr_u2528_/* $VF was: spr┨ */() * 7 + sproze.spr_u233A__u2021_/* $VF was: spr⌺‡ */(this.spr_u201D_);
   }

   @Override
   public final boolean equals(Object object) {
      if (object != null && object instanceof sprnaf) {
         sprnaf sprnaf = (sprnaf)object;
         if (this.spr_u2528_/* $VF was: spr┨ */() != sprnaf.spr_u2528_/* $VF was: spr┨ */()) {
            return false;
         }

         int i;
         for (int j = i = 0; j < this.spr_u2031_; j = ++i) {
            if (!this.spr_u201D_[i].equals(sprnaf.spr_u201D_[i])) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public sprnaf(spragf spragf, sprtbf sprtbf) {
      this.spr_u2031_ = sprtbf.spr_u2528_/* $VF was: spr┨ */() + 1;
      sprdcf[] asprdcf = new sprdcf[this.spr_u2031_];
      boolean flag = true;
      this.spr_u201D_ = asprdcf;
      int i;
      if (sprtbf instanceof sprjef) {
         for (int k = i = 0; k < this.spr_u2031_; k = ++i) {
            if (spragf.spr_u2444__u2020_/* $VF was: spr⑄† */(i)) {
               this.spr_u201D_[i] = sprfcf.spr_u251F__u222D_/* $VF was: spr┟∭ */((sprjef)sprtbf);
            } else {
               this.spr_u201D_[i] = sprfcf.spr_u2591__u222D_/* $VF was: spr░∭ */((sprjef)sprtbf);
            }
         }
      } else {
         if (!(sprtbf instanceof sprbbf)) {
            throw new IllegalArgumentException(
               sprwlp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "$`\u0018v\u001a`\u0019f\u0015c3IFa\\M\u001d{\u0007{\u0006f\u001ahX/3IFa2f\u0011c\u0010&N/6>Tb\u0001|\u0000/\u0016jTn\u001a/\u001da\u0007{\u0015a\u0017jT`\u0012/3IFa;A6I\u001dj\u0018kT`\u0006/3IFa$`\u0018v\u001a`\u0019f\u0015c2f\u0011c\u0010."
               )
            );
         }

         for (int j = i = 0; j < this.spr_u2031_; j = ++i) {
            if (spragf.spr_u2444__u2020_/* $VF was: spr⑄† */(i)) {
               this.spr_u201D_[i] = sprvwe.spr_u251F__u222E_/* $VF was: spr┟∮ */((sprbbf)sprtbf);
            } else {
               this.spr_u201D_[i] = sprvwe.spr_u250A__u222E_/* $VF was: spr┊∮ */((sprbbf)sprtbf);
            }
         }
      }
   }

   public final sprnaf spr_u253B__u222E_/* $VF was: spr┻∮ */(sprdcf sprdcf) {
      sprnaf sprnaf = new sprnaf(this.spr_u2339_/* $VF was: spr⌹ */());

      int i;
      for (int j = i = 0; j < this.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         sprdcf[] asprdcf = sprnaf.spr_u201D_;
         int k = i;
         sprdcf sprdcfx = (sprdcf)this.spr_u201D_[i].spr_u2505__uFEFF__u2014_/* $VF was: spr┅﻿— */(sprdcf);
         i++;
         asprdcf[k] = sprdcfx;
      }

      return sprnaf;
   }

   public final void spr_u25A1__u2021_/* $VF was: spr□‡ */(int i) {
      if (i > 0) {
         int k = this.spr_u2031_;
         sprtbf sprtbf = this.spr_u201D_[0].spr_u2580__u2020_/* $VF was: spr▀† */();
         this.spr_u2535__u2021_/* $VF was: spr┵‡ */(this.spr_u2031_ + i);

         int j;
         for (int l1 = j = k - 1; l1 >= 0; l1 = j) {
            int i2 = j + i;
            sprdcf sprdcf = this.spr_u201D_[j];
            j--;
            this.spr_u201D_[i2] = sprdcf;
         }

         if (this.spr_u201D_[0] instanceof sprvwe) {
            for (int l = j = i - 1; l >= 0; l = j) {
               sprdcf[] asprdcf = this.spr_u201D_;
               int j1 = j;
               sprvwe sprvwe = com.spire.presentation.packages.sprvwe.spr_u250A__u222E_/* $VF was: spr┊∮ */((sprbbf)sprtbf);
               j--;
               asprdcf[j1] = sprvwe;
            }
         } else if (this.spr_u201D_[0] instanceof sprfcf) {
            for (int i1 = j = i - 1; i1 >= 0; i1 = j) {
               sprdcf[] asprdcf1 = this.spr_u201D_;
               int k1 = j;
               sprfcf sprfcf = com.spire.presentation.packages.sprfcf.spr_u2591__u222D_/* $VF was: spr░∭ */((sprjef)sprtbf);
               j--;
               asprdcf1[k1] = sprfcf;
            }
         }
      }
   }

   public final sprnaf spr_u2153__u222D_/* $VF was: spr⅓∭ */(sprnaf sprnaf) throws RuntimeException, ArithmeticException {
      return this.spr_u2515__u222E_/* $VF was: spr┕∮ */(sprnaf);
   }

   public final sprnaf[] spr_u2531__u222E_/* $VF was: spr┱∮ */(sprnaf sprnaf) {
      sprnaf[] asprnaf1 = new sprnaf[2];
      boolean flag = true;
      sprnaf[] asprnaf = asprnaf1;
      sprnaf sprnafx = new sprnaf(this);
      sprnafx.spr_u00AC__u2020_/* $VF was: spr¬† */();
      int i = sprnaf.spr_u2528_/* $VF was: spr┨ */();
      sprdcf sprdcf = (sprdcf)sprnaf.spr_u201D_[i].spr_u233A_/* $VF was: spr⌺ */();
      if (sprnafx.spr_u2528_/* $VF was: spr┨ */() < i) {
         boolean flag1 = false;
         asprnaf[0] = new sprnaf(this);
         asprnaf[0].spr_u2022__u2020_/* $VF was: spr•† */();
         asprnaf[0].spr_u00AC__u2020_/* $VF was: spr¬† */();
         asprnaf[1] = new sprnaf(this);
         asprnaf[1].spr_u00AC__u2020_/* $VF was: spr¬† */();
         return asprnaf;
      }

      asprnaf[0] = new sprnaf(this);
      asprnaf[0].spr_u2022__u2020_/* $VF was: spr•† */();

      int j;
      for (int k = j = sprnafx.spr_u2528_/* $VF was: spr┨ */() - i; k >= 0; k = j = sprnafx.spr_u2528_/* $VF was: spr┨ */() - i) {
         sprdcf sprdcfx = (sprdcf)sprnafx.spr_u201D_[sprnafx.spr_u2528_/* $VF was: spr┨ */()].spr_u2505__uFEFF__u2014_/* $VF was: spr┅﻿— */(sprdcf);
         sprnaf sprnafxx = sprnaf.spr_u253B__u222E_/* $VF was: spr┻∮ */(sprdcfx);
         sprnafxx.spr_u25A1__u2021_/* $VF was: spr□‡ */(j);
         sprnafx = sprnafx.spr_u253C__u222D_/* $VF was: spr┼∭ */(sprnafxx);
         sprnafx.spr_u00AC__u2020_/* $VF was: spr¬† */();
         asprnaf[0].spr_u201D_[j] = (sprdcf)sprdcfx.clone();
      }

      asprnaf[1] = sprnafx;
      asprnaf[0].spr_u00AC__u2020_/* $VF was: spr¬† */();
      return asprnaf;
   }

   public final int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_;
   }

   public final sprnaf spr_u2556__u222E_/* $VF was: spr╖∮ */(sprnaf sprnaf) throws RuntimeException, ArithmeticException {
      sprnaf[] asprnaf = new sprnaf[2];
      boolean flag = true;
      return this.spr_u2531__u222E_/* $VF was: spr┱∮ */(sprnaf)[0];
   }

   public final sprnaf spr_u2579__u222E_/* $VF was: spr╹∮ */(sprnaf sprnaf, sprnaf sprnaf2) {
      return this.spr_u2547__u222D_/* $VF was: spr╇∭ */(sprnaf).spr_u2153__u222D_/* $VF was: spr⅓∭ */(sprnaf2);
   }

   public sprnaf(int i, sprdcf sprdcf) {
      this.spr_u2031_ = i;
      sprdcf[] asprdcf1 = new sprdcf[this.spr_u2031_];
      boolean flag = true;
      this.spr_u201D_ = asprdcf1;

      int j;
      for (int l = j = 0; l < this.spr_u2031_; l = j) {
         sprdcf[] asprdcf = this.spr_u201D_;
         int k = j;
         sprdcf sprdcfx = (sprdcf)sprdcf.clone();
         j++;
         asprdcf[k] = sprdcfx;
      }
   }

   public final sprnaf spr_u253C__u222D_/* $VF was: spr┼∭ */(sprnaf sprnaf) {
      sprnaf sprnafx;
      if (this.spr_u2339_/* $VF was: spr⌹ */() >= sprnaf.spr_u2339_/* $VF was: spr⌹ */()) {
         sprnafx = new sprnaf(this.spr_u2339_/* $VF was: spr⌹ */());

         int i;
         for (int i2 = i = 0; i2 < sprnaf.spr_u2339_/* $VF was: spr⌹ */(); i2 = i) {
            sprdcf[] asprdcf = sprnafx.spr_u201D_;
            sprdcf sprdcf = this.spr_u201D_[i];
            int j2 = i;
            sprdcf = (sprdcf)sprdcf.spr_u2524__uFEFF__u2014_/* $VF was: spr┤﻿— */(sprnaf.spr_u201D_[i]);
            i++;
            asprdcf[j2] = sprdcf;
         }

         for (int k = i; k < this.spr_u2339_/* $VF was: spr⌹ */(); k = i) {
            int j1 = i;
            sprdcf sprdcfxxx = this.spr_u201D_[i];
            i++;
            sprnafx.spr_u201D_[j1] = sprdcfxxx;
         }
      } else {
         sprnafx = new sprnaf(sprnaf.spr_u2339_/* $VF was: spr⌹ */());

         int j;
         for (int l = j = 0; l < this.spr_u2339_/* $VF was: spr⌹ */(); l = j) {
            sprdcf[] asprdcf1 = sprnafx.spr_u201D_;
            sprdcf sprdcfxx = this.spr_u201D_[j];
            int k1 = j;
            sprdcfxx = (sprdcf)sprdcfxx.spr_u2524__uFEFF__u2014_/* $VF was: spr┤﻿— */(sprnaf.spr_u201D_[j]);
            j++;
            asprdcf1[k1] = sprdcfxx;
         }

         for (int i1 = j; i1 < sprnaf.spr_u2339_/* $VF was: spr⌹ */(); i1 = j) {
            int l1 = j;
            sprdcf sprdcfx = sprnaf.spr_u201D_[j];
            j++;
            sprnafx.spr_u201D_[l1] = sprdcfx;
         }
      }

      return sprnafx;
   }

   public final void spr_u2022__u2020_/* $VF was: spr•† */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = i) {
         this.spr_u201D_[i++].spr_u2530__u2020_/* $VF was: spr┰† */();
      }
   }

   public final void spr_u00AC__u2020_/* $VF was: spr¬† */() {
      sprnaf sprnaf = this;

      int i;
      for (i = this.spr_u2031_ - 1; sprnaf.spr_u201D_[i].spr_u21AE_/* $VF was: spr↮ */() && i > 0; i--) {
         sprnaf = this;
      }

      if (++i < this.spr_u2031_) {
         sprdcf[] asprdcf1 = new sprdcf[i];
         boolean flag = true;
         sprdcf[] asprdcf = asprdcf1;
         System.arraycopy(this.spr_u201D_, 0, asprdcf, 0, i);
         this.spr_u201D_ = asprdcf;
         this.spr_u2031_ = i;
      }
   }

   public final sprnaf spr_u2515__u222E_/* $VF was: spr┕∮ */(sprnaf sprnaf) throws RuntimeException, ArithmeticException {
      sprnaf[] asprnaf = new sprnaf[2];
      boolean flag = true;
      return this.spr_u2531__u222E_/* $VF was: spr┱∮ */(sprnaf)[1];
   }

   public final sprnaf spr_u2547__u222D_/* $VF was: spr╇∭ */(sprnaf sprnaf) {
      int k = this.spr_u2339_/* $VF was: spr⌹ */();
      int l = sprnaf.spr_u2339_/* $VF was: spr⌹ */();
      if (k != l) {
         throw new IllegalArgumentException(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e5\"# 5#3/6\t\u001c|4`7;6:3>67`n.&3=z/4*z,z#/=.n2/,+z:2+z=;#?n)' +{"));
      }

      sprnaf sprnafx = new sprnaf((k << 1) - 1);

      int i;
      int j;
      for (int j1 = i = 0; j1 < this.spr_u2339_/* $VF was: spr⌹ */(); j1 = ++i) {
         for (int i1 = j = 0; i1 < sprnaf.spr_u2339_/* $VF was: spr⌹ */(); i1 = ++j) {
            if (sprnafx.spr_u201D_[i + j] == null) {
               sprnafx.spr_u201D_[i + j] = (sprdcf)this.spr_u201D_[i].spr_u2505__uFEFF__u2014_/* $VF was: spr┅﻿— */(sprnaf.spr_u201D_[j]);
            } else {
               sprnafx.spr_u201D_[i + j] = (sprdcf)sprnafx.spr_u201D_[i + j].spr_u2524__uFEFF__u2014_/* $VF was: spr┤﻿— */(this.spr_u201D_[i].spr_u2505__uFEFF__u2014_/* $VF was: spr┅﻿— */(sprnaf.spr_u201D_[j]));
            }
         }
      }

      return sprnafx;
   }

   public final boolean spr_u21AE_/* $VF was: spr↮ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_; j = ++i) {
         if (this.spr_u201D_[i] != null && !this.spr_u201D_[i].spr_u21AE_/* $VF was: spr↮ */()) {
            return false;
         }
      }

      return true;
   }

   public final sprnaf spr_u251C__u222D_/* $VF was: spr├∭ */(sprnaf sprnaf) {
      sprnaf sprnafx = new sprnaf(this);
      sprnaf sprnafxx;
      sprnaf sprnafxxx = sprnafxx = new sprnaf(sprnaf);
      sprnafx.spr_u00AC__u2020_/* $VF was: spr¬† */();
      sprnafxxx.spr_u00AC__u2020_/* $VF was: spr¬† */();

      while (!sprnafxxx.spr_u21AE_/* $VF was: spr↮ */()) {
         sprnaf sprnafxxxx = sprnafx.spr_u2515__u222E_/* $VF was: spr┕∮ */(sprnafxx);
         sprnafx = sprnafxx;
         sprnafxxx = sprnafxx = sprnafxxxx;
      }

      return sprnafx.spr_u253B__u222E_/* $VF was: spr┻∮ */((sprdcf)sprnafx.spr_u201D_[sprnafx.spr_u2528_/* $VF was: spr┨ */()].spr_u233A_/* $VF was: spr⌺ */());
   }

   public final void spr_u251E__u222E_/* $VF was: spr┞∮ */(int i, sprdcf sprdcf) {
      if (!(sprdcf instanceof sprvwe) && !(sprdcf instanceof sprfcf)) {
         throw new IllegalArgumentException(
            sprwlp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "_\u001bc\ra\u001bb\u001dn\u0018H2=\u001a!\u0007j\u0000/\u0012/\u0019z\u0007{Tm\u0011/\u0015aTf\u001a|\u0000n\u001al\u0011/\u001biTj\u001d{\u001cj\u0006/3IFa$`\u0018v\u001a`\u0019f\u0015c1c\u0011b\u0011a\u0000/\u001b}TH2=\u001a@:M1c\u0011b\u0011a\u0000."
            )
         );
      }

      this.spr_u201D_[i] = (sprdcf)sprdcf.clone();
   }

   public final sprnaf spr_u252A__u2021_/* $VF was: spr┪‡ */(int i) {
      if (i <= 0) {
         return new sprnaf(this);
      }

      sprnaf sprnaf = new sprnaf(this.spr_u2031_ + i, this.spr_u201D_[0]);
      int k = 0;
      sprnaf.spr_u2022__u2020_/* $VF was: spr•† */();

      for (int j = 0; k < this.spr_u2031_; k = j) {
         int l = j + i;
         sprdcf sprdcf = this.spr_u201D_[j];
         j++;
         sprnaf.spr_u201D_[l] = sprdcf;
      }

      return sprnaf;
   }
}
