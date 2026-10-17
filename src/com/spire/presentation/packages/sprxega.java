package com.spire.presentation.packages;

import java.nio.charset.Charset;
import java.nio.charset.spi.CharsetProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class sprxega extends CharsetProvider {
   private static Collection spr_u201D_;
   private static Collection<CharsetProvider> spr_u2031_;

   public void spr_u2523__u2013_/* $VF was: spr┣– */() {
      spr_u201D_ = new ArrayList();
      spr_u2031_ = new ArrayList<>();
      this.spr_uFE3C__u203B__uFEFF__u2014_/* $VF was: spr︼※﻿— */(new sprxzfa());
      this.spr_uFE3C__u203B__uFEFF__u2014_/* $VF was: spr︼※﻿— */(new sprtzfa());
      this.spr_uFE3C__u203B__uFEFF__u2014_/* $VF was: spr︼※﻿— */(new sprjwfa());
      this.spr_uFE3C__u203B__uFEFF__u2014_/* $VF was: spr︼※﻿— */(new sprqega());
      this.spr_uFE3C__u203B__uFEFF__u2014_/* $VF was: spr︼※﻿— */(new sprhfga());
   }

   @Override
   public Charset charsetForName(String s) {
      if (spr_u201D_ == null) {
         this.spr_u2523__u2013_/* $VF was: spr┣– */();
      }

      Iterator iterator = spr_u2031_.iterator();

      while (iterator.hasNext()) {
         Charset charset;
         if ((charset = ((CharsetProvider)iterator.next()).charsetForName(s)) != null) {
            return charset;
         }
      }

      return null;
   }

   @Override
   public Iterator charsets() {
      if (spr_u201D_ == null) {
         this.spr_u2523__u2013_/* $VF was: spr┣– */();
      }

      return spr_u201D_.iterator();
   }

   private void spr_uFE3C__u203B__uFEFF__u2014_(CharsetProvider arg0) {
      spr_u2031_.add(arg0);
      Iterator var2 = arg0.charsets();
      Iterator var10000 = var2;

      while(var10000.hasNext()) {
         var10000 = var2;
         Object var3 = var2.next();
         spr_u201D_.add(var3);
      }

   }
}
