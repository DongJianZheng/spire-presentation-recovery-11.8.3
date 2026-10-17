package com.spire.presentation.packages;

public class sprgoa {
   private String spr_u201D_;
   private String spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u3028__u201D_/* $VF was: spr〨” */(this.spr_u201D_) + 31 * this.spr_u3028__u201D_/* $VF was: spr〨” */(this.spr_u2031_);
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public boolean equals(Object object) {
      sprgoa sprgoa;
      return !(object instanceof sprgoa)
         ? false
         : (sprgoa = (sprgoa)object) == this
            || this.spr_u250C__u201D_/* $VF was: spr┌” */(this.spr_u201D_, sprgoa.spr_u201D_) && this.spr_u250C__u201D_/* $VF was: spr┌” */(this.spr_u2031_, sprgoa.spr_u2031_);
   }

   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public sprgoa(String s, String s1) {
      this.spr_u201D_ = s;
      this.spr_u2031_ = s1;
   }

   private /* synthetic */ int spr_u3028__u201D_(String arg0) {
        if (arg0 == null) {
            return 1;
        }
        return arg0.hashCode();
    }

   private /* synthetic */ boolean spr_u250C__u201D_(String arg0, String arg1) {
        if (arg0 == null && arg1 == null) {
            return true;
        }
        if (arg0 == null || arg1 == null) {
            return false;
        }
        return arg0.equals(arg1);
    }
}
