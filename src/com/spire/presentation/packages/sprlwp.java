package com.spire.presentation.packages;

import java.io.IOException;
import java.util.List;

public final class sprlwp {
   private final sprhrp spr_u2031_;

   public sprlwp(sprhrp sprhrp) {
      this.spr_u2031_ = sprhrp;
   }

   public void spr_u2524__u2535_/* $VF was: spr┤┵ */(List<sprstp> list) throws IOException {
      int i = 0;
      int j = list.size();

      for (int k = i; k < j; k = ++i) {
         sprvrp sprvrp = ((sprstp)list.get(i)).spr_u00B6_.spr_u21A1__u2536_/* $VF was: spr↡┶ */();
         Integer integer;
         if ((integer = (Integer)spretp.spr_u258A__u2031_/* $VF was: spr▊‱ */().get(sprvrp)) != null) {
            this.spr_u246B__u2534_/* $VF was: spr⑫┴ */(integer + 1, 15, 0);
            this.spr_u00AE__u2534_/* $VF was: spr®┴ */(((sprstp)list.get(i)).spr_u00A9_);
         } else {
            this.spr_u2031_.spr_u2592__u00A9_/* $VF was: spr▒© */(0);
            this.spr_u00AE__u2534_/* $VF was: spr®┴ */(sprvrp);
            this.spr_u00AE__u2534_/* $VF was: spr®┴ */(((sprstp)list.get(i)).spr_u00A9_);
         }
      }
   }

   public void spr_u246B__u2534_/* $VF was: spr⑫┴ */(int i, int j, int k) throws IOException {
      if (i < j) {
         this.spr_u2031_.spr_u2592__u00A9_/* $VF was: spr▒© */(k | i);
      } else {
         this.spr_u2031_.spr_u2592__u00A9_/* $VF was: spr▒© */(k | j);
         i -= j;

         for (int i1 = i; i1 >= 128; i1 = i) {
            int l = i & 127;
            this.spr_u2031_.spr_u2592__u00A9_/* $VF was: spr▒© */(l | 128);
            i >>>= 7;
         }

         this.spr_u2031_.spr_u2592__u00A9_/* $VF was: spr▒© */(i);
      }
   }

   public void spr_u00AE__u2534_/* $VF was: spr®┴ */(sprvrp sprvrp) throws IOException {
      this.spr_u246B__u2534_/* $VF was: spr⑫┴ */(sprvrp.spr_u2339_/* $VF was: spr⌹ */(), 127, 0);
      this.spr_u2031_.spr_u00AE__u00AE_/* $VF was: spr®® */(sprvrp);
   }
}
