package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataColumn;
import java.security.cert.PolicyNode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class spreog implements PolicyNode {
   public Set spr_u201C_;
   public boolean spr_u2018_;
   public List spr_u2020_;
   public int spr_u2026_;
   public PolicyNode spr_u203C_;
   public String spr_u201D_;
   public Set spr_u2031_;

   public void spr_u251E__u2031_/* $VF was: spr┞‱ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   @Override
   public PolicyNode getParent() {
      return this.spr_u203C_;
   }

   public void spr_u215B__u2328_/* $VF was: spr⅛⌨ */(spreog spreog) {
      this.spr_u2020_.remove(spreog);
   }

   @Override
   public String getValidPolicy() {
      return this.spr_u201D_;
   }

   @Override
   public Object clone() {
      return this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
   }

   @Override
   public Set getPolicyQualifiers() {
      return this.spr_u201C_;
   }

   public boolean spr_u224B__u2030_/* $VF was: spr≋‰ */() {
      return !this.spr_u2020_.isEmpty();
   }

   public spreog spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      HashSet hashset = new HashSet();

      Iterator iterator;
      for (Iterator iterator3 = iterator = this.spr_u2031_.iterator(); iterator3.hasNext(); iterator3 = iterator) {
         hashset.add(new String((String)iterator.next()));
      }

      HashSet hashset1 = new HashSet();

      for (Iterator iterator1 = iterator = this.spr_u201C_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         hashset1.add(new String((String)iterator.next()));
      }

      spreog spreogx = new spreog(new ArrayList(), this.spr_u2026_, hashset, null, hashset1, new String(this.spr_u201D_), this.spr_u2018_);
      Iterator iterator2 = iterator = this.spr_u2020_.iterator();

      while (iterator2.hasNext()) {
         spreog spreogx__local70_17 = ((spreog)iterator.next()).spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
         iterator2 = iterator;
         spreogx__local70_17.spr_u2121__u2328_/* $VF was: spr℡⌨ */(spreogx__local70_17);
         spreogx__local70_17.spr_u2155__u2328_/* $VF was: spr⅕⌨ */(spreogx__local70_17);
      }

      return spreogx;
   }

   public spreog(List list, int i, Set set, PolicyNode policynode, Set set1, String s, boolean j) {
      this.spr_u2020_ = list;
      this.spr_u2026_ = i;
      this.spr_u2031_ = set;
      this.spr_u203C_ = policynode;
      this.spr_u201C_ = set1;
      this.spr_u201D_ = s;
      this.spr_u2018_ = (boolean)j;
   }

   @Override
   public int getDepth() {
      return this.spr_u2026_;
   }

   @Override
   public Iterator getChildren() {
      return this.spr_u2020_.iterator();
   }

   public void spr_u2155__u2328_/* $VF was: spr⅕⌨ */(spreog spreog) {
      this.spr_u2020_.add(spreog);
      spreog.spr_u2121__u2328_/* $VF was: spr℡⌨ */(this);
   }

   @Override
   public String toString() {
      return this.spr_u21C6__u2030_/* $VF was: spr⇆‰ */("");
   }

   public void spr_u2527__u2327_/* $VF was: spr┧⌧ */(Set set) {
      this.spr_u2031_ = set;
   }

   public String spr_u21C6__u2030_/* $VF was: spr⇆‰ */(String s) {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append(s);
      stringbuffer.append(this.spr_u201D_);
      stringbuffer.append(DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\nx"));
      int i = 0;

      for (int j = i; j < this.spr_u2020_.size(); j = i) {
         spreog spreog = (spreog)this.spr_u2020_.get(i);
         StringBuilder stringbuilder = new StringBuilder().insert(0, s).append("    ");
         i++;
         stringbuffer.append(spreog.spr_u21C6__u2030_/* $VF was: spr⇆‰ */(stringbuilder.toString()));
      }

      stringbuffer.append(s);
      stringbuffer.append(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("_w"));
      return stringbuffer.toString();
   }

   @Override
   public Set getExpectedPolicies() {
      return this.spr_u2031_;
   }

   @Override
   public boolean isCritical() {
      return this.spr_u2018_;
   }

   public void spr_u2121__u2328_/* $VF was: spr℡⌨ */(spreog spreog) {
      this.spr_u203C_ = spreog;
   }
}
