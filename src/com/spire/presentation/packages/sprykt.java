package com.spire.presentation.packages;

public class sprykt extends sprvzs {
   private int spr_u2019_;
   public static final boolean spr_u00B6_ = true;
   private String spr_u201C_;
   public static final int spr_u2018_ = sprhps.spr_u251E__u2512_/* $VF was: spr┞┒ */("allAtOnce");
   private boolean spr_u2020_;
   private boolean spr_u2026_;
   private static final sprusca spr_u203C_;
   public static final boolean spr_u201D_ = false;
   private long spr_u2031_;

   public void spr_u25A5__u2554_/* $VF was: spr▥╔ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public boolean spr_u2159__u2554_/* $VF was: spr⅙╔ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public long spr_u222B__u2554_/* $VF was: spr∫╔ */() {
      return this.spr_u2031_;
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "spid";
      astring[1] = "grpId";
      astring[2] = "uiExpand";
      astring[3] = "bld";
      astring[4] = "animBg";
      spr_u203C_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("spid", this.spr_u201C_);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("grpId", spruwga.spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */(this.spr_u2031_));
      if (this.spr_u2026_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("uiExpand", this.spr_u2026_ ? "1" : "0");
      }

      if (this.spr_u2019_ != spr_u2018_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("bld", sprhps.spr_u25CF__u2555_/* $VF was: spr●╕ */(this.spr_u2019_));
      }

      if (!this.spr_u2020_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("animBg", this.spr_u2020_ ? "1" : "0");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public sprykt() {
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label36:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label36;
               }

               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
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
      this.spr_u2031_ = i;
   }

   public String spr_u25CD__u2555_/* $VF was: spr◍╕ */() {
      return this.spr_u201C_;
   }

   public void spr_u2580__u2555_/* $VF was: spr▀╕ */(String s) {
      this.spr_u201C_ = s;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = false;
      this.spr_u2019_ = spr_u2018_;
      this.spr_u2020_ = true;
   }

   public boolean spr_u25A2__u2555_/* $VF was: spr▢╕ */() {
      return this.spr_u2026_;
   }

   public void spr_u2522__u2555_/* $VF was: spr┢╕ */(int i) {
      this.spr_u2019_ = i;
   }

   public int spr_u2533__u2555_/* $VF was: spr┳╕ */() {
      return this.spr_u2019_;
   }

   public void spr_u2587__u2555_/* $VF was: spr▇╕ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public sprykt(sprlnga sprlnga) {
      super(sprlnga);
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
                   switch (spr_u203C_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u201C_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 1: {
                           this.spr_u2031_ = spresca.spr_u250C__u2158_((Object)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()), (int)11);
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 2: {
                           this.spr_u2026_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 3: {
                           this.spr_u2019_ = sprhps.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 4: {
                           this.spr_u2020_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block8;
                       }
                   }
                   break;
               }
           }
       }
}
