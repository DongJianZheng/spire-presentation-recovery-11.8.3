package com.spire.presentation.packages;

public class sprife extends sprkra {
   private sprmee spr_u201D_;
   private spryee spr_u2031_;

   public String[] spr_u257B__u21AE_/* $VF was: spr╻↮ */() {
      if (this.spr_u2031_ == null) {
         String[] astring1 = new String[0];
         boolean flag = true;
         return astring1;
      }

      sprmee[] asprmee;
      String[] astring2 = new String[(asprmee = this.spr_u2031_.spr_u2542__u2019_/* $VF was: spr╂’ */()).length];
      boolean flag1 = true;
      String[] astring = astring2;

      int i;
      for (int j = i = 0; j < asprmee.length; j = ++i) {
         spra spra;
         if ((spra = asprmee[i].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()) instanceof sprx) {
            astring[i] = ((sprx)spra).spr_u2327_/* $VF was: spr⌧ */();
         } else {
            astring[i] = spra.toString();
         }
      }

      return astring;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u2031_));
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 1, this.spr_u201D_));
      return new sprpse(sprlre);
   }

   

   

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer(
         new StringBuilder()
            .insert(0, sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("z=Y9\u000e|"))
            .append(this.spr_u2557__u21AE_/* $VF was: spr╗↮ */())
            .append(sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("ThT\u0004\u00011\u001c\u007fT"))
            .toString()
      );
      StringBuffer stringbuffer1;
      if (this.spr_u2031_ != null && this.spr_u2031_.spr_u2542__u2019_/* $VF was: spr╂’ */().length != 0) {
         String[] astring = this.spr_u257B__u21AE_/* $VF was: spr╻↮ */();
         stringbuffer.append('[').append(astring[0]);
         int i = 1;

         for (int j = i; j < astring.length; j = i) {
            stringbuffer.append(sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("iT")).append(astring[i++]);
         }

         stringbuffer1 = stringbuffer;
         stringbuffer.append(']');
      } else {
         stringbuffer1 = stringbuffer;
         stringbuffer.append(sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u001b\u001d"));
      }

      return stringbuffer1.toString();
   }

   public spryee spr_u224C__u21AE_/* $VF was: spr≌↮ */() {
      return this.spr_u2031_;
   }

   

   public sprmee spr_u2542__u21AE_/* $VF was: spr╂↮ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprife spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprife);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprife)(null);
         } else {
            com.spire.presentation.packages.sprife recoveredValue3 = new com.spire.presentation.packages.sprife((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprife)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprife recoveredValue4 = (com.spire.presentation.packages.sprife)(arg0);
         return (com.spire.presentation.packages.sprife)(recoveredValue4);
      }
   }

   public String spr_u2557__u21AE_/* $VF was: spr╗↮ */() {
      return ((sprx)this.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */();
   }


   public sprife(java.lang.String arg0) {
      java.lang.String recoveredValue6;
      com.spire.presentation.packages.sprmee recoveredValue7 = new com.spire.presentation.packages.sprmee((switch (0) { default -> {
         joinrecoveredValue1: {
if (arg0 != null) {
         recoveredValue6 = (java.lang.String)(arg0);
         break joinrecoveredValue1;
      } else {
         java.lang.String recoveredValue4 = "";
         recoveredValue6 = (java.lang.String)(recoveredValue4);
         break joinrecoveredValue1;
      }
      }
         yield (int)(6);
      } }), (java.lang.String)(recoveredValue6));
      this((com.spire.presentation.packages.sprmee)(recoveredValue7));
      return;
   }

   public sprife(com.spire.presentation.packages.sprmee arg0) {
      this((com.spire.presentation.packages.spryee)(null), (com.spire.presentation.packages.sprmee)(arg0));
      return;
   }

   public sprife(com.spire.presentation.packages.spryee arg0, com.spire.presentation.packages.sprmee arg1) {
      super();
      if (arg1 == null) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdin.spr_u2156__u201C_((java.lang.String)(("@4Q|F3X9\u00142U1Q|y\tg\b\u0014>Q|Z3Z|Q1D(M|U2P|y\tg\b\u0014)G9\u0014(\\9\u0014\tf\u0015\u00143D(]3Z|[:\u0014\u001bQ2Q.U0z=Y9"))))));
         throw recoveredValue3;
      } else {
         int recoveredValue4 = ((com.spire.presentation.packages.sprmee)(arg1)).spr_u2502__uFEFF__u2014_();
         if (recoveredValue4 != 6) {
            java.lang.IllegalArgumentException recoveredValue8 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdin.spr_u2156__u201C_((java.lang.String)(("@4Q|F3X9\u00142U1Q|y\tg\b\u0014>Q|Z3Z|Q1D(M|U2P|y\tg\b\u0014)G9\u0014(\\9\u0014\tf\u0015\u00143D(]3Z|[:\u0014\u001bQ2Q.U0z=Y9"))))));
            throw recoveredValue8;
         } else {
            com.spire.presentation.packages.spra recoveredValue9 = ((com.spire.presentation.packages.sprmee)(arg1)).spr_u232D__uFEFF__u2014_();
            com.spire.presentation.packages.sprx recoveredValue10 = (com.spire.presentation.packages.sprx)((java.lang.Object)(recoveredValue9));
            java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprx)(recoveredValue10)).spr_u2327_();
            java.lang.String recoveredValue12 = "";
            boolean recoveredValue13 = ((java.lang.String)(recoveredValue11)).equals((java.lang.Object)(recoveredValue12));
            if (!((recoveredValue13 ? 1 : 0) == 0)) {
               java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdin.spr_u2156__u201C_((java.lang.String)(("@4Q|F3X9\u00142U1Q|y\tg\b\u0014>Q|Z3Z|Q1D(M|U2P|y\tg\b\u0014)G9\u0014(\\9\u0014\tf\u0015\u00143D(]3Z|[:\u0014\u001bQ2Q.U0z=Y9"))))));
               throw recoveredValue17;
            }
            this.spr_u2031_ = arg0;
            this.spr_u201D_ = arg1;
            return;
         }
      }
   }

   private sprife(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhno.spr_u2156__u201C_((java.lang.String)(("6$\u0010e\u0007 \u00050\u0011+\u0017 T6\u001d?\u0011\u007fT"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhno.spr_u2156__u201C_((java.lang.String)(("6$\u0010e\u0007 \u00050\u0011+\u0017 T6\u001d?\u0011\u007fT"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         int recoveredValue22 = 0;
         int recoveredValue23 = (int)(recoveredValue22);
         int recoveredValue24 = (int)(0);
         looprecoveredValue25: while (true) {
            int recoveredValue26 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
            if (recoveredValue24 == recoveredValue26) {
               return;
            } else {
               com.spire.presentation.packages.spra recoveredValue27 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue23));
               com.spire.presentation.packages.spryte recoveredValue28 = com.spire.presentation.packages.spryte.spr_u2531__u201C_((java.lang.Object)(recoveredValue27));
               com.spire.presentation.packages.spryte recoveredValue29 = recoveredValue28;
               int recoveredValue30 = ((com.spire.presentation.packages.spryte)(recoveredValue28)).spr_u2502__uFEFF__u2014_();
               switch ((int)(recoveredValue30)) {
                  case 0: {
                  com.spire.presentation.packages.sprife recoveredValue31 = (com.spire.presentation.packages.sprife)(this);
                  looprecoveredValue32: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprife recoveredValue33 = (com.spire.presentation.packages.sprife)(recoveredValue31);
                        recoveredValue31 = recoveredValue33;
                        continue looprecoveredValue32;
                     } else {
                        com.spire.presentation.packages.spryee recoveredValue34 = com.spire.presentation.packages.spryee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue29), (boolean)(((0 & 1) != 0)));
                        ((com.spire.presentation.packages.sprife)(recoveredValue31)).spr_u2031_ = recoveredValue34;
                        int recoveredValue35 = recoveredValue23 + (1);
                        int recoveredValue36 = (int)(recoveredValue35);
                        int recoveredValue37 = (int)(recoveredValue35);
                        recoveredValue23 = recoveredValue36;
                        recoveredValue24 = recoveredValue37;
                        continue looprecoveredValue25;
                     }
                  }
                  }
                  case 1: {
                  com.spire.presentation.packages.sprmee recoveredValue38 = com.spire.presentation.packages.sprmee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue29), (boolean)(((1 & 1) != 0)));
                  this.spr_u201D_ = recoveredValue38;
                  int recoveredValue39 = recoveredValue23 + (1);
                  int recoveredValue40 = (int)(recoveredValue39);
                  int recoveredValue41 = (int)(recoveredValue39);
                  recoveredValue23 = recoveredValue40;
                  recoveredValue24 = recoveredValue41;
                  continue looprecoveredValue25;
                  }
                  default: {
                  java.lang.IllegalArgumentException recoveredValue45 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdin.spr_u2156__u201C_((java.lang.String)(("\tZ7Z3C2\u0014(U;\u00145Z|f3X9g%Z(U$"))))));
                  throw recoveredValue45;
                  }
               }
            }
         }
      }
   }
}
