package com.spire.presentation.packages;

public class sprsat extends sprvzs {
   private sprfyq spr_u2122_;
   public static final sprtwx spr_u2021_ = sprtwx.spr_u2018_;
   private spryft spr_u2022_;
   private sprwlt spr_u00AE_;
   private sprwlt spr_u00A9_;
   private spreet spr_u2019_;
   private spriwq spr_u00B6_;
   public static final sprfyq spr_u201C_ = sprfyq.spr_u2026_;
   public static final spriwq spr_u2018_ = spriwq.spr_u2020_;
   private sprtwx spr_u2020_;
   private spryft spr_u2026_;
   private spreet spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprset spr_u2031_;

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2020_ != spr_u2021_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("concurrent", this.spr_u2020_ == sprtwx.spr_u2026_ ? "1" : "0");
      }

      if (this.spr_u00B6_ != spr_u2018_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("prevAc", sprwus.spr_u215A__u2555_/* $VF was: spr⅚╕ */(this.spr_u00B6_));
      }

      if (this.spr_u2122_ != spr_u201C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("nextAc", sprers.spr_u3181__u2555_/* $VF was: sprㆁ╕ */(this.spr_u2122_));
      }

      this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cTn");
      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "prevCondLst");
      }

      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "nextCondLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u250B__u2554_/* $VF was: spr┋╔ */(sprfyq sprfyq) {
      this.spr_u2122_ = sprfyq;
   }

   public sprwlt spr_u2582__u2555_/* $VF was: spr▂╕ */() {
      return this.spr_u00AE_;
   }

   public sprsat(sprlnga sprlnga) {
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

         label64:
         while (true) {
            int j = i;

            label62:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label64;
               }

               sprsat sprsat;
               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprsat = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     this.spr_u2026_ = new spryft(sprlnga);
                     j = i;
                     continue;
                  case 2:
                     this.spr_u2022_ = new spryft(sprlnga);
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
                        sprsat.spr_u2031_ = new sprset(sprlnga);
                        break;
                     }
                  } catch (Exception exception1) {
                     j = i;
                     exception1.printStackTrace();
                     continue label62;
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
      this.spr_u2020_ = spr_u2021_;
      this.spr_u00B6_ = spr_u2018_;
      this.spr_u2122_ = spr_u201C_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u00A9_ = new sprojt(this);
      this.spr_u2019_ = new sprfkt(this);
      this.spr_u00AE_ = new sprrjt(this);
      this.spr_u203C_ = new sprgft(this);
   }

   public spryft spr_u2585__u2555_/* $VF was: spr▅╕ */() {
      return this.spr_u2026_;
   }

   public spriwq spr_u2447__u2554_/* $VF was: spr⑇╔ */() {
      return this.spr_u00B6_;
   }

   public spryft spr_u2444__u2554_/* $VF was: spr⑄╔ */() {
      return this.spr_u2022_;
   }

   public void spr_u2524__u2555_/* $VF was: spr┤╕ */(sprtwx sprtwx) {
      this.spr_u2020_ = sprtwx;
   }

   public spreet spr_u233A__u2555_/* $VF was: spr⌺╕ */() {
      return this.spr_u2019_;
   }

   public spreet spr_u2509__u2555_/* $VF was: spr┉╕ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2031_ = new sprset();
   }

   public sprfyq spr_u2122__u2555_/* $VF was: spr™╕ */() {
      return this.spr_u2122_;
   }

   public sprsat() {
   }

   public sprset spr_u2541__u2555_/* $VF was: spr╁╕ */() {
      return this.spr_u2031_;
   }

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "cTn";
      astring[1] = "prevCondLst";
      astring[2] = "nextCondLst";
      astring[3] = "concurrent";
      astring[4] = "prevAc";
      astring[5] = "nextAc";
      spr_u201D_ = new sprusca(astring);
   }

   public void spr_u2018__u2555_/* $VF was: spr‘╕ */(spriwq spriwq) {
      this.spr_u00B6_ = spriwq;
   }

   public sprtwx spr_u2247__u2554_/* $VF was: spr≇╔ */() {
      return this.spr_u2020_;
   }

   public sprwlt spr_u2539__u2555_/* $VF was: spr┹╕ */() {
      return this.spr_u00A9_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block6: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u201D_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 3: {
                           this.spr_u2020_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_()) ? sprtwx.spr_u2026_ : sprtwx.spr_u2020_;
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 4: {
                           this.spr_u00B6_ = sprwus.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 5: {
                           this.spr_u2122_ = sprers.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                   }
                   break;
               }
           }
       }

   public static void spr_u2021__u2554_(com.spire.presentation.packages.sprsat arg0, com.spire.presentation.packages.spryft arg1) {
      arg0.spr_u2526__u2555_((com.spire.presentation.packages.spryft)(arg1));
      return;
   }

   private void spr_u2581__u2555_(com.spire.presentation.packages.spryft arg0) {
      this.spr_u2022_ = arg0;
      return;
   }

   public static void spr_u2506__u2554_(com.spire.presentation.packages.sprsat arg0, com.spire.presentation.packages.spryft arg1) {
      arg0.spr_u2581__u2555_((com.spire.presentation.packages.spryft)(arg1));
      return;
   }

   private void spr_u2526__u2555_(com.spire.presentation.packages.spryft arg0) {
      this.spr_u2026_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.spryft spr_u00AC__u2554_(com.spire.presentation.packages.sprsat arg0) {
      com.spire.presentation.packages.spryft recoveredValue0 = arg0.spr_u21AE__u2554_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.spryft spr_u258D__u2555_(com.spire.presentation.packages.sprsat arg0) {
      com.spire.presentation.packages.spryft recoveredValue0 = arg0.spr_u2031__u2555_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.spryft spr_u21AE__u2554_() {
      com.spire.presentation.packages.spryft recoveredValue0 = ((com.spire.presentation.packages.sprsat)(this)).spr_u2022_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprqdaa.spr_u2156__u201C_((java.lang.String)(("|[_L\u0013Z]P\u0013\t]PKApZ]Q\u007fFG\u000b\u0013P_P^P]A\u0013VR[\u0013WV\u0015RQWPW\u001b"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.spryft recoveredValue6 = new com.spire.presentation.packages.spryft();
      ((com.spire.presentation.packages.sprsat)(this)).spr_u2022_ = recoveredValue6;
      com.spire.presentation.packages.spryft recoveredValue7 = ((com.spire.presentation.packages.sprsat)(this)).spr_u2022_;
      return (com.spire.presentation.packages.spryft)(recoveredValue7);
   }

   private com.spire.presentation.packages.spryft spr_u2031__u2555_() {
      com.spire.presentation.packages.spryft recoveredValue0 = ((com.spire.presentation.packages.sprsat)(this)).spr_u2026_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprmpp.spr_u2156__u201C_((java.lang.String)(("3,\u0010;\\-\u0012'\\~\f0\u00194?-\u0012&01\b|\\'\u0010'\u0011'\u00126\\!\u001d,\\ \u0019b\u001d&\u0018'\u0018l"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.spryft recoveredValue6 = new com.spire.presentation.packages.spryft();
      ((com.spire.presentation.packages.sprsat)(this)).spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.spryft recoveredValue7 = ((com.spire.presentation.packages.sprsat)(this)).spr_u2026_;
      return (com.spire.presentation.packages.spryft)(recoveredValue7);
   }
}
