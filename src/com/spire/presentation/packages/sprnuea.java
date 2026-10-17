package com.spire.presentation.packages;

public class sprnuea {
   private final sprtyo<Integer, sprqpa> spr_u203C_;
   private final int spr_u201D_;
   private final int spr_u2031_;

   public sprnuea(sprgffa[] asprgffa, int i, int j) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = j;
      this.spr_u203C_ = new sprtyo<>();
      sprgffa[] asprgffa1 = asprgffa;
      int k = asprgffa.length;

      int l;
      for (int i1 = l = 0; i1 < k; i1 = ++l) {
         sprgffa sprgffa;
         if (((sprgffa = asprgffa1[l]).spr_u2507__u2046_/* $VF was: spr┇⁆ */() & 255) == this.spr_u2031_ && (sprgffa.spr_u2154__u06E9_/* $VF was: spr⅔۩ */() & 255) == this.spr_u201D_) {
            this.spr_u203C_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprgffa.spr_u2539__u2018_/* $VF was: spr┹‘ */() & 255, new sprynea());
         } else if ((sprgffa.spr_u2507__u2046_/* $VF was: spr┇⁆ */() & 255) * 2 == this.spr_u2031_ && (sprgffa.spr_u2154__u06E9_/* $VF was: spr⅔۩ */() & 255) == this.spr_u201D_) {
            this.spr_u203C_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprgffa.spr_u2539__u2018_/* $VF was: spr┹‘ */() & 255, new sprfoea());
         } else {
            if ((sprgffa.spr_u2507__u2046_/* $VF was: spr┇⁆ */() & 255) * 2 != this.spr_u2031_ || (sprgffa.spr_u2154__u06E9_/* $VF was: spr⅔۩ */() & 255) * 2 != this.spr_u201D_) {
               throw new spreica(
                  sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0016\u00049\u0013\u0019\f?\u0011,\u00005\u001b2N|73\u0019,\u001b2\u00112\u0000|\u00173\u001a:\u001d;\u0001.\u0015(\u001d3\u001a"
                  ),
                  new sprmmia(
                     sprxra.spr_u2156__u201C_/* $VF was: spr⅖“ */("2r\u001deXa\u0017o\bm\u0016g\u0016vXa\u0017l\u001ek\u001fw\nc\fk\u0017lXl\u0017vXq\rr\bm\nv\u001dfV")
                  )
               );
            }

            this.spr_u203C_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprgffa.spr_u2539__u2018_/* $VF was: spr┹‘ */() & 255, new sprurea());
         }
      }
   }

   public sprqpa spr_u252F__u00A7__uFEFF__u2014_/* $VF was: spr┯§﻿— */(int i) {
      return this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(i);
   }
}
