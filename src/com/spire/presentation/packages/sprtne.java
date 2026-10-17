package com.spire.presentation.packages;

public class sprtne extends sprkra implements sprkj {
   private sprcge spr_u201D_;
   private sprnfe spr_u2031_;

   public sprcge spr_u25A1__u21C6_/* $VF was: spr□⇆ */() {
      return this.spr_u201D_;
   }

   public sprnfe spr_u2591__u21C6_/* $VF was: spr░⇆ */() {
      return this.spr_u2031_;
   }

   public sprtne(sprnfe sprnfe) {
      this.spr_u2031_ = sprnfe;
   }

   public static sprtne spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprtne) {
         return (sprtne)object;
      } else if (object instanceof sprbne || object instanceof byte[]) {
         return new sprtne(sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      } else if (object instanceof spryte) {
         return new sprtne(sprnfe.spr_u2531__u201C_/* $VF was: spr┱“ */(((spryte)object).spr_u2514__u2022_/* $VF was: spr└• */()));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprugk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u00042\u000b(\u0003 J+\b.\u000f'\u001e~J"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public boolean spr_u2528__u222B_/* $VF was: spr┨∫ */() {
      return this.spr_u201D_ != null;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_ != null ? new sprhse(true, 1, this.spr_u2031_) : this.spr_u201D_.spr_u201C_/* $VF was: spr“ */();
   }

   public sprtne(sprcge sprcge) {
      if (sprcge.spr_u2546__u21AE_/* $VF was: spr╆↮ */() != 3) {
         throw new IllegalArgumentException(
            sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n[\tLEC\u0000G\u0016\\\n[E\u0006EV\u0000G\u0011\\\u0003\\\u0006T\u0011P\u0016\u0015\u0004Y\tZ\u0012P\u0001")
         );
      }

      this.spr_u201D_ = sprcge;
   }
}
