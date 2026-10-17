package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStore.PasswordProtection;
import java.security.KeyStore.ProtectionParameter;

/** @deprecated */
public class sprnwj implements LoadStoreParameter {
   private OutputStream spr_u203C_;
   private final ProtectionParameter spr_u201D_;
   private final sprdfk spr_u2031_;

   public sprnwj(OutputStream outputstream, sprdfk sprdfk, char[] achar) {
      this(outputstream, sprdfk, new PasswordProtection(achar));
   }

   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u203C_;
   }

   public sprdfk spr_u2023__u2444_/* $VF was: spr‣⑄ */() {
      return this.spr_u2031_;
   }

   public sprnwj(OutputStream outputstream, sprdfk sprdfk, ProtectionParameter protectionparameter) {
      this.spr_u203C_ = outputstream;
      this.spr_u2031_ = sprdfk;
      this.spr_u201D_ = protectionparameter;
   }

   @Override
   public ProtectionParameter getProtectionParameter() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3;
      int l1 = 3 << 3 ^ 3;
      int i2 = 4 << 4 ^ 3 << 2 ^ 1;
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
}
