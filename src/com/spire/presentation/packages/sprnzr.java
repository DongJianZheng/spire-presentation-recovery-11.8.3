package com.spire.presentation.packages;

public final class sprnzr implements sprkq {
   private sprgvr spr_u203C_;
   private sprgvr spr_u201D_;
   private sprbur spr_u2031_ = new sprbur(0.0, 0.0, 0.0);

   public sprgvr spr_u2590__u2520_/* $VF was: spr▐┠ */() {
      return this.spr_u201D_;
   }

   public void spr_u2551__u2544_/* $VF was: spr║╄ */(sprgvr sprgvr) {
      this.spr_u203C_ = sprgvr;
   }

   public void spr_u258B__u2545_/* $VF was: spr▋╅ */(sprgvr sprgvr) {
      this.spr_u201D_ = sprgvr;
   }

   public sprgvr spr_u201C__u2545_/* $VF was: spr“╅ */() {
      return this.spr_u203C_;
   }

   public sprnzr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      sprnzr a = new sprnzr();
      a.spr_u2031_ = this.spr_u2031_;
      a.spr_u201D_ = this.spr_u201D_;
      a.spr_u203C_ = this.spr_u203C_;
      return a;
   }

   public void spr_u2555__u2545_/* $VF was: spr╕╅ */(sprbur sprbur) {
      this.spr_u2031_ = sprbur;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public sprnzr() {
      this.spr_u201D_ = new sprgvr(0.0, 0.0, 1.0);
      this.spr_u203C_ = new sprgvr(0.0, 1.0, 0.0);
   }

   public sprbur spr_u2556__u00AC_/* $VF was: spr╖¬ */() {
      return this.spr_u2031_;
   }
}
