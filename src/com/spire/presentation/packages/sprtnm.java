package com.spire.presentation.packages;

public class sprtnm extends sprqqe implements sprlm {
   private sprco spr_u2031_;

   public sprtnm(sprdsm sprdsm) {
      this.spr_u2031_ = sprdsm;
   }

   public sprtnm(sprxgf sprxgf) {
      this.spr_u2031_ = sprxgf;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public sprco spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2031_ instanceof sprnvm ? sproug.spr_u250B__u222D_/* $VF was: spr┋∭ */((sprnvm)this.spr_u2031_, false) : sprdsm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_);
   }

   public static sprtnm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprtnm) {
         return (sprtnm)object;
      } else if (object instanceof sprdsm) {
         return new sprtnm((sprdsm)object);
      } else if (object instanceof sproug) {
         return new sprtnm((sproug)object);
      } else if (object instanceof sprxgf) {
         return new sprtnm((sprxgf)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */(")&\f/\u0007+\fj\u000f(\n/\u0003>@#\u000ej2/\u0003#\u0010#\u0005$\u0014\u0003\u0004/\u000e>\t,\t/\u0012p@")
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public boolean spr_u322B__u20E1__u222B_/* $VF was: spr㈫⃡∫ */() {
      return this.spr_u2031_ instanceof sprnvm;
   }

   public sprtnm(sproug sproug) {
      this.spr_u2031_ = new sprycn(false, 0, sproug);
   }
}
