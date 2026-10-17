package com.spire.presentation.packages;

import java.security.cert.PolicyNode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class sprbrh implements PolicyNode {
   public int spr_u201C_;
   public boolean spr_u2018_;
   public Set spr_u2020_;
   public PolicyNode spr_u2026_;
   public List spr_u203C_;
   public Set spr_u201D_;
   public String spr_u2031_;

   @Override
   public boolean isCritical() {
      return this.spr_u2018_;
   }

   public void spr_u252F__u233E_/* $VF was: spr┯⌾ */(sprbrh sprbrh) {
      this.spr_u203C_.add(sprbrh);
      sprbrh.spr_u2588__u233E_/* $VF was: spr█⌾ */(this);
   }

   public String spr_u21C6__u2030_/* $VF was: spr⇆‰ */(String s) {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append(s);
      stringbuffer.append(this.spr_u2031_);
      stringbuffer.append(sprzsr.spr_u2156__u201C_/* $VF was: spr⅖“ */(",t\u0006"));
      int i = 0;

      for (int j = i; j < this.spr_u203C_.size(); j = i) {
         sprbrh sprbrh = (sprbrh)this.spr_u203C_.get(i);
         StringBuilder stringbuilder = new StringBuilder().insert(0, s).append("    ");
         i++;
         stringbuffer.append(sprbrh.spr_u21C6__u2030_/* $VF was: spr⇆‰ */(stringbuilder.toString()));
      }

      stringbuffer.append(s);
      stringbuffer.append(sprbeea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004("));
      return stringbuffer.toString();
   }

   @Override
   public Set getExpectedPolicies() {
      return this.spr_u2020_;
   }

   public void spr_u2527__u2327_/* $VF was: spr┧⌧ */(Set set) {
      this.spr_u2020_ = set;
   }

   @Override
   public int getDepth() {
      return this.spr_u201C_;
   }

   public void spr_u251E__u2031_/* $VF was: spr┞‱ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   @Override
   public String toString() {
      return this.spr_u21C6__u2030_/* $VF was: spr⇆‰ */("");
   }

   public sprbrh(List list, int i, Set set, PolicyNode policynode, Set set1, String s, boolean j) {
      this.spr_u203C_ = list;
      this.spr_u201C_ = i;
      this.spr_u2020_ = set;
      this.spr_u2026_ = policynode;
      this.spr_u201D_ = set1;
      this.spr_u2031_ = s;
      this.spr_u2018_ = (boolean)j;
   }

   @Override
   public Object clone() {
      return this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
   }

   @Override
   public Set getPolicyQualifiers() {
      return this.spr_u201D_;
   }

   @Override
   public String getValidPolicy() {
      return this.spr_u2031_;
   }

   @Override
   public Iterator getChildren() {
      return this.spr_u203C_.iterator();
   }

   public boolean spr_u224B__u2030_/* $VF was: spr≋‰ */() {
      return !this.spr_u203C_.isEmpty();
   }

   public sprbrh spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      HashSet hashset = new HashSet();

      Iterator iterator;
      for (Iterator iterator3 = iterator = this.spr_u2020_.iterator(); iterator3.hasNext(); iterator3 = iterator) {
         hashset.add(new String((String)iterator.next()));
      }

      HashSet hashset1 = new HashSet();

      for (Iterator iterator1 = iterator = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         hashset1.add(new String((String)iterator.next()));
      }

      sprbrh sprbrhx = new sprbrh(new ArrayList(), this.spr_u201C_, hashset, null, hashset1, new String(this.spr_u2031_), this.spr_u2018_);
      Iterator iterator2 = iterator = this.spr_u203C_.iterator();

      while (iterator2.hasNext()) {
         sprbrh sprbrhx__local123_17 = ((sprbrh)iterator.next()).spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
         iterator2 = iterator;
         sprbrhx__local123_17.spr_u2588__u233E_/* $VF was: spr█⌾ */(sprbrhx__local123_17);
         sprbrhx__local123_17.spr_u252F__u233E_/* $VF was: spr┯⌾ */(sprbrhx__local123_17);
      }

      return sprbrhx;
   }

   @Override
   public PolicyNode getParent() {
      return this.spr_u2026_;
   }

   public void spr_u2588__u233E_/* $VF was: spr█⌾ */(sprbrh sprbrh) {
      this.spr_u2026_ = sprbrh;
   }

   public void spr_u2532__u233E_/* $VF was: spr┲⌾ */(sprbrh sprbrh) {
      this.spr_u203C_.remove(sprbrh);
   }
}
