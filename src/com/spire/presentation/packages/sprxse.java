package com.spire.presentation.packages;

import java.util.Date;

public class sprxse extends sprkra implements sprkj {
   private Date spr_u203C_;
   private sprnte spr_u201D_;
   private sprrpe spr_u2031_;

   public sprnte spr_u250A__u2021_/* $VF was: spr┊‡ */() {
      return this.spr_u201D_;
   }

   public sprxse(sprrpe sprrpe) {
      this.spr_u2031_ = sprrpe;
   }

   @Override
   public String toString() {
      if (this.spr_u2031_ != null) {
         return this.spr_u2031_.toString();
      } else {
         return this.spr_u201D_ != null ? this.spr_u201D_.toString() : null;
      }
   }

   public static sprxse spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
   }

   public static sprxse spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprxse) {
         return (sprxse)object;
      } else if (object instanceof sprrpe) {
         return new sprxse(sprrpe.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      } else {
         return object != null ? new sprxse(sprnte.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprrpe spr_u251F__u2021_/* $VF was: spr┟‡ */() {
      return this.spr_u2031_;
   }

   public sprxse(Date date) {
      this(new sprrpe(date));
   }

   public sprxse(sprnte sprnte) {
      this.spr_u201D_ = sprnte;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      if (this.spr_u2031_ != null) {
         return this.spr_u2031_;
      } else {
         return this.spr_u201D_ != null ? this.spr_u201D_.spr_u201C_/* $VF was: spr“ */() : null;
      }
   }
}
