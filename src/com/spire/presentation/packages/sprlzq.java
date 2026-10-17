package com.spire.presentation.packages;

public class sprlzq {
   private spruyq spr_u201D_;
   private sprzbr spr_u2031_;

   public sprlzq(spruyq spruyq, sprzbr sprzbr) {
      this.spr_u2031_ = sprzbr;
      this.spr_u201D_ = spruyq;
   }

   public void spr_u224B__u2538_/* $VF was: spr≋┸ */(sprtbr sprtbr) throws Exception {
      int a;
      int[] aint5 = new int[a = this.spr_u201D_.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u2511__u2538_/* $VF was: spr┑┸ */().spr_u2120__u250D_/* $VF was: spr℠┍ */()];
      boolean flag = true;
      sprtbr.spr_u2534__u2538_/* $VF was: spr┴┸ */(aint5);
      if (this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u00A9_ > 2L) {
         this.spr_u2031_.spr_u233C__u252D_/* $VF was: spr⌼┭ */(this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u00A9_);
         byte ax;
         switch (ax = this.spr_u2031_.spr_u2532__u251E_/* $VF was: spr┲┞ */()) {
            case 0:
               int l2 = 1;


               for (int i2 = 1; l2 < a; l2 = i2) {
                  int[] aint1 = sprtbr.spr_u2540__u2538_/* $VF was: spr╀┸ */();
                  int l6 = i2;
                  int k5 = this.spr_u2031_.spr_u25D1__u2538_/* $VF was: spr◑┸ */();
                  i2++;
                  aint1[l6] = k5;
               }
               break;
            case 1:
            case 2:
               int j = 1;

               while (j < a) {
                  int l = this.spr_u2031_.spr_u215B__u251E_/* $VF was: spr⅛┞ */();
                  int k;
                  if (ax == 1) {
                     k = this.spr_u2031_.spr_u2532__u251E_/* $VF was: spr┲┞ */() & 255;
                  } else {
                     k = this.spr_u2031_.spr_u215B__u251E_/* $VF was: spr⅛┞ */() & 65535;
                  }

                  int i1 = 0;

                  for (int k6 = j; k6 < a && i1 <= k; k6 = ++j) {
                     int[] aint = sprtbr.spr_u2540__u2538_/* $VF was: spr╀┸ */();
                     int j5 = l;
                     i1++;
                     l++;
                     aint[j] = j5;
                  }
               }
         }
      } else {
         int j1;
         switch ((int)this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u00A9_) {
            case 0:
               int k3 = 0;


               for (int k1 = 0; k3 < a; k3 = k1) {
                  int[] aint4 = sprtbr.spr_u2540__u2538_/* $VF was: spr╀┸ */();
                  sprbxq sprbxq = sprzcr.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u222F__u2539_/* $VF was: spr∯┹ */();
                  int i5 = k1;
                  int j6 = sprbxq.spr_u2121__u252C_/* $VF was: spr℡┬ */((byte)k1);
                  k1++;
                  aint4[i5] = j6;
               }
               break;
            case 1:
               for (int j3 = j1 = 0; j3 < a; j3 = j1) {
                  int[] aint3 = sprtbr.spr_u2540__u2538_/* $VF was: spr╀┸ */();
                  sprkbr sprkbr = sprzcr.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u2526__u2538_/* $VF was: spr┦┸ */();
                  int l4 = j1;
                  int i6 = sprkbr.spr_u2121__u252C_/* $VF was: spr℡┬ */((byte)j1);
                  j1++;
                  aint3[l4] = i6;
               }
               break;
            case 2:
               for (int i3 = j1 = 0; i3 < a; i3 = j1) {
                  int[] aint2 = sprtbr.spr_u2540__u2538_/* $VF was: spr╀┸ */();
                  sprkcr sprkcr = sprzcr.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u2018__u2539_/* $VF was: spr‘┹ */();
                  int k4 = j1;
                  int l5 = sprkcr.spr_u2121__u252C_/* $VF was: spr℡┬ */((byte)j1);
                  j1++;
                  aint2[k4] = l5;
               }
         }
      }

      int l1 = 0;

      int j2;
      for (int l3 = j2 = 0; l3 < a; l3 = ++j2) {
         if ((sprtbr.spr_u2540__u2538_/* $VF was: spr╀┸ */()[j2] & 65535) > (l1 & 65535)) {
            l1 = sprtbr.spr_u2540__u2538_/* $VF was: spr╀┸ */()[j2];
         }
      }

      l1++;
      int i4 = 0;
      aint5 = new int[l1];
      flag = true;
      sprtbr.spr_u3004__u252C_/* $VF was: spr〄┬ */(aint5);

      for (int k2 = 0; i4 < (l1 & 65535); i4 = k2) {
         sprtbr.spr_u258E__u2538_/* $VF was: spr▎┸ */()[k2++] = 0;
      }

      for (int j4 = j2 = 0; j4 < a; j4 = j2) {
         sprtbr.spr_u258E__u2538_/* $VF was: spr▎┸ */()[sprtbr.spr_u2540__u2538_/* $VF was: spr╀┸ */()[j2] & 65535] = j2++;
      }
   }
}
