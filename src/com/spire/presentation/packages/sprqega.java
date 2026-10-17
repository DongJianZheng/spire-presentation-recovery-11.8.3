package com.spire.presentation.packages;

import java.nio.charset.Charset;
import java.nio.charset.spi.CharsetProvider;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class sprqega extends CharsetProvider {
   public static Collection spr_u201D_;
   public static Map spr_u2031_;

   @Override
   public Iterator charsets() {
      if (spr_u201D_ == null) {
         this.spr_u2523__u2013_/* $VF was: spr┣– */();
      }

      return spr_u201D_.iterator();
   }

   @Override
   public Charset charsetForName(String s) {
      if (spr_u2031_ == null) {
         this.spr_u2523__u2013_/* $VF was: spr┣– */();
      }

      Charset charset;
      if ((charset = (Charset)spr_u2031_.get(s.toLowerCase())) != null) {
         try {
            return (Charset)charset.getClass().newInstance();
         } catch (Exception exception) {
         }
      }

      return null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 4 << 1;
      int k1 = 1 << 3 ^ 1;
      int l1 = 2 << 3 ^ 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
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

   public void spr_u2523__u2013_/* $VF was: spr┣– */() {
      Charset[] acharset1 = new Charset[1];
      boolean flag = true;
      boolean flag1 = false;
      acharset1[0] = new sprbxfa();
      Charset[] acharset = acharset1;
      spr_u201D_ = Collections.unmodifiableCollection(Arrays.asList(acharset1));
      HashMap hashmap = new HashMap();

      int i;
      for (int j = i = 0; j < acharset.length; j = ++i) {
         Charset charset = acharset[i];
         hashmap.put(charset.name().toLowerCase(), charset);
         Iterator iterator = charset.aliases().iterator();

         for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
            hashmap.put(((String)iterator.next()).toLowerCase(), charset);
         }
      }

      spr_u2031_ = hashmap;
   }
}
