package com.spire.presentation.packages;

import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import java.util.Collection;
import java.util.Set;

public abstract class sprssa implements Cloneable {
   public abstract Set spr_u2511__u201D_/* $VF was: spr┑” */();

   public abstract void spr_uFE34__u201D_/* $VF was: spr︴” */(sprz sprz, CertPath certpath, CertPath certpath1, Collection collection) throws CertPathValidatorException;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4;
      int l1 = 5 << 4 ^ 5 << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      byte b0 = 2;
      int j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   @Override
   public abstract Object clone();
}
