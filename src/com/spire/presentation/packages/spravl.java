package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;

public class spravl implements sprak {
   private final Hashtable spr_u2031_;

   public Hashtable spr_u2579__u21A1_/* $VF was: spr╹↡ */(Map map) {
      Hashtable hashtable = new Hashtable();
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2031_.keys();

      while (enumeration1.hasMoreElements()) {
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         hashtable.put(object, this.spr_u2031_.get(object));
      }

      if (!hashtable.containsKey(sprqy.spr_u2018_)) {
         sprlem sprlem = com.spire.presentation.packages.sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(map.get("contentType"));
         spruem spruemx = new spruem(sprqy.spr_u2018_, new sprocn(sprlem));
         hashtable.put(spruemx.spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), spruemx);
      }

      if (!hashtable.containsKey(sprqy.spr_u2020_)) {
         byte[] abyte = (byte[])map.get("digest");
         spruem spruem = new spruem(sprqy.spr_u2020_, new sprocn(new sprfvg(abyte)));
         hashtable.put(spruem.spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), spruem);
      }

      if (!hashtable.contains(sprqy.spr_u2026_)) {
         spruem spruemxx = new spruem(sprqy.spr_u2026_, new sprocn(new sprmmm((sprddm)map.get("digestAlgID"), 2, (sprddm)map.get("macAlgID"))));
         hashtable.put(spruemxx.spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), spruemxx);
      }

      return hashtable;
   }

   @Override
   public sprjpm spr_u2242_/* $VF was: spr≂ */(Map map) {
      return new sprjpm(this.spr_u2579__u21A1_/* $VF was: spr╹↡ */(map));
   }

   public spravl(sprjpm sprjpm) {
      if (sprjpm != null) {
         this.spr_u2031_ = sprjpm.spr_u2046__u222B_/* $VF was: spr⁆∫ */();
      } else {
         this.spr_u2031_ = new Hashtable();
      }
   }

   public spravl() {
      this.spr_u2031_ = new Hashtable();
   }
}
