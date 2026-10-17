package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;

public class spryde {
   public int spr_u2031_ = 0;

   public int spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return this.spr_u2031_;
   }

   public spryde() {
   }

   public String spr_u2508__u21C6_/* $VF was: spr┈⇆ */(Hashtable hashtable) {
      sprlie sprlie = new sprlie(this, " ");
      Enumeration enumeration = hashtable.keys();

      while (enumeration.hasMoreElements()) {
         Integer integer = (Integer)enumeration.nextElement();
         if (this.spr_u233B__u21C6_/* $VF was: spr⌻⇆ */(integer)) {
            sprlie.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */((String)hashtable.get(integer));
         }
      }

      return sprlie.toString();
   }

   public boolean spr_u233B__u21C6_/* $VF was: spr⌻⇆ */(int i) {
      return (this.spr_u2031_ & i) != 0;
   }

   public void spr_u257D__u21C7_/* $VF was: spr╽⇇ */(int i) {
      this.spr_u2031_ |= i;
   }

   public spryde(int i) {
      this.spr_u2031_ = i;
   }
}
