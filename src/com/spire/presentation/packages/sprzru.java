package com.spire.presentation.packages;

public class sprzru extends sprvzs {
   private static final sprusca spr_u203C_;
   private sprrxs spr_u201D_;
   private sprvrx<sprgvx> spr_u2031_;

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "bldP";
      astring[1] = "bldDgm";
      astring[2] = "bldOleChart";
      astring[3] = "bldGraphic";
      spr_u203C_ = new sprusca(astring);
   }

   public sprzru() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      for (sprgvx sprgvx : this.spr_u2031_) {
         switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            case 0:

               sprgvx.<sprept>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 1:
               sprgvx.<sprovt>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 2:
               sprgvx.<sprykt>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 3:
               sprgvx.<sprwbt>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         }
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         while (i != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */()) {
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)) {
               break;
            }

            i = 0;
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     sprept sprept = null;

                     sprzru sprzru;
                     label73: {
                        try {
                           sprept = new sprept(sprlnga);
                        } catch (Exception exception3) {
                           sprzru = this;
                           exception3.printStackTrace();
                           break label73;
                        }

                        sprzru = this;
                     }

                     sprzru.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("bldP", sprept));
                     break;
                  case 1:
                     sprovt sprovt = null;

                     sprzru sprzrux;
                     label64: {
                        try {
                           sprovt = new sprovt(sprlnga);
                        } catch (Exception exception2) {
                           sprzrux = this;
                           exception2.printStackTrace();
                           break label64;
                        }

                        sprzrux = this;
                     }

                     sprzrux.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("bldDgm", sprovt));
                     break;
                  case 2:
                     sprykt sprykt = null;

                     sprzru sprzruxx;
                     label59: {
                        try {
                           sprykt = new sprykt(sprlnga);
                        } catch (Exception exception1) {
                           sprzruxx = this;
                           exception1.printStackTrace();
                           break label59;
                        }

                        sprzruxx = this;
                     }

                     sprzruxx.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("bldOleChart", sprykt));
                     break;
                  case 3:
                     sprwbt sprwbt = null;

                     sprzru sprzruxxx;
                     label54: {
                        try {
                           sprwbt = new sprwbt(sprlnga);
                        } catch (Exception exception) {
                           sprzruxxx = this;
                           exception.printStackTrace();
                           break label54;
                        }

                        sprzruxxx = this;
                     }

                     sprzruxxx.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("bldGraphic", sprwbt));
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public sprrxs spr_u2528__u2578_/* $VF was: spr┨╸ */() {
      return this.spr_u201D_;
   }

   public sprzru(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public void spr_u2158__u2578_/* $VF was: spr⅘╸ */(sprgvx sprgvx) {
      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = new sprvrx<>();
   }

   public sprgvx[] spr_u2587__u254B_/* $VF was: spr▇╋ */() {
      sprvrx sprvrx = this.spr_u2031_;
      sprgvx[] asprgvx = new sprgvx[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprgvx[])sprvrx.toArray(asprgvx);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprnou(this);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprgvx spr_u25A9__u2578_(com.spire.presentation.packages.sprzru arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u00AE__u2578_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprgvx spr_u00AE__u2578_(java.lang.String arg0) {
      com.spire.presentation.packages.sprusca recoveredValue0 = com.spire.presentation.packages.sprzru.spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprusca)(recoveredValue0)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue1) {
         case 0: {
         java.lang.String recoveredValue2 = "bldP";
         java.lang.String recoveredValue3 = (java.lang.String)(recoveredValue2);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               java.lang.String recoveredValue5 = (java.lang.String)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               com.spire.presentation.packages.sprept recoveredValue7 = new com.spire.presentation.packages.sprept();
               com.spire.presentation.packages.sprgvx recoveredValue8 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue3), (com.spire.presentation.packages.sprvzs)(recoveredValue7));
               com.spire.presentation.packages.sprgvx recoveredValue9 = recoveredValue8;
               com.spire.presentation.packages.sprvrx recoveredValue10 = ((com.spire.presentation.packages.sprzru)(this)).spr_u2031_;
               ((com.spire.presentation.packages.sprvrx)(recoveredValue10)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue9));
               return (com.spire.presentation.packages.sprgvx)(recoveredValue9);
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue11 = "bldDgm";
         com.spire.presentation.packages.sprovt recoveredValue13 = new com.spire.presentation.packages.sprovt();
         com.spire.presentation.packages.sprgvx recoveredValue14 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue11), (com.spire.presentation.packages.sprvzs)(recoveredValue13));
         com.spire.presentation.packages.sprgvx recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprvrx recoveredValue16 = ((com.spire.presentation.packages.sprzru)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue16)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue15));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue15);
         }
         case 2: {
         java.lang.String recoveredValue17 = "bldOleChart";
         com.spire.presentation.packages.sprykt recoveredValue19 = new com.spire.presentation.packages.sprykt();
         com.spire.presentation.packages.sprgvx recoveredValue20 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue17), (com.spire.presentation.packages.sprvzs)(recoveredValue19));
         com.spire.presentation.packages.sprgvx recoveredValue21 = recoveredValue20;
         com.spire.presentation.packages.sprvrx recoveredValue22 = ((com.spire.presentation.packages.sprzru)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue22)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue21));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue21);
         }
         case 3: {
         java.lang.String recoveredValue23 = "bldGraphic";
         com.spire.presentation.packages.sprwbt recoveredValue25 = new com.spire.presentation.packages.sprwbt();
         com.spire.presentation.packages.sprgvx recoveredValue26 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue23), (com.spire.presentation.packages.sprvzs)(recoveredValue25));
         com.spire.presentation.packages.sprgvx recoveredValue27 = recoveredValue26;
         com.spire.presentation.packages.sprvrx recoveredValue28 = ((com.spire.presentation.packages.sprzru)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue28)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue27));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue27);
         }
         default: {
         java.lang.String[] recoveredValue30;
         java.lang.String recoveredValue31;
         java.lang.String recoveredValue32;
         java.lang.String recoveredValue33;
         com.spire.presentation.packages.sprcqq recoveredValue34 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue30 = new java.lang.String[2];
            recoveredValue31 = "{ C<KrI>I?I<Xh\f";
            recoveredValue32 = com.spire.presentation.packages.sprkop.spr_u2156__u201C_((java.lang.String)(recoveredValue31));
            ((java.lang.Object[])(recoveredValue30))[0] = recoveredValue32;
            ((java.lang.Object[])(recoveredValue30))[1] = arg0;
            recoveredValue33 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue30));
            yield (java.lang.String)(recoveredValue33);
         } }));
         throw recoveredValue34;
         }
      }
   }
}
