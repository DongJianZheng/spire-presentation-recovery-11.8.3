package com.spire.presentation.packages;

public class sprvqu extends sprvzs {
   private String spr_u2020_;
   private String spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprrxs spr_u201D_;
   private sprgvx spr_u2031_;

   public String spr_u2120__u2578_/* $VF was: spr℠╸ */() {
      return this.spr_u2020_;
   }

   public sprgvx spr_u2122__u2578_/* $VF was: spr™╸ */() {
      return this.spr_u2031_;
   }

   public sprvqu() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public void spr_u2243__u2578_/* $VF was: spr≃╸ */(sprgvx sprgvx) {
      this.spr_u2031_ = sprgvx;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public sprvqu(sprlnga sprlnga) {
      super(sprlnga);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label69:
         while (true) {
            int j = i;

            label67:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label69;
               }

               sprvqu sprvqu;
               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprvqu = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("picture", new sprfuu(sprlnga));
                     } catch (Exception exception2) {
                        j = i;
                        exception2.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  default:
                     byte b0;
                     j = b0 = 1;
                     continue;
               }

               while (true) {
                  try {
                     if (true) {
                        sprvqu.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("font", new sprgpu(sprlnga));
                        break;
                     }
                  } catch (Exception exception1) {
                     j = i;
                     exception1.printStackTrace();
                     continue label67;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public void spr_u232C__u2578_/* $VF was: spr⌬╸ */(String s) {
      this.spr_u2020_ = s;
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "font";
      astring[1] = "picture";
      astring[2] = "ax:name";
      astring[3] = "ax:value";
      spr_u203C_ = new sprusca(astring);
   }

   public sprrxs spr_u2588__u2578_/* $VF was: spr█╸ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprxpu(this);
   }

   public String spr_u2339__u2578_/* $VF was: spr⌹╸ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("ax:name", this.spr_u2026_);
      if (this.spr_u2020_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("ax:value", this.spr_u2020_);
      }

      sprnmga sprnmgax;
      label26: {
         if (this.spr_u2031_ != null) {
            switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 0:

                  this.spr_u2031_.<sprgpu>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("ax", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label26;
               case 1:
                  this.spr_u2031_.<sprfuu>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("ax", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label26;
            }
         }

         sprnmgax = sprnmga;
      }

      sprnmgax.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u257A__u254B_/* $VF was: spr╺╋ */(String s) {
      this.spr_u2026_ = s;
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
                   switch (spr_u203C_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u2026_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 3: {
                           this.spr_u2020_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprgvx spr_u258F__u2578_(com.spire.presentation.packages.sprvqu arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u25CF__u254B_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprgvx spr_u25CF__u254B_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sprvqu)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprign.spr_u2156__u201C_((java.lang.String)(("\u000fK'P\u0006V\u0019M*P<V,\u0004(H;A(@0\u0004 WiM'M=M(H ^,@g"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sprvqu.spr_u203C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue6) {
         case 0: {
         com.spire.presentation.packages.sprvqu recoveredValue7 = (com.spire.presentation.packages.sprvqu)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprvqu recoveredValue9 = (com.spire.presentation.packages.sprvqu)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue10 = "font";
               com.spire.presentation.packages.sprgpu recoveredValue12 = new com.spire.presentation.packages.sprgpu();
               com.spire.presentation.packages.sprgvx recoveredValue13 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue10), (com.spire.presentation.packages.sprvzs)(recoveredValue12));
               ((com.spire.presentation.packages.sprvqu)(recoveredValue7)).spr_u2031_ = recoveredValue13;
               com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sprvqu)(recoveredValue7)).spr_u2031_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue14);
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue15 = "picture";
         com.spire.presentation.packages.sprfuu recoveredValue17 = new com.spire.presentation.packages.sprfuu();
         com.spire.presentation.packages.sprgvx recoveredValue18 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprvzs)(recoveredValue17));
         ((com.spire.presentation.packages.sprvqu)(this)).spr_u2031_ = recoveredValue18;
         com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sprvqu)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue19);
         }
         default: {
         java.lang.String[] recoveredValue21;
         java.lang.String recoveredValue22;
         java.lang.String recoveredValue23;
         java.lang.String recoveredValue24;
         com.spire.presentation.packages.sprcqq recoveredValue25 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue21 = new java.lang.String[2];
            recoveredValue22 = "{/C3K}I1I0I3Xg\f";
            recoveredValue23 = com.spire.presentation.packages.sprdjy.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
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
