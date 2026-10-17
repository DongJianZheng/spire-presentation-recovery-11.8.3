package com.spire.presentation.packages;

import java.util.Iterator;

public class sprywha {
   private sprvrx<String> spr_u201D_ = new sprvrx<>();
   private String spr_u2031_ = "(\\()([\\w|\\W]*)(\\))";

   public boolean spr_u253C__u21C6__uFEFF__u2014_/* $VF was: spr┼⇆﻿— */(String s) {
      sprmuha sprmuhax = sprmvha.spr_u252F__u203B__uFEFF__u2014_/* $VF was: spr┯※﻿— */(this.spr_u2031_).spr_u2512__u222B__uFEFF__u2014_/* $VF was: spr┒∫﻿— */(s);
      boolean flag = false;
      sprmuha sprmuhax__local12_15 = sprmuhax;

      while (sprmuhax__local12_15.spr_u2523__u21C6__uFEFF__u2014_/* $VF was: spr┣⇆﻿— */()) {
         flag = true;
         sprmuhax__local12_15 = sprmuhax__local12_15;
         String s1 = sprmuhax__local12_15.spr_uFE3C__u2019_/* $VF was: spr︼’ */();
         this.spr_u201D_.add(s1);
      }

      return flag;
   }

   public sprvrx<String> spr_u2447__u222B__uFEFF__u2014_/* $VF was: spr⑇∫﻿— */() {
      return this.spr_u201D_;
   }

   public static void main(String[] astring) {
      String s = sprqnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("2-1-0,Z");
      sprywha sprywha = new sprywha();
      System.out.println(sprywha.spr_u253C__u21C6__uFEFF__u2014_/* $VF was: spr┼⇆﻿— */(s));
      sprvrx sprvrx = sprywha.spr_u2447__u222B__uFEFF__u2014_/* $VF was: spr⑇∫﻿— */();
      int i = 0;

      Iterator iterator;
      for (Iterator iterator1 = iterator = sprvrx.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         String s1 = (String)iterator.next();
         System.out.println(++i + " " + s1);
      }
   }
}
