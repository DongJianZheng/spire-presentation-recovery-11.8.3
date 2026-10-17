package com.spire.presentation.packages;

@sprrsa
public abstract class sprhzca {
   private sprwko spr_u201D_ = new sprerha();
   private sprpjo spr_u2031_;

   public void spr_u2521__u215C_/* $VF was: spr┡⅜ */(char[] achar, int i, int j, byte[] abyte, int k, int l, boolean i1, int[] aint, int[] aint1, boolean[] aboolean) {
      if (achar == null) {
         throw new sprkyja(sprnoda.spr_u2156__u201C_/* $VF was: spr⅖“ */(".z,`>"));
      }

      if (abyte == null) {
         throw new sprkyja(sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017A\u0001]\u0006"));
      }

      if (i < 0) {
         throw new sprawja(sprnoda.spr_u2156__u201C_/* $VF was: spr⅖“ */(".z,`\u0004|)w5"));
      }

      if (j < 0 || achar.length < i + j) {
         throw new sprawja(sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016P\u0014J6W\u0000V\u0001"));
      }

      if (k < 0) {
         throw new sprawja(sprnoda.spr_u2156__u201C_/* $VF was: spr⅖“ */("/k9w\u0004|)w5"));
      }

      if (l >= 0 && abyte.length >= k + l) {
         aint[0] = j;
         if (j == 0 && l == 0) {
            aboolean[0] = true;
            aint1[aint[0] = 0] = 0;
         }

         for (int[] aint2 = aint; aint2[0] > 0; aint[0] /= 2) {
            if (this.spr_u2509__u215C_/* $VF was: spr┉⅜ */(achar, i, aint[0], (boolean)i1) <= l) {
               aint1[0] = this.spr_u2539__u215B_/* $VF was: spr┹⅛ */(achar, i, aint[0], abyte, k, (boolean)i1);
               aboolean[0] = aint[0] == j && (this.spr_u2031_ == null || this.spr_u2031_.spr_u257A__u21C6_/* $VF was: spr╺⇆ */() == 0);
               return;
            }

            i1 = false;
            aint2 = aint;
         }
      } else {
         throw new sprawja(sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017A\u0001]6W\u0000V\u0001"));
      }
   }

   public abstract int spr_u2509__u215C_/* $VF was: spr┉⅜ */(char[] achar, int i, int j, boolean flag);

   public sprpjo spr_u2339__u215C_/* $VF was: spr⌹⅜ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u2247__u253D_/* $VF was: spr≇┽ */().spr_u2018__u2519_/* $VF was: spr‘┙ */();
      }

      return this.spr_u2031_;
   }

   public void spr_u2476__u215B_/* $VF was: spr⑶⅛ */(sprwko sprwko) {
      if (sprwko == null) {
         throw new sprkyja();
      }

      this.spr_u201D_ = sprwko;
      this.spr_u2031_ = null;
   }

   public sprwko spr_u2247__u253D_/* $VF was: spr≇┽ */() {
      return this.spr_u201D_;
   }

   public abstract int spr_u2539__u215B_/* $VF was: spr┹⅛ */(char[] achar, int i, int j, byte[] abyte, int k, boolean flag);

   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      }
   }
}
