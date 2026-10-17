package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;

public class sprsnca extends sprqrca {
   public ArrayList spr_u2031_ ;
   public String spr_u201D_;

   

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
               .append(sprbao.spr_u2156__u201C_/* $VF was: spr⅖“ */(";_"))
               .append(sprvica.spr_u2031_)
               .append(spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("T"))
               .toString();
         }
      }

      astring[0] = astring[0] + ">";
      iterator = super.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         Object object1;
         if ((object1 = iterator.next()) instanceof sprirca) {
            sprirca sprirca;
            (sprirca = (sprirca)object1).spr_uFE3B__u2158_/* $VF was: spr︻⅘ */(astring);
         }
      }

      astring[0] = new StringBuilder()
         .insert(0, astring[0])
         .append(this.spr_u201D_)
         .append(sprbao.spr_u2156__u201C_/* $VF was: spr⅖“ */(":R"))
         .append(this.spr_u2031_)
         .append(">")
         .toString();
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
               .append(spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("MT"))
               .append(sprvica.spr_u2031_)
               .append(sprbao.spr_u2156__u201C_/* $VF was: spr⅖“ */("_"))
               .toString();
         }
      }

      sprcoca.spr_u201D_ = sprcoca.spr_u201D_ + ">";
      iterator = super.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         Object object1;
         if ((object1 = iterator.next()) instanceof sprirca) {
            sprirca sprirca;
            (sprirca = (sprirca)object1).spr_u2504__u2158_/* $VF was: spr┄⅘ */(sprcoca);
         }
      }

      sprcoca.spr_u201D_ = new StringBuilder()
         .insert(0, sprcoca.spr_u201D_)
         .append(this.spr_u201D_)
         .append(spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("LY"))
         .append(this.spr_u2031_)
         .append(">")
         .toString();
   }


   public sprsnca(java.lang.String arg0, java.lang.String arg1) {
      super((java.lang.String)(arg0));
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      this.spr_u2031_ = recoveredValue1;
      ((com.spire.presentation.packages.sprirca)(this)).spr_u2031_ = arg0;
      if (arg1 == null) {
         java.lang.String recoveredValue2 = "";
         this.spr_u201D_ = recoveredValue2;
         return;
      } else {
         int recoveredValue3 = ((java.lang.String)(arg1)).length();
         if (!(recoveredValue3 == 0)) {
            this.spr_u201D_ = arg1;
            return;
         }
         java.lang.String recoveredValue4 = "";
         this.spr_u201D_ = recoveredValue4;
         return;
      }
   }
}
