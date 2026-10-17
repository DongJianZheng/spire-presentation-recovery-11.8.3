package com.spire.presentation.packages;

import java.util.Iterator;

public class sproqs extends sprvzs {
   private sprfts spr_u201C_;
   private long spr_u2018_;
   private int spr_u2020_;
   private sprvrx<sprlss> spr_u2026_;
   public static final int spr_u203C_ = sprhws.spr_u251E__u2512_/* $VF was: spr┞┒ */("f");
   private sprtts spr_u201D_;
   private static final sprusca spr_u2031_;

   public sproqs() {
   }

   public void spr_u00A7__u2554_/* $VF was: spr§╔ */(int i) {
      this.spr_u2020_ = i;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "recolorinfoentry";
      astring[1] = "recolorstate";
      astring[2] = "numcolors";
      spr_u2031_ = new sprusca(astring);
   }

   public sproqs(sprlnga sprlnga) {
      super(sprlnga);
   }

   public int spr_u233A__u2554_/* $VF was: spr⌺╔ */() {
      return this.spr_u2020_;
   }

   public long spr_u25A4__u2555_/* $VF was: spr▤╕ */() {
      return this.spr_u2018_;
   }

   public sprlss[] spr_u257C__u2555_/* $VF was: spr╼╕ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprlss[] asprlss = new sprlss[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprlss[])sprvrx.toArray(asprlss);
   }

   public void spr_u2579__u2555_/* $VF was: spr╹╕ */(long i) {
      this.spr_u2018_ = i;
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

                     sprlss sprlss = null;

                     sproqs sproqs;
                     label39: {
                        try {
                           sprlss = new sprlss(sprlnga);
                        } catch (Exception exception) {
                           sproqs = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        sproqs = this;
                     }

                     sproqs.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprlss);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2020_ = spr_u203C_;
      this.spr_u2026_ = new sprvrx<>();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprtts spr_u2534__u2555_/* $VF was: spr┴╕ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2020_ != spr_u203C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("recolorstate", sprhws.spr_u25CF__u2555_/* $VF was: spr●╕ */(this.spr_u2020_));
      }

      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("numcolors", spruwga.spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */(this.spr_u2018_));

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprlss)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("ppt", sprnmga, "recolorinfoentry");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201C_ = new sprfps(this);
      this.spr_u201D_ = new sprmzs(this);
   }

   public sprfts spr_u2026__u2554_/* $VF was: spr…╔ */() {
      return this.spr_u201C_;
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
                   switch (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u2020_ = sprhws.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 2: {
                           this.spr_u2018_ = spresca.spr_u250C__u2158_((Object)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()), (int)11);
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprlss spr_u215E__u2555_(com.spire.presentation.packages.sproqs arg0) {
      com.spire.presentation.packages.sprlss recoveredValue0 = arg0.spr_u253F__u2555_();
      return recoveredValue0;
   }

   private void spr_u00A7__u2555_(com.spire.presentation.packages.sprlss arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u232E__u2555_(com.spire.presentation.packages.sproqs arg0, com.spire.presentation.packages.sprlss arg1) {
      arg0.spr_u00A7__u2555_((com.spire.presentation.packages.sprlss)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprlss spr_u253F__u2555_() {
      com.spire.presentation.packages.sprlss recoveredValue1 = new com.spire.presentation.packages.sprlss();
      com.spire.presentation.packages.sprlss recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprlss)(recoveredValue2);
   }
}
