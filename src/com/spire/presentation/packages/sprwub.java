package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;

public class sprwub {
   private Hashtable spr_u201D_ = new Hashtable();
   private Hashtable spr_u2031_ = new Hashtable();

   public Enumeration spr_u233C__u2013_/* $VF was: spr⌼– */() {
      return this.spr_u201D_.keys();
   }

   public Enumeration spr_u2543__u2031_/* $VF was: spr╃‱ */() {
      return this.spr_u201D_.elements();
   }

   public Object spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      String s1;
      return (s1 = (String)this.spr_u2031_.remove(s == null ? null : sprywa.spr_u2578__u201D_/* $VF was: spr╸” */(s))) == null ? null : this.spr_u201D_.remove(s1);
   }

   public Object spr_u251A_/* $VF was: spr┚ */(String s) {
      String s1;
      return (s1 = (String)this.spr_u2031_.get(s == null ? null : sprywa.spr_u2578__u201D_/* $VF was: spr╸” */(s))) == null ? null : this.spr_u201D_.get(s1);
   }

   public void spr_u2530__u2031_/* $VF was: spr┰‱ */(String s, Object object) {
      String s1 = s == null ? null : sprywa.spr_u2578__u201D_/* $VF was: spr╸” */(s);
      String s2;
      if ((s2 = (String)this.spr_u2031_.get(s1)) != null) {
         this.spr_u201D_.remove(s2);
      }

      this.spr_u2031_.put(s1, s);
      this.spr_u201D_.put(s, object);
   }

   private sprwub() { }
   public sprwub(sprbcc ignored) { this(); }
}
