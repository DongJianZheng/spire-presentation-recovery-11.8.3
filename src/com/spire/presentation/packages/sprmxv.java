package com.spire.presentation.packages;

public class sprmxv extends sprvzs {
   private boolean spr_u2021_;
   public static final double spr_u2022_ = 0.0;
   private double spr_u00AE_;
   private byte spr_u00A9_;
   public static final boolean spr_u2019_ = true;
   private sprvrx<sprgvx> spr_u00B6_;
   private sprrxs spr_u201C_;
   private double spr_u2018_;
   public static final boolean spr_u2020_ = true;
   private static final sprusca spr_u2026_;
   public static final byte spr_u203C_ = sprtxs.spr_u251E__u2512_/* $VF was: spr┞┒ */("norm");
   public static final double spr_u201D_ = 0.0;
   private boolean spr_u2031_;

   public boolean spr_u2546__u2557_/* $VF was: spr╆╗ */() {
      return this.spr_u2021_;
   }

   public void spr_uFEFF__u2014__u257D_/* $VF was: spr﻿—╽ */(double d0) {
      this.spr_u00AE_ = d0;
   }

   public void spr_u2578__u257A_/* $VF was: spr╸╺ */(double d0) {
      this.spr_u2018_ = d0;
   }

   public void spr_u2026__u257E_/* $VF was: spr…╾ */(byte i) {
      this.spr_u00A9_ = (byte)i;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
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
               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprgvv sprgvv = new sprgvv(sprlnga);
                     this.spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("close", sprgvv));
                     break;
                  case 1:
                     spruvv spruvv = new spruvv(sprlnga);
                     this.spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("moveTo", spruvv));
                     break;
                  case 2:
                     sprxuv sprxuv = new sprxuv(sprlnga);
                     this.spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("lnTo", sprxuv));
                     break;
                  case 3:
                     sprexv sprexv = new sprexv(sprlnga);
                     this.spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("arcTo", sprexv));
                     break;
                  case 4:
                     sprmaw sprmaw = new sprmaw(sprlnga);
                     this.spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("quadBezTo", sprmaw));
                     break;
                  case 5:
                     sprrvv sprrvv = new sprrvv(sprlnga);
                     this.spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("cubicBezTo", sprrvv));
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u00AE_ = 0.0;
      this.spr_u2018_ = 0.0;
      this.spr_u00A9_ = spr_u203C_;
      this.spr_u2031_ = true;
      this.spr_u2021_ = true;
      this.spr_u00B6_ = new sprvrx<>();
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u00AE_ != 0.0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "w", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u00AE_ * 12700.0), 14))
         );
      }

      if (this.spr_u2018_ != 0.0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "h", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2018_ * 12700.0), 14))
         );
      }

      if (this.spr_u00A9_ != spr_u203C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", sprtxs.spr_u2511__u2554_/* $VF was: spr┑╔ */(this.spr_u00A9_));
      }

      if (!this.spr_u2031_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("stroke", this.spr_u2031_ ? "1" : "0");
      }

      if (!this.spr_u2021_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("extrusionOk", this.spr_u2021_ ? "1" : "0");
      }

      for (sprgvx sprgvx : this.spr_u00B6_) {
         switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            case 0:

               sprgvx.<sprgvv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 1:
               sprgvx.<spruvv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 2:
               sprgvx.<sprxuv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 3:
               sprgvx.<sprexv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 4:
               sprgvx.<sprmaw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 5:
               sprgvx.<sprrvv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         }
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprgvx[] spr_u2447__u257E_/* $VF was: spr⑇╾ */() {
      sprvrx sprvrx = this.spr_u00B6_;
      sprgvx[] asprgvx = new sprgvx[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprgvx[])sprvrx.toArray(asprgvx);
   }

   public void spr_u2505__u257E_/* $VF was: spr┅╾ */(sprgvx sprgvx) {
      this.spr_u00B6_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx);
   }

   public void spr_u2518__u257E_/* $VF was: spr┘╾ */(boolean i) {
      this.spr_u2021_ = (boolean)i;
   }

   public double spr_u2521__u203B_/* $VF was: spr┡※ */() {
      return this.spr_u00AE_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201C_ = new sprgcw(this);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprmxv() {
   }

   public sprrxs spr_u258B__u257D_/* $VF was: spr▋╽ */() {
      return this.spr_u201C_;
   }

   public sprmxv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public boolean spr_u250E__u250F_/* $VF was: spr┎┏ */() {
      return this.spr_u2031_;
   }

   public void spr_u2046__u257E_/* $VF was: spr⁆╾ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public byte spr_u2582__u2512_/* $VF was: spr▂┒ */() {
      return this.spr_u00A9_;
   }

   static {
      String[] astring = new String[11];
      boolean flag = true;
      astring[0] = "close";
      astring[1] = "moveTo";
      astring[2] = "lnTo";
      astring[3] = "arcTo";
      astring[4] = "quadBezTo";
      astring[5] = "cubicBezTo";
      astring[6] = "w";
      astring[7] = "h";
      astring[8] = "fill";
      astring[9] = "stroke";
      astring[10] = "extrusionOk";
      spr_u2026_ = new sprusca(astring);
   }

   public double spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u2018_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block8: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2026_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 6: {
                           this.spr_u00AE_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 7: {
                           this.spr_u2018_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 8: {
                           this.spr_u00A9_ = sprtxs.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 9: {
                           this.spr_u2031_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 10: {
                           this.spr_u2021_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block8;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprgvx spr_u2579__u257D_(com.spire.presentation.packages.sprmxv arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u25A8__u257D_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprgvx spr_u25A8__u257D_(java.lang.String arg0) {
      com.spire.presentation.packages.sprusca recoveredValue0 = com.spire.presentation.packages.sprmxv.spr_u2026_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprusca)(recoveredValue0)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue1) {
         case 0: {
         java.lang.String recoveredValue2 = "close";
         java.lang.String recoveredValue3 = (java.lang.String)(recoveredValue2);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               java.lang.String recoveredValue5 = (java.lang.String)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               com.spire.presentation.packages.sprgvv recoveredValue7 = new com.spire.presentation.packages.sprgvv();
               com.spire.presentation.packages.sprgvx recoveredValue8 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue3), (com.spire.presentation.packages.sprvzs)(recoveredValue7));
               com.spire.presentation.packages.sprgvx recoveredValue9 = recoveredValue8;
               com.spire.presentation.packages.sprvrx recoveredValue10 = ((com.spire.presentation.packages.sprmxv)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprvrx)(recoveredValue10)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue9));
               return (com.spire.presentation.packages.sprgvx)(recoveredValue9);
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue11 = "moveTo";
         com.spire.presentation.packages.spruvv recoveredValue13 = new com.spire.presentation.packages.spruvv();
         com.spire.presentation.packages.sprgvx recoveredValue14 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue11), (com.spire.presentation.packages.sprvzs)(recoveredValue13));
         com.spire.presentation.packages.sprgvx recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprvrx recoveredValue16 = ((com.spire.presentation.packages.sprmxv)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue16)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue15));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue15);
         }
         case 2: {
         java.lang.String recoveredValue17 = "lnTo";
         com.spire.presentation.packages.sprxuv recoveredValue19 = new com.spire.presentation.packages.sprxuv();
         com.spire.presentation.packages.sprgvx recoveredValue20 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue17), (com.spire.presentation.packages.sprvzs)(recoveredValue19));
         com.spire.presentation.packages.sprgvx recoveredValue21 = recoveredValue20;
         com.spire.presentation.packages.sprvrx recoveredValue22 = ((com.spire.presentation.packages.sprmxv)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue22)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue21));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue21);
         }
         case 3: {
         java.lang.String recoveredValue23 = "arcTo";
         com.spire.presentation.packages.sprexv recoveredValue25 = new com.spire.presentation.packages.sprexv();
         com.spire.presentation.packages.sprgvx recoveredValue26 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue23), (com.spire.presentation.packages.sprvzs)(recoveredValue25));
         com.spire.presentation.packages.sprgvx recoveredValue27 = recoveredValue26;
         com.spire.presentation.packages.sprvrx recoveredValue28 = ((com.spire.presentation.packages.sprmxv)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue28)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue27));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue27);
         }
         case 4: {
         java.lang.String recoveredValue29 = "quadBezTo";
         com.spire.presentation.packages.sprmaw recoveredValue31 = new com.spire.presentation.packages.sprmaw();
         com.spire.presentation.packages.sprgvx recoveredValue32 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue29), (com.spire.presentation.packages.sprvzs)(recoveredValue31));
         com.spire.presentation.packages.sprgvx recoveredValue33 = recoveredValue32;
         com.spire.presentation.packages.sprvrx recoveredValue34 = ((com.spire.presentation.packages.sprmxv)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue34)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue33));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue33);
         }
         case 5: {
         java.lang.String recoveredValue35 = "cubicBezTo";
         com.spire.presentation.packages.sprrvv recoveredValue37 = new com.spire.presentation.packages.sprrvv();
         com.spire.presentation.packages.sprgvx recoveredValue38 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue35), (com.spire.presentation.packages.sprvzs)(recoveredValue37));
         com.spire.presentation.packages.sprgvx recoveredValue39 = recoveredValue38;
         com.spire.presentation.packages.sprvrx recoveredValue40 = ((com.spire.presentation.packages.sprmxv)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue40)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue39));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue39);
         }
         default: {
         java.lang.String[] recoveredValue42;
         java.lang.String recoveredValue43;
         java.lang.String recoveredValue44;
         java.lang.String recoveredValue45;
         com.spire.presentation.packages.sprcqq recoveredValue46 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue42 = new java.lang.String[2];
            recoveredValue43 = "2.\n2\u0002|\u00000\u00001\u00002\u0011fE";
            recoveredValue44 = com.spire.presentation.packages.sprnsc.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
            ((java.lang.Object[])(recoveredValue42))[0] = recoveredValue44;
            ((java.lang.Object[])(recoveredValue42))[1] = arg0;
            recoveredValue45 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue42));
            yield (java.lang.String)(recoveredValue45);
         } }));
         throw recoveredValue46;
         }
      }
   }
}
