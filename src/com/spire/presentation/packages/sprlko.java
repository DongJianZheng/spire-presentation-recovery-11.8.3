package com.spire.presentation.packages;

@sprtea
public class sprlko extends sprpno {
   private sprqgp spr_u2020_;
   private sprggo spr_u2026_;
   private sprqgp spr_u203C_;
   private sprqgp spr_u201D_ = new sprqgp();
   private float spr_u2031_;

   public float spr_u215B__u2514_/* $VF was: spr⅛└ */() {
      return this.spr_u2031_;
   }

   public sprlko(sprggo sprggo) {
      this.spr_u203C_ = new sprqgp();
      this.spr_u2031_ = 1.0F;
      this.spr_u2026_ = sprggo;
   }

   public void spr_u252A__u2514_/* $VF was: spr┪└ */(sprteo sprteo) {
      this.spr_u201D_ = sprteo.spr_u2449__u2518_/* $VF was: spr⑉┘ */();
      this.spr_u203C_ = sprteo.spr_u222E__u2514_/* $VF was: spr∮└ */();
      this.spr_u2020_ = null;
      this.spr_u2042__u2514_/* $VF was: spr⁂└ */();
   }

   public void spr_u2326__u2518_/* $VF was: spr⌦┘ */(int i, double d0) {
      this.spr_u201D_ = new sprqgp();
      float f = (float)this.spr_u2026_.spr_u251C__u2514_/* $VF was: spr├└ */().spr_u2526__u2514_/* $VF was: spr┦└ */(d0, i);
      this.spr_u201D_.spr_u2539__u2520_/* $VF was: spr┹┠ */(f, f);
      this.spr_u2031_ = f;
      this.spr_u2020_ = null;
      this.spr_u2042__u2514_/* $VF was: spr⁂└ */();
   }

   public void spr_u232B__u2518_/* $VF was: spr⌫┘ */(sprqgp sprqgp, int i) {
      sprlko sprlko;
      switch (i) {
         case 1:
            sprlko = this;


            this.spr_u203C_ = new sprqgp();
            break;
         case 2:
            sprlko = this;
            this.spr_u203C_.spr_u2544__u2520_/* $VF was: spr╄┠ */(sprqgp, 0);
            break;
         case 3:
            sprlko = this;
            this.spr_u203C_.spr_u2544__u2520_/* $VF was: spr╄┠ */(sprqgp, 1);
            break;
         case 4:
            sprlko = this;
            this.spr_u203C_ = sprqgp;
            break;
         default:
            throw new IllegalArgumentException(sprsap.spr_u2156__u201C_/* $VF was: spr⅖“ */("y][]DY]Y[\u001cG]DY\u0013\u001cDSMY"));
      }

      sprlko.spr_u2020_ = null;
      this.spr_u2042__u2514_/* $VF was: spr⁂└ */();
   }

   public sprteo spr_u2501__u2514_/* $VF was: spr━└ */() {
      return new sprteo(this.spr_u201D_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), this.spr_u203C_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
   }

   @Override
   public sprqgp spr_u2511__u2514_/* $VF was: spr┑└ */() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = this.spr_u203C_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         this.spr_u2020_.spr_u2544__u2520_/* $VF was: spr╄┠ */(this.spr_u201D_, 1);
      }

      return this.spr_u2020_;
   }
}
