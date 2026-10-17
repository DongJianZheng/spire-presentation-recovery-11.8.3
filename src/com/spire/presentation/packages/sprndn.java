package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprndn extends sprqqe {
   private sprndn(sprktm value) {
      this.spr_u2019_ = value;
   }

   public static final sprndn spr_u00A7_ = new sprndn(new sprktm(4L));
   public static final sprndn spr_u2046_ = new sprndn(new sprktm(13L));
   private static Map spr_u2122_ = new HashMap();
   public static final sprndn spr_u2021_ = new sprndn(new sprktm(5L));
   public static final sprndn spr_u2022_ = new sprndn(new sprktm(11L));
   public static final sprndn spr_u00AE_ = new sprndn(new sprktm(9L));
   public static final sprndn spr_u00A9_ = new sprndn(new sprktm(6L));
   private final sprktm spr_u2019_;
   public static final sprndn spr_u00B6_ = new sprndn(new sprktm(3L));
   public static final sprndn spr_u201C_ = new sprndn(new sprktm(0L));
   public static final sprndn spr_u2018_ = new sprndn(new sprktm(7L));
   public static final sprndn spr_u2020_ = new sprndn(new sprktm(8L));
   public static final sprndn spr_u2026_ = new sprndn(new sprktm(12L));
   public static final sprndn spr_u203C_ = new sprndn(new sprktm(10L));
   public static final sprndn spr_u201D_ = new sprndn(new sprktm(1L));
   public static final sprndn spr_u2031_ = new sprndn(new sprktm(2L));

   public static sprndn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprndn) {
         return (sprndn)object;
      }

      if (object != null) {
         sprndn sprndn;
         if ((sprndn = (sprndn)spr_u2122_.get(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object))) != null) {
            return sprndn;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0005t\u001bt\u001fm\u001e:\u001fx\u001a\u007f\u0013nPs\u001e:\u0017\u007f\u0004S\u001ei\u0004{\u001ey\u00152Y P"
                     )
                  )
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2019_;
   }

   static {
      spr_u2122_.put(spr_u201C_.spr_u2019_, spr_u201C_);
      spr_u2122_.put(spr_u201D_.spr_u2019_, spr_u201D_);
      spr_u2122_.put(spr_u2031_.spr_u2019_, spr_u2031_);
      spr_u2122_.put(spr_u00B6_.spr_u2019_, spr_u00B6_);
      spr_u2122_.put(spr_u00A7_.spr_u2019_, spr_u00A7_);
      spr_u2122_.put(spr_u2020_.spr_u2019_, spr_u2020_);
      spr_u2122_.put(spr_u2021_.spr_u2019_, spr_u2021_);
      spr_u2122_.put(spr_u00A9_.spr_u2019_, spr_u00A9_);
      spr_u2122_.put(spr_u2018_.spr_u2019_, spr_u2018_);
      spr_u2122_.put(spr_u2020_.spr_u2019_, spr_u2020_);
      spr_u2122_.put(spr_u00AE_.spr_u2019_, spr_u00AE_);
      spr_u2122_.put(spr_u00A7_.spr_u2019_, spr_u00A7_);
      spr_u2122_.put(spr_u2020_.spr_u2019_, spr_u2020_);
      spr_u2122_.put(spr_u203C_.spr_u2019_, spr_u203C_);
      spr_u2122_.put(spr_u2022_.spr_u2019_, spr_u2022_);
      spr_u2122_.put(spr_u2026_.spr_u2019_, spr_u2026_);
      spr_u2122_.put(spr_u2046_.spr_u2019_, spr_u2046_);
   }
}
