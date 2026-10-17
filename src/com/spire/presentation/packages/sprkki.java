package com.spire.presentation.packages;

import java.security.spec.ECParameterSpec;

public class sprkki extends ECParameterSpec {
   private final byte[] spr_u201D_;
   private final sprqxk spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 3;
      int l1 = 5 << 4 ^ 2 << 2 ^ 3;
      int i2 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public byte[] spr_u250D__u21C6_/* $VF was: spr┍⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprkki) {
         sprkki sprkki = (sprkki)object;
         return this.spr_u2031_.equals(sprkki.spr_u2031_);
      } else {
         return false;
      }
   }

   


   private sprkki(com.spire.presentation.packages.sprqxk arg0, java.security.spec.ECParameterSpec arg1, byte[] arg2) {
      java.security.spec.EllipticCurve recoveredValue0 = ((java.security.spec.ECParameterSpec)(arg1)).getCurve();
      java.security.spec.ECPoint recoveredValue1 = ((java.security.spec.ECParameterSpec)(arg1)).getGenerator();
      java.math.BigInteger recoveredValue2 = ((java.security.spec.ECParameterSpec)(arg1)).getOrder();
      int recoveredValue3 = ((java.security.spec.ECParameterSpec)(arg1)).getCofactor();
      super((java.security.spec.EllipticCurve)(recoveredValue0), (java.security.spec.ECPoint)(recoveredValue1), (java.math.BigInteger)(recoveredValue2), (int)(recoveredValue3));
      this.spr_u2031_ = arg0;
      byte[] recoveredValue4 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg2));
      this.spr_u201D_ = recoveredValue4;
      return;
   }

   public sprkki(com.spire.presentation.packages.sprqxk arg0) {
      java.security.spec.ECParameterSpec recoveredValue0 = com.spire.presentation.packages.sprnlj.spr_u2551__u233C_((com.spire.presentation.packages.sprqxk)(arg0));
      byte[] recoveredValue1 = com.spire.presentation.packages.sprxzl.spr_u2516__u21C7_();
      this((com.spire.presentation.packages.sprqxk)(arg0), (java.security.spec.ECParameterSpec)(recoveredValue0), (byte[])(recoveredValue1));
      return;
   }
}
