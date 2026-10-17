package com.spire.presentation.packages;

@sprtea
public class sprhsp {
   private int spr_u203C_;
   private sprrpp spr_u201D_;
   private int spr_u2031_;

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u203C_ < sprrpp.spr_u2578__u2522_/* $VF was: spr╸┢ */(this.spr_u201D_)) {
         if (sprrpp.spr_u215C__u2529_/* $VF was: spr⅜┩ */(this.spr_u201D_)[this.spr_u203C_] >= 0) {
            return true;
         }
      }

      this.spr_u203C_ = -1;
      return false;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u203C_ = -1;
   }

   public int spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprrpp.spr_u322D__u20DF__u2529_/* $VF was: spr㈭⃟┩ */(this.spr_u201D_)[this.spr_u203C_];
   }

   @sprtea
   public sprhsp(sprrpp sprrpp) {
      this.spr_u201D_ = sprrpp;
      this.spr_u2031_ = sprrpp.spr_u21A1__u2522_/* $VF was: spr↡┢ */(sprrpp);
      this.spr_u203C_ = -1;
   }

   public Object spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprrpp.spr_u2122__u2529_/* $VF was: spr™┩ */(this.spr_u201D_)[this.spr_u203C_];
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprhsp sprhsp2 = this;
           if (sprhsp2.spr_u2031_ != sprrpp.spr_u21A1__u2522_((sprrpp)sprhsp2.spr_u201D_)) {
               throw new IllegalStateException(sprysha.spr_u2156__u201C_((String)"\u001e_/\u0017.^)C#X$V8Nj_+DjU/R$\u0017)_+Y-R.\u001bjC\"RjR$B'R8V>^%YjT+YjY%CjG8X)R/Sd"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u203C_ == -1) {
               throw new IllegalStateException(sprvan.spr_u2156__u201C_((String)"@P![oKl[s_uWnP!MiQtRe\u001ec[!Mu_sJdZ!\\dXnLd\u001e`]b[rMhPf\u001ebKsLdPu\u001ej[x\u001enL!H`Rt[/"));
           }
       }
}
