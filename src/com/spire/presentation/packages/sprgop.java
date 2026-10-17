package com.spire.presentation.packages;

@sprtea
public class sprgop {
   private int spr_u203C_;
   private sprjpp spr_u201D_;
   private int spr_u2031_;

   public Object spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprjpp.spr_u3180__u2529_/* $VF was: sprㆀ┩ */(this.spr_u201D_)[this.spr_u2031_];
   }

   @sprtea
   public sprgop(sprjpp sprjpp) {
      this.spr_u201D_ = sprjpp;
      this.spr_u203C_ = sprjpp.spr_u21AE__u2522_/* $VF was: spr↮┢ */(sprjpp);
      this.spr_u2031_ = -1;
   }

   public char spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprjpp.spr_u322C__u20DD__u2529_/* $VF was: spr㈬⃝┩ */(this.spr_u201D_)[this.spr_u2031_];
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u2031_ < sprjpp.spr_u2523__u2522_/* $VF was: spr┣┢ */(this.spr_u201D_)) {
         if (sprjpp.spr_u2590__u2522_/* $VF was: spr▐┢ */(this.spr_u201D_)[this.spr_u2031_] >= 0) {
            return true;
         }
      }

      this.spr_u2031_ = -1;
      return false;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u2031_ = -1;
   }










   private /* synthetic */ void spr_u253B__u2521_() {
           sprgop sprgop2 = this;
           if (sprgop2.spr_u203C_ != sprjpp.spr_u21AE__u2522_((sprjpp)sprgop2.spr_u201D_)) {
               throw new IllegalStateException(sprxry.spr_u2156__u201C_((String)"@iq!phwu}nz`fx4iur4cqdz!wiuosdp-4u|d4dztydf``h{o4buo4o{u4qfnwdqe:"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u2031_ == -1) {
               throw new IllegalStateException(sprerz.spr_u2156__u201C_((String)")|Hw\u0006g\u0005w\u001as\u001c{\u0007|Ha\u0000}\u001d~\f2\nwHa\u001cs\u001af\rvHp\rt\u0007`\r2\tq\u000bw\u001ba\u0001|\u000f2\u000bg\u001a`\r|\u001c2\u0003w\u00112\u0007`Hd\t~\u001dwF"));
           }
       }
}
