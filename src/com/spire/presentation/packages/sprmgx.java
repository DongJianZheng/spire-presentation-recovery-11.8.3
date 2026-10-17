package com.spire.presentation.packages;

import java.util.UUID;

public class sprmgx extends sprvzs {
   public static final sprlzia spr_u2020_ = sprlzia.spr_u2026_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   public static final byte spr_u2026_ = sprius.spr_u251E__u2512_/* $VF was: spr┞┒ */("sp");
   private sprlzia spr_u203C_;
   private static final sprusca spr_u201D_;
   private byte spr_u2031_;

   public UUID spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return sprlzia.spr_u252E__u2326__uFEFF__u2014_/* $VF was: spr┮⌦﻿— */(this.spr_u2514__u2579_/* $VF was: spr└╹ */());
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprlzia spr_u2514__u2579_/* $VF was: spr└╹ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprlzia();
      }

      spr_u2020_.spr_u2339__u232B__uFEFF__u2014_/* $VF was: spr⌹⌫﻿— */(this.spr_u203C_);
      this.spr_u2031_ = spr_u2026_;
   }

   public void spr_u2510__u2579_/* $VF was: spr┐╹ */(sprlzia sprlzia) {
      sprlzia.spr_u2339__u232B__uFEFF__u2014_/* $VF was: spr⌹⌫﻿— */(this.spr_u203C_);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (sprlzia.spr_u250C__u232B__uFEFF__u2014_/* $VF was: spr┌⌫﻿— */(this.spr_u203C_, spr_u2020_)) {
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = "{";
         astring[1] = sprraia.spr_u232C__u222B__uFEFF__u2014_/* $VF was: spr⌬∫﻿— */(spruwga.spr_u2018__u21A1__uFEFF__u2014_/* $VF was: spr‘↡﻿— */(this.spr_u203C_.spr_u215C__u2530_/* $VF was: spr⅜┰ */()));
         astring[2] = "}";
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("id", sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }

      if (this.spr_u2031_ != spr_u2026_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("bldStep", sprius.spr_u2511__u2554_/* $VF was: spr┑╔ */(this.spr_u2031_));
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprmgx() {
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

               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public sprmgx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public byte spr_u253D__u2581_/* $VF was: spr┽▁ */() {
      return this.spr_u2031_;
   }

   public void spr_u258D__u2582_/* $VF was: spr▍▂ */(byte i) {
      this.spr_u2031_ = (byte)i;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "id";
      astring[1] = "bldStep";
      spr_u201D_ = new sprusca(astring);
   }

   public void spr_u252F__u2579_/* $VF was: spr┯╹ */(UUID uuid) {
      this.spr_u2510__u2579_/* $VF was: spr┐╹ */(sprlzia.spr_u2505__u2326__uFEFF__u2014_/* $VF was: spr┅⌦﻿— */(uuid));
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
                   switch (spr_u201D_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u203C_ = new sprlzia(reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 1: {
                           this.spr_u2031_ = sprius.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }
}
