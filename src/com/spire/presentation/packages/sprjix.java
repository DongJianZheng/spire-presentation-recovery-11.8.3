package com.spire.presentation.packages;

import java.util.Iterator;

public class sprjix extends sprvzs {
   private sprlzia spr_u2020_;
   private sprvrx<sprzwu> spr_u2026_;
   private sprojx spr_u203C_;
   private sprccx spr_u201D_;
   private static final sprusca spr_u2031_;

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprnex(this);
      this.spr_u201D_ = new sprlfx(this);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprlzia();
      }

      sprlzia.spr_u2026_.spr_u2339__u232B__uFEFF__u2014_/* $VF was: spr⌹⌫﻿— */(this.spr_u2020_);
      this.spr_u2026_ = new sprvrx<>();
   }

   public sprjix(sprlnga sprlnga) {
      super(sprlnga);
   }

   public sprzwu[] spr_u2046__u2582_/* $VF was: spr⁆▂ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprzwu[] asprzwu = new sprzwu[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprzwu[])sprvrx.toArray(asprzwu);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */("a", s1, "http://schemas.openxmlformats.org/drawingml/2006/main");
      if (sprnmga.spr_u3027__u2018_/* $VF was: spr〧‘ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships") == null) {
         sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "r", null, "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
      }

      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "{";
      astring[1] = sprraia.spr_u232C__u222B__uFEFF__u2014_/* $VF was: spr⌬∫﻿— */(spruwga.spr_u2018__u21A1__uFEFF__u2014_/* $VF was: spr‘↡﻿— */(this.spr_u2020_.spr_u215C__u2530_/* $VF was: spr⅜┰ */()));
      astring[2] = "}";
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("def", sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprzwu)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "tblStyle");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprccx spr_u2476__u2582_/* $VF was: spr⑶▂ */() {
      return this.spr_u201D_;
   }

   public sprjix() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprojx spr_u251D__u2582_/* $VF was: spr┝▂ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         boolean b0 = false;
         boolean j = !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */();
         boolean a = sprlnga.spr_u00A7_/* $VF was: spr§ */();
         boolean k = sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15;
         boolean l = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s);
         

         while (b0 && j || a) {
            if (k && l) {
               break;
            }

            label68: {
               b0 = false;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
                  switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     case 0:

                        sprzwu sprzwu = null;

                        label57: {
                           try {
                              sprzwu = new sprzwu(sprlnga);
                           } catch (Exception exception) {
                              exception.printStackTrace();
                              break label57;
                           }
                        }

                        this.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprzwu);
                        sprlnga = sprlnga;
                        break label68;
                     default:
                        b0 = true;
                  }
               }

               sprlnga = sprlnga;
            }

            j = !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */();
            a = sprlnga.spr_u00A7_/* $VF was: spr§ */();
            k = sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15;
            l = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s);
            
         }
      }
   }

   public void spr_u253F__u2582_/* $VF was: spr┿▂ */(sprlzia sprlzia) {
      sprlzia.spr_u2339__u232B__uFEFF__u2014_/* $VF was: spr⌹⌫﻿— */(this.spr_u2020_);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "tblStyle";
      astring[1] = "def";
      spr_u2031_ = new sprusca(astring);
   }

   public sprlzia spr_u2440__u2582_/* $VF was: spr⑀▂ */() {
      return this.spr_u2020_;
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
                           this.spr_u2020_ = new sprlzia(reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprzwu spr_u2503__u2582_(com.spire.presentation.packages.sprjix arg0) {
      com.spire.presentation.packages.sprzwu recoveredValue0 = arg0.spr_u2545__u2581_();
      return recoveredValue0;
   }

   public static void spr_u258A__u2582_(com.spire.presentation.packages.sprjix arg0, com.spire.presentation.packages.sprzwu arg1) {
      arg0.spr_uFEFF__u2014__u2582_((com.spire.presentation.packages.sprzwu)(arg1));
      return;
   }

   private void spr_uFEFF__u2014__u2582_(com.spire.presentation.packages.sprzwu arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   private com.spire.presentation.packages.sprzwu spr_u2545__u2581_() {
      com.spire.presentation.packages.sprzwu recoveredValue1 = new com.spire.presentation.packages.sprzwu();
      com.spire.presentation.packages.sprzwu recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprzwu)(recoveredValue2);
   }
}
