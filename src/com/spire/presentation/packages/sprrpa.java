package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

public class sprrpa implements AlgorithmParameterSpec {
   private int[] spr_u201D_;
   private static final int[] spr_u2031_;

   public int spr_u2020__u2042_/* $VF was: spr†⁂ */() {
      return this.spr_u201D_.length - 1;
   }

   public int spr_u232C__u2046_/* $VF was: spr⌬⁆ */() {
      return this.spr_u201D_[this.spr_u201D_.length - 1] - this.spr_u201D_[0];
   }

   public int[] spr_u2019__u2042_/* $VF was: spr’⁂ */() {
      return sprzra.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u201D_);
   }

   public sprrpa() {
      this.spr_u201D_ = spr_u2031_;
   }

   public sprrpa(int[] aint) {
      this.spr_u201D_ = aint;

      try {
         this.spr_u2120__u2046_/* $VF was: spr℠⁆ */();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   static {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 6;
      aint[1] = 12;
      aint[2] = 17;
      aint[3] = 22;
      aint[4] = 33;
      spr_u2031_ = aint;
   }

   private void spr_u2120__u2046_() throws java.lang.Exception {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprrpa)(this)).spr_u201D_;
      if (!(recoveredValue0 != null)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxqo.spr_u2156__u201C_((java.lang.String)(("\t(G+\u0006>\u00025\u0014g\u0003\"\u0001.\t\"\u0003i"))))));
         throw recoveredValue4;
      }
      int[] recoveredValue5 = ((com.spire.presentation.packages.sprrpa)(this)).spr_u201D_;
      int recoveredValue6 = recoveredValue5.length;
      if (recoveredValue6 <= 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxqo.spr_u2156__u201C_((java.lang.String)(("5&\u000e)\u0005(\u0010g\t\"\u0002#\u0014g\u00063G+\u0002&\u00143GvG+\u0006>\u00025Kg\u00142\u0004/G3\u000f&\u0013g\u0011vG{G1Ui"))))));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = 0;
         int recoveredValue12 = (int)(recoveredValue11);
         int recoveredValue13 = (int)(0);
         looprecoveredValue14: while (true) {
            int[] recoveredValue15 = ((com.spire.presentation.packages.sprrpa)(this)).spr_u201D_;
            int recoveredValue16 = recoveredValue15.length;
            int recoveredValue17 = (recoveredValue16 - 1);
            if (recoveredValue13 >= recoveredValue17) {
               return;
            } else {
               int[] recoveredValue18 = ((com.spire.presentation.packages.sprrpa)(this)).spr_u201D_;
               int recoveredValue19 = recoveredValue18[recoveredValue12];
               int[] recoveredValue20 = ((com.spire.presentation.packages.sprrpa)(this)).spr_u201D_;
               int recoveredValue21 = (recoveredValue12 + 1);
               int recoveredValue22 = recoveredValue20[recoveredValue21];
               if (!(recoveredValue19 < recoveredValue22)) {
                  java.lang.IllegalArgumentException recoveredValue26 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqvk.spr_u2156__u201C_((java.lang.String)(("7u(saF ]aZ.\u000e#Ka],O-B$\\aZ)O/\u000e7u(\u0005ps"))))));
                  throw recoveredValue26;
               }
               int recoveredValue27 = recoveredValue12 + (1);
               int recoveredValue28 = (int)(recoveredValue27);
               int recoveredValue29 = (int)(recoveredValue27);
               recoveredValue12 = recoveredValue28;
               recoveredValue13 = recoveredValue29;
               continue looprecoveredValue14;
            }
         }
      }
   }
}
