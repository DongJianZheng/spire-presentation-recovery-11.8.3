package com.spire.presentation.packages;

public class sprvwt extends sprvzs {
   private sprrxs spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprgvx spr_u2031_;

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "boolVal";
      astring[1] = "intVal";
      astring[2] = "fltVal";
      astring[3] = "strVal";
      astring[4] = "clrVal";
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprput(this);
   }

   public sprgvx spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public sprvwt(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public void spr_u25A0__u2551_/* $VF was: spr■║ */(sprgvx sprgvx) {
      this.spr_u2031_ = sprgvx;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label77:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label77;
               }

               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("boolVal", new sprlqt(sprlnga));
                     j = i;
                     break;
                  case 1:
                     try {
                        this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("intVal", new spramt(sprlnga));
                     } catch (Exception exception2) {
                        j = i;
                        exception2.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  case 2:
                     try {
                        this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("fltVal", new sprhtt(sprlnga));
                     } catch (Exception exception1) {
                        j = i;
                        exception1.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  case 3:
                     try {
                        this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("strVal", new sprstt(sprlnga));
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  case 4:
                     try {
                        this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("clrVal", new sprhpw(sprlnga));
                     } catch (Exception exception3) {
                        j = i;
                        exception3.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public sprvwt() {
   }

   public sprrxs spr_u2503__u2551_/* $VF was: spr┃║ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga sprnmgax;
      label27: {
         sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
         if (this.spr_u2031_ != null) {
            switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 0:

                  this.spr_u2031_.<sprlqt>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label27;
               case 1:
                  this.spr_u2031_.<spramt>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label27;
               case 2:
                  this.spr_u2031_.<sprhtt>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label27;
               case 3:
                  this.spr_u2031_.<sprstt>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label27;
               case 4:
                  this.spr_u2031_.<sprhpw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label27;
            }
         }

         sprnmgax = sprnmga;
      }

      sprnmgax.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprgvx spr_u21A1__u2551_(com.spire.presentation.packages.sprvwt arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u322E__u20DE__u2551_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprgvx spr_u322E__u20DE__u2551_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sprvwt)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprdal.spr_u2156__u201C_((java.lang.String)(("\t\u00183\f:Y>\u0015-\u001c>\u001d&Y6\n\u007f\u00101\u0010+\u0010>\u00156\u0003:\u001dq"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sprvwt.spr_u201D_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue6) {
         case 0: {
         com.spire.presentation.packages.sprvwt recoveredValue7 = (com.spire.presentation.packages.sprvwt)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprvwt recoveredValue9 = (com.spire.presentation.packages.sprvwt)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue10 = "boolVal";
               com.spire.presentation.packages.sprlqt recoveredValue12 = new com.spire.presentation.packages.sprlqt();
               com.spire.presentation.packages.sprgvx recoveredValue13 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue10), (com.spire.presentation.packages.sprvzs)(recoveredValue12));
               ((com.spire.presentation.packages.sprvwt)(recoveredValue7)).spr_u2031_ = recoveredValue13;
               com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sprvwt)(recoveredValue7)).spr_u2031_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue14);
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue15 = "intVal";
         com.spire.presentation.packages.spramt recoveredValue17 = new com.spire.presentation.packages.spramt();
         com.spire.presentation.packages.sprgvx recoveredValue18 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprvzs)(recoveredValue17));
         ((com.spire.presentation.packages.sprvwt)(this)).spr_u2031_ = recoveredValue18;
         com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sprvwt)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue19);
         }
         case 2: {
         java.lang.String recoveredValue20 = "fltVal";
         com.spire.presentation.packages.sprhtt recoveredValue22 = new com.spire.presentation.packages.sprhtt();
         com.spire.presentation.packages.sprgvx recoveredValue23 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue20), (com.spire.presentation.packages.sprvzs)(recoveredValue22));
         ((com.spire.presentation.packages.sprvwt)(this)).spr_u2031_ = recoveredValue23;
         com.spire.presentation.packages.sprgvx recoveredValue24 = ((com.spire.presentation.packages.sprvwt)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue24);
         }
         case 3: {
         java.lang.String recoveredValue25 = "strVal";
         com.spire.presentation.packages.sprstt recoveredValue27 = new com.spire.presentation.packages.sprstt();
         com.spire.presentation.packages.sprgvx recoveredValue28 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue25), (com.spire.presentation.packages.sprvzs)(recoveredValue27));
         ((com.spire.presentation.packages.sprvwt)(this)).spr_u2031_ = recoveredValue28;
         com.spire.presentation.packages.sprgvx recoveredValue29 = ((com.spire.presentation.packages.sprvwt)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue29);
         }
         case 4: {
         java.lang.String recoveredValue30 = "clrVal";
         com.spire.presentation.packages.sprhpw recoveredValue32 = new com.spire.presentation.packages.sprhpw();
         com.spire.presentation.packages.sprgvx recoveredValue33 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue30), (com.spire.presentation.packages.sprvzs)(recoveredValue32));
         ((com.spire.presentation.packages.sprvwt)(this)).spr_u2031_ = recoveredValue33;
         com.spire.presentation.packages.sprgvx recoveredValue34 = ((com.spire.presentation.packages.sprvwt)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue34);
         }
         default: {
         java.lang.String[] recoveredValue36;
         java.lang.String recoveredValue37;
         java.lang.String recoveredValue38;
         java.lang.String recoveredValue39;
         com.spire.presentation.packages.sprcqq recoveredValue40 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue36 = new java.lang.String[2];
            recoveredValue37 = "BDzXr\u0016pZp[pXa\f5";
            recoveredValue38 = com.spire.presentation.packages.sproxz.spr_u2156__u201C_((java.lang.String)(recoveredValue37));
            ((java.lang.Object[])(recoveredValue36))[0] = recoveredValue38;
            ((java.lang.Object[])(recoveredValue36))[1] = arg0;
            recoveredValue39 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue36));
            yield (java.lang.String)(recoveredValue39);
         } }));
         throw recoveredValue40;
         }
      }
   }
}
