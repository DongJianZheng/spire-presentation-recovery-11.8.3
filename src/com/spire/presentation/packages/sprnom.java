package com.spire.presentation.packages;

import java.util.Date;

public class sprnom extends sprqqe implements sprlm {
   private final sprjfn spr_u201D_;
   private final sprlvm spr_u2031_;

   public sprnom(Date date) {
      this(new sprjfn(date));
   }

   public sprlvm spr_u250A__u2021_/* $VF was: spr┊‡ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return this.spr_u201D_ != null ? this.spr_u201D_.toString() : this.spr_u2031_.toString();
   }

   public sprnom(sprlvm sprlvm) {
      this.spr_u201D_ = null;
      this.spr_u2031_ = sprlvm;
   }

   public static sprnom spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprnom) {
         return (sprnom)object;
      } else if (object instanceof sprjfn) {
         return new sprnom(sprjfn.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      } else {
         return object != null ? new sprnom(sprlvm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprnom(sprjfn sprjfn) {
      this.spr_u201D_ = sprjfn;
      this.spr_u2031_ = null;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_ != null ? this.spr_u201D_ : this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public static sprnom spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (!i) {
         throw new IllegalArgumentException(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("a.m/a#\"/v#ofo3q2\"$gfg>r*k%k2n?\"2c!e#f"));
      } else {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u233E__u224B_/* $VF was: spr⌾≋ */(sprnvm, 128).spr_u2525__u2502_/* $VF was: spr┥│ */());
      }
   }

   public sprjfn spr_u251F__u2021_/* $VF was: spr┟‡ */() {
      return this.spr_u201D_;
   }
}
