package com.spire.presentation.packages;

import java.util.regex.Pattern;

public class spryeda {
   private Pattern spr_u2018_;
   private static final int spr_u2020_ = 3;
   private static final int spr_u2026_ = 2;
   private static final int spr_u203C_ = 1;
   private static final int spr_u201D_ = 5;
   private static final int spr_u2031_ = 4;

   public spryeda(String s) {
      this.spr_u2018_ = Pattern.compile(sprywca.spr_u2592__u2159_/* $VF was: spr▒⅙ */(s), 32);
   }

   public boolean spr_u2046__u3181_/* $VF was: spr⁆ㆁ */(String s) {
      return this.spr_u2018_.matcher(s).find();
   }
}
