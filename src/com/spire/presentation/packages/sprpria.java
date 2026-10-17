package com.spire.presentation.packages;

public final class sprpria {
   public sprdvia spr_u201C_;
   private sprqoa spr_u2018_;
   private int spr_u2020_ = 400;
   private String spr_u2026_;
   private sprrnia spr_u203C_;
   private sprluia spr_u201D_;
   private sprhyia spr_u2031_;

   public int spr_u25A1__u2328__uFEFF__u2014_/* $VF was: spr□⌨﻿— */() {
      return this.spr_u2020_;
   }

   public sprhyia spr_u2502__uFE34_/* $VF was: spr│︴ */() {
      return this.spr_u2031_;
   }

   public sprrnia spr_u2159__u2536_/* $VF was: spr⅙┶ */() {
      return this.spr_u203C_;
   }

   public String spr_u2525__u2021_/* $VF was: spr┥‡ */() {
      return this.spr_u2026_;
   }

   public void spr_u2555__u2122_/* $VF was: spr╕™ */(String s) {
      this.spr_u2026_ = s;
   }

   public sprpria(sprrnia sprrnia) {
      this.spr_u203C_ = sprrnia;
      this.spr_u201D_ = new sprluia(this);
      this.spr_u2031_ = new sprhyia(this);
   }

   public void spr_u2592__u2327__uFEFF__u2014_/* $VF was: spr▒⌧﻿— */(int i) {
      if (i != 32768) {
         String s;
         if ((s = this.spr_u201D_.spr_u2540__u201D_/* $VF was: spr╀” */().spr_u2243__u253B_/* $VF was: spr≃┻ */(sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0014@\t[\u0013]\u001bU\u0015]\u000eZ")))
               != null
            && s.length() >= 2) {
            char[] achar = new char[1];
            boolean flag = true;
            achar[0] = ' ';
            String[] astring;
            if (sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(
                  (astring = sprraia.spr_u25A9__u21C6__uFEFF__u2014_/* $VF was: spr▩⇆﻿— */(s, achar, 2))[0], sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00008\u00110\u0001"), true
               )
               == 0) {
               this.spr_u2018_ = this.spr_u2476__u2327__uFEFF__u2014_/* $VF was: spr⑶⌧﻿— */(astring[1]);
            }
         }
      }
   }

   public sprqoa spr_u253B__u2532_/* $VF was: spr┻┲ */() {
      return this.spr_u2018_;
   }

   public void spr_u2515__u2327__uFEFF__u2014_/* $VF was: spr┕⌧﻿— */(int i) {
      this.spr_u2020_ = i;
   }

   public boolean spr_u25A2__u2327__uFEFF__u2014_/* $VF was: spr▢⌧﻿— */() {
      return this.spr_u2026_ != null;
   }

   public sprluia spr_u2030__uFE3B_/* $VF was: spr‰︻ */() {
      return this.spr_u201D_;
   }

   public sprqoa spr_u2476__u2327__uFEFF__u2014_/* $VF was: spr⑶⌧﻿— */(String s) {
      try {
         String s1 = null;
         String s2 = null;
         int i = -1;
         String s4 = sprszca.spr_u2592__u2534_/* $VF was: spr▒┴ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(sprpkja.spr_u2550__u2444__uFEFF__u2014_/* $VF was: spr═⑄﻿— */(s));
         s2 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s4, (i = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s4, ':')) + 1);
         String s3;
         if ((i = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s3 = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s4, 0, i), '\\')) > 0) {
            s1 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s3, i);
         } else {
            s1 = s3;
         }

         sprqtia sprqtia = new sprqtia(s1, s2);
         String[] astring = new String[0];
         boolean flag = true;
         return new sprivha(sprqtia, astring);
      } catch (RuntimeException runtimeexception) {
         return null;
      }
   }
}
