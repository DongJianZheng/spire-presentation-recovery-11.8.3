package com.spire.presentation.packages;

public abstract class spruofa {
   private sprvfia spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 1;
      int l1 = 4 << 4 ^ 5 << 1;
      int i2 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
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

   public boolean spr_u2510__u201C__uFEFF__u2014_/* $VF was: spr┐“﻿— */() {
      boolean flag = false;

      try {
         this.spr_u2546__u2019__uFEFF__u2014_/* $VF was: spr╆’﻿— */();
         return flag;
      } catch (sprcqq sprcqq) {
         if (sprcqq.spr_u2583_/* $VF was: spr▃ */() != this.spr_u2031_) {
            throw sprcqq;
         }

         flag = true;
      } catch (Exception exception) {
         flag = true;
         return true;
      } catch (OutOfMemoryError outofmemoryerror) {
         flag = true;
      }

      return flag;
   }

   public abstract void spr_u2546__u2019__uFEFF__u2014_/* $VF was: spr╆’﻿— */();

   public spruofa(sprvfia sprvfia) {
      if (sprvfia == null) {
         throw new sprkyja(sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("%3#.0?)$.\u001f9;%"));
      }

      this.spr_u2031_ = sprvfia;
   }

   public void spr_u252A__u2019__uFEFF__u2014_/* $VF was: spr┪’﻿— */(sprvfia sprvfia) {
      if (sprvfia == null) {
         throw new sprkyja(sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9,\u001f1\f \u0015;\u0012\u0000\u0005$\u0019"));
      }

      if (sprvfia != this.spr_u2031_) {
         this.spr_u2031_ = sprvfia;
      }
   }

   public sprvfia spr_u2339__u201C__uFEFF__u2014_/* $VF was: spr⌹“﻿— */() {
      return this.spr_u2031_;
   }
}
