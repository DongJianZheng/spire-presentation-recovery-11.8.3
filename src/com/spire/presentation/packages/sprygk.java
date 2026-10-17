package com.spire.presentation.packages;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class sprygk {
   public static final int spr_u2022_ = 14284;
   public static final int spr_u00AE_ = 13004;
   public static final int spr_u00A9_ = 188;
   public static final int spr_u2019_ = 14796;
   public static final int spr_u00B6_ = 12748;
   public static final int spr_u201C_ = 15052;
   private static final Map<String, Integer> spr_u2018_;
   public static final int spr_u2020_ = 14028;
   public static final int spr_u2026_ = 13516;
   public static final int spr_u203C_ = 13260;
   public static final int spr_u201D_ = 14540;
   public static final int spr_u2031_ = 13772;

   public static Integer spr_u2546__u2446_/* $VF was: spr╆⑆ */(sprgf sprgf) {
      return spr_u2018_.get(sprgf.spr_u2589_/* $VF was: spr▉ */());
   }

   static {
      HashMap hashmap;
      (hashmap = new HashMap()).put(sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"S _=^A(H"), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(13004));
      hashmap.put("RIPEMD160", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(12748));
      hashmap.put("SHA-1", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(13260));
      hashmap.put("SHA-224", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(14540));
      hashmap.put("SHA-256", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(13516));
      hashmap.put("SHA-384", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(14028));
      hashmap.put("SHA-512", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(13772));
      hashmap.put(sprgyj.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0016Js>o9q9l?"), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(14796));
      hashmap.put("SHA-512/256", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(15052));
      hashmap.put(sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'r\u0019h\u001cj\u001fu\u001c"), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(14284));
      spr_u2018_ = Collections.unmodifiableMap(hashmap);
   }

   public static boolean spr_u252D__u2444_/* $VF was: spr┭⑄ */(sprgf sprgf) {
      return !spr_u2018_.containsKey(sprgf.spr_u2589_/* $VF was: spr▉ */());
   }
}
