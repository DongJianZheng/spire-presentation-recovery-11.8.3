package com.spire.presentation.packages;

@sprtea
public class sprpkaa {
   private int spr_u203C_;
   private spronaa spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public sprpkaa(spronaa spronaa) {
      this.spr_u201D_ = spronaa;
      this.spr_u2031_ = spronaa.spr_u2524__u25A4_/* $VF was: spr┤▤ */(spronaa);
      this.spr_u203C_ = -1;
   }

   public int spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return spronaa.spr_u222D__u25A5_/* $VF was: spr∭▥ */(this.spr_u201D_)[this.spr_u203C_];
   }

   public int spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return spronaa.spr_u257A__u25A5_/* $VF was: spr╺▥ */(this.spr_u201D_)[this.spr_u203C_];
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u203C_ = -1;
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u203C_ < spronaa.spr_u2526__u25A4_/* $VF was: spr┦▤ */(this.spr_u201D_)) {
         if (spronaa.spr_u2501__u25A4_/* $VF was: spr━▤ */(this.spr_u201D_)[this.spr_u203C_] >= 0) {
            return true;
         }
      }

      this.spr_u203C_ = -1;
      return false;
   }







    private void spr_u2539__u2521_() {
        if (this.spr_u203C_ == -1) {
            throw new IllegalStateException(sprogf.spr_u2156__u201C_((String)"\u0002pc{-k.{1\u007f7w,pcm+q6r'>!{cm7\u007f1j&zc|&x,l&>\"} {0m*p$> k1l&p7>({:>,lch\"r6{m"));
        }
    }






   private /* synthetic */ void spr_u253B__u2521_() {
           sprpkaa sprpkaa2 = this;
           if (sprpkaa2.spr_u2031_ != spronaa.spr_u2524__u25A4_((spronaa)sprpkaa2.spr_u201D_)) {
               throw new IllegalStateException(sprjre.spr_u2156__u201C_((String)"K#zk{\"|?v$q*m2?#~8?)z.qk|#~%x.{g??w.?.q>r.m*k\"p%?(~%?%p??;m$|.z/1"));
           }
       }
}
