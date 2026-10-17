package com.spire.presentation.packages;

public class spryxt extends sprvzs {
   private byte spr_u2122_;
   private sprtqs spr_u2021_;
   public static final byte spr_u2022_ = sprows.spr_u251E__u2512_/* $VF was: spr┞┒ */("full");
   public static final byte spr_u00AE_ = sprdps.spr_u251E__u2512_/* $VF was: spr┞┒ */("obj");
   private long spr_u00A9_;
   private byte spr_u2019_;
   public static final long spr_u00B6_ = 0L;
   private boolean spr_u201C_;
   public static final byte spr_u2018_ = sprkat.spr_u251E__u2512_/* $VF was: spr┞┒ */("horz");
   public static final boolean spr_u2020_ = false;
   private sprgvs spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprmyt spr_u201D_;
   private byte spr_u2031_;

   public long spr_u2021__u2550_/* $VF was: spr‡═ */() {
      return this.spr_u00A9_;
   }

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "extLst";
      astring[1] = "type";
      astring[2] = "orient";
      astring[3] = "sz";
      astring[4] = "idx";
      astring[5] = "hasCustomPrompt";
      spr_u203C_ = new sprusca(astring);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public void spr_u00A9__u2544_/* $VF was: spr©╄ */(byte i) {
      this.spr_u2122_ = (byte)i;
   }

   public void spr_u2501__u2551_/* $VF was: spr━║ */(long i) {
      this.spr_u00A9_ = i;
   }

   public boolean spr_u252C__u2551_/* $VF was: spr┬║ */() {
      return this.spr_u201C_;
   }

   public byte spr_u3020__u2551_/* $VF was: spr〠║ */() {
      return this.spr_u2019_;
   }

   public byte spr_u00A9__u2550_/* $VF was: spr©═ */() {
      return this.spr_u2031_;
   }

   public spryxt() {
   }

   public void spr_u00B6__u2551_/* $VF was: spr¶║ */(byte i) {
      this.spr_u2019_ = (byte)i;
   }

   public byte spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2122_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2021_ = new sprczt(this);
      this.spr_u2026_ = new sprnxt(this);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label50:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label50;
               }

               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u201D_ = new sprmyt(sprlnga);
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

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2026_;
   }

   public void spr_u2013__u2551_/* $VF was: spr–║ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2122_ = spr_u00AE_;
      this.spr_u2031_ = spr_u2018_;
      this.spr_u2019_ = spr_u2022_;
      this.spr_u00A9_ = 0L;
      this.spr_u201C_ = false;
   }

   public spryxt(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2122_ != spr_u00AE_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("type", sprdps.spr_u2511__u2554_/* $VF was: spr┑╔ */(this.spr_u2122_));
      }

      if (this.spr_u2031_ != spr_u2018_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("orient", sprkat.spr_u2511__u2554_/* $VF was: spr┑╔ */(this.spr_u2031_));
      }

      if (this.spr_u2019_ != spr_u2022_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("sz", sprows.spr_u2511__u2554_/* $VF was: spr┑╔ */(this.spr_u2019_));
      }

      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u00A9_, 10) != spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(0L, 10)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("idx", spruwga.spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */(this.spr_u00A9_));
      }

      if (this.spr_u201C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("hasCustomPrompt", this.spr_u201C_ ? "1" : "0");
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2021_;
   }

   public void spr_u2513__u2551_/* $VF was: spr┓║ */(byte i) {
      this.spr_u2031_ = (byte)i;
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u201D_;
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
                       case 1: {
                           this.spr_u2122_ = sprdps.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 2: {
                           this.spr_u2031_ = sprkat.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 3: {
                           this.spr_u2019_ = sprows.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 4: {
                           this.spr_u00A9_ = spresca.spr_u250C__u2158_((Object)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()), (int)11);
                           sprlnga2 = reader;
                           continue block8;
                       }
                       case 5: {
                           this.spr_u201C_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block8;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprncu spr_u2588__u2551_(com.spire.presentation.packages.spryxt arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static void spr_u2520__u2551_(com.spire.presentation.packages.spryxt arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprmyt recoveredValue0 = (com.spire.presentation.packages.sprmyt)(arg0);
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprmyt recoveredValue0 = ((com.spire.presentation.packages.spryxt)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sproqda.spr_u2156__u201C_((java.lang.String)(("Ltoc#um\u007f#&fbwVpn=:fvfwftw:`{m:a\u007f#{g~f~-"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprmyt recoveredValue6 = new com.spire.presentation.packages.sprmyt();
      ((com.spire.presentation.packages.spryxt)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprmyt recoveredValue7 = ((com.spire.presentation.packages.spryxt)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
