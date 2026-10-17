package com.spire.presentation.packages;

public class sprqit extends sprvzs {
   public static final sprcdr spr_u201C_ = sprcdr.spr_u2594__u2539_/* $VF was: spr▔┹ */(sprsys.spr_u251E__u2512_/* $VF was: spr┞┒ */("el"));
   private static final sprusca spr_u2018_;
   private boolean spr_u2020_;
   public static final boolean spr_u2026_ = false;
   private sprrxs spr_u203C_;
   private sprcdr spr_u201D_;
   private sprgvx spr_u2031_;

   public sprqit(sprlnga sprlnga) {
      super(sprlnga);
   }

   public boolean spr_u2528__u2554_/* $VF was: spr┨╔ */() {
      return this.spr_u2020_;
   }

   public void spr_u2501__u2553_/* $VF was: spr━╓ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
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

               sprqit sprqit;
               switch (spr_u2018_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprqit = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("tmPct", new spruet(sprlnga));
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
                        sprqit.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("tmAbs", new sprggt(sprlnga));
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

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = spr_u201C_;
      this.spr_u2020_ = false;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u201D_ != spr_u201C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("type", sprsys.spr_u2511__u2554_/* $VF was: spr┑╔ */(this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */()));
      }

      if (this.spr_u2020_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("backwards", this.spr_u2020_ ? "1" : "0");
      }

      sprnmga sprnmgax;
      label33: {
         if (this.spr_u2031_ != null) {
            switch (spr_u2018_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 0:

                  this.spr_u2031_.<sprggt>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label33;
               case 1:
                  this.spr_u2031_.<spruet>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label33;
            }
         }

         sprnmgax = sprnmga;
      }

      sprnmgax.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprgvx spr_u2102__u2557_/* $VF was: sprℂ╗ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprcdr spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public void spr_u25D1__u2554_/* $VF was: spr◑╔ */(sprcdr sprcdr) {
      this.spr_u201D_ = sprcdr;
   }

   public sprqit() {
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "tmAbs";
      astring[1] = "tmPct";
      astring[2] = "type";
      astring[3] = "backwards";
      spr_u2018_ = new sprusca(astring);
   }

   public void spr_u258A__u2554_/* $VF was: spr▊╔ */(sprgvx sprgvx) {
      this.spr_u2031_ = sprgvx;
   }

   public sprrxs spr_u253B__u2553_/* $VF was: spr┻╓ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new spryet(this);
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
                   switch (spr_u2018_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u201D_ = sprcdr.spr_u2594__u2539_((int)sprsys.spr_u251E__u2512_((String)reader.spr_u2540_()));
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 3: {
                           this.spr_u2020_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprgvx spr_u2046__u2553_(com.spire.presentation.packages.sprqit arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u2511__u2553_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprgvx spr_u2511__u2553_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sprqit)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprpdp.spr_u2156__u201C_((java.lang.String)(("\u0006r*t.r*O!r*t9g#&.j=c.b6&&uoo!o;o.j&|*ba"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sprqit.spr_u2018_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue6) {
         case 0: {
         com.spire.presentation.packages.sprqit recoveredValue7 = (com.spire.presentation.packages.sprqit)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprqit recoveredValue9 = (com.spire.presentation.packages.sprqit)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue10 = "tmAbs";
               com.spire.presentation.packages.sprggt recoveredValue12 = new com.spire.presentation.packages.sprggt();
               com.spire.presentation.packages.sprgvx recoveredValue13 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue10), (com.spire.presentation.packages.sprvzs)(recoveredValue12));
               ((com.spire.presentation.packages.sprqit)(recoveredValue7)).spr_u2031_ = recoveredValue13;
               com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sprqit)(recoveredValue7)).spr_u2031_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue14);
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue15 = "tmPct";
         com.spire.presentation.packages.spruet recoveredValue17 = new com.spire.presentation.packages.spruet();
         com.spire.presentation.packages.sprgvx recoveredValue18 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprvzs)(recoveredValue17));
         ((com.spire.presentation.packages.sprqit)(this)).spr_u2031_ = recoveredValue18;
         com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sprqit)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue19);
         }
         default: {
         java.lang.String[] recoveredValue21;
         java.lang.String recoveredValue22;
         java.lang.String recoveredValue23;
         java.lang.String recoveredValue24;
         com.spire.presentation.packages.sprcqq recoveredValue25 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue21 = new java.lang.String[2];
            recoveredValue22 = "IOqSy\u001d{Q{P{Sj\u0007>";
            recoveredValue23 = com.spire.presentation.packages.sprdlca.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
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
