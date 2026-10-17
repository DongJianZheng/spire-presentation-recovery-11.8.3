package com.spire.presentation.packages;

public abstract class sprwcl implements sprfz {
   private sprdsm spr_u203C_;
   private byte[] spr_u201D_;
   public final sprymg spr_u2031_;

   public sprwcl(byte[] abyte, sprymg sprymg) {
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = sprymg;
   }

   public sprwcl(sprdsm sprdsm, sprymg sprymg) {
      this.spr_u203C_ = sprdsm;
      this.spr_u2031_ = sprymg;
   }

   @Override
   public final sprbpm spr_u233A__u2013_/* $VF was: spr⌺– */(sprnfg sprnfg) throws sprlyl {
      byte[] abyte;
      try {
         abyte = this.spr_u2031_.spr_u258E__u2013_/* $VF was: spr▎– */(sprnfg);
      } catch (spryhg spryhg) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprpgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("W?Q\"B3[(\\gE5S7B.\\ \u0012$])F\"\\3\u0012,W>\bg"))
               .append(spryhg.getMessage())
               .toString(),
            spryhg
         );
      }

      sprtnm sprtnm;
      if (this.spr_u203C_ != null) {
         sprtnm = new sprtnm(this.spr_u203C_);
      } else {
         sprtnm = new sprtnm(new sprfvg(this.spr_u201D_));
      }

      return new sprbpm(new sprlsm(sprtnm, this.spr_u2031_.spr_u250C_/* $VF was: spr┌ */(), new sprfvg(abyte)));
   }
}
