package com.spire.presentation.packages;

@sprtea
public class sprvvp {
   private sprbwp spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u201D_ = -1;
   }

   public long spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprbwp.spr_u215D__u2529_/* $VF was: spr⅝┩ */(this.spr_u203C_)[this.spr_u201D_];
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u201D_ < sprbwp.spr_u2583__u2522_/* $VF was: spr▃┢ */(this.spr_u203C_)) {
         if (sprbwp.spr_u2506__u2522_/* $VF was: spr┆┢ */(this.spr_u203C_)[this.spr_u201D_] >= 0) {
            return true;
         }
      }

      this.spr_u201D_ = -1;
      return false;
   }

   @sprtea
   public sprvvp(sprbwp sprbwp) {
      this.spr_u203C_ = sprbwp;
      this.spr_u2031_ = sprbwp.spr_u257B__u2522_/* $VF was: spr╻┢ */(sprbwp);
      this.spr_u201D_ = -1;
   }

   public byte spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprbwp.spr_u00A7__u2522_/* $VF was: spr§┢ */(this.spr_u203C_)[this.spr_u201D_];
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprvvp sprvvp2 = this;
           if (sprvvp2.spr_u2031_ != sprbwp.spr_u257B__u2522_((sprbwp)sprvvp2.spr_u203C_)) {
               throw new IllegalStateException(sprbly.spr_u2156__u201C_((String)"\u0000<1t0=7 =;:5&-t<5't611:t7<5:310xt <1t1:!91&5 =;:t75:t:; t$&;7110z"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u201D_ == -1) {
               throw new IllegalStateException(sprtmca.spr_u2156__u201C_((String)"\r\u0018l\u0013\"\u0003!\u0013>\u00178\u001f#\u0018l\u0005$\u00199\u001a(V.\u0013l\u00058\u0017>\u0002)\u0012l\u0014)\u0010#\u0004)V-\u0015/\u0013?\u0005%\u0018+V/\u0003>\u0004)\u00188V'\u00135V#\u0004l\u0000-\u001a9\u0013b"));
           }
       }
}
