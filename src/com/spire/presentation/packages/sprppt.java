package com.spire.presentation.packages;

public class sprppt extends sprvzs {
   private sprvwt spr_u2019_;
   private sprtdr spr_u00B6_;
   private static final sprusca spr_u201C_;
   private String spr_u2018_;
   public static final sprtdr spr_u2020_ = sprtdr.spr_u2026_;
   private sprybt spr_u2026_;
   private sprkbt spr_u203C_;
   private spruct spr_u201D_;
   private String spr_u2031_;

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

               sprppt sprppt;
               switch (spr_u201C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprppt = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u2019_ = new sprvwt(sprlnga);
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
                        sprppt.spr_u2026_ = new sprybt(sprlnga);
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
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprmot(this);
      this.spr_u201D_ = new spravt(this);
   }

   public String spr_u2556__u2554_/* $VF was: spr╖╔ */() {
      return this.spr_u2018_;
   }

   public sprkbt spr_u252B__u2554_/* $VF was: spr┫╔ */() {
      return this.spr_u203C_;
   }

   public spruct spr_u2243__u2553_/* $VF was: spr≃╓ */() {
      return this.spr_u201D_;
   }

   public sprppt(sprlnga sprlnga) {
      super(sprlnga);
   }

   public void spr_u258E__u250B_/* $VF was: spr▎┋ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u2530__u2554_/* $VF was: spr┰╔ */(String s) {
      this.spr_u2018_ = s;
   }

   public sprppt() {
   }

   public String spr_u2523__u2022_/* $VF was: spr┣• */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2026_ = new sprybt();
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "cBhvr";
      astring[1] = "progress";
      astring[2] = "transition";
      astring[3] = "filter";
      astring[4] = "prLst";
      spr_u201C_ = new sprusca(astring);
   }

   public sprtdr spr_u2546__u2553_/* $VF was: spr╆╓ */() {
      return this.spr_u00B6_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u00B6_ != spr_u2020_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("transition", sprfzs.spr_u2339__u2554_/* $VF was: spr⌹╔ */(this.spr_u00B6_));
      }

      if (this.spr_u2031_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("filter", this.spr_u2031_);
      }

      if (this.spr_u2018_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("prLst", this.spr_u2018_);
      }

      this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cBhvr");
      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "progress");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprvwt spr_u2526__u2554_/* $VF was: spr┦╔ */() {
      return this.spr_u2019_;
   }

   public void spr_u2534__u2554_/* $VF was: spr┴╔ */(sprtdr sprtdr) {
      this.spr_u00B6_ = sprtdr;
   }

   public sprybt spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u00B6_ = spr_u2020_;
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
                   switch (spr_u201C_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u00B6_ = sprfzs.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 3: {
                           this.spr_u2031_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 4: {
                           this.spr_u2018_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block6;
                       }
                   }
                   break;
               }
           }
       }

   public static void spr_u2557__u2554_(com.spire.presentation.packages.sprppt arg0, com.spire.presentation.packages.sprvwt arg1) {
      arg0.spr_u00B6__u2553_((com.spire.presentation.packages.sprvwt)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprvwt spr_u2532__u2553_(com.spire.presentation.packages.sprppt arg0) {
      com.spire.presentation.packages.sprvwt recoveredValue0 = arg0.spr_u253D__u2554_();
      return recoveredValue0;
   }

   private void spr_u00B6__u2553_(com.spire.presentation.packages.sprvwt arg0) {
      this.spr_u2019_ = arg0;
      return;
   }

   private com.spire.presentation.packages.sprvwt spr_u253D__u2554_() {
      com.spire.presentation.packages.sprvwt recoveredValue0 = ((com.spire.presentation.packages.sprppt)(this)).spr_u2019_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("C)`>,(b\",{|5c ~\"\u007f42gi+i*i)xgo&bgn\",&h#i#\""))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprvwt recoveredValue6 = new com.spire.presentation.packages.sprvwt();
      ((com.spire.presentation.packages.sprppt)(this)).spr_u2019_ = recoveredValue6;
      com.spire.presentation.packages.sprvwt recoveredValue7 = ((com.spire.presentation.packages.sprppt)(this)).spr_u2019_;
      return (com.spire.presentation.packages.sprvwt)(recoveredValue7);
   }
}
