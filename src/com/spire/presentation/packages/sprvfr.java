package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

public class sprvfr implements sprww {
   private sprwvn spr_u2031_ = new sprwvn();

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public sprfdr spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprfdr)this.spr_u2031_.get(i);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   public boolean spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq spralq) {
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         if (!((sprfdr)iterator.next()).spr_u201D_.spr_u2526__u253A_/* $VF was: spr┦┺ */(spralq)) {
            return false;
         }
      }

      return true;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public int spr_u2159__u2539_/* $VF was: spr⅙┹ */(sprfdr sprfdr) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprfdr);
   }

   public int spr_u2328__u253A_/* $VF was: spr⌨┺ */(sprhfr sprhfr) {
      return 0;
   }

   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
         new sprwvn();
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);

         Iterator a;
         for (Iterator iterator1 = a = this.iterator(); iterator1.hasNext(); iterator1 = a) {
            ((sprfdr)a.next()).spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "cond", s1);
         }
      }
   }

   public void spr_u215C__u2505_/* $VF was: spr⅜┅ */(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_), aobject, i);
   }

   @Override
   public int size() {
      return this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) throws DocumentReadException {
      sprhfr sprhfrx;
      sprhfr sprhfrx__local76_14 = sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1);
      this.spr_u2031_.clear();
      if (sprhfrx__local76_14 != null) {
         Iterator iterator = sprhfrx__local76_14.iterator();

         label26:
         while (true) {
            Iterator iterator1 = iterator;

            while (iterator1.hasNext()) {
               sprhfr sprhfrxxx;
               if ((sprhfrxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) == null) {
                  continue label26;
               }

               if (!"cond".equals(sprhfrxxx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  iterator1 = iterator;
               } else {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprfdr(sprhfrxxx));
                  iterator1 = iterator;
               }
            }

            return;
         }
      }
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }
}
