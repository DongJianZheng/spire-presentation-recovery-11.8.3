package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map.Entry;

public abstract class sprgzca extends sprkiq {
   public sprgzca(Class<?> oclass, Class<? extends Number> oclass1) {
      super(oclass, oclass1);
   }

   @Override
   public String spr_u2532__u2515_/* $VF was: spr┲┕ */(long i) {
      if (i == 0L) {
         return this.spr_u2031_.containsKey(i) ? this.spr_u2031_.get(i) : Long.toString(i);
      }

      if (this.spr_u2031_.containsKey(i)) {
         return this.spr_u2031_.get(i);
      }

      LinkedHashSet linkedhashset = new LinkedHashSet();
      Iterator iterator = this.spr_u2031_.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry;
         Long olong = (Long)(entry = (Entry)iterator.next()).getKey();
         String s = (String)entry.getValue();
         if (olong != 0L && (i & olong) == olong) {
            linkedhashset.add(s);
            i ^= olong;
         }
      }

      if (i != 0L) {
         linkedhashset.add(Long.toString(i));
      }

      StringBuilder stringbuilder = new StringBuilder();
      Iterator iterator1;
      Iterator iterator2 = iterator1 = linkedhashset.iterator();

      while (true) {
         if (!iterator2.hasNext()) {
            break;
         }

         String s1 = (String)iterator1.next();
         stringbuilder.append(s1);
         if (!iterator1.hasNext()) {
            break;
         }

         stringbuilder.append(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("]k"));
         iterator2 = iterator1;
      }

      return stringbuilder.toString();
   }
}
