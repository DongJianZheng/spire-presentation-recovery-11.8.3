package com.spire.presentation.packages;

public final class sprhwh implements sprpk {
   public final spreuh spr_u201D_;
   public final sprgxh spr_u2031_;

   @Override
   public sprzi spr_u2521__u2013_/* $VF was: spr┡– */(sprzi sprzi) {
      sprxnh sprxnhx = sprzi instanceof sprxnh ? (sprxnh)sprzi : null;
      int i;
      int j = (i = sproyh.spr_u250D__u233C_/* $VF was: spr┍⌼ */(this.spr_u2031_)) > 250 ? 6 : 5;
      int k = 1 << j;
      if (this.spr_u253C__u233B_/* $VF was: spr┼⌻ */(sprxnhx, k)) {
         return sprxnhx;
      }

      int l = (i + j - 1) / j;
      spreuh[] aspreuh2 = new spreuh[j + 1];
      boolean flag = true;
      spreuh[] aspreuh = aspreuh2;
      int i2 = 1;
      aspreuh[0] = this.spr_u201D_;

      for (int i1 = 1; i2 < j; i2 = i1) {
         int l2 = i1;
         spreuh spreuh = aspreuh[i1 - 1].spr_u25D1__u203B_/* $VF was: spr◑※ */(l);
         i1++;
         aspreuh[l2] = spreuh;
      }

      aspreuh[j] = aspreuh[0].spr_u2579__u233B_/* $VF was: spr╹⌻ */(aspreuh[1]);
      this.spr_u2031_.spr_u2120__u233B_/* $VF was: spr℠⌻ */(aspreuh);
      aspreuh2 = new spreuh[k];
      flag = true;
      spreuh[] aspreuh1 = aspreuh2;
      aspreuh1[0] = aspreuh[0];

      int j1;
      for (int j2 = j1 = j - 1; j2 >= 0; j2 = --j1) {
         spreuh spreuhx = aspreuh[j1];
         int k1;
         int l1 = k1 = 1 << j1;

         for (int k2 = l1; k2 < k; k2 = l1 += k1 << 1) {
            aspreuh1[l1] = aspreuh1[l1 - k1].spr_u201C__u233C_/* $VF was: spr“⌼ */(spreuhx);
         }
      }

      this.spr_u2031_.spr_u2120__u233B_/* $VF was: spr℠⌻ */(aspreuh1);
      sprxnh sprxnhx__local50_14;
      (sprxnhx__local50_14 = new sprxnh()).spr_u2520__u233B_/* $VF was: spr┠⌻ */(this.spr_u2031_.spr_u2247__u233C_/* $VF was: spr≇⌼ */(aspreuh1, 0, aspreuh1.length));
      sprxnhx__local50_14.spr_u2547__u233B_/* $VF was: spr╇⌻ */(aspreuh[j]);
      sprxnhx__local50_14.spr_u2504__u00A7_/* $VF was: spr┄§ */(j);
      return sprxnhx__local50_14;
   }

   public sprhwh(sprgxh sprgxh, spreuh spreuh) {
      this.spr_u2031_ = sprgxh;
      this.spr_u201D_ = spreuh;
   }

   private boolean spr_u253C__u233B_(com.spire.presentation.packages.sprxnh arg0, int arg1) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprfk recoveredValue0 = ((com.spire.presentation.packages.sprxnh)(arg0)).spr_u2557__u233B_();
         boolean recoveredValue1 = this.spr_u2156__u233B_((com.spire.presentation.packages.sprfk)(recoveredValue0), (int)(arg1));
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private boolean spr_u2156__u233B_(com.spire.presentation.packages.sprfk arg0, int arg1) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue0 = ((com.spire.presentation.packages.sprfk)(arg0)).spr_u252F__u2013_();
         if (recoveredValue0 < arg1) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
