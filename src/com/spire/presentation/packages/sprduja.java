package com.spire.presentation.packages;

public enum sprduja {
   spr_u00B6_(Boolean.class),
   spr_u201C_(Character.class),
   spr_u203C_(Byte.class),
   spr_u00AE_(Short.class),
   spr_u2022_(Integer.class),
   spr_u2018_(Long.class),
   spr_u2020_(Float.class),
   spr_u201D_(Double.class),
   spr_u2026_(sprxrja.class),
   spr_u2021_(String.class),
   spr_u2019_(sprgtja.class),
   spr_u00A9_(Object.class);

   private final Class<?> spr_u2122_;

   static {
      sprduja[] asprduja = new sprduja[12];
      boolean flag = true;
      asprduja[0] = spr_u00B6_;
      asprduja[1] = spr_u201C_;
      asprduja[2] = spr_u203C_;
      asprduja[3] = spr_u00AE_;
      asprduja[4] = spr_u2022_;
      asprduja[5] = spr_u2018_;
      asprduja[6] = spr_u2020_;
      asprduja[7] = spr_u201D_;
      asprduja[8] = spr_u2026_;
      asprduja[9] = spr_u2021_;
      asprduja[10] = spr_u2019_;
      asprduja[11] = spr_u00A9_;
   }

   private sprduja(Class<?> arg2) {
      this.spr_u2122_ = arg2;
   }


    public static  Class spr_u2501__u2440__uFEFF__u2014_(sprduja arg0) {
        return arg0.spr_u2122_;
    }
}
