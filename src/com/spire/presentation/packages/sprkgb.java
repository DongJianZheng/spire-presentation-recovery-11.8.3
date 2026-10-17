package com.spire.presentation.packages;

public class sprkgb implements sprt {
   private int[] spr_u201D_;
   private final int[] spr_u2031_;

   public int spr_u2020__u2042_/* $VF was: spr†⁂ */() {
      return this.spr_u201D_.length - 1;
   }

   public sprkgb() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 6;
      aint[1] = 12;
      aint[2] = 17;
      aint[3] = 22;
      aint[4] = 33;
      this.spr_u2031_ = aint;
      this.spr_u201D_ = this.spr_u2031_;
   }

   public int spr_u258D__u2046_/* $VF was: spr▍⁆ */() {
      return this.spr_u201D_[this.spr_u201D_.length - 1] - this.spr_u201D_[0];
   }

   public int[] spr_u2019__u2042_/* $VF was: spr’⁂ */() {
      return this.spr_u201D_;
   }

   public sprkgb(int[] aint) {
      int[] aint1 = new int[5];
      boolean flag = true;
      aint1[0] = 6;
      aint1[1] = 12;
      aint1[2] = 17;
      aint1[3] = 22;
      aint1[4] = 33;
      this.spr_u2031_ = aint1;
      this.spr_u201D_ = aint;

      try {
         this.spr_u2120__u2046_/* $VF was: spr℠⁆ */();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   private void spr_u2120__u2046_() throws java.lang.Exception {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprkgb)(this)).spr_u201D_;
      if (!(recoveredValue0 != null)) {
         java.lang.Exception recoveredValue4 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprnql.spr_u2156__u201C_((java.lang.String)(("(mfn'{#p5\"\"g k(g\","))))));
         throw recoveredValue4;
      }
      int[] recoveredValue5 = ((com.spire.presentation.packages.sprkgb)(this)).spr_u201D_;
      int recoveredValue6 = recoveredValue5.length;
      if (recoveredValue6 <= 1) {
         java.lang.Exception recoveredValue10 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprnql.spr_u2156__u201C_((java.lang.String)(("\u0014c/l$m1\"(g#f5\"'vfn#c5vf3fn'{#pj\"5w%jfv.c2\"03f>ftt,"))))));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = 0;
         int recoveredValue12 = (int)(recoveredValue11);
         int recoveredValue13 = (int)(0);
         looprecoveredValue14: while (true) {
            int[] recoveredValue15 = ((com.spire.presentation.packages.sprkgb)(this)).spr_u201D_;
            int recoveredValue16 = recoveredValue15.length;
            int recoveredValue17 = (recoveredValue16 - 1);
            if (recoveredValue13 >= recoveredValue17) {
               return;
            } else {
               int[] recoveredValue18 = ((com.spire.presentation.packages.sprkgb)(this)).spr_u201D_;
               int recoveredValue19 = recoveredValue18[recoveredValue12];
               int[] recoveredValue20 = ((com.spire.presentation.packages.sprkgb)(this)).spr_u201D_;
               int recoveredValue21 = (recoveredValue12 + 1);
               int recoveredValue22 = recoveredValue20[recoveredValue21];
               if (!(recoveredValue19 < recoveredValue22)) {
                  java.lang.Exception recoveredValue26 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprcgo.spr_u2156__u201C_((java.lang.String)(("zAeG,rmi,nc:n\u007f,ia{`vih,nd{b:zAe1=G"))))));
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
