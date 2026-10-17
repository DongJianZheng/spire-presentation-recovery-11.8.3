package com.spire.presentation.packages;

@sprtea
public abstract class sprlio {
   private sprdfo spr_u2026_;
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private sprlmo spr_u2031_;

   public sprqt spr_u2159__u00AC_/* $VF was: spr⅙¬ */() {
      return this.spr_u2154__u2513_/* $VF was: spr⅔┓ */().spr_u2159__u00AC_/* $VF was: spr⅙¬ */();
   }

   @sprtea
   public sprmrn spr_u2589__u2514_/* $VF was: spr▉└ */(boolean i) {
      return this.spr_u2585__u2514_/* $VF was: spr▅└ */((boolean)i, true);
   }

   public boolean spr_u2157__u2513_/* $VF was: spr⅗┓ */() {
      return this.spr_u203C_;
   }

   public abstract sprmrn spr_u2328__u2514_/* $VF was: spr⌨└ */();

   public sprlio(sprdfo sprdfo, sprlmo sprlmo) {
      this.spr_u2031_ = sprlmo;
      this.spr_u2026_ = sprdfo;
   }

   public boolean spr_u2528__u2514_/* $VF was: spr┨└ */() {
      return this.spr_u201D_;
   }

   public sprlmo spr_u2154__u2513_/* $VF was: spr⅔┓ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprdfo spr_u3028__u2514_/* $VF was: spr〨└ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public sprmrn spr_u2585__u2514_/* $VF was: spr▅└ */(boolean i, boolean j) {
      try {
         this.spr_u201D_ = (boolean)i;
         this.spr_u203C_ = (boolean)j;
         return this.spr_u2328__u2514_/* $VF was: spr⌨└ */();
      } catch (Exception exception) {
         this.spr_u2159__u00AC_/* $VF was: spr⅙¬ */()
            .spr_u257B__u2013_/* $VF was: spr╻– */(
               2,
               3,
               sprtkfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0017p\u0013b\u001bh\u0017$\u0011e\u001cj\u001dpRf\u0017$\u0002v\u001dg\u0017w\u0001a\u0016>R\u007fBy"),
               exception.getMessage()
            );
         this.spr_u2154__u2513_/* $VF was: spr⅔┓ */().spr_u322E__u20DE__u2515_/* $VF was: spr㈮⃞┕ */(true);
         return null;
      }
   }
}
