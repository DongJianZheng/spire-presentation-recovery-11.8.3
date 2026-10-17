package com.spire.presentation.packages;

public class sprlje extends sprkra {
   public sprtzd spr_u201D_;
   public sprxue spr_u2031_;

   public static sprlje spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprlje(sprtzd sprtzd, sprxue sprxue) {
      this.spr_u201D_ = sprtzd;
      this.spr_u2031_ = sprxue;
   }

   public static sprlje spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprlje) {
         return (sprlje)object;
      } else if (object instanceof sprbne) {
         return new sprlje((sprbne)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fi\u0001i\u0005p\u0004'\u0005e\u0000b\tsJn\u0004'\ff\ts\u0005u\u0013=J"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprxue spr_u2502__uFE34_/* $VF was: spr│︴ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public sprlje(sprbne sprbne) {
      this.spr_u201D_ = (sprtzd)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      this.spr_u2031_ = (sprxue)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
   }

   public sprtzd spr_u2595__u21C7_/* $VF was: spr▕⇇ */() {
      return this.spr_u201D_;
   }
}
