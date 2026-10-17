package com.spire.presentation.packages;

import java.net.URI;

public class sprshha {
   private String spr_u00A9_;
   private int spr_u2019_;
   private sprspga spr_u00B6_;
   private String spr_u201C_;
   private String spr_u2018_;
   private String spr_u2020_;
   private String spr_u2026_;
   private String spr_u203C_;
   private String spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public boolean equals(Object object) {
      return object == null ? false : this.spr_u215D__u21A0__uFEFF__u2014_/* $VF was: spr⅝↠﻿— */().equals(object.toString());
   }

   @Override
   public String toString() {
      sprghha sprghha;
      (sprghha = new sprghha()).spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2020_);
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprspga.spr_u2513__uFE34__uFEFF__u2014_/* $VF was: spr┓︴﻿— */(this.spr_u2020_));
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2018_, sprraia.spr_u201D_)) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2018_);
         if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201C_, sprraia.spr_u201D_)) {
            String[] astring1 = new String[2];
            boolean flag1 = true;
            astring1[0] = ":";
            astring1[1] = this.spr_u201C_;
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1));
         }

         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('@');
      }

      if (this.spr_u203C_.length() > 0) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u203C_);
         if (this.spr_u2019_ > 0) {
            String[] astring = new String[2];
            boolean flag = true;
            astring[0] = ":";
            astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(this.spr_u2019_);
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
         }
      }

      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2026_, sprraia.spr_u201D_)
         && sprghha.spr_u2326__u21C7__uFEFF__u2014_/* $VF was: spr⌦⇇﻿— */(sprghha.spr_u2031__u2013_/* $VF was: spr‱– */() - 1) != '/'
         && this.spr_u2026_.length() > 0
         && this.spr_u2026_.charAt(0) != '/') {
         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('/');
      }

      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u2026_);
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u00A9_);
      sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u201D_);
      return sprghha.toString();
   }

   public String spr_u222C__u2533_/* $VF was: spr∬┳ */() {
      return this.spr_u2020_;
   }

   public sprshha() {
      this.spr_u2578__u21A0__uFEFF__u2014_/* $VF was: spr╸↠﻿— */(sprspga.spr_u2026_, sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019(\u0016&\u0019/\u001a4\u0001"), -1, sprraia.spr_u201D_, sprraia.spr_u201D_);
   }

   public sprshha(String s, String s1) {
      this.spr_u2578__u21A0__uFEFF__u2014_/* $VF was: spr╸↠﻿— */(s, s1, -1, sprraia.spr_u201D_, sprraia.spr_u201D_);
   }

   public String spr_u257D__u250C_/* $VF was: spr╽┌ */() {
      return this.spr_u2018_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4;
      int i2 = 4 << 4 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public URI spr_u250A__u21C7_/* $VF was: spr┊⇇ */() {
      return sprspga.spr_u258C__u2023__uFEFF__u2014_/* $VF was: spr▌‣﻿— */(this.spr_u215D__u21A0__uFEFF__u2014_/* $VF was: spr⅝↠﻿— */());
   }

   public void spr_u2557__u21AE__uFEFF__u2014_/* $VF was: spr╗↮﻿— */(String s) {
      this.spr_u201D_ = s;
      sprshha sprshha;
      if (this.spr_u201D_ == null) {
         sprshha = this;
         this.spr_u201D_ = sprraia.spr_u201D_;
      } else {
         if (this.spr_u201D_.length() > 0) {
            String[] astring = new String[2];
            boolean flag = true;
            astring[0] = "#";
            astring[1] = sprraia.spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(s, sprpoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("7#!"), "#");
            this.spr_u201D_ = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         }

         sprshha = this;
      }

      sprshha.spr_u2031_ = true;
   }

   public sprshha(String s) {
      if (s == null) {
         throw new sprkyja(sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00005\u001c\u0014\u00015\u001c)\u0012"));
      }

      sprspga sprspga = null;
      sprspga[] asprspga1 = new sprspga[1];
      boolean flag1 = true;
      asprspga1[0] = sprspga;
      sprspga[] asprspga = asprspga1;
      boolean flag = sprspga.spr_u254B__u2022__uFEFF__u2014_/* $VF was: spr╋•﻿— */(s, 1, asprspga);
      sprspga = asprspga[0];
      if (flag) {
         this.spr_u25A1__u21AE__uFEFF__u2014_/* $VF was: spr□↮﻿— */(sprspga);
      } else if (!sprraia.spr_u2594__u21C6__uFEFF__u2014_/* $VF was: spr▔⇆﻿— */(s, sprspga.spr_u2326_)) {
         String[] astring = new String[3];
         boolean flag2 = true;
         astring[0] = sprspga.spr_u2026_;
         astring[1] = sprspga.spr_u2326_;
         astring[2] = s;
         this.spr_u25A1__u21AE__uFEFF__u2014_/* $VF was: spr□↮﻿— */(new sprspga(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring)));
      } else {
         throw new sprpgha();
      }
   }

   public sprshha(URI uri) {
      this(sprspga.spr_u3027__u2023__uFEFF__u2014_/* $VF was: spr〧‣﻿— */(uri));
   }

   public sprshha(String s, String s1, int i) {
      this.spr_u2578__u21A0__uFEFF__u2014_/* $VF was: spr╸↠﻿— */(s, s1, i, sprraia.spr_u201D_, sprraia.spr_u201D_);
   }

   public sprshha(sprspga sprspga) {
      this.spr_u25A1__u21AE__uFEFF__u2014_/* $VF was: spr□↮﻿— */(sprspga);
   }

   public void spr_u203C__u2504_/* $VF was: spr‼┄ */(String s) {
      this.spr_u201C_ = s == null ? sprraia.spr_u201D_ : s;
   }

   @Override
   public int hashCode() {
      return this.spr_u215D__u21A0__uFEFF__u2014_/* $VF was: spr⅝↠﻿— */().hashCode();
   }

   public void spr_u258C__u21A0__uFEFF__u2014_/* $VF was: spr▌↠﻿— */(String s) {
      if (s == null) {
         s = sprraia.spr_u201D_;
      }

      int i;
      if ((i = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, ':')) != -1) {
         s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i);
      }

      this.spr_u2020_ = sprraia.spr_u2155__u21C6__uFEFF__u2014_/* $VF was: spr⅕⇆﻿— */(s);
      this.spr_u2031_ = true;
   }

   public String spr_u233C__u224B_/* $VF was: spr⌼≋ */() {
      return this.spr_u2026_;
   }

   public sprshha(String s, String s1, int i, String s2) {
      this.spr_u2578__u21A0__uFEFF__u2014_/* $VF was: spr╸↠﻿— */(s, s1, i, s2, sprraia.spr_u201D_);
   }

   public void spr_u06E9__u21AE__uFEFF__u2014_/* $VF was: spr۩↮﻿— */(String s) {
      sprshha sprshha;
      if (s != null && s.length() != 0) {
         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = sprpoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("-");
         astring[1] = s;
         this.spr_u00A9_ = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         sprshha = this;
      } else {
         sprshha = this;
         this.spr_u00A9_ = sprraia.spr_u201D_;
      }

      sprshha.spr_u2031_ = true;
   }

   public String spr_u2522_/* $VF was: spr┢ */() {
      return this.spr_u201C_;
   }

   public void spr_u2544__u21A0__uFEFF__u2014_/* $VF was: spr╄↠﻿— */(int i) {
      if (i < -1) {
         throw new sprawja("value");
      }

      this.spr_u2019_ = i;
      this.spr_u2031_ = true;
   }

   public int spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */() {
      return this.spr_u2019_;
   }

   public String spr_u25A2__u2022__uFEFF__u2014_/* $VF was: spr▢•﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_u258D__u215C_/* $VF was: spr▍⅜ */(String s) {
      sprshha sprshha;
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         sprshha = this;
         this.spr_u203C_ = sprraia.spr_u201D_;
      } else if (sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, ':') != -1 && s.charAt(0) != '[') {
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = "[";
         astring[1] = s;
         astring[2] = "]";
         this.spr_u203C_ = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         sprshha = this;
      } else {
         sprshha = this;
         this.spr_u203C_ = s;
      }

      sprshha.spr_u2031_ = true;
   }

   public String spr_u25A1__u2023__uFEFF__u2014_/* $VF was: spr□‣﻿— */() {
      return this.spr_u00A9_;
   }

   public void spr_u2515__u2553_/* $VF was: spr┕╓ */(String s) {
      sprshha sprshha;
      if (s != null && s.length() != 0) {
         sprshha = this;
         this.spr_u2026_ = sprspga.spr_u232E__uFE34__uFEFF__u2014_/* $VF was: spr⌮︴﻿— */(s.replace('\\', '/'), sprspga.spr_u222C_);
      } else {
         sprshha = this;
         this.spr_u2026_ = "/";
      }

      sprshha.spr_u2031_ = true;
   }

   public String spr_u250E__u215D_/* $VF was: spr┎⅝ */() {
      return this.spr_u203C_;
   }

   public sprspga spr_u215D__u21A0__uFEFF__u2014_/* $VF was: spr⅝↠﻿— */() {
      if (!this.spr_u2031_) {
         return this.spr_u00B6_;
      }

      this.spr_u00B6_ = new sprspga(this.toString());
      this.spr_u203C_ = this.spr_u00B6_.spr_u250E__u215D_/* $VF was: spr┎⅝ */();
      this.spr_u2026_ = this.spr_u00B6_.spr_u203B__u2512_/* $VF was: spr※┒ */();
      this.spr_u2031_ = false;
      return this.spr_u00B6_;
   }

   public void spr_u257B__u2590_/* $VF was: spr╻▐ */(String s) {
      this.spr_u2018_ = s == null ? sprraia.spr_u201D_ : s;
      this.spr_u2031_ = true;
   }

   public sprshha(String s, String s1, int i, String s2, String s3) {
      this.spr_u2578__u21A0__uFEFF__u2014_/* $VF was: spr╸↠﻿— */(s, s1, i, s2, s3);
   }

   private void spr_u2578__u21A0__uFEFF__u2014_(String arg0, String arg1, int arg2, String arg3, String arg4) {
      this.spr_u2031_ = true;
      this.spr_u258C__u21A0__uFEFF__u2014_(arg0);
      this.spr_u258D__u215C_(arg1);
      this.spr_u2544__u21A0__uFEFF__u2014_(arg2);
      this.spr_u2515__u2553_(arg3);
      this.spr_u00A9_ = sprraia.spr_u201D_;
      this.spr_u201D_ = sprraia.spr_u201D_;
      this.spr_u2515__u2553_(arg3);
      this.spr_u2018_ = sprraia.spr_u201D_;
      this.spr_u201C_ = sprraia.spr_u201D_;
      if (!sprraia.spr_u2551__u2540_(arg4)) {
         if (arg4.charAt(0) == '#') {
            this.spr_u2557__u21AE__uFEFF__u2014_(sprraia.spr_u00A7__u222B__uFEFF__u2014_(arg4, 0, 1));
         } else if (arg4.charAt(0) == '?') {
            this.spr_u06E9__u21AE__uFEFF__u2014_(sprraia.spr_u00A7__u222B__uFEFF__u2014_(arg4, 0, 1));
         } else {
            throw new sprquha(sprsfy.spr_u2156__u201C_("\"\r3\u0007&#&\u00192\u0010"));
         }
      }
   }

   private void spr_u25A1__u21AE__uFEFF__u2014_(sprspga arg0) {
      this.spr_u2578__u21A0__uFEFF__u2014_(arg0.spr_u222C__u2533_(), arg0.spr_u250E__u215D_(), arg0.spr_u253E__u2023__uFEFF__u2014_(), arg0.spr_u203B__u2512_(), sprraia.spr_u201D_);
      this.spr_u201D_ = arg0.spr_u25A2__u2022__uFEFF__u2014_();
      this.spr_u00A9_ = arg0.spr_u25A1__u2023__uFEFF__u2014_();
      this.spr_u2018_ = arg0.spr_u2509__uFE34__uFEFF__u2014_();
      int var2;
      if ((var2 = sprraia.spr_u2522__u21C6__uFEFF__u2014_(this.spr_u2018_, ':')) != -1) {
         this.spr_u201C_ = sprraia.spr_u2545__u222B__uFEFF__u2014_(this.spr_u2018_, var2 + 1);
         this.spr_u2018_ = sprraia.spr_u2247__u222B__uFEFF__u2014_(this.spr_u2018_, 0, var2);
      } else {
         this.spr_u201C_ = sprraia.spr_u201D_;
      }
   }
}
