package com.spire.presentation.packages;

@sprtea
public class sprgxp {
   public static boolean spr_u2525__u252B_/* $VF was: spr┥┫ */(Object object, Object object1) {
      return (object instanceof sprjeq || object instanceof Integer) && (object1 instanceof sprjeq || object1 instanceof Integer)
         ? (Integer)object == (Integer)object1
         : object.equals(object1);
   }

   public static int spr_u258F__u2523_/* $VF was: spr▏┣ */(sprvfia sprvfia) {
      int i = Integer.MAX_VALUE;
      int j = Integer.MIN_VALUE;
      int k = 0;
      sprhlia[] asprhlia;
      int l = (asprhlia = sprvfia.spr_u25A9__u2030__uFEFF__u2014_/* $VF was: spr▩‰﻿— */()).length;

      int i1;
      for (int k1 = i1 = 0; k1 < l; k1 = ++i1) {
         sprhlia sprhlia;
         if ((sprhlia = asprhlia[i1]).spr_u222D__u250C_/* $VF was: spr∭┌ */() == sprvfia) {
            int j1;
            if ((j1 = (Integer)sprhlia.spr_u2511__u2521_/* $VF was: spr┑┡ */(sprvfia)) > j) {
               j = j1;
            }

            if (j1 < i) {
               i = j1;
            }

            k++;
         }
      }

      return j + 1;
   }

   public static int spr_u2524__u2523_/* $VF was: spr┤┣ */(sprvfia sprvfia, int i) {
      return i;
   }
}
