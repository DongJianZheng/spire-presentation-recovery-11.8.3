package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;

public class sprqrca extends sprirca {
   public ArrayList spr_u2031_ ;

   

   @Override
   public void spr_uFE3B__u2158_/* $VF was: spr︻⅘ */(String[] astring) {
      boolean flag = false;
      astring[0] = astring[0] + "<" + this.spr_u2031_;
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         Object a;
         if ((a = iterator.next()) instanceof sprvica) {
            sprvica sprvica = (sprvica)a;
            String ax = astring[0];
            astring[0] = new StringBuilder()
               .insert(0, ax)
               .append(" ")
               .append(sprvica.spr_u201D_)
               .append(sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("^q"))
               .append(sprvica.spr_u2031_)
               .append(sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */("I"))
               .toString();
         }
      }

      astring[0] = astring[0] + sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lm");
   }

   @Override
   public void spr_u2504__u2158_/* $VF was: spr┄⅘ */(sprcoca sprcoca) {
      sprcoca.spr_u201D_ = sprcoca.spr_u201D_ + "<" + this.spr_u2031_;
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         Object a;
         if ((a = iterator.next()) instanceof sprvica) {
            sprvica sprvica = (sprvica)a;
            String ax = sprcoca.spr_u201D_;
            sprcoca.spr_u201D_ = new StringBuilder()
               .insert(0, ax)
               .append(" ")
               .append(sprvica.spr_u201D_)
               .append(sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015I"))
               .append(sprvica.spr_u2031_)
               .append(sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("q"))
               .toString();
         }
      }

      sprcoca.spr_u201D_ = sprcoca.spr_u201D_ + sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007U");
   }


   public sprqrca(java.lang.String arg0) {
      super();
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      this.spr_u2031_ = recoveredValue1;
      ((com.spire.presentation.packages.sprirca)(this)).spr_u2031_ = arg0;
      return;
   }
}
