package com.spire.presentation.packages;

public class sprxmm extends sprqqe implements sprlm {
   private sprco spr_u2031_;

   public static sprxmm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprxmm) {
         return (sprxmm)object;
      } else if (object instanceof sprdsm) {
         return new sprxmm((sprdsm)object);
      } else if (object instanceof sproug) {
         return new sprxmm((sproug)object);
      } else if (object instanceof sprxgf) {
         return new sprxmm((sprxgf)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eC;J0N;\u000f8M=J4[wF9\u000f\u0004F0A2]\u001eK2A#F1F2]m\u000f"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public boolean spr_u322B__u20E1__u222B_/* $VF was: spr㈫⃡∫ */() {
      return this.spr_u2031_ instanceof sprnvm;
   }

   public sprco spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2031_ instanceof sprnvm ? sproug.spr_u250B__u222D_/* $VF was: spr┋∭ */((sprnvm)this.spr_u2031_, false) : this.spr_u2031_;
   }

   public sprxmm(sproug sproug) {
      this.spr_u2031_ = new sprycn(false, 0, sproug);
   }

   public sprxmm(sprdsm sprdsm) {
      this.spr_u2031_ = sprdsm;
   }

   public sprxmm(sprxgf sprxgf) {
      this.spr_u2031_ = sprxgf;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }
}
