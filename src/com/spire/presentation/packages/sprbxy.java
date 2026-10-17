package com.spire.presentation.packages;


import com.spire.presentation.packages.sprnxga;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprqwq;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprwzy;
import com.spire.presentation.packages.sprywq;
import java.util.ArrayList;
import java.util.Iterator;

public class sprbxy extends sprqwq {
   private sprnxga spr_u201D_ = null;
   public static String spr_u2031_ = "Relationships";

   public sprwzy[] spr_u253B__u2590_/* $VF was: spr┻▐ */(String s) {
      sprwvn sprwvn = new sprwvn();
      sprnxga sprnxga = this.spr_u252E__u258F_/* $VF was: spr┮▏ */();
      if (s.indexOf(47) < 0) {
         Iterator iterator = sprnxga.iterator();

         while (iterator.hasNext()) {
            sprwzy a;
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprwzy)iterator.next()).spr_u2583_/* $VF was: spr▃ */(), s)) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
            }
         }
      } else {
         Iterator iterator1 = sprnxga.iterator();

         while (iterator1.hasNext()) {
            sprwzy sprwzy;
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprwzy = (sprwzy)iterator1.next()).spr_u258F__u258F_/* $VF was: spr▏▏ */(), s)) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprwzy);
            }
         }
      }

      return (sprwzy[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn), sprwzy.class);
   }

   public sprbxy(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public sprwzy spr_u251A_/* $VF was: spr┚ */(String s) {
      Iterator iterator = this.spr_u252E__u258F_/* $VF was: spr┮▏ */().iterator();

      while (iterator.hasNext()) {
         sprwzy a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprwzy)iterator.next()).spr_u2539__u2018_/* $VF was: spr┹‘ */(), s)) {
            return a;
         }
      }

      return null;
   }

   private /* synthetic */ sprnxga spr_u252E__u258F_() {
        if (this.spr_u201D_ == null) {
            this.spr_u201D_ = this.spr_u2545__u253B_(sprwzy.spr_u201D_);
        }
        return this.spr_u201D_;
    }
}
