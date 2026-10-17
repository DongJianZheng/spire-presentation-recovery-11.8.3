package com.spire.presentation.packages;

public class sprept extends sprvzs {
   public static final boolean spr_uFEFF__u2014_ = true;
   private long spr_u00AC_;
   public static final String spr_uFE3B_ = "indefinite";
   private boolean spr_u203B_;
   private sprfrs spr_u00A7_;
   private sprfot spr_u2046_;
   public static final boolean spr_u2122_ = false;
   private long spr_u2021_;
   private sprctt spr_u2022_;
   public static final long spr_u00AE_ = 1L;
   public static final boolean spr_u00A9_ = false;
   public static final boolean spr_u2019_ = false;
   private String spr_u00B6_;
   private boolean spr_u201C_;
   public static final sprfrs spr_u2018_ = sprfrs.spr_u251E__u2556_/* $VF was: spr┞╖ */(sprxts.spr_u251E__u2512_/* $VF was: spr┞┒ */("whole"));
   private String spr_u2020_;
   private static final sprusca spr_u2026_;
   private sprtct spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u2591__u2553_/* $VF was: spr░╓ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   public long spr_u222B__u2554_/* $VF was: spr∫╔ */() {
      return this.spr_u00AC_;
   }

   public sprept(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label57:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label57;
               }

               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        while (true) {
                           if (true) {
                              this.spr_u203C_ = new sprtct(sprlnga);
                              break;
                           }
                        }
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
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

   public void spr_u2019__u2554_/* $VF was: spr’╔ */(long i) {
      this.spr_u00AC_ = i;
   }

   public void spr_u2587__u2555_/* $VF was: spr▇╕ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public String spr_u2526__u2542_/* $VF was: spr┦╂ */() {
      return this.spr_u00B6_;
   }

   public sprfrs spr_u257E__u2557_/* $VF was: spr╾╗ */() {
      return this.spr_u00A7_;
   }

   public sprfot spr_u222C__u2553_/* $VF was: spr∬╓ */() {
      return this.spr_u2046_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2022_ = new sprdot(this);
      this.spr_u2046_ = new spriqt(this);
   }

   public long spr_u2587__u2553_/* $VF was: spr▇╓ */() {
      return this.spr_u2021_;
   }

   public boolean spr_u2534__u2553_/* $VF was: spr┴╓ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u215C__u2554_/* $VF was: spr⅜╔ */() {
      return this.spr_u201C_;
   }

   public sprept() {
   }

   public boolean spr_u25A2__u2555_/* $VF was: spr▢╕ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("spid", this.spr_u2020_);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("grpId", spruwga.spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */(this.spr_u00AC_));
      if (this.spr_u201D_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("uiExpand", this.spr_u201D_ ? "1" : "0");
      }

      if (this.spr_u00A7_ != spr_u2018_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("build", sprxts.spr_u25CF__u2555_/* $VF was: spr●╕ */(this.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */()));
      }

      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2021_, 10) != spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(1L, 10)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("bldLvl", spruwga.spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */(this.spr_u2021_));
      }

      if (this.spr_u203B_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("animBg", this.spr_u203B_ ? "1" : "0");
      }

      if (!this.spr_u2031_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("autoUpdateAnimBg", this.spr_u2031_ ? "1" : "0");
      }

      if (this.spr_u201C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("rev", this.spr_u201C_ ? "1" : "0");
      }

      if (!"indefinite".equals(this.spr_u00B6_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("advAuto", this.spr_u00B6_);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "tmplLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u2446__u2553_/* $VF was: spr⑆╓ */(sprfrs sprfrs) {
      this.spr_u00A7_ = sprfrs;
   }

   public void spr_u2588__u2553_/* $VF was: spr█╓ */(long i) {
      this.spr_u2021_ = i;
   }

   public void spr_u2580__u2555_/* $VF was: spr▀╕ */(String s) {
      this.spr_u2020_ = s;
   }

   public void spr_u322E__u20DE__u2554_/* $VF was: spr㈮⃞╔ */(String s) {
      this.spr_u00B6_ = s;
   }

   public boolean spr_u2159__u2554_/* $VF was: spr⅙╔ */() {
      return this.spr_u203B_;
   }

   public void spr_u2526__u2553_/* $VF was: spr┦╓ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u25A5__u2554_/* $VF was: spr▥╔ */(boolean i) {
      this.spr_u203B_ = (boolean)i;
   }

   public sprtct spr_u2031__u2553_/* $VF was: spr‱╓ */() {
      return this.spr_u203C_;
   }

   public sprctt spr_u253E__u2554_/* $VF was: spr┾╔ */() {
      return this.spr_u2022_;
   }

   public String spr_u25CD__u2555_/* $VF was: spr◍╕ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = false;
      this.spr_u00A7_ = spr_u2018_;
      this.spr_u2021_ = 1L;
      this.spr_u203B_ = false;
      this.spr_u2031_ = true;
      this.spr_u201C_ = false;
      this.spr_u00B6_ = "indefinite";
   }

   static {
      String[] astring = new String[10];
      boolean flag = true;
      astring[0] = "tmplLst";
      astring[1] = "spid";
      astring[2] = "grpId";
      astring[3] = "uiExpand";
      astring[4] = "build";
      astring[5] = "bldLvl";
      astring[6] = "animBg";
      astring[7] = "autoUpdateAnimBg";
      astring[8] = "rev";
      astring[9] = "advAuto";
      spr_u2026_ = new sprusca(astring);
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block12: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2026_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u2020_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block12;
                       }
                       case 2: {
                           this.spr_u00AC_ = spresca.spr_u250C__u2158_((Object)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()), (int)11);
                           sprlnga2 = reader;
                           continue block12;
                       }
                       case 3: {
                           this.spr_u201D_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block12;
                       }
                       case 4: {
                           this.spr_u00A7_ = sprfrs.spr_u251E__u2556_((int)sprxts.spr_u251E__u2512_((String)reader.spr_u2540_()));
                           sprlnga2 = reader;
                           continue block12;
                       }
                       case 5: {
                           this.spr_u2021_ = spresca.spr_u250C__u2158_((Object)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()), (int)11);
                           sprlnga2 = reader;
                           continue block12;
                       }
                       case 6: {
                           this.spr_u203B_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block12;
                       }
                       case 7: {
                           this.spr_u2031_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block12;
                       }
                       case 8: {
                           this.spr_u201C_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block12;
                       }
                       case 9: {
                           this.spr_u00B6_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block12;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprtct spr_u2030__u2553_(com.spire.presentation.packages.sprept arg0) {
      com.spire.presentation.packages.sprtct recoveredValue0 = arg0.spr_u253A__u2553_();
      return recoveredValue0;
   }

   public static void spr_u2524__u2554_(com.spire.presentation.packages.sprept arg0, com.spire.presentation.packages.sprtct arg1) {
      arg0.spr_u2514__u2553_((com.spire.presentation.packages.sprtct)(arg1));
      return;
   }

   private void spr_u2514__u2553_(com.spire.presentation.packages.sprtct arg0) {
      this.spr_u203C_ = arg0;
      return;
   }

   private com.spire.presentation.packages.sprtct spr_u253A__u2553_() {
      com.spire.presentation.packages.sprtct recoveredValue0 = ((com.spire.presentation.packages.sprept)(this)).spr_u203C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprnsc.spr_u2156__u201C_((java.lang.String)(("\u0013\u000b0\u001c|\n2\u0000|Y(\b,\t\u0010\u0016([|\u00000\u00001\u00002\u0011|\u0006=\u000b|\u00079E=\u00018\u00008K"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprtct recoveredValue6 = new com.spire.presentation.packages.sprtct();
      ((com.spire.presentation.packages.sprept)(this)).spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.sprtct recoveredValue7 = ((com.spire.presentation.packages.sprept)(this)).spr_u203C_;
      return (com.spire.presentation.packages.sprtct)(recoveredValue7);
   }
}
