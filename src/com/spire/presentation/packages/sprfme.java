package com.spire.presentation.packages;

import java.util.ArrayList;

public class sprfme extends ArrayList<String> implements sprwi {
   public String spr_u232D__u222D_/* $VF was: spr⌭∭ */(int i, String s) {
      return super.set(i, s);
   }

   @Override
   public String[] spr_u257A__uFEFF__u2014_/* $VF was: spr╺﻿— */() {
      String[] astring1 = new String[this.size()];
      boolean flag = true;
      String[] astring = astring1;

      int i;
      for (int j = i = 0; j != astring.length; j = i) {
         int k = i;
         String s = this.get(i);
         i++;
         astring[k] = s;
      }

      return astring;
   }

   @Override
   public boolean spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      return super.add(s);
   }

   @Override
   public String[] spr_u251E__uFEFF__u2014_/* $VF was: spr┞﻿— */(int i, int j) {
      String[] astring1 = new String[j - i];
      boolean flag = true;
      String[] astring = astring1;

      int k;
      for (int l = k = i; l != this.size() && k != j; l = k) {
         int i1 = k - i;
         String s = this.get(k);
         k++;
         astring[i1] = s;
      }

      return astring;
   }

   public void spr_u00AC__u222D_/* $VF was: spr¬∭ */(int i, String s) {
      super.add(i, s);
   }

   public sprfme(com.spire.presentation.packages.sprjse arg0) {
      this();
   }

   private sprfme() {
      super();
   }

   public java.lang.String spr_u2534_(int arg0) {
      java.lang.Object recoveredValue0 = super.get((int)(arg0));
      java.lang.String recoveredValue1 = (java.lang.String)((java.lang.Object)(recoveredValue0));
      return (java.lang.String)(recoveredValue1);
   }


   public void recoveryBridge$f8179cdf5084(int arg0, java.lang.Object arg1) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprfme)(this)).spr_u00AC__u222D_((int)(arg0), (java.lang.String)(recoveredValue0));
      return;
   }

   public java.lang.Object recoveryBridge$1bf61d981a26(int arg0, java.lang.Object arg1) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg1));
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprfme)(this)).spr_u232D__u222D_((int)(arg0), (java.lang.String)(recoveredValue0));
      return (java.lang.Object)(recoveredValue1);
   }

   public boolean recoveryBridge$902450852d0d(java.lang.Object arg0) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprfme)(this)).spr_u2518__uFEFF__u2014_((java.lang.String)(recoveredValue0));
      return recoveredValue1;
   }

}
