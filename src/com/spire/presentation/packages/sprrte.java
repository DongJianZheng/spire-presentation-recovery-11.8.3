package com.spire.presentation.packages;

public class sprrte extends sprkra implements sprkj {
   private spra spr_u2031_;

   public boolean spr_u322B__u20E1__u222B_/* $VF was: spr㈫⃡∫ */() {
      return this.spr_u2031_ instanceof spryte;
   }

   public sprrte(sprxue sprxue) {
      this.spr_u2031_ = new sprhse(false, 0, sprxue);
   }

   public sprrte(sprvre sprvre) {
      this.spr_u2031_ = sprvre;
   }

   public sprrte(sprvva sprvva) {
      this.spr_u2031_ = sprvva;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public static sprrte spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprrte) {
         return (sprrte)object;
      } else if (object instanceof sprvre) {
         return new sprrte((sprvre)object);
      } else if (object instanceof sprxue) {
         return new sprrte((sprxue)object);
      } else if (object instanceof sprvva) {
         return new sprrte((sprvva)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "3z\u0016s\u001dw\u00166\u0015t\u0010s\u0019bZ\u007f\u00146(s\u0019\u007f\n\u007f\u001fx\u000e_\u001es\u0014b\u0013p\u0013s\b,Z"
                  )
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public spra spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2031_ instanceof spryte ? sprxue.spr_u2516__u201C_/* $VF was: spr┖“ */((spryte)this.spr_u2031_, false) : sprvre.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_);
   }
}
