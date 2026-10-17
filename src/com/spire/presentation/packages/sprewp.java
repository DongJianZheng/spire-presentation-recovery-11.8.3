package com.spire.presentation.packages;

@sprtea
public class sprewp {
   private int spr_u203C_;
   private sprtnp spr_u201D_;
   private int spr_u2031_;

   public int spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprtnp.spr_u257E__u2522_/* $VF was: spr╾┢ */(this.spr_u201D_)[this.spr_u203C_];
   }

   public sprlzia spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprtnp.spr_u251F__u2522_/* $VF was: spr┟┢ */(this.spr_u201D_)[this.spr_u203C_];
   }

   @sprtea
   public sprewp(sprtnp sprtnp) {
      this.spr_u201D_ = sprtnp;
      this.spr_u2031_ = sprtnp.spr_u25A9__u2522_/* $VF was: spr▩┢ */(sprtnp);
      this.spr_u203C_ = -1;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u203C_ = -1;
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u203C_ < sprtnp.spr_u215F__u2529_/* $VF was: spr⅟┩ */(this.spr_u201D_)) {
         if (sprtnp.spr_u257E__u2529_/* $VF was: spr╾┩ */(this.spr_u201D_)[this.spr_u203C_] >= 0) {
            return true;
         }
      }

      this.spr_u203C_ = -1;
      return false;
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprewp sprewp2 = this;
           if (sprewp2.spr_u2031_ != sprtnp.spr_u25A9__u2522_((sprtnp)sprewp2.spr_u201D_)) {
               throw new IllegalStateException(sprhhj.spr_u2156__u201C_((String)"5\f\u0004D\u0005\r\u0002\u0010\b\u000b\u000f\u0005\u0013\u001dA\f\u0000\u0017A\u0006\u0004\u0001\u000fD\u0002\f\u0000\n\u0006\u0001\u0005HA\u0010\t\u0001A\u0001\u000f\u0011\f\u0001\u0013\u0005\u0015\r\u000e\nA\u0007\u0000\nA\n\u000e\u0010A\u0014\u0013\u000b\u0002\u0001\u0004\u0000O"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u203C_ == -1) {
               throw new IllegalStateException(sprcep.spr_u2156__u201C_((String)"Ua4jzzyjfn`f{a4||`acp/vj4|`nf{qk4mqi{}q/ulwjg|}as/wzf}qa`/\u007fjm/{}4yucaj:"));
           }
       }
}
