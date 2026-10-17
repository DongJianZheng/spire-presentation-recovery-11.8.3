package com.spire.presentation.packages;

import java.nio.charset.Charset;
import java.nio.charset.spi.CharsetProvider;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class sprtzfa extends CharsetProvider {
   public static Map spr_u201D_;
   public static Collection spr_u2031_;

   @Override
   public Iterator charsets() {
      if (spr_u2031_ == null) {
         this.spr_u2523__u2013_/* $VF was: spr┣– */();
      }

      return spr_u2031_.iterator();
   }

   @Override
   public Charset charsetForName(String s) {
      if (spr_u201D_ == null) {
         this.spr_u2523__u2013_/* $VF was: spr┣– */();
      }

      Charset charset;
      if ((charset = (Charset)spr_u201D_.get(s.toLowerCase())) != null) {
         try {
            return (Charset)charset.getClass().newInstance();
         } catch (Exception exception) {
         }
      }

      return null;
   }

   public void spr_u2523__u2013_/* $VF was: spr┣– */() {
      Charset[] acharset1 = new Charset[1];
      boolean flag = true;
      boolean flag1 = false;
      acharset1[0] = new sprqzfa();
      Charset[] acharset = acharset1;
      spr_u2031_ = Collections.unmodifiableCollection(Arrays.asList(acharset1));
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

      spr_u201D_ = hashmap;
   }
}
