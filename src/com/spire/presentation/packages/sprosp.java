package com.spire.presentation.packages;

@sprtea
public class sprosp {
   private sprgwp spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public sprosp(sprgwp sprgwp) {
      this.spr_u203C_ = sprgwp;
      this.spr_u201D_ = sprgwp.spr_u222D__u2522_/* $VF was: spr∭┢ */(sprgwp);
      this.spr_u2031_ = -1;
   }

   public sprlzia spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprgwp.spr_u25A6__u2529_/* $VF was: spr▦┩ */(this.spr_u203C_)[this.spr_u2031_];
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u2031_ = -1;
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u2031_ < sprgwp.spr_u2242__u2522_/* $VF was: spr≂┢ */(this.spr_u203C_)) {
         if (sprgwp.spr_u2582__u2522_/* $VF was: spr▂┢ */(this.spr_u203C_)[this.spr_u2031_] >= 0) {
            return true;
         }
      }

      this.spr_u2031_ = -1;
      return false;
   }

   public Object spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprgwp.spr_u233B__u2522_/* $VF was: spr⌻┢ */(this.spr_u203C_)[this.spr_u2031_];
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprosp sprosp2 = this;
           if (sprosp2.spr_u201D_ != sprgwp.spr_u222D__u2522_((sprgwp)sprosp2.spr_u203C_)) {
               throw new IllegalStateException(spralz.spr_u2156__u201C_((String)")J\u0018\u0002\u0019K\u001eV\u0014M\u0013C\u000f[]J\u001cQ]@\u0018G\u0013\u0002\u001eJ\u001cL\u001aG\u0019\u000e]V\u0015G]G\u0013W\u0010G\u000fC\tK\u0012L]A\u001cL]L\u0012V]R\u000fM\u001eG\u0018FS"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u2031_ == -1) {
               throw new IllegalStateException(sprizc.spr_u2156__u201C_((String)"_r>ypisyl}juqr>ovskpz<|y>oj}lh{x>~{zqn{<\u007f\u007f}ymowry<}iln{rj<uyg<qn>j\u007fpky0"));
           }
       }
}
