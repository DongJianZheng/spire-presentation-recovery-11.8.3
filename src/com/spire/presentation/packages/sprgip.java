package com.spire.presentation.packages;

@sprtea
public class sprgip {
   private int spr_u203C_;
   private int spr_u201D_;
   private sprujp spr_u2031_;

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u201D_ = -1;
   }

   public long spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprujp.spr_u253E__u2521_/* $VF was: spr┾┡ */(this.spr_u2031_)[this.spr_u201D_];
   }

   @sprtea
   public sprgip(sprujp sprujp) {
      this.spr_u2031_ = sprujp;
      this.spr_u203C_ = sprujp.spr_u203C__u2521_/* $VF was: spr‼┡ */(sprujp);
      this.spr_u201D_ = -1;
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u201D_ < sprujp.spr_u258A__u2521_/* $VF was: spr▊┡ */(this.spr_u2031_)) {
         if (sprujp.spr_u2328__u2521_/* $VF was: spr⌨┡ */(this.spr_u2031_)[this.spr_u201D_] >= 0) {
            return true;
         }
      }

      this.spr_u201D_ = -1;
      return false;
   }

   public byte spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprujp.spr_u251E__u2521_/* $VF was: spr┞┡ */(this.spr_u2031_)[this.spr_u201D_];
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprgip sprgip2 = this;
           if (sprgip2.spr_u203C_ != sprujp.spr_u203C__u2521_((sprujp)sprgip2.spr_u2031_)) {
               throw new IllegalStateException(sprstq.spr_u2156__u201C_((String)"\f%=m<$;91\"6,*4x%9>x/=(6m;%9#?(<ax90(x(685(*,,$7#x.9#x#79x=*\";(=)v"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u201D_ == -1) {
               throw new IllegalStateException(spruua.spr_u2156__u201C_((String)"R'3,}<~,a(g |'3:{&f%wiq,3:g(a=v-3+v/|;vir*p,`:z'tip<a;v'gix,ji|;3?r%f,="));
           }
       }
}
