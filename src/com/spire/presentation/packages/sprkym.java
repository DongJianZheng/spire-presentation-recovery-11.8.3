package com.spire.presentation.packages;

public class sprkym {
   private final sprszm spr_u2026_;
   private spremm spr_u203C_;
   private sprkgn spr_u201D_;
   private final sprqfn spr_u2031_;

   public sprkym(sprqfn sprqfn, sprybn[] asprybn) {
      this.spr_u2031_ = sprqfn;
      this.spr_u2026_ = new sprcen(asprybn);
   }

   public sprkym spr_u252B__u2502_/* $VF was: spr┫│ */(sprndn sprndn) {
      this.spr_u203C_ = new spremm(sprndn);
      return this;
   }

   public sprkym spr_u215D__u2501_/* $VF was: spr⅝━ */(sprzqm sprzqm) {
      this.spr_u203C_ = new spremm(sprzqm);
      return this;
   }

   public sprkym spr_u2518__u2502_/* $VF was: spr┘│ */(String s) {
      this.spr_u201D_ = new spraen(s);
      return this;
   }

   public sprkym(sprqfn sprqfn, sprybn sprybn) {
      this.spr_u2031_ = sprqfn;
      this.spr_u2026_ = new sprcen(sprybn);
   }

   public sprkfn spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprkfn(this.spr_u2031_, this.spr_u2026_, this.spr_u201D_, this.spr_u203C_);
   }

   public sprkym spr_u215F__u2502_/* $VF was: spr⅟│ */(sprbrm sprbrm) {
      this.spr_u203C_ = new spremm(sprbrm);
      return this;
   }
}
