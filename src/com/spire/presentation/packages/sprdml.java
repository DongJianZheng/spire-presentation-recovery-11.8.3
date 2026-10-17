package com.spire.presentation.packages;

public abstract class sprdml implements sprfz {
   private byte[] spr_u203C_;
   public final sprghl spr_u201D_;
   private sprdsm spr_u2031_;

   public sprdml(sprdsm sprdsm, sprghl sprghl) {
      this.spr_u2031_ = sprdsm;
      this.spr_u201D_ = sprghl;
   }

   @Override
   public final sprbpm spr_u233A__u2013_/* $VF was: spr⌺– */(sprnfg sprnfg) throws sprlyl {
      byte[] abyte;
      try {
         abyte = this.spr_u201D_.spr_u258E__u2013_/* $VF was: spr▎– */(sprnfg);
      } catch (spryhg spryhg) {
         throw new sprlyl(
            new StringBuilder()
               .insert(
                  0,
                  sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0016\u000b\u0010\u0016\u0003\u0007\u001a\u001c\u001dS\u0004\u0001\u0012\u0003\u0003\u001a\u001d\u0014S\u0010\u001c\u001d\u0007\u0016\u001d\u0007S\u0018\u0016\nIS"
                  )
               )
               .append(spryhg.getMessage())
               .toString(),
            spryhg
         );
      }

      sprtnm sprtnm;
      if (this.spr_u2031_ != null) {
         sprtnm = new sprtnm(this.spr_u2031_);
      } else {
         sprtnm = new sprtnm(new sprfvg(this.spr_u203C_));
      }

      return new sprbpm(
         new sprjkm(
            sprgz.spr_uFE3B_,
            new sprytm(
               sprtnm,
               this.spr_u201D_.spr_u250C_/* $VF was: spr┌ */(),
               new sprfvg(this.spr_u201D_.spr_u2525__u2013_/* $VF was: spr┥– */()),
               this.spr_u201D_.spr_u246B__u246B_/* $VF was: spr⑫⑫ */(),
               new sprktm(this.spr_u201D_.spr_u2517__u246B_/* $VF was: spr┗⑫ */()),
               null,
               this.spr_u201D_.spr_u2595__u246B_/* $VF was: spr▕⑫ */(),
               new sprfvg(abyte)
            )
         )
      );
   }

   public sprdml(byte[] abyte, sprghl sprghl) {
      this.spr_u203C_ = abyte;
      this.spr_u201D_ = sprghl;
   }
}
