package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.List;

public abstract class sprggr {
   public static final int spr_u2026_ = 0;
   private spralq spr_u203C_ = new spralq();
   private spralq spr_u201D_ = new spralq();
   public static final String spr_u2031_ = ".notdef";

   public int spr_u250F__u252C_/* $VF was: spr┏┬ */(String s) {
      return this.spr_u203C_.containsKey(s) ? ((int[])this.spr_u203C_.get(s))[0] : 0;
   }

   public int[] spr_u2514__u252C_/* $VF was: spr└┬ */() {
      sprwvn sprwvn = new sprwvn();
      Iterator a;
      Iterator iterator1 = a = this.spr_u201D_.keySet().iterator();

      while (iterator1.hasNext()) {
         int ax = (Integer)a.next();
         iterator1 = a;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, ax);
      }

      int[] aint1 = new int[0];
      int i1 = 1;
      int[] aint = aint1;
      List list = sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn);

      int ax;
      for (int k = ax = 0; k < list.size(); k = ax) {
         int l = ax;
         i1 = (Integer)list.get(ax);
         ax++;
         aint[l] = i1;
      }

      return aint;
   }

   public String[] spr_u2476__u252C_/* $VF was: spr⑶┬ */(int i) {
      if (!this.spr_u201D_.containsKey(i)) {
         String[] astring1 = new String[1];
         boolean flag = true;
         astring1[0] = ".notdef";
         return astring1;
      }

      sprwvn a;
      String[] astring2 = new String[(a = (sprwvn)this.spr_u201D_.get(i)).size()];
      boolean flag1 = true;
      String[] astring = astring2;

      int ax;
      for (int k = ax = 0; k < a.size(); k = ax) {
         int l = ax;
         String s = (String)a.get(ax);
         ax++;
         astring[l] = s;
      }

      return astring;
   }

   public int[] spr_u2585__u252C_/* $VF was: spr▅┬ */(String s) {
      if (this.spr_u203C_.containsKey(s)) {
         return (int[])this.spr_u203C_.get(s);
      }

      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = 0;
      return aint;
   }

   public void spr_u2522__u252D_/* $VF was: spr┢┭ */(String s, int... aint) {
      this.spr_u203C_.put(s, aint);
      int[] a = aint;
      int i = a.length;

      int ax;
      for (int l = ax = 0; l < i; l = ax) {
         int axx = a[ax];
         if (!this.spr_u201D_.containsKey(axx)) {
            this.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(axx, new sprwvn());
         }

         Object object = this.spr_u201D_.get(axx);
         ax++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */((sprwvn)object, s);
      }
   }

   public String spr_u2518__u251D_/* $VF was: spr┘┝ */(int i) {
      return this.spr_u201D_.containsKey(i) ? (String)((sprwvn)this.spr_u201D_.get(i)).get(0) : ".notdef";
   }
}
