package com.spire.presentation.packages;

public class sprwfv extends sprvzs {
   private int spr_u2022_;
   private int spr_u00AE_;
   private sprgvs spr_u00A9_;
   public static final int spr_u2019_ = sprvss.spr_u251E__u2512_/* $VF was: spr┞┒ */("def");
   private sprrxs spr_u00B6_;
   private sprgvx spr_u201C_;
   private sprgvx spr_u2018_;
   public static final int spr_u2020_ = sprvss.spr_u251E__u2512_/* $VF was: spr┞┒ */("def");
   private sprtqs spr_u2026_;
   private sprrxs spr_u203C_;
   private sprzzv spr_u201D_;
   private static final sprusca spr_u2031_;

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u201D_;
   }

   public sprrxs spr_u2159__u257A_/* $VF was: spr⅙╺ */() {
      return this.spr_u203C_;
   }

   static {
      String[] astring = new String[11];
      boolean flag = true;
      astring[0] = "font";
      astring[1] = "fontRef";
      astring[2] = "scrgbClr";
      astring[3] = "srgbClr";
      astring[4] = "hslClr";
      astring[5] = "sysClr";
      astring[6] = "schemeClr";
      astring[7] = "prstClr";
      astring[8] = "extLst";
      astring[9] = "b";
      astring[10] = "i";
      spr_u2031_ = new sprusca(astring);
   }

   public void spr_u253D__u257A_/* $VF was: spr┽╺ */(int i) {
      this.spr_u00AE_ = i;
   }

   public sprwfv() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u00AE_ = spr_u2020_;
      this.spr_u2022_ = spr_u2019_;
   }

   public void spr_u258D__u257A_/* $VF was: spr▍╺ */(sprgvx sprgvx) {
      this.spr_u2018_ = sprgvx;
   }

   public int spr_u2120__u2243_/* $VF was: spr℠≃ */() {
      return this.spr_u2022_;
   }

   public int spr_u2512__u00AC_/* $VF was: spr┒¬ */() {
      return this.spr_u00AE_;
   }

   public void spr_u2551__u257A_/* $VF was: spr║╺ */(sprgvx sprgvx) {
      this.spr_u201C_ = sprgvx;
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2026_;
   }

   public sprwfv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprrxs spr_u2545__u257A_/* $VF was: spr╅╺ */() {
      return this.spr_u00B6_;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u00A9_;
   }

   public void spr_u215E__u257A_/* $VF was: spr⅞╺ */(int i) {
      this.spr_u2022_ = i;
   }

   public sprgvx spr_u2530__u257B_/* $VF was: spr┰╻ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         boolean b0 = false;
         boolean j = !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */();
         boolean a = sprlnga.spr_u00A7_/* $VF was: spr§ */();
         boolean k = sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15;
         boolean l = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s);
         

         while (b0 && j || a) {
            if (k && l) {
               break;
            }

            label66: {
               b0 = false;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
                  switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     case 0:

                        this.spr_u2018_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("font", new sprnlw(sprlnga));
                        sprlnga = sprlnga;
                        break label66;
                     case 1:
                        this.spr_u2018_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("fontRef", new sprcdw(sprlnga));
                        sprlnga = sprlnga;
                        break label66;
                     case 2:
                        this.spr_u201C_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("scrgbClr", new sprfpv(sprlnga));
                        sprlnga = sprlnga;
                        break label66;
                     case 3:
                        this.spr_u201C_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("srgbClr", new sprbjv(sprlnga));
                        sprlnga = sprlnga;
                        break label66;
                     case 4:
                        this.spr_u201C_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("hslClr", new sprlmw(sprlnga));
                        sprlnga = sprlnga;
                        break label66;
                     case 5:
                        this.spr_u201C_ = sprgvx.spr_u2476__u2585_/* $VF was: spr⑶▅ */("sysClr", new sprtov(sprlnga));
                        sprlnga = sprlnga;
                        break label66;
                     case 6:
                        this.spr_u201C_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("schemeClr", new spregv(sprlnga));
                        sprlnga = sprlnga;
                        break label66;
                     case 7:
                        this.spr_u201C_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("prstClr", new sprvwv(sprlnga));
                        sprlnga = sprlnga;
                        break label66;
                     case 8:
                        this.spr_u201D_ = new sprzzv(sprlnga);
                        sprlnga = sprlnga;
                        break label66;
                     default:
                        b0 = true;
                  }
               }

               sprlnga = sprlnga;
            }

            j = !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */();
            a = sprlnga.spr_u00A7_/* $VF was: spr§ */();
            k = sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15;
            l = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s);
            
         }
      }
   }

   public sprgvx spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u00AE_ != spr_u2020_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("b", sprvss.spr_u25CF__u2555_/* $VF was: spr●╕ */(this.spr_u00AE_));
      }

      if (this.spr_u2022_ != spr_u2019_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("i", sprvss.spr_u25CF__u2555_/* $VF was: spr●╕ */(this.spr_u2022_));
      }

      sprwfv sprwfv;
      label55: {
         if (this.spr_u2018_ != null) {
            switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 0:

                  this.spr_u2018_.<sprnlw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprwfv = this;
                  break label55;
               case 1:
                  this.spr_u2018_.<sprcdw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprwfv = this;
                  break label55;
            }
         }

         sprwfv = this;
      }

      label44: {
         if (sprwfv.spr_u201C_ != null) {
            switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 2:

                  this.spr_u201C_.<sprfpv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprwfv = this;
                  break label44;
               case 3:
                  this.spr_u201C_.<sprbjv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprwfv = this;
                  break label44;
               case 4:
                  this.spr_u201C_.<sprlmw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprwfv = this;
                  break label44;
               case 5:
                  this.spr_u201C_.<sprtov>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprwfv = this;
                  break label44;
               case 6:
                  this.spr_u201C_.<spregv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprwfv = this;
                  break label44;
               case 7:
                  this.spr_u201C_.<sprvwv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprwfv = this;
                  break label44;
            }
         }

         sprwfv = this;
      }

      if (sprwfv.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u00B6_ = new sprldv(this);
      this.spr_u203C_ = new sprnyu(this);
      this.spr_u2026_ = new sprzbv(this);
      this.spr_u00A9_ = new sprywu(this);
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block5: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 9: {
                           this.spr_u00AE_ = sprvss.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 10: {
                           this.spr_u2022_ = sprvss.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }

   public static void spr_u253A__u257A_(com.spire.presentation.packages.sprwfv arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u2526__u257B_(com.spire.presentation.packages.sprwfv arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprgvx spr_u2247__u257B_(com.spire.presentation.packages.sprwfv arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u2550__u257B_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprgvx spr_u2533__u257A_(com.spire.presentation.packages.sprwfv arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u2553__u257B_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprwfv)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.TextHighLightingOptions.spr_u2156__u201C_((java.lang.String)(("(\t\u000b\u001eG\b\t\u0002G[\u0002\u001f\u0013+\u0014\u0013YG\u0002\u000b\u0002\n\u0002\t\u0013G\u0004\u0006\tG\u0005\u0002G\u0006\u0003\u0003\u0002\u0003I"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprwfv)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprwfv)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprgvx spr_u2550__u257B_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sprwfv)(this)).spr_u201C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.TextHighLightingOptions.spr_u2156__u201C_((java.lang.String)(("$\b\u000b\b\u0015G\u0006\u000b\u0015\u0002\u0006\u0003\u001eG\u000e\u0014G\u000e\t\u000e\u0013\u000e\u0006\u000b\u000e\u001d\u0002\u0003I"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sprwfv.spr_u2031_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue6) {
         case 2: {
         com.spire.presentation.packages.sprwfv recoveredValue7 = (com.spire.presentation.packages.sprwfv)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprwfv recoveredValue9 = (com.spire.presentation.packages.sprwfv)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue10 = "scrgbClr";
               com.spire.presentation.packages.sprfpv recoveredValue12 = new com.spire.presentation.packages.sprfpv();
               com.spire.presentation.packages.sprgvx recoveredValue13 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue10), (com.spire.presentation.packages.sprvzs)(recoveredValue12));
               ((com.spire.presentation.packages.sprwfv)(recoveredValue7)).spr_u201C_ = recoveredValue13;
               com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sprwfv)(recoveredValue7)).spr_u201C_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue14);
            }
         }
         }
         case 3: {
         java.lang.String recoveredValue15 = "srgbClr";
         com.spire.presentation.packages.sprbjv recoveredValue17 = new com.spire.presentation.packages.sprbjv();
         com.spire.presentation.packages.sprgvx recoveredValue18 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprvzs)(recoveredValue17));
         ((com.spire.presentation.packages.sprwfv)(this)).spr_u201C_ = recoveredValue18;
         com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sprwfv)(this)).spr_u201C_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue19);
         }
         case 4: {
         java.lang.String recoveredValue20 = "hslClr";
         com.spire.presentation.packages.sprlmw recoveredValue22 = new com.spire.presentation.packages.sprlmw();
         com.spire.presentation.packages.sprgvx recoveredValue23 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue20), (com.spire.presentation.packages.sprvzs)(recoveredValue22));
         ((com.spire.presentation.packages.sprwfv)(this)).spr_u201C_ = recoveredValue23;
         com.spire.presentation.packages.sprgvx recoveredValue24 = ((com.spire.presentation.packages.sprwfv)(this)).spr_u201C_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue24);
         }
         case 5: {
         java.lang.String recoveredValue25 = "sysClr";
         com.spire.presentation.packages.sprtov recoveredValue27 = new com.spire.presentation.packages.sprtov();
         com.spire.presentation.packages.sprgvx recoveredValue28 = com.spire.presentation.packages.sprgvx.spr_u2476__u2585_((java.lang.String)(recoveredValue25), (com.spire.presentation.packages.sprtov)(recoveredValue27));
         ((com.spire.presentation.packages.sprwfv)(this)).spr_u201C_ = recoveredValue28;
         com.spire.presentation.packages.sprgvx recoveredValue29 = ((com.spire.presentation.packages.sprwfv)(this)).spr_u201C_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue29);
         }
         case 6: {
         java.lang.String recoveredValue30 = "schemeClr";
         com.spire.presentation.packages.spregv recoveredValue32 = new com.spire.presentation.packages.spregv();
         com.spire.presentation.packages.sprgvx recoveredValue33 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue30), (com.spire.presentation.packages.sprvzs)(recoveredValue32));
         ((com.spire.presentation.packages.sprwfv)(this)).spr_u201C_ = recoveredValue33;
         com.spire.presentation.packages.sprgvx recoveredValue34 = ((com.spire.presentation.packages.sprwfv)(this)).spr_u201C_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue34);
         }
         case 7: {
         java.lang.String recoveredValue35 = "prstClr";
         com.spire.presentation.packages.sprvwv recoveredValue37 = new com.spire.presentation.packages.sprvwv();
         com.spire.presentation.packages.sprgvx recoveredValue38 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue35), (com.spire.presentation.packages.sprvzs)(recoveredValue37));
         ((com.spire.presentation.packages.sprwfv)(this)).spr_u201C_ = recoveredValue38;
         com.spire.presentation.packages.sprgvx recoveredValue39 = ((com.spire.presentation.packages.sprwfv)(this)).spr_u201C_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue39);
         }
         default: {
         java.lang.String[] recoveredValue41;
         java.lang.String recoveredValue42;
         java.lang.String recoveredValue43;
         java.lang.String recoveredValue44;
         com.spire.presentation.packages.sprcqq recoveredValue45 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue41 = new java.lang.String[2];
            recoveredValue42 = "u\u001dM\u0001EOG\u0003G\u0002G\u0001VU\u0002";
            recoveredValue43 = com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
            ((java.lang.Object[])(recoveredValue41))[0] = recoveredValue43;
            ((java.lang.Object[])(recoveredValue41))[1] = arg0;
            recoveredValue44 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue41));
            yield (java.lang.String)(recoveredValue44);
         } }));
         throw recoveredValue45;
         }
      }
   }

   private com.spire.presentation.packages.sprgvx spr_u2553__u257B_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sprwfv)(this)).spr_u2018_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.TextHighLightingOptions.spr_u2156__u201C_((java.lang.String)(("3\u000f\u0002\n\u0002\u0006\u0005\u000b\u0002!\b\t\u00134\u0013\u001e\u000b\u0002\u0014G\u0006\u000b\u0015\u0002\u0006\u0003\u001eG\u000e\u0014G\u000e\t\u000e\u0013\u000e\u0006\u000b\u000e\u001d\u0002\u0003I"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sprwfv.spr_u2031_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue6) {
         case 0: {
         com.spire.presentation.packages.sprwfv recoveredValue7 = (com.spire.presentation.packages.sprwfv)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprwfv recoveredValue9 = (com.spire.presentation.packages.sprwfv)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue10 = "font";
               com.spire.presentation.packages.sprnlw recoveredValue12 = new com.spire.presentation.packages.sprnlw();
               com.spire.presentation.packages.sprgvx recoveredValue13 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue10), (com.spire.presentation.packages.sprvzs)(recoveredValue12));
               ((com.spire.presentation.packages.sprwfv)(recoveredValue7)).spr_u2018_ = recoveredValue13;
               com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sprwfv)(recoveredValue7)).spr_u2018_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue14);
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue15 = "fontRef";
         com.spire.presentation.packages.sprcdw recoveredValue17 = new com.spire.presentation.packages.sprcdw();
         com.spire.presentation.packages.sprgvx recoveredValue18 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprvzs)(recoveredValue17));
         ((com.spire.presentation.packages.sprwfv)(this)).spr_u2018_ = recoveredValue18;
         com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sprwfv)(this)).spr_u2018_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue19);
         }
         default: {
         java.lang.String[] recoveredValue21;
         java.lang.String recoveredValue22;
         java.lang.String recoveredValue23;
         java.lang.String recoveredValue24;
         com.spire.presentation.packages.sprcqq recoveredValue25 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue21 = new java.lang.String[2];
            recoveredValue22 = "u\u001dM\u0001EOG\u0003G\u0002G\u0001VU\u0002";
            recoveredValue23 = com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
            ((java.lang.Object[])(recoveredValue21))[0] = recoveredValue23;
            ((java.lang.Object[])(recoveredValue21))[1] = arg0;
            recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue21));
            yield (java.lang.String)(recoveredValue24);
         } }));
         throw recoveredValue25;
         }
      }
   }
}
