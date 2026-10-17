package com.spire.presentation.packages;

public class sprocr {
   private sprzbr spr_u201D_;
   private spruyq spr_u2031_;

   public sprocr(spruyq spruyq, sprzbr sprzbr) {
      this.spr_u201D_ = sprzbr;
      this.spr_u2031_ = spruyq;
   }

   public void spr_u222B__u2538_/* $VF was: spr∫┸ */(sprpcr sprpcr) throws Exception {
      int a = this.spr_u2031_.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u2511__u2538_/* $VF was: spr┑┸ */().spr_u2120__u250D_/* $VF was: spr℠┍ */();
      if (this.spr_u2031_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_uFE34_ > 1L) {
         this.spr_u201D_.spr_u233C__u252D_/* $VF was: spr⌼┭ */(this.spr_u2031_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_uFE34_);
         byte ax;
         switch ((byte)((ax = this.spr_u201D_.spr_u2532__u251E_/* $VF was: spr┲┞ */()) & 0xFF & 127)) {
            case 0:

               int j2 = this.spr_u201D_.spr_u2532__u251E_/* $VF was: spr┲┞ */();

               byte b2;
               for (byte b4 = b2 = 1; (b4 & 255) <= (j2 & 0xFF); b4 = ++b2) {
                  int j3 = this.spr_u201D_.spr_u2532__u251E_/* $VF was: spr┲┞ */();
                  if ((b2 & 255) < a) {
                     sprpcr.spr_u2031_[j3 & 0xFF] = b2 & 255;
                     sprpcr.spr_u201D_[j3 & 0xFF] = this.spr_u2031_.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u2517__u250E_/* $VF was: spr┗┎ */().spr_u2540__u2538_/* $VF was: spr╀┸ */()[b2 & 0xFF];
                  }
               }
               break;
            case 1:
               int k = this.spr_u201D_.spr_u2532__u251E_/* $VF was: spr┲┞ */();
               int l = 1;

               int axx;
               for (int k6 = axx = 0; k6 < (k & 0xFF); k6 = ++axx) {
                  int axxx = this.spr_u201D_.spr_u2532__u251E_/* $VF was: spr┲┞ */();
                  int j1 = this.spr_u201D_.spr_u2532__u251E_/* $VF was: spr┲┞ */();

                  int axxxx;
                  for (int i4 = axxxx = 0; i4 < (j1 & 0xFF) + 1; i4 = ++axxxx) {
                     sprpcr.spr_u2031_[(axxx & 255) + axxxx] = l;
                     int[] aint = sprpcr.spr_u201D_;
                     int l6 = (axxx & 255) + axxxx;
                     int i7 = this.spr_u2031_.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u2517__u250E_/* $VF was: spr┗┎ */().spr_u2540__u2538_/* $VF was: spr╀┸ */()[l & 65535];
                     l++;
                     aint[l6] = i7;
                  }
               }
         }

         if ((ax & 255 & 128) != 0) {
            int k2 = this.spr_u201D_.spr_u2532__u251E_/* $VF was: spr┲┞ */();

            int i3;
            for (int j4 = i3 = 0; j4 < (k2 & 0xFF); j4 = ++i3) {
               int b3 = this.spr_u201D_.spr_u2532__u251E_/* $VF was: spr┲┞ */();
               int k3 = this.spr_u201D_.spr_u25D1__u2538_/* $VF was: spr◑┸ */();
               sprpcr.spr_u201D_[b3 & 0xFF] = k3;

               int l3;
               for (int k4 = l3 = 0; (k4 & 65535) < a; k4 = ++l3) {
                  if (this.spr_u2031_.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u2517__u250E_/* $VF was: spr┗┎ */().spr_u2540__u2538_/* $VF was: spr╀┸ */()[l3 & 65535] == k3) {
                     sprpcr.spr_u2031_[b3 & 0xFF] = l3;
                     break;
                  }
               }
            }
         }
      } else {
         int l1;
         switch ((int)this.spr_u2031_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_uFE34_) {
            case 0:
               int i5 = 0;


               for (int i2 = 0; i5 <= 255; i5 = i2) {
                  int[] aint2 = sprpcr.spr_u201D_;
                  sprndr sprndr = sprzcr.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u21C7__u2539_/* $VF was: spr⇇┹ */();
                  int l5 = i2;
                  int j6 = sprndr.spr_u2121__u252C_/* $VF was: spr℡┬ */((byte)i2);
                  i2++;
                  aint2[l5] = j6;
               }
               break;
            case 1:
               for (int l4 = l1 = 0; l4 <= 255; l4 = l1) {
                  int[] aint1 = sprpcr.spr_u201D_;
                  sprayq sprayq = sprzcr.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u250E__u2538_/* $VF was: spr┎┸ */();
                  int k5 = l1;
                  int i6 = sprayq.spr_u2121__u252C_/* $VF was: spr℡┬ */((byte)l1);
                  l1++;
                  aint1[k5] = i6;
               }
         }

         for (int j5 = l1 = 0; j5 <= 255; j5 = ++l1) {
            if ((sprpcr.spr_u201D_[l1] & 65535) != 0) {
               int j = 0;
               int l2;
               j5 = l2 = 1;

               while (true) {
                  if ((j5 & 65535) >= a) {
                     j5 = j;
                     break;
                  }

                  if (this.spr_u2031_.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u2517__u250E_/* $VF was: spr┗┎ */().spr_u2540__u2538_/* $VF was: spr╀┸ */()[l2 & 65535] == sprpcr.spr_u201D_[l1]) {
                     j5 = 1;
                     sprpcr.spr_u2031_[l1] = l2;
                     boolean flag = true;
                     break;
                  }

                  j5 = ++l2;
               }

               if (j5 == 0) {
                  sprpcr.spr_u2031_[l1] = 0;
                  sprpcr.spr_u201D_[l1] = 0;
               }
            }
         }
      }
   }
}
