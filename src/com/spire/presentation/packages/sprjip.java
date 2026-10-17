package com.spire.presentation.packages;

@sprtea
public class sprjip extends sprbso {
   @sprtea
   public sprjfp[] spr_u201D_;
   private sprzhp spr_u2031_;

   public void spr_u2544__u2525_/* $VF was: spr╄┥ */(sprzhp sprzhp) {
      this.spr_u2031_ = sprzhp;
   }

   @Override
   public void spr_u2103__u2525_/* $VF was: spr℃┥ */(sprur sprur, int i, int j) {
      sprzhp sprzhp = this.spr_u251C__u251E_/* $VF was: spr├┞ */();
      int k = sprur.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1;

      int l;
      for (int k1 = l = 0; k1 < k; k1 = ++l) {
         short short1 = 0;
         short[] ashort2 = new short[1];
         boolean flag1 = true;
         ashort2[0] = short1;
         short[] ashort = ashort2;
         int i1 = sprzhp.spr_u2520__u2525_/* $VF was: spr┠┥ */(sprur.spr_u2521__u00A9_/* $VF was: spr┡© */(l, ashort));
         short1 = ashort2[0];
         if (i1 > -1) {
            sprjfp sprjfp = this.spr_u201D_[i1];
            short short2 = 0;
            short[] ashort3 = new short[1];
            flag1 = true;
            ashort3[0] = short2;
            short[] ashort1 = ashort3;
            int j1 = sprur.spr_u2521__u00A9_/* $VF was: spr┡© */(l + 1, ashort1);
            short2 = ashort1[0];
            spracp spracp = null;
            spracp[] aspracp1 = new spracp[1];
            flag1 = true;
            aspracp1[0] = spracp;
            spracp[] aspracp = aspracp1;
            boolean flag = sprjfp.spr_u250D__u251E_/* $VF was: spr┍┞ */(j1, aspracp);
            spracp = aspracp[0];
            if (flag) {
               sprezo sprezo = spracp.spr_u201D_;
               sprezo sprezox = spracp.spr_u2031_;
               if (sprezo != null) {
                  sprur.spr_u2120__u00AC_/* $VF was: spr℠¬ */(l, sprezo.spr_u2021_, sprezo.spr_u201C_);
                  sprur.spr_u2517__u00AC_/* $VF was: spr┗¬ */(l, sprezo.spr_u2022_, (short)0);
               }

               if (sprezox != null) {
                  sprur.spr_u2120__u00AC_/* $VF was: spr℠¬ */(l + 1, sprezox.spr_u2021_, sprezox.spr_u201C_);
                  sprur.spr_u2517__u00AC_/* $VF was: spr┗¬ */(l + 1, sprezox.spr_u2022_, (short)0);
               }
            }
         }
      }
   }

   public sprzhp spr_u251C__u251E_/* $VF was: spr├┞ */() {
      return this.spr_u2031_;
   }

   public sprjip(sprjfp[] asprjfp) {
      this.spr_u201D_ = asprjfp;
   }

   @Override
   public int spr_u25CD__u251C_/* $VF was: spr◍├ */(int i, int j) {
      int k;
      if ((k = this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2520__u2525_/* $VF was: spr┠┥ */(i)) >= 0) {
         Object object = null;
         spracp[] aspracp1 = new spracp[1];
         boolean flag1 = true;
         aspracp1[0] = (spracp)object;
         spracp[] aspracp = aspracp1;
         boolean flag = this.spr_u201D_[k].spr_u250D__u251E_/* $VF was: spr┍┞ */(j, aspracp);
         object = aspracp[0];
         if (flag) {
            return ((spracp)object).spr_u201D_.spr_u2022_;
         }
      }

      return 0;
   }
}
