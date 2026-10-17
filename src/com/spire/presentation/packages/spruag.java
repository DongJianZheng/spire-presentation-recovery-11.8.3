package com.spire.presentation.packages;

import java.io.IOException;

public class spruag implements sprjn {
   private final sprlyf spr_u201D_;
   private final sprbxf spr_u2031_;

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */())
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */())
         .spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object != null && this.getClass() == object.getClass()) {
         spruag spruag = (spruag)object;
         if (this.spr_u201D_ != null ? this.spr_u201D_.equals(spruag.spr_u201D_) : spruag.spr_u201D_ == null) {
            return this.spr_u2031_ != null ? this.spr_u2031_.equals(spruag.spr_u2031_) : spruag.spr_u2031_ == null;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public spruag(sprlyf sprlyf, sprbxf sprbxf) {
      this.spr_u201D_ = sprlyf;
      this.spr_u2031_ = sprbxf;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0;
      return 31 * i + (this.spr_u2031_ != null ? this.spr_u2031_.hashCode() : 0);
   }

   public sprbxf spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u2031_;
   }

   public sprlyf spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u201D_;
   }
}
