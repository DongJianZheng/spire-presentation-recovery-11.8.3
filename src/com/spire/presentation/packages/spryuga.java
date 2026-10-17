package com.spire.presentation.packages;


import com.spire.presentation.packages.sprapha;
import com.spire.presentation.packages.sprcta;
import com.spire.presentation.packages.spriez;
import com.spire.presentation.packages.sprihja;
import com.spire.presentation.packages.sprjeka;
import com.spire.presentation.packages.sprkaha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprufba;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.spryyga;
public class spryuga {
   private boolean spr_u2020_;
   private sprkaha spr_u2026_;
   private sprjeka spr_u203C_ = new sprjeka();
   private boolean spr_u201D_ = true;
   private int spr_u2031_;

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      for (spryuga spryuga = this; spryuga.spr_u203C_.size() > 0; spryuga = this) {
         ((sprkaha)this.spr_u203C_.spr_u2153__u2506_/* $VF was: spr⅓┆ */()).spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      this.spr_u2026_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public int spr_u253D__u2019_/* $VF was: spr┽’ */() {
      return this.spr_u2026_.spr_u253D__u2019_/* $VF was: spr┽’ */();
   }

   public int spr_u2247__u2514_/* $VF was: spr≇└ */() {
      if (this.spr_u2020_) {
         return this.spr_u2031_;
      }

      this.spr_u2031_ = this.spr_u258F__uFE3B__uFEFF__u2014_/* $VF was: spr▏︻﻿— */();
      if (this.spr_u2031_ >= 55296 && this.spr_u2031_ <= 56319) {
         this.spr_u2031_ = 65536 + (this.spr_u2031_ - 55296 << 10);
         int i;
         if ((i = this.spr_u258F__uFE3B__uFEFF__u2014_/* $VF was: spr▏︻﻿— */()) >= 56320 && i <= 57343) {
            this.spr_u2031_ += i - 56320;
         }
      }

      this.spr_u2020_ = true;
      return this.spr_u2031_;
   }

   public int spr_u2579__u2018_/* $VF was: spr╹‘ */() {
      return this.spr_u2026_.spr_u2579__u2018_/* $VF was: spr╹‘ */();
   }

   public void spr_u215B__uFE3B__uFEFF__u2014_/* $VF was: spr⅛︻﻿— */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public void spr_u2122__u215C_/* $VF was: spr™⅜ */(int i) {
      int j;
      if ((j = this.spr_u257E__u2514_/* $VF was: spr╾└ */()) != i) {
         sprvfja sprvfja = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */();
         String s = sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("g>r#a2g\"\"ayv\u007fa\"nyw8\u001e\u007fo\"$w2\" m3l\"\"ayt\u007fa\"nyu8\u001e\u007fo");
         Object[] aobject = new Object[4];
         boolean flag = true;
         aobject[0] = (char)i;
         aobject[1] = i;
         aobject[2] = (char)j;
         aobject[3] = j;
         throw this.spr_u257B__uFE3B__uFEFF__u2014_/* $VF was: spr╻︻﻿— */(sprraia.spr_u252E__u21C6__uFEFF__u2014_/* $VF was: spr┮⇆﻿— */(sprvfja, s, aobject));
      }
   }

   public void spr_u2154__u2031__uFEFF__u2014_/* $VF was: spr⅔‱﻿— */(String s) {
      int i = s.length();

      int j;
      for (int k = j = 0; k < i; k = j) {
         this.spr_u2122__u215C_/* $VF was: spr™⅜ */(s.charAt(j++));
      }
   }

   public boolean spr_u2530__uFE3C__uFEFF__u2014_/* $VF was: spr┰︼﻿— */() {
      return this.spr_u201D_;
   }

   public spryuga(spriez spriez, String s, int i, int j) {
      this.spr_u2026_ = new sprkaha(spriez, s, false, i, j);
   }

   public boolean spr_u252F__uFE3C__uFEFF__u2014_/* $VF was: spr┯︼﻿— */() {
      return this.spr_u203C_.size() > 0;
   }

   public int spr_u257E__u2514_/* $VF was: spr╾└ */() {
      int i = this.spr_u2247__u2514_/* $VF was: spr≇└ */();
      this.spr_u2020_ = false;
      return i;
   }

   public spryuga(spriez spriez, String s) {
      this(spriez, s, 1, 0);
   }

   public void spr_u2584__uFE3C__uFEFF__u2014_/* $VF was: spr▄︼﻿— */(sprapha sprapha) {
      this.spr_u203C_.spr_u252A__u2522_/* $VF was: spr┪┢ */(this.spr_u2026_);
      this.spr_u2026_ = new sprkaha(new sprihja(sprapha.spr_uFE3B__u21AE__uFEFF__u2014_/* $VF was: spr︻↮﻿— */()), sprapha.spr_u2026__u21AE__uFEFF__u2014_/* $VF was: spr…↮﻿— */(), true, 1, 0);
   }

   public String spr_u222E__u253B_/* $VF was: spr∮┻ */() {
      return this.spr_u2026_.spr_u2031_;
   }

   private /* synthetic */ int spr_u258F__uFE3B__uFEFF__u2014_() {
        int n;
        int n2 = n = this.spr_u2026_.spr_u00A7_();
        while (n2 < 0 && this.spr_u203C_.size() > 0) {
            Object object = this.spr_u203C_.spr_u2153__u2506_();
            this.spr_u2026_ = object instanceof sprkaha ? (sprkaha)object : null;
            n2 = this.spr_u2026_.spr_u00A7_();
        }
        return n;
    }

   private com.spire.presentation.packages.spryyga spr_u257B__uFE3B__uFEFF__u2014_(java.lang.String arg0) {
      com.spire.presentation.packages.spryyga recoveredValue3 = new com.spire.presentation.packages.spryyga((java.lang.String)(arg0), (com.spire.presentation.packages.sprcqq)(null), (int)((((com.spire.presentation.packages.spryuga)(this)).spr_u2579__u2018_())), (int)((((com.spire.presentation.packages.spryuga)(this)).spr_u253D__u2019_())));
      return (com.spire.presentation.packages.spryyga)(recoveredValue3);
   }
}
