package com.spire.presentation.packages;

@sprtea
public class spregaa {
   private sprdhaa[][] spr_u203C_;
   private static final int spr_u201D_ = 4;
   private static final int spr_u2031_ = 2;

   @sprtea
   public spregaa spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      spregaa spregaa = new spregaa();

      int a;
      for (int j = a = 0; j < this.spr_u203C_.length; j = a) {
         sprdhaa[][] asprdhaa = spregaa.spr_u203C_;
         int k = a;
         sprdhaa[] asprdhaa1 = (sprdhaa[])this.spr_u203C_[a].clone();
         a++;
         asprdhaa[k] = asprdhaa1;
      }

      return spregaa;
   }

   @sprtea
   public sprdhaa spr_u21AE__u2013_/* $VF was: spr↮– */(int i, int j) {
      return this.spr_u203C_[i][j];
   }

   @sprtea
   public void spr_u2514__u25A5_/* $VF was: spr└▥ */(sprdhaa sprdhaa) {
      this.spr_u203C_[sprdhaa.spr_u2440__u00AC_/* $VF was: spr⑀¬ */()][sprdhaa.spr_u2156__u00AE_/* $VF was: spr⅖® */()] = sprdhaa;
   }

   @sprtea
   public void spr_u3004__u25A5_/* $VF was: spr〄▥ */(spregaa spregaa) {
      int a;
      for (int l = a = 0; l < 2; l = ++a) {
         sprdhaa[] asprdhaa = spregaa.spr_u203C_[a];

         int ax;
         for (int k = ax = 0; k < 4; k = ++ax) {
            sprdhaa axx;
            sprdhaa axxx;
            if ((axx = asprdhaa[ax]) != null && ((axxx = this.spr_u203C_[a][ax]) == null || axxx.spr_u2476__u25A7_/* $VF was: spr⑶▧ */() && !axx.spr_u2476__u25A7_/* $VF was: spr⑶▧ */())) {
               this.spr_u203C_[a][ax] = axx;
            }
         }
      }
   }

   @sprtea
   public sprdhaa[] spr_u2501__u25A5_/* $VF was: spr━▥ */(int i) {
      return this.spr_u203C_[i];
   }

   @sprtea
   public spregaa() {
      sprdhaa[][] asprdhaa1 = new sprdhaa[2][];
      boolean flag = true;
      this.spr_u203C_ = asprdhaa1;

      int a;
      for (int k = a = 0; k < 2; k = a) {
         sprdhaa[][] asprdhaa = this.spr_u203C_;
         int j = a;
         sprdhaa[] asprdhaa2 = new sprdhaa[4];
         boolean flag1 = true;
         a++;
         asprdhaa[j] = asprdhaa2;
      }
   }

   @sprtea
   public sprdhaa[] spr_u251C__u250D_/* $VF was: spr├┍ */() {
      sprdhaa[] asprdhaa3 = new sprdhaa[8];
      boolean flag = true;
      sprdhaa[] asprdhaa = asprdhaa3;
      sprdhaa[] a = this.spr_u203C_[0];
      sprdhaa[] asprdhaa2 = this.spr_u203C_[1];
      if (a != null) {
         System.arraycopy(a, 0, asprdhaa, 0, 4);
      }

      if (asprdhaa2 != null) {
         System.arraycopy(asprdhaa2, 0, asprdhaa, 4, 4);
      }

      return asprdhaa;
   }
}
