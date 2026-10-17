package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;

public class sprrud implements sprn {
   private final Hashtable spr_u2031_;

   public sprrud() {
      this.spr_u2031_ = new Hashtable();
   }

   @Override
   public sprvte spr_u2242_/* $VF was: spr≂ */(Map map) {
      return new sprvte(this.spr_u2579__u21A1_/* $VF was: spr╹↡ */(map));
   }

   public sprrud(sprvte sprvte) {
      if (sprvte != null) {
         this.spr_u2031_ = sprvte.spr_u2046__u222B_/* $VF was: spr⁆∫ */();
      } else {
         this.spr_u2031_ = new Hashtable();
      }
   }

   public Hashtable spr_u2579__u21A1_/* $VF was: spr╹↡ */(Map map) {
      Hashtable hashtable = new Hashtable();
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2031_.keys();

      while (enumeration1.hasMoreElements()) {
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         hashtable.put(object, this.spr_u2031_.get(object));
      }

      if (!hashtable.containsKey(sproi.spr_u2026_)) {
         sprtzd sprtzd = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_/* $VF was: spr┱“ */(map.get("contentType"));
         sprche sprchex = new sprche(sproi.spr_u2026_, new sprcwe(sprtzd));
         hashtable.put(sprchex.spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), sprchex);
      }

      if (!hashtable.containsKey(sproi.spr_u201D_)) {
         byte[] abyte = (byte[])map.get("digest");
         sprche sprche = new sprche(sproi.spr_u201D_, new sprcwe(new sprlqe(abyte)));
         hashtable.put(sprche.spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), sprche);
      }

      return hashtable;
   }
}
