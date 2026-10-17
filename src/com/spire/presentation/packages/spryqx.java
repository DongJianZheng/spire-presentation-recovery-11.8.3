package com.spire.presentation.packages;

public class spryqx extends sprvzs {
   public static final String spr_u00AC_ = "";
   private String spr_uFE3B_;
   private sprtwx spr_u203B_;
   public static final String spr_u00A7_ = "";
   public static final String spr_u2046_ = "";
   public static final int spr_u2122_ = 0;
   public static final String spr_u2021_ = "";
   private long spr_u2022_;
   private String spr_u00AE_;
   private String spr_u00A9_;
   public static final String spr_u2019_ = "";
   private static final sprusca spr_u00B6_;
   private String spr_u201C_;
   public static final String spr_u2018_ = "";
   private String spr_u2020_;
   public static final String spr_u2026_ = "";
   public static final sprtwx spr_u203C_ = sprtwx.spr_u2018_;
   private String spr_u201D_;
   private String spr_u2031_;

   public sprtwx spr_u00B6__u2583_/* $VF was: spr¶▃ */() {
      return this.spr_u203B_;
   }

   public void spr_u2513__u2583_/* $VF was: spr┓▃ */(String s) {
      this.spr_u201D_ = s;
   }

   public void spr_u2026__u2583_/* $VF was: spr…▃ */(String s) {
      this.spr_uFE3B_ = s;
   }

   public void spr_u224C__u2512_/* $VF was: spr≌┒ */(String s) {
      this.spr_u00AE_ = s;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public long spr_u2120__u2582_/* $VF was: spr℠▂ */() {
      return this.spr_u2022_;
   }

   public String spr_u253C__u2512_/* $VF was: spr┼┒ */() {
      return this.spr_u2031_;
   }

   public void spr_u2586__u2583_/* $VF was: spr▆▃ */(String s) {
      this.spr_u2031_ = s;
   }

   public spryqx() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */("", s1, "http://schemas.openxmlformats.org/officeDocument/2006/extended-properties");
      if (!"".equals(this.spr_u2031_)) {
         this.spr_u25CF__u2557_/* $VF was: spr●╗ */("", sprnmga, "Template", this.spr_u2031_, false);
      }

      if (!"".equals(this.spr_u00A9_)) {
         this.spr_u25CF__u2557_/* $VF was: spr●╗ */("", sprnmga, "Manager", this.spr_u00A9_, false);
      }

      if (!"".equals(this.spr_u201C_)) {
         this.spr_u25CF__u2557_/* $VF was: spr●╗ */("", sprnmga, "Company", this.spr_u201C_, false);
      }

      if (!"".equals(this.spr_uFE3B_)) {
         this.spr_u25CF__u2557_/* $VF was: spr●╗ */("", sprnmga, "PresentationFormat", this.spr_uFE3B_, false);
      }

      if (this.spr_u2022_ != 0L) {
         this.spr_u25CF__u2557_/* $VF was: spr●╗ */("", sprnmga, "TotalTime", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(this.spr_u2022_), false);
      }

      if (this.spr_u203B_ != spr_u203C_) {
         this.spr_u25CF__u2557_/* $VF was: spr●╗ */("", sprnmga, "SharedDoc", this.spr_u203B_ == sprtwx.spr_u2026_ ? "1" : "0", false);
      }

      if (!"".equals(this.spr_u2020_)) {
         this.spr_u25CF__u2557_/* $VF was: spr●╗ */("", sprnmga, "HyperlinkBase", this.spr_u2020_, false);
      }

      if (!"".equals(this.spr_u201D_)) {
         this.spr_u25CF__u2557_/* $VF was: spr●╗ */("", sprnmga, "Application", this.spr_u201D_, false);
      }

      if (!"".equals(this.spr_u00AE_)) {
         this.spr_u25CF__u2557_/* $VF was: spr●╗ */("", sprnmga, "AppVersion", this.spr_u00AE_, false);
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public String spr_u258C__u2583_/* $VF was: spr▌▃ */() {
      return this.spr_u201D_;
   }

   public String spr_u2556__u2583_/* $VF was: spr╖▃ */() {
      return this.spr_uFE3B_;
   }

   public void spr_u2247__u2583_/* $VF was: spr≇▃ */(sprtwx sprtwx) {
      this.spr_u203B_ = sprtwx;
   }

   public String spr_u2444__u2512_/* $VF was: spr⑄┒ */() {
      return this.spr_u00AE_;
   }

   public void spr_u25A5__u2582_/* $VF was: spr▥▂ */(String s) {
      this.spr_u2020_ = s;
   }

   public void spr_u2523__u2583_/* $VF was: spr┣▃ */(long i) {
      this.spr_u2022_ = i;
   }

   static {
      String[] astring = new String[27];
      boolean flag = true;
      astring[0] = "Template";
      astring[1] = "Manager";
      astring[2] = "Company";
      astring[3] = "Pages";
      astring[4] = "Words";
      astring[5] = "Characters";
      astring[6] = "PresentationFormat";
      astring[7] = "Lines";
      astring[8] = "Paragraphs";
      astring[9] = "Slides";
      astring[10] = "Notes";
      astring[11] = "TotalTime";
      astring[12] = "HiddenSlides";
      astring[13] = "MMClips";
      astring[14] = "ScaleCrop";
      astring[15] = "HeadingPairs";
      astring[16] = "TitlesOfParts";
      astring[17] = "LinksUpToDate";
      astring[18] = "CharactersWithSpaces";
      astring[19] = "SharedDoc";
      astring[20] = "HyperlinkBase";
      astring[21] = "HLinks";
      astring[22] = "HyperlinksChanged";
      astring[23] = "DigSig";
      astring[24] = "Application";
      astring[25] = "AppVersion";
      astring[26] = "DocSecurity";
      spr_u00B6_ = new sprusca(astring);
   }

   public spryqx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public String spr_u222B__u2583_/* $VF was: spr∫▃ */() {
      return this.spr_u00A9_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = "";
      this.spr_u00A9_ = "";
      this.spr_u201C_ = "";
      this.spr_uFE3B_ = "";
      this.spr_u2022_ = 0L;
      this.spr_u203B_ = spr_u203C_;
      this.spr_u2020_ = "";
      this.spr_u201D_ = "";
      this.spr_u00AE_ = "";
   }

   public void spr_u06E9__u250E_/* $VF was: spr۩┎ */(String s) {
      this.spr_u201C_ = s;
   }

   public void spr_u2579__u2583_/* $VF was: spr╹▃ */(String s) {
      this.spr_u00A9_ = s;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;
         int j = !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() ? 1 : 0;
         boolean a = sprlnga.spr_u00A7_/* $VF was: spr§ */();
         int k = sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15 ? 1 : 0;
         boolean l = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s);
         int i1 = i;

         while (i1 != 0 && j != 0 || a) {
            if (k != 0 && l) {
               break;
            }

            int b0 = 0;
            label166: {
               b0 = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
                  switch (spr_u00B6_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     case 0:

                        this.spr_u2031_ = sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
                        if (sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
                           sprlnga = sprlnga;
                           break label166;
                        }

                        for (sprlnga sprlngax = sprlnga;
                           sprlngax.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15;
                           this.spr_u2031_ = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(this.spr_u2031_, sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */())
                        ) {
                           sprlngax = sprlnga;
                           sprlnga.spr_u00A7_/* $VF was: spr§ */();
                        }
                        break;
                     case 1:
                        this.spr_u00A9_ = sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
                        if (sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
                           sprlnga = sprlnga;
                           break label166;
                        }

                        for (sprlnga sprlngax = sprlnga;
                           sprlngax.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15;
                           this.spr_u00A9_ = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(this.spr_u00A9_, sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */())
                        ) {
                           sprlngax = sprlnga;
                           sprlnga.spr_u00A7_/* $VF was: spr§ */();
                        }
                        break;
                     case 2:
                        this.spr_u201C_ = sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
                        if (sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
                           sprlnga = sprlnga;
                           break label166;
                        }

                        for (sprlnga sprlngax = sprlnga;
                           sprlngax.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15;
                           this.spr_u201C_ = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(this.spr_u201C_, sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */())
                        ) {
                           sprlngax = sprlnga;
                           sprlnga.spr_u00A7_/* $VF was: spr§ */();
                        }
                        break;
                     case 3:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 4:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 5:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 6:
                        this.spr_uFE3B_ = sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
                        if (sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
                           sprlnga = sprlnga;
                           break label166;
                        }

                        for (sprlnga sprlngax = sprlnga;
                           sprlngax.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15;
                           this.spr_uFE3B_ = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(this.spr_uFE3B_, sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */())
                        ) {
                           sprlngax = sprlnga;
                           sprlnga.spr_u00A7_/* $VF was: spr§ */();
                        }
                        break;
                     case 7:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 8:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 9:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 10:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 11:
                        sprlnga = sprlnga;
                        sprlnga.spr_u00A7_/* $VF was: spr§ */();
                        this.spr_u2022_ = spruwga.spr_u25A9__u06E9__uFEFF__u2014_/* $VF was: spr▩۩﻿— */(sprlnga.spr_u2540_/* $VF was: spr╀ */());
                        break label166;
                     case 12:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 13:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 14:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 15:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 16:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 17:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 18:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 19:
                        sprlnga.spr_u00A7_/* $VF was: spr§ */();
                        this.spr_u203B_ = spruwga.spr_u250E__u3020_/* $VF was: spr┎〠 */(sprlnga.spr_u2540_/* $VF was: spr╀ */()) ? sprtwx.spr_u2026_ : sprtwx.spr_u2020_;
                        sprlnga = sprlnga;
                        break label166;
                     case 20:
                        this.spr_u2020_ = sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
                        if (sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
                           sprlnga = sprlnga;
                           break label166;
                        }

                        for (sprlnga sprlngax = sprlnga;
                           sprlngax.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15;
                           this.spr_u2020_ = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(this.spr_u2020_, sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */())
                        ) {
                           sprlngax = sprlnga;
                           sprlnga.spr_u00A7_/* $VF was: spr§ */();
                        }
                        break;
                     case 21:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 22:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 23:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     case 24:
                        this.spr_u201D_ = sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
                        if (sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
                           sprlnga = sprlnga;
                           break label166;
                        }

                        for (sprlnga sprlngax = sprlnga;
                           sprlngax.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15;
                           this.spr_u201D_ = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(this.spr_u201D_, sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */())
                        ) {
                           sprlngax = sprlnga;
                           sprlnga.spr_u00A7_/* $VF was: spr§ */();
                        }
                        break;
                     case 25:
                        this.spr_u00AE_ = sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
                        if (sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
                           sprlnga = sprlnga;
                           break label166;
                        }

                        for (sprlnga sprlngax = sprlnga;
                           sprlngax.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15;
                           this.spr_u00AE_ = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(this.spr_u00AE_, sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */())
                        ) {
                           sprlngax = sprlnga;
                           sprlnga.spr_u00A7_/* $VF was: spr§ */();
                        }
                        break;
                     case 26:
                        b0 = 1;
                        sprlnga = sprlnga;
                        break label166;
                     default:
                        b0 = 1;
                  }
               }

               sprlnga = sprlnga;
            }

            j = !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() ? 1 : 0;
            a = sprlnga.spr_u00A7_/* $VF was: spr§ */();
            k = sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15 ? 1 : 0;
            l = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s);
            i1 = b0;
         }
      }
   }

   public String spr_u2020__u2583_/* $VF was: spr†▃ */() {
      return this.spr_u2020_;
   }

   public String spr_u2046__u250E_/* $VF was: spr⁆┎ */() {
      return this.spr_u201C_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }
}
