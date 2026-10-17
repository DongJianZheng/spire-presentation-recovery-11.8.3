package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprxbe extends sprkra {
   public spruhe spr_u201C_;
   public sprije spr_u2018_;
   public spruzd spr_u2020_;
   public sprooe spr_u2026_;
   public sprszd spr_u203C_;
   public sprbne spr_u201D_;
   public spruzd spr_u2031_;

   public sprszd spr_u25A1__u201D_/* $VF was: spr□” */() {
      return this.spr_u203C_;
   }

   public spruzd spr_u21C6__u21A0_/* $VF was: spr⇆↠ */() {
      return this.spr_u2031_;
   }

   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2026_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2026_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2018_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201C_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u2020_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2020_);
      }

      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      if (this.spr_u203C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(0, this.spr_u203C_));
      }

      return new sprpse(sprlre);
   }

   public Enumeration spr_u2524__u21AE_/* $VF was: spr┤↮ */() {
      return this.spr_u201D_ == null ? new sprkie(this, null) : new sprhhe(this, this.spr_u201D_.spr_u2532__u222B_/* $VF was: spr┲∫ */());
   }

   public sprege[] spr_u06E9__u21AE_/* $VF was: spr۩↮ */() {
      if (this.spr_u201D_ == null) {
         sprege[] asprege1 = new sprege[0];
         boolean flag = true;
         return asprege1;
      }

      sprege[] asprege2 = new sprege[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag1 = true;
      sprege[] asprege = asprege2;

      int i;
      for (int j = i = 0; j < asprege.length; j = i) {
         int k = i;
         sprege sprege = com.spire.presentation.packages.sprege.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprege[k] = sprege;
      }

      return asprege;
   }

   public int spr_u2546__u21AE_/* $VF was: spr╆↮ */() {
      return this.spr_u2026_ == null ? 1 : this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */().intValue() + 1;
   }

   public sprxbe(sprbne sprbne) {
      if (sprbne.spr_u2339_/* $VF was: spr⌹ */() >= 3 && sprbne.spr_u2339_/* $VF was: spr⌹ */() <= 7) {
         int i = 0;
         sprxbe sprxbe;
         if (sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof sprooe) {
            sprxbe = this;
            this.spr_u2026_ = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
            i++;
         } else {
            sprxbe = this;
            this.spr_u2026_ = null;
         }

         sprxbe.spr_u2018_ = sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         this.spr_u201C_ = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(++i));
         this.spr_u2031_ = spruzd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(++i));
         i++;
         if (i < sprbne.spr_u2339_/* $VF was: spr⌹ */()
            && (
               sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof sprgpe
                  || sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof sprrpe
                  || sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof spruzd
            )) {
            this.spr_u2020_ = spruzd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
            i++;
         }

         if (i < sprbne.spr_u2339_/* $VF was: spr⌹ */() && !(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof sprhse)) {
            this.spr_u201D_ = sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
            i++;
         }

         if (i < sprbne.spr_u2339_/* $VF was: spr⌹ */() && sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof sprhse) {
            this.spr_u203C_ = sprszd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */((spryte)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i), true));
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprjyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("OYi\u0018~]|MhVn]-KdBh\u0002-"))
               .append(sprbne.spr_u2339_/* $VF was: spr⌹ */())
               .toString()
         );
      }
   }

   public static sprxbe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprxbe) {
         return (sprxbe)object;
      } else {
         return object != null ? new sprxbe(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprije spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2018_;
   }

   public spruzd spr_u250B__u21A0_/* $VF was: spr┋↠ */() {
      return this.spr_u2020_;
   }

   public spruhe spr_u2022_/* $VF was: spr• */() {
      return this.spr_u201C_;
   }

   public static sprxbe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }
}
