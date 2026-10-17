package com.spire.presentation.packages;

public class sprwme extends sprkra implements sprkj {
   private spra spr_u2031_;

   public static sprwme spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprwme) {
         return (sprwme)object;
      } else if (object instanceof sprvre) {
         return new sprwme((sprvre)object);
      } else if (object instanceof sprxue) {
         return new sprwme((sprxue)object);
      } else if (object instanceof sprvva) {
         return new sprwme((sprvva)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprseaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("r=W4\\0WqT3Q4X%\u001b8Uqh8\\?^#r5^?O8]8^#\u0001q"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public boolean spr_u322B__u20E1__u222B_/* $VF was: spr㈫⃡∫ */() {
      return this.spr_u2031_ instanceof spryte;
   }

   public sprwme(sprxue sprxue) {
      this.spr_u2031_ = new sprhse(false, 0, sprxue);
   }

   public sprwme(sprvva sprvva) {
      this.spr_u2031_ = sprvva;
   }

   public sprwme(sprvre sprvre) {
      this.spr_u2031_ = sprvre;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public spra spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2031_ instanceof spryte ? sprxue.spr_u2516__u201C_/* $VF was: spr┖“ */((spryte)this.spr_u2031_, false) : this.spr_u2031_;
   }
}
