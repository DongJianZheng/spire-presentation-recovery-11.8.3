package com.spire.presentation.packages;

@sprrsa
public class sprihja extends spriez {
   private int spr_u2026_;
   public static char[] spr_u203C_;
   private String spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u00A7_/* $VF was: spr§ */() {
      if (this.spr_u201D_ == null) {
         spr_u253C__u2326__uFEFF__u2014_/* $VF was: spr┼⌦﻿— */();
      }

      return this.spr_u2026_ >= this.spr_u2031_ ? -1 : this.spr_u201D_.charAt(this.spr_u2026_++);
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      this.spr_u201D_ = null;
      super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
   }

   @Override
   public String spr_u3004__u233A_/* $VF was: spr〄⌺ */() {
      if (this.spr_u201D_ == null) {
         spr_u253C__u2326__uFEFF__u2014_/* $VF was: spr┼⌦﻿— */();
      }

      if (this.spr_u2026_ >= this.spr_u201D_.length()) {
         return null;
      }

      if (spr_u203C_ == null) {
         char[] achar = new char[2];
         boolean flag1 = true;
         achar[0] = '\n';
         achar[1] = '\r';
         spr_u203C_ = achar;
      }

      int i;
      if ((i = sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(this.spr_u201D_, spr_u203C_, this.spr_u2026_)) == -1) {
         return this.spr_u232C__u2590_/* $VF was: spr⌬▐ */();
      }

      boolean flag = this.spr_u201D_.charAt(i) == '\r' && i + 1 < this.spr_u201D_.length() && this.spr_u201D_.charAt(i + 1) == '\n';
      String s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(this.spr_u201D_, this.spr_u2026_, i - this.spr_u2026_);
      this.spr_u2026_ = i + (flag ? 2 : 1);
      return s;
   }

   public sprihja(String s) {
      if (s == null) {
         throw new sprkyja("s");
      }

      this.spr_u201D_ = s;
      this.spr_u2026_ = 0;
      this.spr_u2031_ = s.length();
   }

   public static void spr_u253C__u2326__uFEFF__u2014_/* $VF was: spr┼⌦﻿— */() {
      throw new sprofia(
         sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0005P\u0018L\u0016p\u0014C\u0015G\u0003"),
         sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\r\u001a \u0015!\u000fn\t+\u001a*[(\t!\u0016n\u001an\u0018\"\u0014=\u001e*[\u001d\u000f<\u0012 \u001c\u001c\u001e/\u001f+\t"
         )
      );
   }

   @Override
   public int spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      if (this.spr_u201D_ == null) {
         spr_u253C__u2326__uFEFF__u2014_/* $VF was: spr┼⌦﻿— */();
      }

      return this.spr_u2026_ >= this.spr_u2031_ ? -1 : this.spr_u201D_.charAt(this.spr_u2026_);
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   @Override
   public String spr_u232C__u2590_/* $VF was: spr⌬▐ */() {
      if (this.spr_u201D_ == null) {
         spr_u253C__u2326__uFEFF__u2014_/* $VF was: spr┼⌦﻿— */();
      }

      String s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(this.spr_u201D_, this.spr_u2026_, this.spr_u2031_ - this.spr_u2026_);
      this.spr_u2026_ = this.spr_u2031_;
      return s;
   }

   @Override
   public int spr_u2532__u2514_/* $VF was: spr┲└ */(@sprbqa @sprkua char[] achar, int i, int j) {
      if (this.spr_u201D_ == null) {
         spr_u253C__u2326__uFEFF__u2014_/* $VF was: spr┼⌦﻿— */();
      }

      if (achar == null) {
         throw new sprkyja(sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0004D\u0017G\u0003"));
      }

      if (achar.length - i < j) {
         throw new sprquha();
      }

      if (i >= 0 && j >= 0) {
         int k;
         sprihja sprihja;
         if (this.spr_u2026_ > this.spr_u2031_ - j) {
            sprihja = this;
            k = this.spr_u2031_ - this.spr_u2026_;
         } else {
            k = j;
            sprihja = this;
         }

         sprraia.spr_u2013__u222B__uFEFF__u2014_/* $VF was: spr–∫﻿— */(sprihja.spr_u201D_, this.spr_u2026_, achar, i, k);
         this.spr_u2026_ += k;
         return k;
      } else {
         throw new sprawja();
      }
   }
}
