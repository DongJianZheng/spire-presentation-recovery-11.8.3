package com.spire.presentation.packages;

public class sprgzl extends sprqqe {
   private spraem spr_u201D_;
   private sprigm spr_u2031_;

   public String[] spr_u257B__u21AE_/* $VF was: spr╻↮ */() {
      if (this.spr_u201D_ == null) {
         String[] astring1 = new String[0];
         boolean flag = true;
         return astring1;
      }

      sprigm[] asprigm;
      String[] astring2 = new String[(asprigm = this.spr_u201D_.spr_u2542__u2019_/* $VF was: spr╂’ */()).length];
      boolean flag1 = true;
      String[] astring = astring2;

      int i;
      for (int j = i = 0; j < asprigm.length; j = ++i) {
         sprco sprco;
         if ((sprco = asprigm[i].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()) instanceof sprml) {
            astring[i] = ((sprml)sprco).spr_u2327_/* $VF was: spr⌧ */();
         } else {
            astring[i] = sprco.toString();
         }
      }

      return astring;
   }

   public static com.spire.presentation.packages.sprgzl spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprgzl);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprgzl)(null);
         } else {
            com.spire.presentation.packages.sprgzl recoveredValue3 = new com.spire.presentation.packages.sprgzl((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprgzl)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprgzl recoveredValue4 = (com.spire.presentation.packages.sprgzl)(arg0);
         return (com.spire.presentation.packages.sprgzl)(recoveredValue4);
      }
   }

   public String spr_u2557__u21AE_/* $VF was: spr╗↮ */() {
      return ((sprml)this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */();
   }

   public spraem spr_u224C__u21AE_/* $VF was: spr≌↮ */() {
      return this.spr_u201D_;
   }

   

   

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer(
         new StringBuilder()
            .insert(0, sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZAyE.\u0000"))
            .append(this.spr_u2557__u21AE_/* $VF was: spr╗↮ */())
            .append(sprulg.spr_u2156__u201C_/* $VF was: spr⅖“ */("EoE\u0003\u00106\rxE"))
            .toString()
      );
      StringBuffer stringbuffer1;
      if (this.spr_u201D_ != null && this.spr_u201D_.spr_u2542__u2019_/* $VF was: spr╂’ */().length != 0) {
         String[] astring = this.spr_u257B__u21AE_/* $VF was: spr╻↮ */();
         stringbuffer.append('[').append(astring[0]);
         int i = 1;

         for (int j = i; j < astring.length; j = i) {
            stringbuffer.append(sprulg.spr_u2156__u201C_/* $VF was: spr⅖“ */("nE")).append(astring[i++]);
         }

         stringbuffer1 = stringbuffer;
         stringbuffer.append(']');
      } else {
         stringbuffer1 = stringbuffer;
         stringbuffer.append(sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("n;a"));
      }

      return stringbuffer1.toString();
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, this.spr_u201D_));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 1, this.spr_u2031_));
      return new sprcen(sprrvm);
   }

   public sprigm spr_u2542__u21AE_/* $VF was: spr╂↮ */() {
      return this.spr_u2031_;
   }


   private sprgzl(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprulg.spr_u2156__u201C_((java.lang.String)(("'#\u0001b\u0016'\u00147\u0000,\u0006'E1\f8\u0000xE"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprulg.spr_u2156__u201C_((java.lang.String)(("'#\u0001b\u0016'\u00147\u0000,\u0006'E1\f8\u0000xE"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         int recoveredValue22 = 0;
         int recoveredValue23 = (int)(recoveredValue22);
         int recoveredValue24 = (int)(0);
         looprecoveredValue25: while (true) {
            int recoveredValue26 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
            if (recoveredValue24 == recoveredValue26) {
               return;
            } else {
               com.spire.presentation.packages.sprco recoveredValue27 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue23));
               com.spire.presentation.packages.sprnvm recoveredValue28 = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue27));
               com.spire.presentation.packages.sprnvm recoveredValue29 = recoveredValue28;
               int recoveredValue30 = ((com.spire.presentation.packages.sprnvm)(recoveredValue28)).spr_u2502__uFEFF__u2014_();
               switch ((int)(recoveredValue30)) {
                  case 0: {
                  com.spire.presentation.packages.sprgzl recoveredValue31 = (com.spire.presentation.packages.sprgzl)(this);
                  looprecoveredValue32: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprgzl recoveredValue33 = (com.spire.presentation.packages.sprgzl)(recoveredValue31);
                        recoveredValue31 = recoveredValue33;
                        continue looprecoveredValue32;
                     } else {
                        com.spire.presentation.packages.spraem recoveredValue34 = com.spire.presentation.packages.spraem.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue29), (boolean)(((0 & 1) != 0)));
                        ((com.spire.presentation.packages.sprgzl)(recoveredValue31)).spr_u201D_ = recoveredValue34;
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
                  com.spire.presentation.packages.sprigm recoveredValue38 = com.spire.presentation.packages.sprigm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue29), (boolean)(((1 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue38;
                  int recoveredValue39 = recoveredValue23 + (1);
                  int recoveredValue40 = (int)(recoveredValue39);
                  int recoveredValue41 = (int)(recoveredValue39);
                  recoveredValue23 = recoveredValue40;
                  recoveredValue24 = recoveredValue41;
                  continue looprecoveredValue25;
                  }
                  default: {
                  java.lang.IllegalArgumentException recoveredValue45 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprazo.spr_u2156__u201C_((java.lang.String)(("uzKzOcN4TuG4Iz\u0000FOxEGYzTuX"))))));
                  throw recoveredValue45;
                  }
               }
            }
         }
      }
   }

   public sprgzl(com.spire.presentation.packages.spraem arg0, com.spire.presentation.packages.sprigm arg1) {
      super();
      if (arg1 == null) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprulg.spr_u2156__u201C_((java.lang.String)(("6\r'E0\n.\u0000b\u000b#\b'E\u000f0\u00111b\u0007'E,\n,E'\b2\u0011;E#\u000b&E\u000f0\u00111b\u00101\u0000b\u0011*\u0000b0\u0010,b\n2\u0011+\n,E-\u0003b\"'\u000b'\u0017#\t\f\u0004/\u0000"))))));
         throw recoveredValue3;
      } else {
         int recoveredValue4 = ((com.spire.presentation.packages.sprigm)(arg1)).spr_u2502__uFEFF__u2014_();
         if (recoveredValue4 != 6) {
            java.lang.IllegalArgumentException recoveredValue8 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprulg.spr_u2156__u201C_((java.lang.String)(("6\r'E0\n.\u0000b\u000b#\b'E\u000f0\u00111b\u0007'E,\n,E'\b2\u0011;E#\u000b&E\u000f0\u00111b\u00101\u0000b\u0011*\u0000b0\u0010,b\n2\u0011+\n,E-\u0003b\"'\u000b'\u0017#\t\f\u0004/\u0000"))))));
            throw recoveredValue8;
         } else {
            com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprigm)(arg1)).spr_u232D__uFEFF__u2014_();
            com.spire.presentation.packages.sprml recoveredValue10 = (com.spire.presentation.packages.sprml)((java.lang.Object)(recoveredValue9));
            java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprml)(recoveredValue10)).spr_u2327_();
            java.lang.String recoveredValue12 = "";
            boolean recoveredValue13 = ((java.lang.String)(recoveredValue11)).equals((java.lang.Object)(recoveredValue12));
            if (!((recoveredValue13 ? 1 : 0) == 0)) {
               java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprulg.spr_u2156__u201C_((java.lang.String)(("6\r'E0\n.\u0000b\u000b#\b'E\u000f0\u00111b\u0007'E,\n,E'\b2\u0011;E#\u000b&E\u000f0\u00111b\u00101\u0000b\u0011*\u0000b0\u0010,b\n2\u0011+\n,E-\u0003b\"'\u000b'\u0017#\t\f\u0004/\u0000"))))));
               throw recoveredValue17;
            }
            this.spr_u201D_ = arg0;
            this.spr_u2031_ = arg1;
            return;
         }
      }
   }

   public sprgzl(com.spire.presentation.packages.sprigm arg0) {
      this((com.spire.presentation.packages.spraem)(null), (com.spire.presentation.packages.sprigm)(arg0));
      return;
   }

   public sprgzl(java.lang.String arg0) {
      java.lang.String recoveredValue6;
      com.spire.presentation.packages.sprigm recoveredValue7 = new com.spire.presentation.packages.sprigm((switch (0) { default -> {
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
      this((com.spire.presentation.packages.sprigm)(recoveredValue7));
      return;
   }
}
