package com.spire.presentation.packages;

public class sprvcm extends sprqqe {
   public sprszm spr_u2031_ ;

   public sprjgm[] spr_u25A2__u21C7_/* $VF was: spr▢⇇ */() {
      sprjgm[] asprjgm1 = new sprjgm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprjgm[] asprjgm = asprjgm1;

      int i;
      for (int j = i = 0; j != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprjgm sprjgm = com.spire.presentation.packages.sprjgm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprjgm[k] = sprjgm;
      }

      return asprjgm;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprdbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("k^DhA_\\|GEFX\u0012"));
      stringbuffer.append(s);
      sprjgm[] asprjgm = this.spr_u25A2__u21C7_/* $VF was: spr▢⇇ */();
      int i = 0;

      for (int j = i; j != asprjgm.length; j = i) {
         stringbuffer.append("    ");
         stringbuffer.append(asprjgm[i]);
         i++;
         stringbuffer.append(s);
      }

      return stringbuffer.toString();
   }

   public static sprvcm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   

   public static com.spire.presentation.packages.sprvcm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvcm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvcm)(null);
         } else {
            com.spire.presentation.packages.sprvcm recoveredValue3 = new com.spire.presentation.packages.sprvcm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvcm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvcm recoveredValue4 = (com.spire.presentation.packages.sprvcm)(arg0);
         return (com.spire.presentation.packages.sprvcm)(recoveredValue4);
      }
   }

   public static sprvcm spr_u2122__u222C_/* $VF was: spr™∬ */(sprhgm sprhgm) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprhgm.spr_u2440__u2501_/* $VF was: spr⑀━ */(sprhgm, sprrdm.spr_u2046_));
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }


   private sprvcm(com.spire.presentation.packages.sprszm arg0) {
      super();
      this.spr_u2031_ = null;
      this.spr_u2031_ = arg0;
      return;
   }

   public sprvcm(com.spire.presentation.packages.sprjgm[] arg0) {
      super();
      this.spr_u2031_ = null;
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
