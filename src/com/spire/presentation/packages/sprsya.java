package com.spire.presentation.packages;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class sprsya implements sprba {
   public static final sprba spr_u201D_ = new sprsya();
   private static final Map spr_u2031_;

   @Override
   public int spr_u251D_/* $VF was: spr┝ */(sprtzd sprtzd) {
      Integer integer;
      return (integer = (Integer)spr_u2031_.get(sprtzd)) != null ? integer : -1;
   }

   @Override
   public int spr_u250E_/* $VF was: spr┎ */(sprije sprije) {
      int i;
      return (i = this.spr_u251D_/* $VF was: spr┝ */(sprije.spr_u250F_/* $VF was: spr┏ */())) > 0 ? i : -1;
   }

   static {
      HashMap hashmap = new HashMap();
      hashmap.put(new sprtzd("1.2.840.113533.7.66.10"), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      hashmap.put(sprm.spr_u246B_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      hashmap.put(sprdg.spr_u224C_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      hashmap.put(sprdg.spr_u2019_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      hashmap.put(sprdg.spr_u2022_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      hashmap.put(sprae.spr_u201D_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      hashmap.put(sprae.spr_u2026_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      hashmap.put(sprae.spr_u203C_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      hashmap.put(sprji.spr_u00B6_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u2031_ = Collections.unmodifiableMap(hashmap);
   }
}
