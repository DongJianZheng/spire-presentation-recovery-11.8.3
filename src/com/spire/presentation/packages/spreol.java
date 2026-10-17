package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class spreol implements sprug {
   private final Map spr_u2031_;

   public spreol(List list) {
      HashMap hashmap = new HashMap();
      Iterator iterator;
      Iterator iterator1 = iterator = list.iterator();

      while (iterator1.hasNext()) {
         sprbtl sprbtl = (sprbtl)iterator.next();
         iterator1 = iterator;
         hashmap.put(sprbtl.spr_u2019__u2500_/* $VF was: spr’─ */(), sprbtl);
      }

      this.spr_u2031_ = Collections.unmodifiableMap(hashmap);
   }

   public sprug spr_u2021__u2476_/* $VF was: spr‡⑶ */() {
      Collection collection = this.spr_u2159_/* $VF was: spr⅙ */(null);
      ArrayList arraylist = new ArrayList(collection.size());
      Iterator iterator;
      Iterator iterator1 = iterator = collection.iterator();

      while (iterator1.hasNext()) {
         sprbtl sprbtl = (sprbtl)iterator.next();
         iterator1 = iterator;
         arraylist.add(sprbtl.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */());
      }

      return new sprtul(arraylist);
   }

   @Override
   public Collection spr_u2159_/* $VF was: spr⅙ */(sprhd sprhd) throws sprine {
      if (sprhd == null) {
         return this.spr_u2031_.values();
      }

      ArrayList arraylist = new ArrayList();

      for (Object object : this.spr_u2031_.values()) {
         if (sprhd.spr_u2021_/* $VF was: spr‡ */(object)) {
            arraylist.add(object);
         }
      }

      return Collections.unmodifiableList(arraylist);
   }
}
