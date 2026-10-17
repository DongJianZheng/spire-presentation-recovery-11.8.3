package com.spire.presentation.packages;

public class sprwom extends sprqqe {
   private Object[] spr_u2031_;

   public static com.spire.presentation.packages.sprwom spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprwom);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprwom)(null);
         } else {
            com.spire.presentation.packages.sprwom recoveredValue3 = new com.spire.presentation.packages.sprwom((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprwom)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprwom recoveredValue4 = (com.spire.presentation.packages.sprwom)(arg0);
         return (com.spire.presentation.packages.sprwom)(recoveredValue4);
      }
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(this.spr_u2031_.length);

      int i;
      for (int j = i = 0; j != this.spr_u2031_.length; j = ++i) {
         if (this.spr_u2031_[i] instanceof sprujm[]) {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(0, new sprcen((sprujm[])this.spr_u2031_[i])));
         } else {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(1, (sprkim)this.spr_u2031_[i]));
         }
      }

      return new sprcen(sprrvm);
   }

   public Object[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      Object[] aobject1 = new Object[this.spr_u2031_.length];
      boolean flag = true;
      Object[] aobject = aobject1;
      System.arraycopy(this.spr_u2031_, 0, aobject, 0, aobject.length);
      return aobject;
   }

   


   private sprwom(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = 0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      java.lang.Object[] recoveredValue2 = new java.lang.Object[recoveredValue1];
      this.spr_u2031_ = recoveredValue2;
      java.util.Enumeration recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue0);
      java.util.Enumeration recoveredValue6 = (java.util.Enumeration)(recoveredValue3);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Enumeration)(recoveredValue6)).hasMoreElements();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Enumeration)(recoveredValue4)).nextElement();
            com.spire.presentation.packages.sprnvm recoveredValue10 = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            com.spire.presentation.packages.sprnvm recoveredValue11 = recoveredValue10;
            int recoveredValue12 = ((com.spire.presentation.packages.sprnvm)(recoveredValue10)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue12 != 0) {
               int recoveredValue13 = ((com.spire.presentation.packages.sprnvm)(recoveredValue11)).spr_u2502__uFEFF__u2014_();
               if (recoveredValue13 != 1) {
                  java.lang.IllegalArgumentException recoveredValue23 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqed.spr_u2156__u201C_((java.lang.String)(("F\u0006C\u000fH\u000bCJ[\u000bHP\u000f"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(recoveredValue11)).spr_u2502__uFEFF__u2014_())))))).toString())));
                  throw recoveredValue23;
               } else {
                  java.lang.Object[] recoveredValue24 = ((com.spire.presentation.packages.sprwom)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprszm recoveredValue25 = com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue11), (boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.sprkim recoveredValue26 = com.spire.presentation.packages.sprkim.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
                  ((java.lang.Object[])(recoveredValue24))[recoveredValue5] = recoveredValue26;
                  int recoveredValue27 = recoveredValue5 + (1);
                  int recoveredValue28 = (int)(recoveredValue27);
                  java.util.Enumeration recoveredValue29 = (java.util.Enumeration)(recoveredValue4);
                  recoveredValue5 = recoveredValue28;
                  recoveredValue6 = recoveredValue29;
                  continue looprecoveredValue7;
               }
            } else {
               com.spire.presentation.packages.sprszm recoveredValue30 = com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue11), (boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprszm recoveredValue31 = recoveredValue30;
               int recoveredValue32 = ((com.spire.presentation.packages.sprszm)(recoveredValue30)).spr_u2339_();
               com.spire.presentation.packages.sprujm[] recoveredValue33 = new com.spire.presentation.packages.sprujm[recoveredValue32];
               com.spire.presentation.packages.sprujm[] recoveredValue34 = recoveredValue33;
               int recoveredValue35 = 0;
               int recoveredValue36 = (int)(recoveredValue35);
               int recoveredValue37 = (int)(0);
               looprecoveredValue38: while (true) {
                  int recoveredValue39 = recoveredValue34.length;
                  if (recoveredValue37 == recoveredValue39) {
                     java.lang.Object[] recoveredValue40 = ((com.spire.presentation.packages.sprwom)(this)).spr_u2031_;
                     ((java.lang.Object[])(recoveredValue40))[recoveredValue5] = recoveredValue34;
                     int recoveredValue41 = recoveredValue5 + (1);
                     int recoveredValue42 = (int)(recoveredValue41);
                     java.util.Enumeration recoveredValue43 = (java.util.Enumeration)(recoveredValue4);
                     recoveredValue5 = recoveredValue42;
                     recoveredValue6 = recoveredValue43;
                     continue looprecoveredValue7;
                  } else {
                     com.spire.presentation.packages.sprco recoveredValue44 = ((com.spire.presentation.packages.sprszm)(recoveredValue31)).spr_u2026__u222B_((int)(recoveredValue36));
                     com.spire.presentation.packages.sprujm recoveredValue45 = com.spire.presentation.packages.sprujm.spr_u2531__u201C_((java.lang.Object)(recoveredValue44));
                     int recoveredValue46 = recoveredValue36 + (1);
                     ((java.lang.Object[])(recoveredValue34))[recoveredValue36] = recoveredValue45;
                     int recoveredValue47 = (int)(recoveredValue46);
                     int recoveredValue48 = (int)(recoveredValue46);
                     recoveredValue36 = recoveredValue47;
                     recoveredValue37 = recoveredValue48;
                     continue looprecoveredValue38;
                  }
               }
            }
         }
      }
   }

   public sprwom(com.spire.presentation.packages.sprkim arg0) {
      super();
      java.lang.Object[] recoveredValue0 = new java.lang.Object[1];
      this.spr_u2031_ = recoveredValue0;
      java.lang.Object[] recoveredValue1 = ((com.spire.presentation.packages.sprwom)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue1))[0] = arg0;
      return;
   }

   public sprwom(com.spire.presentation.packages.sprujm[] arg0) {
      super();
      java.lang.Object[] recoveredValue0 = new java.lang.Object[1];
      this.spr_u2031_ = recoveredValue0;
      java.lang.Object[] recoveredValue1 = ((com.spire.presentation.packages.sprwom)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue1))[0] = arg0;
      return;
   }
}
