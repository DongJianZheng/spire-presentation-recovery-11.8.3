package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class sprodf extends sprggf {
   public List<spren> spr_u2031_;

   @Override
   public byte[] spr_u2046__uFEFF__u2014_/* $VF was: spr⁆﻿— */(sprjj sprjj, byte[] abyte) {
      List list;
      return (list = this.spr_u244A__u222C_/* $VF was: spr⑊∬ */(sprjj, abyte)).size() > 1 ? sprohf.spr_u2585__u222C_/* $VF was: spr▅∬ */(sprjj, list.iterator()) : (byte[])list.get(0);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   

   @Override
   public byte[] spr_u2523__u222C_/* $VF was: spr┣∬ */(sprjj sprjj, byte[] abyte) {
      List list;
      if ((list = this.spr_u244A__u222C_/* $VF was: spr⑊∬ */(sprjj, abyte)).size() <= 1) {
         return (byte[])list.get(0);
      }

      ArrayList arraylist = new ArrayList(list.size());

      int i;
      for (int j = i = 0; j != arraylist.size(); j = i) {
         arraylist.add(list.get(i++));
      }

      return sprohf.spr_u2585__u222C_/* $VF was: spr▅∬ */(sprjj, arraylist.iterator());
   }

   

   public List<byte[]> spr_u244A__u222C_/* $VF was: spr⑊∬ */(sprjj sprjj, byte[] abyte) {
      return sprohf.spr_u322C__u20DD__u222C_/* $VF was: spr㈬⃝∬ */(sprjj, this.spr_u2031_, abyte);
   }

   


   public sprodf(com.spire.presentation.packages.spren... arg0) {
      super();
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList((int)((arg0.length)));
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.spren>)(recoveredValue2);
      java.util.List recoveredValue3 = ((com.spire.presentation.packages.sprodf)(this)).spr_u2031_;
      java.util.List recoveredValue4 = java.util.Arrays.asList((java.lang.Object[])(arg0));
      boolean recoveredValue5 = ((java.util.List)(recoveredValue3)).addAll((java.util.Collection)(recoveredValue4));
      return;
   }

   public sprodf(com.spire.presentation.packages.spren arg0) {
      super();
      java.util.List recoveredValue0 = java.util.Collections.singletonList((java.lang.Object)(arg0));
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.spren>)(recoveredValue0);
      return;
   }

   public sprodf(java.util.List<com.spire.presentation.packages.spren> arg0) {
      super();
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList((int)((((java.util.List)(arg0)).size())));
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.spren>)(recoveredValue2);
      java.util.List recoveredValue3 = ((com.spire.presentation.packages.sprodf)(this)).spr_u2031_;
      boolean recoveredValue4 = ((java.util.List)(recoveredValue3)).addAll((java.util.Collection)(arg0));
      return;
   }
}
