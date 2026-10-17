package com.spire.presentation.packages;

public class sprhht extends sprvzs {
   private boolean spr_u00AE_;
   private boolean spr_u00A9_;
   private sprset spr_u2019_;
   public static final float spr_u00B6_ = 50.0F;
   private long spr_u201C_;
   public static final boolean spr_u2018_ = false;
   public static final long spr_u2020_ = 1L;
   private float spr_u2026_;
   public static final boolean spr_u203C_ = true;
   private sprvet spr_u201D_;
   private static final sprusca spr_u2031_;

   public float spr_u2531__u2553_/* $VF was: spr┱╓ */() {
      return this.spr_u2026_;
   }

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "cTn";
      astring[1] = "tgtEl";
      astring[2] = "vol";
      astring[3] = "mute";
      astring[4] = "numSld";
      astring[5] = "showWhenStopped";
      spr_u2031_ = new sprusca(astring);
   }

   public void spr_u2593__u2553_/* $VF was: spr▓╓ */(float f) {
      this.spr_u2026_ = f;
   }

   public boolean spr_u2507__u2553_/* $VF was: spr┇╓ */() {
      return this.spr_u00A9_;
   }

   public boolean spr_u2544__u2553_/* $VF was: spr╄╓ */() {
      return this.spr_u00AE_;
   }

   public void spr_u2533__u2554_/* $VF was: spr┳╔ */(boolean i) {
      this.spr_u00AE_ = (boolean)i;
   }

   public long spr_u253F__u2554_/* $VF was: spr┿╔ */() {
      return this.spr_u201C_;
   }

   public sprhht(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2026_ != 50.0F) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "vol", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2026_ * 1000.0F), 14))
         );
      }

      if (this.spr_u00AE_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("mute", this.spr_u00AE_ ? "1" : "0");
      }

      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u201C_, 10) != spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(1L, 10)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("numSld", spruwga.spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */(this.spr_u201C_));
      }

      if (!this.spr_u00A9_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("showWhenStopped", this.spr_u00A9_ ? "1" : "0");
      }

      this.spr_u2019_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cTn");
      this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "tgtEl");
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2019_ = new sprset();
      this.spr_u201D_ = new sprvet();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = 50.0F;
      this.spr_u00AE_ = false;
      this.spr_u201C_ = 1L;
      this.spr_u00A9_ = true;
   }

   public void spr_u2592__u2553_/* $VF was: spr▒╓ */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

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

               sprhht sprhht;
               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprhht = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u201D_ = new sprvet(sprlnga);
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
                        sprhht.spr_u2019_ = new sprset(sprlnga);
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
   }

   public sprvet spr_u2579__u2554_/* $VF was: spr╹╔ */() {
      return this.spr_u201D_;
   }

   public sprhht() {
   }

   public sprset spr_u2541__u2555_/* $VF was: spr╁╕ */() {
      return this.spr_u2019_;
   }

   public void spr_u250B__u2553_/* $VF was: spr┋╓ */(long i) {
      this.spr_u201C_ = i;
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
                   switch (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u2026_ = reader.spr_u2540_().charAt(reader.spr_u2540_().length() - 1) == '%' ? spresca.spr_u25A9__u2157_((Object)spruwga.spr_u2120__u2530_((String)sprraia.spr_u2247__u222B__uFEFF__u2014_((String)reader.spr_u2540_(), (int)0, (int)(reader.spr_u2540_().length() - 1))), (int)14) : (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 1000.0f;
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 3: {
                           this.spr_u00AE_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 4: {
                           this.spr_u201C_ = spresca.spr_u250C__u2158_((Object)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()), (int)11);
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 5: {
                           this.spr_u00A9_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block7;
                       }
                   }
                   break;
               }
           }
       }
}
