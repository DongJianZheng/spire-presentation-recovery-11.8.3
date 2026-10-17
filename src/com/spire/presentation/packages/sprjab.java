package com.spire.presentation.packages;

public class sprjab extends sprkra {
   private byte[][] spr_u00B6_;
   private int spr_u201C_;
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private sprtzd spr_u2031_;

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2020_;
   }

   public sprjta spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return new sprjta(this.spr_u2026_);
   }

   public sprxta spr_u2242__u2042_/* $VF was: spr≂⁂ */() {
      return new sprxta(this.spr_u2580__u2020_/* $VF was: spr▀† */(), this.spr_u203C_);
   }

   public sprtzd spr_u203C__u201C_/* $VF was: spr‼“ */() {
      return this.spr_u2031_;
   }

   

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u201C_;
   }

   public static com.spire.presentation.packages.sprjab spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprjab);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprjab)(null);
         } else {
            com.spire.presentation.packages.sprjab recoveredValue3 = new com.spire.presentation.packages.sprjab((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprjab)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprjab recoveredValue4 = (com.spire.presentation.packages.sprjab)(arg0);
         return (com.spire.presentation.packages.sprjab)(recoveredValue4);
      }
   }

   public sprxta[] spr_u2542__u2046_/* $VF was: spr╂⁆ */() {
      sprxta[] asprxta1 = new sprxta[this.spr_u00B6_.length];
      boolean flag = true;
      sprxta[] asprxta = asprxta1;
      sprmpa sprmpa = this.spr_u2580__u2020_/* $VF was: spr▀† */();

      int i;
      for (int j = i = 0; j < this.spr_u00B6_.length; j = i) {
         int k = i;
         sprxta sprxta = new sprxta(sprmpa, this.spr_u00B6_[i]);
         i++;
         asprxta[k] = sprxta;
      }

      return asprxta;
   }

   public sprmpa spr_u2580__u2020_/* $VF was: spr▀† */() {
      return new sprmpa(this.spr_u2018_);
   }

   public sprkqa spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return new sprkqa(this.spr_u201D_);
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrexx;
      sprlre sprlrex = sprlrexx = new sprlre();
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2020_));
      sprlrexx.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u201C_));
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u2018_));
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u203C_));
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u201D_));
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u2026_));
      sprlre sprlrexx__local99_14 = new sprlre();

      int i;
      for (int j = i = 0; j < this.spr_u00B6_.length; j = i) {
         sprlrexx__local99_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u00B6_[i++]));
      }

      sprlrexx__local99_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprpse(sprlrexx__local99_14));
      return new sprpse(sprlrexx__local99_14);
   }


   public sprjab(com.spire.presentation.packages.sprtzd arg0, int arg1, int arg2, com.spire.presentation.packages.sprmpa arg3, com.spire.presentation.packages.sprxta arg4, com.spire.presentation.packages.sprkqa arg5, com.spire.presentation.packages.sprjta arg6, com.spire.presentation.packages.sprxta[] arg7) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u2020_ = arg1;
      this.spr_u201C_ = arg2;
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprmpa)(arg3)).spr_u2018_();
      this.spr_u2018_ = recoveredValue0;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprxta)(arg4)).spr_u2018_();
      this.spr_u203C_ = recoveredValue1;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprkqa)(arg5)).spr_u2018_();
      this.spr_u201D_ = recoveredValue2;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprjta)(arg6)).spr_u2018_();
      this.spr_u2026_ = recoveredValue3;
      int recoveredValue4 = arg7.length;
      byte[][] recoveredValue5 = new byte[recoveredValue4][];
      this.spr_u00B6_ = recoveredValue5;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = arg7.length;
         if (recoveredValue8 == recoveredValue10) {
            return;
         } else {
            byte[][] recoveredValue11 = ((com.spire.presentation.packages.sprjab)(this)).spr_u00B6_;
            com.spire.presentation.packages.sprxta recoveredValue12 = arg7[recoveredValue7];
            byte[] recoveredValue13 = ((com.spire.presentation.packages.sprxta)(recoveredValue12)).spr_u2018_();
            int recoveredValue14 = recoveredValue7 + (1);
            ((java.lang.Object[])(recoveredValue11))[recoveredValue7] = recoveredValue13;
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(recoveredValue14);
            recoveredValue7 = recoveredValue15;
            recoveredValue8 = recoveredValue16;
            continue looprecoveredValue9;
         }
      }
   }

   private sprjab(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue1 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprooe recoveredValue3 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue2));
      java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprooe)(recoveredValue3)).spr_u2540_();
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.math.BigInteger)(recoveredValue5)).intValue();
      this.spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprooe recoveredValue8 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue7));
      java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprooe)(recoveredValue8)).spr_u2540_();
      java.math.BigInteger recoveredValue10 = recoveredValue9;
      int recoveredValue11 = ((java.math.BigInteger)(recoveredValue10)).intValue();
      this.spr_u201C_ = recoveredValue11;
      com.spire.presentation.packages.spra recoveredValue12 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(3));
      com.spire.presentation.packages.sprxue recoveredValue13 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue12));
      byte[] recoveredValue14 = ((com.spire.presentation.packages.sprxue)(recoveredValue13)).spr_u222D__u21C6_();
      this.spr_u2018_ = recoveredValue14;
      com.spire.presentation.packages.spra recoveredValue15 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(4));
      com.spire.presentation.packages.sprxue recoveredValue16 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue15));
      byte[] recoveredValue17 = ((com.spire.presentation.packages.sprxue)(recoveredValue16)).spr_u222D__u21C6_();
      this.spr_u203C_ = recoveredValue17;
      com.spire.presentation.packages.spra recoveredValue18 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(5));
      com.spire.presentation.packages.sprxue recoveredValue19 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue18));
      byte[] recoveredValue20 = ((com.spire.presentation.packages.sprxue)(recoveredValue19)).spr_u222D__u21C6_();
      this.spr_u201D_ = recoveredValue20;
      com.spire.presentation.packages.spra recoveredValue21 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(6));
      com.spire.presentation.packages.sprxue recoveredValue22 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue21));
      byte[] recoveredValue23 = ((com.spire.presentation.packages.sprxue)(recoveredValue22)).spr_u222D__u21C6_();
      this.spr_u2026_ = recoveredValue23;
      com.spire.presentation.packages.spra recoveredValue24 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(7));
      com.spire.presentation.packages.sprbne recoveredValue25 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue24));
      com.spire.presentation.packages.sprbne recoveredValue26 = recoveredValue25;
      int recoveredValue27 = ((com.spire.presentation.packages.sprbne)(recoveredValue26)).spr_u2339_();
      byte[][] recoveredValue28 = new byte[recoveredValue27][];
      this.spr_u00B6_ = recoveredValue28;
      int recoveredValue29 = 0;
      int recoveredValue30 = (int)(recoveredValue29);
      int recoveredValue31 = (int)(0);
      looprecoveredValue32: while (true) {
         int recoveredValue33 = ((com.spire.presentation.packages.sprbne)(recoveredValue26)).spr_u2339_();
         if (recoveredValue31 >= recoveredValue33) {
            return;
         } else {
            byte[][] recoveredValue34 = ((com.spire.presentation.packages.sprjab)(this)).spr_u00B6_;
            com.spire.presentation.packages.spra recoveredValue35 = ((com.spire.presentation.packages.sprbne)(recoveredValue26)).spr_u2026__u222B_((int)(recoveredValue30));
            com.spire.presentation.packages.sprxue recoveredValue36 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue35));
            byte[] recoveredValue37 = ((com.spire.presentation.packages.sprxue)(recoveredValue36)).spr_u222D__u21C6_();
            int recoveredValue38 = recoveredValue30 + (1);
            ((java.lang.Object[])(recoveredValue34))[recoveredValue30] = recoveredValue37;
            int recoveredValue39 = (int)(recoveredValue38);
            int recoveredValue40 = (int)(recoveredValue38);
            recoveredValue30 = recoveredValue39;
            recoveredValue31 = recoveredValue40;
            continue looprecoveredValue32;
         }
      }
   }
}
