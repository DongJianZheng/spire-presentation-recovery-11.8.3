package com.spire.presentation.packages;

public class sprkiu extends sprvzs {
   private boolean spr_u2022_;
   public static final boolean spr_u00AE_ = true;
   private sprtqs spr_u00A9_;
   private sprmyt spr_u2019_;
   public static final boolean spr_u00B6_ = true;
   private boolean spr_u201C_;
   private boolean spr_u2018_;
   private static final sprusca spr_u2020_;
   private boolean spr_u2026_;
   private sprgvs spr_u203C_;
   public static final boolean spr_u201D_ = true;
   public static final boolean spr_u2031_ = true;

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "extLst";
      astring[1] = "sldNum";
      astring[2] = "hdr";
      astring[3] = "ftr";
      astring[4] = "dt";
      spr_u2020_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (!this.spr_u2022_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("sldNum", this.spr_u2022_ ? "1" : "0");
      }

      if (!this.spr_u201C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("hdr", this.spr_u201C_ ? "1" : "0");
      }

      if (!this.spr_u2018_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("ftr", this.spr_u2018_ ? "1" : "0");
      }

      if (!this.spr_u2026_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("dt", this.spr_u2026_ ? "1" : "0");
      }

      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u215E__u2550_/* $VF was: spr⅞═ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public sprkiu() {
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

               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2019_ = new sprmyt(sprlnga);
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

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u00A9_ = new sprugu(this);
      this.spr_u203C_ = new sprlgu(this);
   }

   public sprkiu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public boolean spr_u2526__u254B_/* $VF was: spr┦╋ */() {
      return this.spr_u2026_;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u203C_;
   }

   public void spr_u251A__u2550_/* $VF was: spr┚═ */(boolean i) {
      this.spr_u2022_ = (boolean)i;
   }

   public boolean spr_uFE3C__u254B_/* $VF was: spr︼╋ */() {
      return this.spr_u201C_;
   }

   public boolean spr_u2542__u254B_/* $VF was: spr╂╋ */() {
      return this.spr_u2018_;
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u00A9_;
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u2019_;
   }

   public boolean spr_u252E__u254B_/* $VF was: spr┮╋ */() {
      return this.spr_u2022_;
   }

   public void spr_u2588__u2550_/* $VF was: spr█═ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public void spr_u246B__u2550_/* $VF was: spr⑫═ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2022_ = true;
      this.spr_u201C_ = true;
      this.spr_u2018_ = true;
      this.spr_u2026_ = true;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block7: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2020_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u2022_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 2: {
                           this.spr_u201C_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 3: {
                           this.spr_u2018_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 4: {
                           this.spr_u2026_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block7;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprncu spr_u2580__u2550_(com.spire.presentation.packages.sprkiu arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static void spr_u251F__u2550_(com.spire.presentation.packages.sprkiu arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprmyt recoveredValue0 = (com.spire.presentation.packages.sprmyt)(arg0);
      this.spr_u2019_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprmyt recoveredValue0 = ((com.spire.presentation.packages.sprkiu)(this)).spr_u2019_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprmoo.spr_u2156__u201C_((java.lang.String)(("l\u001bO\f\u0003\u001aM\u0010\u0003IF\rW9P\u0001\u001dUF\u0019F\u0018F\u001bWU@\u0014MUA\u0010\u0003\u0014G\u0011F\u0011\r"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprmyt recoveredValue6 = new com.spire.presentation.packages.sprmyt();
      ((com.spire.presentation.packages.sprkiu)(this)).spr_u2019_ = recoveredValue6;
      com.spire.presentation.packages.sprmyt recoveredValue7 = ((com.spire.presentation.packages.sprkiu)(this)).spr_u2019_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
