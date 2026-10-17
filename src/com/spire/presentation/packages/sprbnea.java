package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class sprbnea {
   public static final int spr_u2019_ = 6;
   public static final int spr_u00B6_ = 2;
   public static final int spr_u201C_ = 0;
   public final sprndea spr_u2018_;
   public List<sprwkea> spr_u2020_ = new ArrayList<>();
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 5;
   public static final int spr_u2031_ = 4;

   public sprbnea(sprndea sprndea) {
      this.spr_u2018_ = sprndea;
   }

   public void spr_u25A0__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr■﻿—﻿— */(sprwkea sprwkea, int i) {
      sprwkea.spr_u222B__u2013__uFEFF__u2014_/* $VF was: spr∫–﻿— */(i);
      this.spr_u2020_.add(sprwkea);
   }

   public sprwkea spr_u00B6__u2013__uFEFF__u2014_/* $VF was: spr¶–﻿— */(String s, boolean i) {
      return this.spr_u3004__u2013__uFEFF__u2014_/* $VF was: spr〄–﻿— */(s, null, (boolean)i);
   }

   public sprwkea spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */(String s) {
      return this.spr_u00B6__u2013__uFEFF__u2014_/* $VF was: spr¶–﻿— */(s, false);
   }

   public sprwkea spr_u3004__u2013__uFEFF__u2014_/* $VF was: spr〄–﻿— */(String s, String s1, boolean i) {
      List list;
      if ((list = this.spr_u3004__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr〄﻿—﻿— */(s, s1)).isEmpty()) {
         return null;
      } else if (list.size() <= 1 || !i && ((sprwkea)list.get(0)).spr_u3180__u2013__uFEFF__u2014_/* $VF was: sprㆀ–﻿— */()) {
         return (sprwkea)list.get(list.size() - 1);
      } else {
         throw new sprseea(
            new StringBuilder()
               .insert(
                  0, sprvsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016M\u0006[\u0013F\u0000W\u0006GCN\u0016O\u0017J\u0013O\u0006\u0003\u0000K\u0016M\bPCJ\u0007\u001e")
               )
               .append(s)
               .toString()
         );
      }
   }

   public HashMap<String, Integer> spr_u252B__u2013__uFEFF__u2014_/* $VF was: spr┫–﻿— */() {
      HashMap hashmap = new HashMap();

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2020_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprwkea sprwkea;
         hashmap.put((sprwkea = (sprwkea)iterator.next()).spr_u2020_, hashmap.containsKey(sprwkea.spr_u2020_) ? (Integer)hashmap.get(sprwkea.spr_u2020_) + 1 : 1);
      }

      return hashmap;
   }

   public ArrayList<sprwkea> spr_u258D__u2013__uFEFF__u2014_/* $VF was: spr▍–﻿— */() {
      return new ArrayList<>(this.spr_u2020_);
   }

   public List<sprwkea> spr_u3028__u2013__uFEFF__u2014_/* $VF was: spr〨–﻿— */(sprwkea sprwkea) {
      return sprafea.spr_u257B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╻﻿—﻿— */(this.spr_u2020_, new sprycea(this, sprwkea));
   }

   public List<? extends sprwkea> spr_u3004__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr〄﻿—﻿— */(String s, String s1) {
      return spr_u2026__u00AC__uFEFF__u2014_/* $VF was: spr…¬﻿— */(this.spr_u2020_, s, s1);
   }

   public String spr_u257E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╾﻿—﻿— */() {
      StringBuilder stringbuilder;
      (stringbuilder = new StringBuilder(this.toString())).append(sprseaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1qi4Z5\u0001["));
      Iterator iterator = this.spr_u2020_.iterator();
      Iterator iterator1 = iterator;

      while (iterator1.hasNext()) {
         sprwkea sprwkea = (sprwkea)iterator.next();
         iterator1 = iterator;
         stringbuilder.append(sprwkea)
            .append(
               new StringBuilder()
                  .insert(0, sprvsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003$\u001e"))
                  .append(sprwkea.spr_u2580__u2013__uFEFF__u2014_/* $VF was: spr▀–﻿— */())
                  .append("\n")
                  .toString()
            );
      }

      return stringbuilder.toString();
   }

   public static List<sprwkea> spr_u2026__u00AC__uFEFF__u2014_/* $VF was: spr…¬﻿— */(List<sprwkea> list, String s, String s1) {
      return s1 == null ? sprafea.spr_u257B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╻﻿—﻿— */(list, new sprokea(s)) : sprafea.spr_u257B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╻﻿—﻿— */(list, new sprdgea(s, s1));
   }

   public List<? extends sprwkea> spr_u2509__u2516_/* $VF was: spr┉┖ */(String s) {
      return this.spr_u3004__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr〄﻿—﻿— */(s, null);
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, sprseaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012S$U:w8H%\u0001qI4Z5\u0001q")).append(this.spr_u2020_.size()).toString();
   }
}
