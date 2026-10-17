package com.spire.presentation.packages;

import java.security.SecureRandom;
import java.util.Vector;

public abstract class sprtbf {
   public Vector spr_u2020_;
   public spragf spr_u2026_;
   public Vector spr_u203C_;
   public int spr_u201D_;
   public final SecureRandom spr_u2031_;

   public sprtbf(SecureRandom securerandom) {
      this.spr_u2031_ = securerandom;
   }

   public final spragf spr_u252B__u2020_/* $VF was: spr┫† */() {
      if (this.spr_u2026_ == null) {
         this.spr_u2546__u2020_/* $VF was: spr╆† */();
      }

      return new spragf(this.spr_u2026_);
   }

   public final spragf[] spr_u250D__u222E_/* $VF was: spr┍∮ */(spragf[] aspragf) {
      spragf[] aspragf3 = new spragf[aspragf.length];
      boolean flag = true;
      spragf[] aspragf1 = aspragf3;
      aspragf3 = new spragf[aspragf.length];
      flag = true;
      spragf[] aspragf2 = aspragf3;

      int i;
      for (int l = i = 0; l < this.spr_u201D_; l = i) {
         aspragf1[i] = new spragf(aspragf[i]);
         aspragf2[i] = new spragf(this.spr_u201D_);
         aspragf2[i].spr_u233A__u2046_/* $VF was: spr⌺⁆ */(this.spr_u201D_ - 1 - i++);
      }

      for (int i1 = i = 0; i1 < this.spr_u201D_ - 1; i1 = ++i) {
         int j;
         int j1 = j = i;

         while (j1 < this.spr_u201D_ && !aspragf1[j].spr_u2444__u2020_/* $VF was: spr⑄† */(this.spr_u201D_ - 1 - i)) {
            j1 = ++j;
         }

         if (j >= this.spr_u201D_) {
            throw new RuntimeException(
               sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "6CCk7l\u0014i\u0015+\u0018k\u0007`\u0003q<d\u0005w\u0018}K%<d\u0005w\u0018}Qf\u0010k\u001fj\u0005%\u0013`Ql\u001fs\u0014w\u0005`\u0015$"
               )
            );
         }

         if (i != j) {
            spragf spragf = aspragf1[i];
            aspragf1[i] = aspragf1[j];
            aspragf1[j] = spragf;
            spragf = aspragf2[i];
            aspragf2[i] = aspragf2[j];
            aspragf2[j] = spragf;
         }

         for (int k1 = j = i + 1; k1 < this.spr_u201D_; k1 = ++j) {
            if (aspragf1[j].spr_u2444__u2020_/* $VF was: spr⑄† */(this.spr_u201D_ - 1 - i)) {
               aspragf1[j].spr_u2544__u222D_/* $VF was: spr╄∭ */(aspragf1[i]);
               aspragf2[j].spr_u2544__u222D_/* $VF was: spr╄∭ */(aspragf2[i]);
            }
         }
      }

      int k;
      for (int l1 = i = this.spr_u201D_ - 1; l1 > 0; l1 = --i) {
         for (int i2 = k = i - 1; i2 >= 0; i2 = --k) {
            if (aspragf1[k].spr_u2444__u2020_/* $VF was: spr⑄† */(this.spr_u201D_ - 1 - i)) {
               aspragf1[k].spr_u2544__u222D_/* $VF was: spr╄∭ */(aspragf1[i]);
               aspragf2[k].spr_u2544__u222D_/* $VF was: spr╄∭ */(aspragf2[i]);
            }
         }
      }

      return aspragf2;
   }

   @Override
   public final boolean equals(Object object) {
      if (object != null && object instanceof sprtbf) {
         sprtbf sprtbf;
         if ((sprtbf = (sprtbf)object).spr_u201D_ != this.spr_u201D_) {
            return false;
         } else if (!this.spr_u2026_.equals(sprtbf.spr_u2026_)) {
            return false;
         } else {
            return this instanceof sprbbf && !(sprtbf instanceof sprbbf) ? false : !(this instanceof sprjef) || sprtbf instanceof sprjef;
         }
      } else {
         return false;
      }
   }

   public abstract void spr_u252A__u222E_/* $VF was: spr┪∮ */(sprtbf sprtbf);

   @Override
   public int hashCode() {
      return this.spr_u201D_ + this.spr_u2026_.hashCode();
   }

   public abstract sprdcf spr_u2555__u222E_/* $VF was: spr╕∮ */(spragf spragf);

   public final sprdcf spr_u2542__u222D_/* $VF was: spr╂∭ */(sprdcf sprdcf, sprtbf sprtbf) throws RuntimeException {
      if (sprtbf == this) {
         return (sprdcf)sprdcf.clone();
      }

      if (this.spr_u2026_.equals(sprtbf.spr_u2026_)) {
         return (sprdcf)sprdcf.clone();
      }

      if (this.spr_u201D_ != sprtbf.spr_u201D_) {
         throw new RuntimeException(
            sprdgha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "%hP@$G\u0007B\u0006\u0000\u0001A\fX\u0007\\\u0016\u0014BlS\u000e\nO\u0011\u000e\u0003\u000e\u0006G\u0004H\u0007\\\u0007@\u0016\u000e\u0006K\u0005\\\u0007KBO\fJBZ\n[\u0011\u000e\u0001O\f@\rZBL\u0007\u000e\u0001A\u0014K\u0010Z\u0007JBZ\r\u000f"
            )
         );
      }

      int i;
      if ((i = this.spr_u203C_.indexOf(sprtbf)) == -1) {
         this.spr_u252A__u222E_/* $VF was: spr┪∮ */(sprtbf);
         i = this.spr_u203C_.indexOf(sprtbf);
      }

      spragf[] aspragf = (spragf[])this.spr_u2020_.elementAt(i);
      sprdcf sprdcfx;
      if ((sprdcfx = (sprdcf)sprdcf.clone()) instanceof sprfcf) {
         ((sprfcf)sprdcfx).spr_u2595__u2021_/* $VF was: spr▕‡ */();
      }

      spragf adjusted;
      (adjusted = new spragf(this.spr_u201D_, sprdcfx.spr_u222E_/* $VF was: spr∮ */())).spr_u21A1__u2046_/* $VF was: spr↡⁆ */(this.spr_u201D_);
      spragf spragfx = new spragf(this.spr_u201D_);

      for (int j = i = 0; j < this.spr_u201D_; j = ++i) {
         if (adjusted.spr_u21A1__u222E_/* $VF was: spr↡∮ */(aspragf[i])) {
            spragfx.spr_u233A__u2046_/* $VF was: spr⌺⁆ */(this.spr_u201D_ - 1 - i);
         }
      }

      if (sprtbf instanceof sprbbf) {
         return new sprvwe((sprbbf)sprtbf, spragfx);
      } else if (sprtbf instanceof sprjef) {
         sprfcf sprfcf = new sprfcf((sprjef)sprtbf, spragfx.spr_u222E_/* $VF was: spr∮ */());
         sprfcf.spr_u2595__u2021_/* $VF was: spr▕‡ */();
         return sprfcf;
      } else {
         throw new RuntimeException(
            sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "B77\u001fC\u0018`\u001da_f\u001ek\u0007`\u0003qK%34Qh\u0004v\u0005%\u0013`Qd\u001f%\u0018k\u0002q\u0010k\u0012`Qj\u0017%6CCk!j\u001d|\u001fj\u001cl\u0010i7l\u0014i\u0015%\u001ewQB77\u001fJ?G7l\u0014i\u0015$"
            )
         );
      }
   }

   public abstract void spr_u2546__u2020_/* $VF was: spr╆† */();

   public final int spr_u2528_/* $VF was: spr┨ */() {
      return this.spr_u201D_;
   }
}
