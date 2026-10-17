package com.spire.presentation.packages;

public class sprxgt extends sprvzs {
   private sprrxs spr_u203C_;
   private sprgvx spr_u201D_;
   private static final sprusca spr_u2031_;

   public sprxgt(sprlnga sprlnga) {
      super(sprlnga);
   }

   public sprrxs spr_u257C__u2553_/* $VF was: spr╼╓ */() {
      return this.spr_u203C_;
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

               sprxgt sprxgt;
               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprxgt = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u201D_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("hsl", new spryat(sprlnga));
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
                        sprxgt.spr_u201D_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("rgb", new sproit(sprlnga));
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

   public void spr_u2540__u2553_/* $VF was: spr╀╓ */(sprgvx sprgvx) {
      this.spr_u201D_ = sprgvx;
   }

   public sprgvx spr_u2581__u2553_/* $VF was: spr▁╓ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga sprnmgax;
      label23: {
         sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
         if (this.spr_u201D_ != null) {
            switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 0:

                  this.spr_u201D_.<sproit>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label23;
               case 1:
                  this.spr_u201D_.<spryat>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label23;
            }
         }

         sprnmgax = sprnmga;
      }

      sprnmgax.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprxgt() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprylt(this);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "rgb";
      astring[1] = "hsl";
      spr_u2031_ = new sprusca(astring);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprgvx spr_u222B__u2553_(com.spire.presentation.packages.sprxgt arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u258F__u2554_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprgvx spr_u258F__u2554_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sprxgt)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprdyg.spr_u2156__u201C_((java.lang.String)(("s\u001d\\\u001dB&B\u0013^\u0001V\u001dB\u001f\u0010\u0013\\\u0000U\u0013T\u000b\u0010\u001bCRY\u001cY\u0006Y\u0013\\\u001bJ\u0017T\\"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sprxgt.spr_u2031_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue6) {
         case 0: {
         com.spire.presentation.packages.sprxgt recoveredValue7 = (com.spire.presentation.packages.sprxgt)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprxgt recoveredValue9 = (com.spire.presentation.packages.sprxgt)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue10 = "rgb";
               com.spire.presentation.packages.sproit recoveredValue12 = new com.spire.presentation.packages.sproit();
               com.spire.presentation.packages.sprgvx recoveredValue13 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue10), (com.spire.presentation.packages.sprvzs)(recoveredValue12));
               ((com.spire.presentation.packages.sprxgt)(recoveredValue7)).spr_u201D_ = recoveredValue13;
               com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sprxgt)(recoveredValue7)).spr_u201D_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue14);
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue15 = "hsl";
         com.spire.presentation.packages.spryat recoveredValue17 = new com.spire.presentation.packages.spryat();
         com.spire.presentation.packages.sprgvx recoveredValue18 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprvzs)(recoveredValue17));
         ((com.spire.presentation.packages.sprxgt)(this)).spr_u201D_ = recoveredValue18;
         com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sprxgt)(this)).spr_u201D_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue19);
         }
         default: {
         java.lang.String[] recoveredValue21;
         java.lang.String recoveredValue22;
         java.lang.String recoveredValue23;
         java.lang.String recoveredValue24;
         com.spire.presentation.packages.sprcqq recoveredValue25 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue21 = new java.lang.String[2];
            recoveredValue22 = "\\ndrl<npnqnr\u007f&+";
            recoveredValue23 = com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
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
