package com.spire.presentation.packages;

public class sproee extends sprkra implements sprkj {
   public spra spr_u201D_;
   public sprvva spr_u2031_;

   public static sproee spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
   }

   public sproee(spryee spryee) {
      this.spr_u201D_ = spryee;
      this.spr_u2031_ = this.spr_u201D_.spr_u201C_/* $VF was: spr“ */();
   }

   public spra spr_u2022_/* $VF was: spr• */() {
      return this.spr_u201D_;
   }

   public static sproee spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sproee) {
         return (sproee)object;
      } else if (object instanceof spryie) {
         return new sproee(spryie.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      } else if (object instanceof spryee) {
         return new sproee((spryee)object);
      } else if (object instanceof spryte) {
         return new sproee(spryie.spr_u2516__u201C_/* $VF was: spr┖“ */((spryte)object, false));
      } else if (object instanceof sprbne) {
         return new sproee(spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprope.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000.\u001e.\u001a7\u001b`\u001a\"\u001f%\u00164U)\u001b`\u0013!\u00164\u001a2\fzU"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sproee(spryie spryie) {
      this.spr_u201D_ = spryie;
      this.spr_u2031_ = new sprhse(false, 0, this.spr_u201D_);
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }
}
