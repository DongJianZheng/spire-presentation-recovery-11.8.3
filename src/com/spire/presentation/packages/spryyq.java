package com.spire.presentation.packages;

import java.util.Hashtable;
import java.util.Iterator;

public class spryyq {
   private Hashtable<Integer, String> spr_u201D_ = new Hashtable<>();
   private Hashtable<String, String> spr_u2031_ = new Hashtable<>();

   public String spr_u232C__u252C_/* $VF was: spr⌬┬ */() {
      String s = "";

      for (int i : this.spr_u201D_.keySet()) {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, "")) {
            s = this.spr_u201D_.get(i);
         }

         if (i == sprter.spr_u25D1_.spr_u2540_/* $VF was: spr╀ */()
            || i == sprter.spr_u2512__uFEFF__u2014_.spr_u2540_/* $VF was: spr╀ */()
            || i == sprter.spr_u2514_.spr_u2540_/* $VF was: spr╀ */()
            || i == sprter.spr_u3027_.spr_u2540_/* $VF was: spr╀ */()
            || i == sprter.spr_u2046_.spr_u2540_/* $VF was: spr╀ */()) {
            return this.spr_u201D_.get(i);
         }
      }

      return s;
   }

   public static boolean spr_u251F__u252C_/* $VF was: spr┟┬ */(String s, spryyq spryyq) {
      return spryyq != null ? spryyq.equals(s) : s == null;
   }

   public boolean spr_u253F__u252C_/* $VF was: spr┿┬ */(String s) {
      return this.spr_u2031_.containsKey(s);
   }

   public spryyq() {
   }

   public String[] spr_u2582__u252C_/* $VF was: spr▂┬ */() {
      String[] astring1 = new String[this.spr_u2031_.keySet().size()];
      boolean flag = true;
      String[] astring = astring1;
      int i = 0;
      Iterator a;
      Iterator iterator1 = a = this.spr_u2031_.keySet().iterator();

      while (iterator1.hasNext()) {
         String ax = (String)a.next();
         iterator1 = a;
         astring[i++] = ax;
      }

      return astring;
   }

   public static boolean spr_u257C__u252D_/* $VF was: spr╼┭ */(String s, spryyq spryyq) {
      return spryyq != null ? !spryyq.equals(s) : s != null;
   }

   public spryyq(String s) {
      this.spr_u2528__u252C_/* $VF was: spr┨┬ */(s, sprter.spr_u25D1_.spr_u2540_/* $VF was: spr╀ */());
   }

   @Override
   public boolean equals(Object object) {
      String a;
      return (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, String.class)) != null
         ? this.spr_u253F__u252C_/* $VF was: spr┿┬ */(a)
         : sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object);
   }

   public static boolean spr_u2592__u252D_/* $VF was: spr▒┭ */(spryyq spryyq, String s) {
      return spryyq != null ? spryyq.equals(s) : s == null;
   }

   public void spr_u2528__u252C_/* $VF was: spr┨┬ */(String s, int i) {
      if (!this.spr_u2031_.containsKey(s)) {
         this.spr_u2031_.put(s, s);
      }

      if (!this.spr_u201D_.containsKey(i)) {
         this.spr_u201D_.put(i, s);
      }
   }

   @Override
   public int hashCode() {
      return this.hashCode();
   }

   public static boolean spr_u25A6__u252C_/* $VF was: spr▦┬ */(spryyq spryyq, String s) {
      return spryyq != null ? !spryyq.equals(s) : s != null;
   }
}
