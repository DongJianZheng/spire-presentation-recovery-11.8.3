package com.spire.presentation.packages;

@sprtea
public class sprumo {
   private sprxno spr_u201C_;
   private sprggo spr_u2018_;
   private int spr_u2020_;
   private boolean spr_u2026_;
   private sprbio spr_u203C_;
   private sprhio spr_u201D_;
   private sprwbp spr_u2031_;

   public sprumo(sprggo sprggo) {
      this.spr_u2018_ = sprggo;
      this.spr_u201C_ = this.spr_u2018_.spr_u25A8__u2514_/* $VF was: spr▨└ */();
      this.spr_u201D_ = this.spr_u2018_.spr_u2447__u2514_/* $VF was: spr⑇└ */();
      this.spr_u203C_ = this.spr_u2018_.spr_u2588__u2514_/* $VF was: spr█└ */();
   }

   public sprpln spr_u322B__u20E1__u2514_/* $VF was: spr㈫⃡└ */() {
      return this.spr_u2026_ ? new sprghp(this.spr_u2031_) : (sprpln)this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(this.spr_u2020_);
   }

   public void spr_u2013__u2518_/* $VF was: spr–┘ */() {
      this.spr_u2026_ = this.spr_u201C_.spr_u2528__u21C7_/* $VF was: spr┨⇇ */().spr_u2019__u2514_/* $VF was: spr’└ */(0);
      if (this.spr_u2026_) {
         this.spr_u2031_ = this.spr_u201D_.spr_u244A__u2515_/* $VF was: spr⑊┕ */();
      } else {
         this.spr_u2020_ = this.spr_u201D_.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      }
   }
}
