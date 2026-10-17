package com.spire.presentation.packages;

import java.util.Iterator;

public class sprmtt extends sprvzs {
   private sprvrx<String> spr_u201D_;
   private static final sprusca spr_u2031_;

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      Iterator a;
      Iterator iterator1 = a = this.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         String ax = (String)a.next();
         iterator1 = a;
         this.spr_u25CF__u2557_/* $VF was: spr●╗ */("p", sprnmga, "attrName", ax, false);
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = new sprvrx<>();
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "attrName";
      spr_u2031_ = new sprusca(astring);
   }

   public void spr_u250C__u2553_/* $VF was: spr┌╓ */(String s) {
      this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s);
   }

   public sprmtt() {
   }

   public String[] spr_u2513__u2553_/* $VF was: spr┓╓ */() {
      sprvrx sprvrx = this.spr_u201D_;
      String[] astring = new String[0];
      boolean flag = true;
      return (java.lang.String[])sprvrx.toArray(astring);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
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

                     String a = sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */();
                     if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
                        for (sprlnga sprlngax = sprlnga;
                           sprlngax.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15;
                           a = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(a, sprlnga.spr_u251F__u2446_/* $VF was: spr┟⑆ */())
                        ) {
                           sprlnga.spr_u00A7_/* $VF was: spr§ */();
                           sprlngax = sprlnga;
                        }

                        this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(a);
                     }
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public sprmtt(sprlnga sprlnga) {
      super(sprlnga);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }
}
