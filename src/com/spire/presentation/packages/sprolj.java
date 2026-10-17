package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStore.PasswordProtection;
import java.security.KeyStore.ProtectionParameter;

public class sprolj implements LoadStoreParameter {
   private final boolean spr_u203C_;
   private final ProtectionParameter spr_u201D_;
   private final OutputStream spr_u2031_;

   public boolean spr_u2534__u2031_/* $VF was: spr┴‱ */() {
      return this.spr_u203C_;
   }

   @Override
   public ProtectionParameter getProtectionParameter() {
      return this.spr_u201D_;
   }

   public sprolj(OutputStream outputstream, ProtectionParameter protectionparameter, boolean i) {
      this.spr_u2031_ = outputstream;
      this.spr_u201D_ = protectionparameter;
      this.spr_u203C_ = (boolean)i;
   }

   public sprolj(OutputStream outputstream, char[] achar, boolean i) {
      this(outputstream, new PasswordProtection(achar), (boolean)i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 4;
      int l1 = (2 ^ 5) << 3 ^ 3;
      int i2 = 4 << 4 ^ (3 ^ 5) << 1;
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

   public sprolj(OutputStream outputstream, ProtectionParameter protectionparameter) {
      this(outputstream, protectionparameter, false);
   }

   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u2031_;
   }

   public sprolj(OutputStream outputstream, char[] achar) {
      this(outputstream, achar, false);
   }
}
