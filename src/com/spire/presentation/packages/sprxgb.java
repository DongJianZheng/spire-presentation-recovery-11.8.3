package com.spire.presentation.packages;

public class sprxgb extends sprkra {
   private int spr_u00A9_;
   private byte[][] spr_u2019_;
   private byte[] spr_u00B6_;
   private byte[] spr_u201C_;
   private int spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private sprtzd spr_u2031_;

   public sprtzd spr_u203C__u201C_/* $VF was: spr‼“ */() {
      return this.spr_u2031_;
   }

   public sprxta[] spr_u2542__u2046_/* $VF was: spr╂⁆ */() {
      sprxta[] asprxta1 = new sprxta[this.spr_u2019_.length];
      boolean flag = true;
      sprxta[] asprxta = asprxta1;
      sprmpa sprmpa = this.spr_u2580__u2020_/* $VF was: spr▀† */();

      int i;
      for (int j = i = 0; j < this.spr_u2019_.length; j = i) {
         int k = i;
         sprxta sprxta = new sprxta(sprmpa, this.spr_u2019_[i]);
         i++;
         asprxta[k] = sprxta;
      }

      return asprxta;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrexx;
      sprlre sprlrex = sprlrexx = new sprlre();
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2018_));
      sprlrexx.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u00A9_));
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u203C_));
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u201C_));
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u2026_));
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u201D_));
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u2020_));
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u00B6_));
      sprlre sprlrexx__local49_14 = new sprlre();

      int i;
      for (int j = i = 0; j < this.spr_u2019_.length; j = i) {
         sprlrexx__local49_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u2019_[i++]));
      }

      sprlrexx__local49_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprpse(sprlrexx__local49_14));
      return new sprpse(sprlrexx__local49_14);
   }

   public sprxta spr_u2242__u2042_/* $VF was: spr≂⁂ */() {
      return new sprxta(this.spr_u2580__u2020_/* $VF was: spr▀† */(), this.spr_u201C_);
   }

   public sprjta spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return new sprjta(this.spr_u00B6_);
   }

   

   public sprmpa spr_u2580__u2020_/* $VF was: spr▀† */() {
      return new sprmpa(this.spr_u203C_);
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u00A9_;
   }

   public sprkqa spr_u2534__u2046_/* $VF was: spr┴⁆ */() {
      return new sprkqa(this.spr_u201D_);
   }

   public sprkqa spr_u2326__u2046_/* $VF was: spr⌦⁆ */() {
      return new sprkqa(this.spr_u2020_);
   }

   public sprjta spr_u322F__u20E0__u2046_/* $VF was: spr㈯⃠⁆ */() {
      return new sprjta(this.spr_u2026_);
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2018_;
   }

   public static com.spire.presentation.packages.sprxgb spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxgb);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxgb)(null);
         } else {
            com.spire.presentation.packages.sprxgb recoveredValue3 = new com.spire.presentation.packages.sprxgb((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxgb)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxgb recoveredValue4 = (com.spire.presentation.packages.sprxgb)(arg0);
         return (com.spire.presentation.packages.sprxgb)(recoveredValue4);
      }
   }


   public sprxgb(com.spire.presentation.packages.sprtzd arg0, int arg1, int arg2, com.spire.presentation.packages.sprmpa arg3, com.spire.presentation.packages.sprxta arg4, com.spire.presentation.packages.sprjta arg5, com.spire.presentation.packages.sprkqa arg6, com.spire.presentation.packages.sprkqa arg7, com.spire.presentation.packages.sprjta arg8, com.spire.presentation.packages.sprxta[] arg9) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u2018_ = arg1;
      this.spr_u00A9_ = arg2;
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprmpa)(arg3)).spr_u2018_();
      this.spr_u203C_ = recoveredValue0;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprxta)(arg4)).spr_u2018_();
      this.spr_u201C_ = recoveredValue1;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprjta)(arg5)).spr_u2018_();
      this.spr_u2026_ = recoveredValue2;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprkqa)(arg6)).spr_u2018_();
      this.spr_u201D_ = recoveredValue3;
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sprkqa)(arg7)).spr_u2018_();
      this.spr_u2020_ = recoveredValue4;
      byte[] recoveredValue5 = ((com.spire.presentation.packages.sprjta)(arg8)).spr_u2018_();
      this.spr_u00B6_ = recoveredValue5;
      int recoveredValue6 = arg9.length;
      byte[][] recoveredValue7 = new byte[recoveredValue6][];
      this.spr_u2019_ = recoveredValue7;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = arg9.length;
         if (recoveredValue10 == recoveredValue12) {
            return;
         } else {
            byte[][] recoveredValue13 = ((com.spire.presentation.packages.sprxgb)(this)).spr_u2019_;
            com.spire.presentation.packages.sprxta recoveredValue14 = arg9[recoveredValue9];
            byte[] recoveredValue15 = ((com.spire.presentation.packages.sprxta)(recoveredValue14)).spr_u2018_();
            int recoveredValue16 = recoveredValue9 + (1);
            ((java.lang.Object[])(recoveredValue13))[recoveredValue9] = recoveredValue15;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(recoveredValue16);
            recoveredValue9 = recoveredValue17;
            recoveredValue10 = recoveredValue18;
            continue looprecoveredValue11;
         }
      }
   }

   private sprxgb(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue1 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprooe recoveredValue3 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue2));
      java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprooe)(recoveredValue3)).spr_u2540_();
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.math.BigInteger)(recoveredValue5)).intValue();
      this.spr_u2018_ = recoveredValue6;
      com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprooe recoveredValue8 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue7));
      java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprooe)(recoveredValue8)).spr_u2540_();
      java.math.BigInteger recoveredValue10 = recoveredValue9;
      int recoveredValue11 = ((java.math.BigInteger)(recoveredValue10)).intValue();
      this.spr_u00A9_ = recoveredValue11;
      com.spire.presentation.packages.spra recoveredValue12 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(3));
      com.spire.presentation.packages.sprxue recoveredValue13 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue12));
      byte[] recoveredValue14 = ((com.spire.presentation.packages.sprxue)(recoveredValue13)).spr_u222D__u21C6_();
      this.spr_u203C_ = recoveredValue14;
      com.spire.presentation.packages.spra recoveredValue15 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(4));
      com.spire.presentation.packages.sprxue recoveredValue16 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue15));
      byte[] recoveredValue17 = ((com.spire.presentation.packages.sprxue)(recoveredValue16)).spr_u222D__u21C6_();
      this.spr_u201C_ = recoveredValue17;
      com.spire.presentation.packages.spra recoveredValue18 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(5));
      com.spire.presentation.packages.sprxue recoveredValue19 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue18));
      byte[] recoveredValue20 = ((com.spire.presentation.packages.sprxue)(recoveredValue19)).spr_u222D__u21C6_();
      this.spr_u2026_ = recoveredValue20;
      com.spire.presentation.packages.spra recoveredValue21 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(6));
      com.spire.presentation.packages.sprxue recoveredValue22 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue21));
      byte[] recoveredValue23 = ((com.spire.presentation.packages.sprxue)(recoveredValue22)).spr_u222D__u21C6_();
      this.spr_u201D_ = recoveredValue23;
      com.spire.presentation.packages.spra recoveredValue24 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(7));
      com.spire.presentation.packages.sprxue recoveredValue25 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue24));
      byte[] recoveredValue26 = ((com.spire.presentation.packages.sprxue)(recoveredValue25)).spr_u222D__u21C6_();
      this.spr_u2020_ = recoveredValue26;
      com.spire.presentation.packages.spra recoveredValue27 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(8));
      com.spire.presentation.packages.sprxue recoveredValue28 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue27));
      byte[] recoveredValue29 = ((com.spire.presentation.packages.sprxue)(recoveredValue28)).spr_u222D__u21C6_();
      this.spr_u00B6_ = recoveredValue29;
      com.spire.presentation.packages.spra recoveredValue30 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(9));
      com.spire.presentation.packages.sprbne recoveredValue31 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue30));
      com.spire.presentation.packages.sprbne recoveredValue32 = recoveredValue31;
      int recoveredValue33 = ((com.spire.presentation.packages.sprbne)(recoveredValue32)).spr_u2339_();
      byte[][] recoveredValue34 = new byte[recoveredValue33][];
      this.spr_u2019_ = recoveredValue34;
      int recoveredValue35 = 0;
      int recoveredValue36 = (int)(recoveredValue35);
      int recoveredValue37 = (int)(0);
      looprecoveredValue38: while (true) {
         int recoveredValue39 = ((com.spire.presentation.packages.sprbne)(recoveredValue32)).spr_u2339_();
         if (recoveredValue37 >= recoveredValue39) {
            return;
         } else {
            byte[][] recoveredValue40 = ((com.spire.presentation.packages.sprxgb)(this)).spr_u2019_;
            com.spire.presentation.packages.spra recoveredValue41 = ((com.spire.presentation.packages.sprbne)(recoveredValue32)).spr_u2026__u222B_((int)(recoveredValue36));
            com.spire.presentation.packages.sprxue recoveredValue42 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue41));
            byte[] recoveredValue43 = ((com.spire.presentation.packages.sprxue)(recoveredValue42)).spr_u222D__u21C6_();
            int recoveredValue44 = recoveredValue36 + (1);
            ((java.lang.Object[])(recoveredValue40))[recoveredValue36] = recoveredValue43;
            int recoveredValue45 = (int)(recoveredValue44);
            int recoveredValue46 = (int)(recoveredValue44);
            recoveredValue36 = recoveredValue45;
            recoveredValue37 = recoveredValue46;
            continue looprecoveredValue38;
         }
      }
   }
}
