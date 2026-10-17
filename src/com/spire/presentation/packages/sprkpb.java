package com.spire.presentation.packages;

import java.security.cert.PolicyNode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class sprkpb implements PolicyNode {
   public Set spr_u201C_;
   public Set spr_u2018_;
   public String spr_u2020_;
   public boolean spr_u2026_;
   public int spr_u203C_;
   public List spr_u201D_;
   public PolicyNode spr_u2031_;

   @Override
   public Object clone() {
      return this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
   }

   @Override
   public Iterator getChildren() {
      return this.spr_u201D_.iterator();
   }

   public void spr_u253C__u2030_/* $VF was: spr┼‰ */(sprkpb sprkpb) {
      this.spr_u201D_.add(sprkpb);
      sprkpb.spr_u251E__u2030_/* $VF was: spr┞‰ */(this);
   }

   @Override
   public PolicyNode getParent() {
      return this.spr_u2031_;
   }

   public boolean spr_u224B__u2030_/* $VF was: spr≋‰ */() {
      return !this.spr_u201D_.isEmpty();
   }

   public void spr_u251E__u2031_/* $VF was: spr┞‱ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   @Override
   public boolean isCritical() {
      return this.spr_u2026_;
   }

   public sprkpb(List list, int i, Set set, PolicyNode policynode, Set set1, String s, boolean j) {
      this.spr_u201D_ = list;
      this.spr_u203C_ = i;
      this.spr_u201C_ = set;
      this.spr_u2031_ = policynode;
      this.spr_u2018_ = set1;
      this.spr_u2020_ = s;
      this.spr_u2026_ = (boolean)j;
   }

   @Override
   public Set getExpectedPolicies() {
      return this.spr_u201C_;
   }

   @Override
   public int getDepth() {
      return this.spr_u203C_;
   }

   public void spr_u2449__u2030_/* $VF was: spr⑉‰ */(sprkpb sprkpb) {
      this.spr_u201D_.remove(sprkpb);
   }

   public sprkpb spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      HashSet hashset = new HashSet();

      Iterator iterator;
      for (Iterator iterator3 = iterator = this.spr_u201C_.iterator(); iterator3.hasNext(); iterator3 = iterator) {
         hashset.add(new String((String)iterator.next()));
      }

      HashSet hashset1 = new HashSet();

      for (Iterator iterator1 = iterator = this.spr_u2018_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         hashset1.add(new String((String)iterator.next()));
      }

      sprkpb sprkpbx = new sprkpb(new ArrayList(), this.spr_u203C_, hashset, null, hashset1, new String(this.spr_u2020_), this.spr_u2026_);
      Iterator iterator2 = iterator = this.spr_u201D_.iterator();

      while (iterator2.hasNext()) {
         sprkpb sprkpbx__local94_17 = ((sprkpb)iterator.next()).spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
         iterator2 = iterator;
         sprkpbx__local94_17.spr_u251E__u2030_/* $VF was: spr┞‰ */(sprkpbx__local94_17);
         sprkpbx__local94_17.spr_u253C__u2030_/* $VF was: spr┼‰ */(sprkpbx__local94_17);
      }

      return sprkpbx;
   }

   public String spr_u21C6__u2030_/* $VF was: spr⇆‰ */(String s) {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append(s);
      stringbuffer.append(this.spr_u2020_);
      stringbuffer.append(sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */("LGf"));
      int i = 0;

      for (int j = i; j < this.spr_u201D_.size(); j = i) {
         sprkpb sprkpb = (sprkpb)this.spr_u201D_.get(i);
         StringBuilder stringbuilder = new StringBuilder().insert(0, s).append("    ");
         i++;
         stringbuffer.append(sprkpb.spr_u21C6__u2030_/* $VF was: spr⇆‰ */(stringbuilder.toString()));
      }

      stringbuffer.append(s);
      stringbuffer.append(sprbvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("MK"));
      return stringbuffer.toString();
   }

   @Override
   public Set getPolicyQualifiers() {
      return this.spr_u2018_;
   }

   @Override
   public String toString() {
      return this.spr_u21C6__u2030_/* $VF was: spr⇆‰ */("");
   }

   @Override
   public String getValidPolicy() {
      return this.spr_u2020_;
   }

   public void spr_u251E__u2030_/* $VF was: spr┞‰ */(sprkpb sprkpb) {
      this.spr_u2031_ = sprkpb;
   }
}
