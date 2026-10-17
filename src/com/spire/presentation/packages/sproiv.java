package com.spire.presentation.packages;

public class sproiv extends sprvzs {
   private long spr_u2026_;
   private sprgvx spr_u203C_;
   private sprrxs spr_u201D_;
   private static final sprusca spr_u2031_;

   static {
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = "scrgbClr";
      astring[1] = "srgbClr";
      astring[2] = "hslClr";
      astring[3] = "sysClr";
      astring[4] = "schemeClr";
      astring[5] = "prstClr";
      astring[6] = "idx";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label56:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label56;
               }

               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u203C_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("scrgbClr", new sprfpv(sprlnga));
                     j = i;
                     break;
                  case 1:
                     this.spr_u203C_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("srgbClr", new sprbjv(sprlnga));
                     j = i;
                     break;
                  case 2:
                     this.spr_u203C_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("hslClr", new sprlmw(sprlnga));
                     j = i;
                     break;
                  case 3:
                     this.spr_u203C_ = sprgvx.spr_u2476__u2585_/* $VF was: spr⑶▅ */("sysClr", new sprtov(sprlnga));
                     j = i;
                     break;
                  case 4:
                     this.spr_u203C_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("schemeClr", new spregv(sprlnga));
                     j = i;
                     break;
                  case 5:
                     this.spr_u203C_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("prstClr", new sprvwv(sprlnga));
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

   public void spr_u2551__u257A_/* $VF was: spr║╺ */(sprgvx sprgvx) {
      this.spr_u203C_ = sprgvx;
   }

   public sproiv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga sprnmgax;
      label28: {
         sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("idx", spruwga.spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */(this.spr_u2026_));
         if (this.spr_u203C_ != null) {
            switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 0:

                  this.spr_u203C_.<sprfpv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
               case 1:
                  this.spr_u203C_.<sprbjv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
               case 2:
                  this.spr_u203C_.<sprlmw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
               case 3:
                  this.spr_u203C_.<sprtov>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
               case 4:
                  this.spr_u203C_.<spregv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
               case 5:
                  this.spr_u203C_.<sprvwv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
            }
         }

         sprnmgax = sprnmga;
      }

      sprnmgax.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprgvx spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u203C_;
   }

   public sprrxs spr_u2159__u257A_/* $VF was: spr⅙╺ */() {
      return this.spr_u201D_;
   }

   public sproiv() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprjqv(this);
   }

   public long spr_u2021__u2550_/* $VF was: spr‡═ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public void spr_u2501__u2551_/* $VF was: spr━║ */(long i) {
      this.spr_u2026_ = i;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block4: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 6: {
                           this.spr_u2026_ = spresca.spr_u250C__u2158_((Object)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()), (int)11);
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprgvx spr_u215A__u257C_(com.spire.presentation.packages.sproiv arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u2550__u257B_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprgvx spr_u2550__u257B_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sproiv)(this)).spr_u203C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprxoa.spr_u2156__u201C_((java.lang.String)(("r\u0006]\u0006CIP\u0005C\fP\rHIX\u001a\u0011\u0000_\u0000E\u0000P\u0005X\u0013T\r\u001f"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sproiv.spr_u2031_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue6) {
         case 0: {
         com.spire.presentation.packages.sproiv recoveredValue7 = (com.spire.presentation.packages.sproiv)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sproiv recoveredValue9 = (com.spire.presentation.packages.sproiv)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue10 = "scrgbClr";
               com.spire.presentation.packages.sprfpv recoveredValue12 = new com.spire.presentation.packages.sprfpv();
               com.spire.presentation.packages.sprgvx recoveredValue13 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue10), (com.spire.presentation.packages.sprvzs)(recoveredValue12));
               ((com.spire.presentation.packages.sproiv)(recoveredValue7)).spr_u203C_ = recoveredValue13;
               com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sproiv)(recoveredValue7)).spr_u203C_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue14);
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue15 = "srgbClr";
         com.spire.presentation.packages.sprbjv recoveredValue17 = new com.spire.presentation.packages.sprbjv();
         com.spire.presentation.packages.sprgvx recoveredValue18 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprvzs)(recoveredValue17));
         ((com.spire.presentation.packages.sproiv)(this)).spr_u203C_ = recoveredValue18;
         com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sproiv)(this)).spr_u203C_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue19);
         }
         case 2: {
         java.lang.String recoveredValue20 = "hslClr";
         com.spire.presentation.packages.sprlmw recoveredValue22 = new com.spire.presentation.packages.sprlmw();
         com.spire.presentation.packages.sprgvx recoveredValue23 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue20), (com.spire.presentation.packages.sprvzs)(recoveredValue22));
         ((com.spire.presentation.packages.sproiv)(this)).spr_u203C_ = recoveredValue23;
         com.spire.presentation.packages.sprgvx recoveredValue24 = ((com.spire.presentation.packages.sproiv)(this)).spr_u203C_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue24);
         }
         case 3: {
         java.lang.String recoveredValue25 = "sysClr";
         com.spire.presentation.packages.sprtov recoveredValue27 = new com.spire.presentation.packages.sprtov();
         com.spire.presentation.packages.sprgvx recoveredValue28 = com.spire.presentation.packages.sprgvx.spr_u2476__u2585_((java.lang.String)(recoveredValue25), (com.spire.presentation.packages.sprtov)(recoveredValue27));
         ((com.spire.presentation.packages.sproiv)(this)).spr_u203C_ = recoveredValue28;
         com.spire.presentation.packages.sprgvx recoveredValue29 = ((com.spire.presentation.packages.sproiv)(this)).spr_u203C_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue29);
         }
         case 4: {
         java.lang.String recoveredValue30 = "schemeClr";
         com.spire.presentation.packages.spregv recoveredValue32 = new com.spire.presentation.packages.spregv();
         com.spire.presentation.packages.sprgvx recoveredValue33 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue30), (com.spire.presentation.packages.sprvzs)(recoveredValue32));
         ((com.spire.presentation.packages.sproiv)(this)).spr_u203C_ = recoveredValue33;
         com.spire.presentation.packages.sprgvx recoveredValue34 = ((com.spire.presentation.packages.sproiv)(this)).spr_u203C_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue34);
         }
         case 5: {
         java.lang.String recoveredValue35 = "prstClr";
         com.spire.presentation.packages.sprvwv recoveredValue37 = new com.spire.presentation.packages.sprvwv();
         com.spire.presentation.packages.sprgvx recoveredValue38 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue35), (com.spire.presentation.packages.sprvzs)(recoveredValue37));
         ((com.spire.presentation.packages.sproiv)(this)).spr_u203C_ = recoveredValue38;
         com.spire.presentation.packages.sprgvx recoveredValue39 = ((com.spire.presentation.packages.sproiv)(this)).spr_u203C_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue39);
         }
         default: {
         java.lang.String[] recoveredValue41;
         java.lang.String recoveredValue42;
         java.lang.String recoveredValue43;
         java.lang.String recoveredValue44;
         com.spire.presentation.packages.sprcqq recoveredValue45 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue41 = new java.lang.String[2];
            recoveredValue42 = "}9E%MkO'O&O%^q\n";
            recoveredValue43 = com.spire.presentation.packages.sprqcs.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
            ((java.lang.Object[])(recoveredValue41))[0] = recoveredValue43;
            ((java.lang.Object[])(recoveredValue41))[1] = arg0;
            recoveredValue44 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue41));
            yield (java.lang.String)(recoveredValue44);
         } }));
         throw recoveredValue45;
         }
      }
   }
}
