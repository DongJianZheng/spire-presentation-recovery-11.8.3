package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public abstract class sprhkh {
   public final sprfhh spr_u2031_;

   public sprfhh spr_u2540__u201D_/* $VF was: spr╀” */() {
      return this.spr_u2031_;
   }

   public abstract OutputStream spr_u232D__u21A0_/* $VF was: spr⌭↠ */() throws IOException;

   public sprhkh(sprfhh sprfhh) {
      this.spr_u2031_ = sprfhh;
   }

   public static List<String> spr_u2154__u2339_/* $VF was: spr⅔⌹ */(Map<String, String> map) {
      ArrayList arraylist = new ArrayList(map.size());

      Iterator iterator;
      for (Iterator iterator1 = iterator = map.keySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         String s = (String)iterator.next();
         arraylist.add(s + ": " + (String)map.get(s));
      }

      return arraylist;
   }
}
