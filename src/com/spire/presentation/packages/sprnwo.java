package com.spire.presentation.packages;

@sprtea
public class sprnwo extends sproyo {
   private sprzhp spr_u201D_;
   private sprgwo[] spr_u2031_;

   @Override
   public boolean spr_u2521__u251E_/* $VF was: spr┡┞ */(sprlt sprlt, int i, int j) {
      int k = sprlt.spr_u2534_/* $VF was: spr┴ */(i);
      int l;
      if ((l = this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2520__u2525_/* $VF was: spr┠┥ */(k)) > -1) {
         sprbto[] asprbto;
         int i1 = (asprbto = this.spr_u2583__u2525_/* $VF was: spr▃┥ */()[l].spr_u2511__u251E_/* $VF was: spr┑┞ */()).length;

         int j1;
         for (int k2 = j1 = 0; k2 < i1; k2 = ++j1) {
            sprbto sprbto = asprbto[j1];
            int k1 = j - 1;
            int l1;
            if ((l1 = sprbto.spr_u201D_.length) <= k1) {
               boolean flag = true;
               int i2 = i + 1;
               int j2;
               k2 = j2 = 0;

               while (true) {
                  if (k2 >= l1) {
                     
                     break;
                  }

                  if (sprlt.spr_u2534_/* $VF was: spr┴ */(i2 + j2) != sprbto.spr_u201D_[j2]) {
                     flag = false;
                     break;
                  }

                  k2 = ++j2;
               }

               if (flag) {
                  sprlt.spr_u251E__u00A9_/* $VF was: spr┞© */(i, l1 + 1, sprbto.spr_u2031_);
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void spr_u222D__u2525_/* $VF was: spr∭┥ */(sprgwo[] asprgwo) {
      this.spr_u2031_ = asprgwo;
   }

   public void spr_u2544__u2525_/* $VF was: spr╄┥ */(sprzhp sprzhp) {
      this.spr_u201D_ = sprzhp;
   }

   public sprgwo[] spr_u2583__u2525_/* $VF was: spr▃┥ */() {
      return this.spr_u2031_;
   }

   public sprzhp spr_u251C__u251E_/* $VF was: spr├┞ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2158__u2525_/* $VF was: spr⅘┥ */(sprvrx sprvrx) {
      for (Object __boxedElement70 : this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2546__u2525_/* $VF was: spr╆┥ */()) { int i = (Integer)__boxedElement70;
         int j = this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2520__u2525_/* $VF was: spr┠┥ */(i);
         sprbto[] asprbto;
         int k = (asprbto = this.spr_u2583__u2525_/* $VF was: spr▃┥ */()[j].spr_u2511__u251E_/* $VF was: spr┑┞ */()).length;

         int l;
         for (int i1 = l = 0; i1 < k; i1 = l) {
            sprbto sprbto = asprbto[l];
            l++;
            sprvrx.add(sprbto.spr_u2031_);
         }
      }
   }
}
