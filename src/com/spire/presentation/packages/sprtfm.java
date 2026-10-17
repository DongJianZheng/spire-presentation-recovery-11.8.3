package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprtfm extends sprqqe {
   public sprszm spr_u201C_;
   public sprrcm spr_u2018_;
   public sprnbm spr_u2020_;
   public sprhgm spr_u2026_;
   public sprktm spr_u203C_;
   public sprrcm spr_u201D_;
   public sprddm spr_u2031_;

   public static sprtfm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public sprktm spr_u201D_/* $VF was: spr” */() {
      return this.spr_u203C_;
   }

   public sprrcm spr_u250B__u21A0_/* $VF was: spr┋↠ */() {
      return this.spr_u2018_;
   }

   public sprtfm(sprszm sprszm) {
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() >= 3 && sprszm.spr_u2339_/* $VF was: spr⌹ */() <= 7) {
         int i = 0;
         sprtfm sprtfm;
         if (sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof sprktm) {
            sprtfm = this;
            this.spr_u203C_ = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
            i++;
         } else {
            sprtfm = this;
            this.spr_u203C_ = null;
         }

         sprtfm.spr_u2031_ = sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         this.spr_u2020_ = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(++i));
         this.spr_u201D_ = sprrcm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(++i));
         i++;
         if (i < sprszm.spr_u2339_/* $VF was: spr⌹ */()
            && (
               sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof sprgen
                  || sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof sprjfn
                  || sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof sprrcm
            )) {
            this.spr_u2018_ = sprrcm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
            i++;
         }

         if (i < sprszm.spr_u2339_/* $VF was: spr⌹ */() && !(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof sprnvm)) {
            this.spr_u201C_ = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
            i++;
         }

         if (i < sprszm.spr_u2339_/* $VF was: spr⌹ */() && sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof sprnvm) {
            this.spr_u2026_ = sprhgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */((sprnvm)sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i), true));
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00047\"v537##8%3f%/,#lf")).append(sprszm.spr_u2339_/* $VF was: spr⌹ */()).toString()
         );
      }
   }

   public sprhgm spr_u25A1__u201D_/* $VF was: spr□” */() {
      return this.spr_u2026_;
   }

   public static sprtfm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprtfm) {
         return (sprtfm)object;
      } else {
         return object != null ? new sprtfm(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprpim[] spr_u06E9__u21AE_/* $VF was: spr۩↮ */() {
      if (this.spr_u201C_ == null) {
         sprpim[] asprpim1 = new sprpim[0];
         boolean flag = true;
         return asprpim1;
      }

      sprpim[] asprpim2 = new sprpim[this.spr_u201C_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag1 = true;
      sprpim[] asprpim = asprpim2;

      int i;
      for (int j = i = 0; j < asprpim.length; j = i) {
         int k = i;
         sprpim sprpim = com.spire.presentation.packages.sprpim.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201C_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprpim[k] = sprpim;
      }

      return asprpim;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(7);
      if (this.spr_u203C_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2020_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2018_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2018_);
      }

      if (this.spr_u201C_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201C_);
      }

      if (this.spr_u2026_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(0, this.spr_u2026_));
      }

      return new sprcen(sprrvm);
   }

   public Enumeration spr_u2524__u21AE_/* $VF was: spr┤↮ */() {
      return this.spr_u201C_ == null ? new spryyl((sprtim) null) : new spruyl(this.spr_u201C_.spr_u2532__u222B_/* $VF was: spr┲∫ */());
   }

   public sprrcm spr_u21C6__u21A0_/* $VF was: spr⇆↠ */() {
      return this.spr_u201D_;
   }

   public sprddm spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2031_;
   }

   public int spr_u2546__u21AE_/* $VF was: spr╆↮ */() {
      return this.spr_u203C_ == null ? 1 : this.spr_u203C_.spr_u2122__u232E_/* $VF was: spr™⌮ */() + 1;
   }

   public sprnbm spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2020_;
   }
}
