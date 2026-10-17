package com.spire.presentation.packages;

import java.util.Iterator;

public class sprmyt extends sprncu {
   private sprsha spr_u2020_;
   private boolean spr_u2026_;
   private sprvrx<sprpiu> spr_u203C_;
   public static final boolean spr_u201D_ = false;
   private static final sprusca spr_u2031_;

   @Override
   public boolean spr_u2513__u254B_/* $VF was: spr┓╋ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2020_ = new sproiu(this);
   }

   public sprmyt() {
   }

   @Override
   public sprncu spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return new sprmyt();
   }

   @Override
   public void spr_u2446__u254B_/* $VF was: spr⑆╋ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = false;
      this.spr_u203C_ = new sprvrx<>();
   }

   @Override
   public sproau[] spr_u233A__u2550_/* $VF was: spr⌺═ */() {
      sprvrx sprvrx = this.spr_u203C_;
      sprpiu[] asprpiu = new sprpiu[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sproau[])sprvrx.toArray(asprpiu);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2026_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("mod", this.spr_u2026_ ? "1" : "0");
      }

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprpiu)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "ext");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "ext";
      astring[1] = "mod";
      spr_u2031_ = new sprusca(astring);
   }

   public sprmyt(sprlnga sprlnga) {
      super(sprlnga);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         while (i != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */()) {
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)) {
               break;
            }

            i = 0;
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     sprpiu sprpiu = null;

                     sprmyt sprmyt;
                     label39: {
                        try {
                           sprpiu = new sprpiu(sprlnga);
                        } catch (Exception exception) {
                           sprmyt = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        sprmyt = this;
                     }

                     sprmyt.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprpiu);
                     i = 1;
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   @Override
   public sprsha spr_u2529__u254B_/* $VF was: spr┩╋ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block4: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u2026_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sproau spr_u2521__u254B_(com.spire.presentation.packages.sprmyt arg0) {
      com.spire.presentation.packages.sproau recoveredValue0 = arg0.spr_u2554__u2550_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sproau spr_u2554__u2550_() {
      com.spire.presentation.packages.sprpiu recoveredValue1 = new com.spire.presentation.packages.sprpiu();
      com.spire.presentation.packages.sprpiu recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sproau)(recoveredValue2);
   }
}
