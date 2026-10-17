package com.spire.presentation.packages;

public class sprsqf {
   private byte[] spr_u2026_;
   private final sprlpf spr_u203C_;
   private byte[] spr_u201D_ = null;
   private byte[] spr_u2031_;

   public sprsqf spr_u2539__u222F_/* $VF was: spr┹∯ */(byte[] abyte) {
      this.spr_u201D_ = sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(abyte);
      return this;
   }

   public sprsqf spr_u25A4__u222F_/* $VF was: spr▤∯ */(byte[] abyte) {
      this.spr_u2031_ = sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(abyte);
      return this;
   }

   public sprsqf(sprlpf sprlpf) {
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u203C_ = sprlpf;
   }

   public sprgpf spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprgpf(this, null);
   }

   public sprsqf spr_u2247__u2242_/* $VF was: spr≇≂ */(byte[] abyte) {
      this.spr_u2026_ = sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(abyte);
      return this;
   }

   public static sprlpf spr_u215E__u222E_(sprsqf source) {
      return source.spr_u203C_;
   }

   public static byte[] spr_u3020__u222E_(sprsqf source) {
      return source.spr_u201D_;
   }

   public static byte[] spr_u2526__u222F_(sprsqf source) {
      return source.spr_u2031_;
   }

   public static byte[] spr_u2120__u222F_(sprsqf source) {
      return source.spr_u2026_;
   }

}
