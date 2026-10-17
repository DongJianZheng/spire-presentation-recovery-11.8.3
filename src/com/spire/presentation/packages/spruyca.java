package com.spire.presentation.packages;

import java.util.Iterator;

public final class spruyca {
   public static sprvz spr_u232B__u250D_/* $VF was: spr⌫┍ */(sprvz sprvz) {
      return new sprlzca(sprvz);
   }

   public static boolean spr_u2156__u2158_/* $VF was: spr⅖⅘ */(sproq sproq, sprvfia sprvfia) {
      for (Object object : sproq) {
         if (!sprvfia.spr_u2021__u2242__uFEFF__u2014_/* $VF was: spr‡≂﻿— */(object)) {
            return false;
         }
      }

      return true;
   }

   public static String spr_u257D__u2158_/* $VF was: spr╽⅘ */(sproq sproq) {
      sprghha sprghha = new sprghha("[");
      sprtca sprtcax;
      if ((sprtcax = sproq.iterator()).hasNext()) {
         sprtca sprtcax__local24_17 = sprtcax;
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprtcax__local24_17.next().toString());

         while (sprtcax__local24_17.hasNext()) {
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\|"));
            sprtcax__local24_17 = sprtcax__local24_17;
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprtcax__local24_17.next().toString());
         }
      }

      sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(']');
      return sprghha.toString();
   }

   public static spraka spr_u2511__u2159_/* $VF was: spr┑⅙ */(spraka spraka) {
      return new sprdxca(spraka);
   }

   public static void spr_u25D1__u2158_/* $VF was: spr◑⅘ */(sprvz sprvz, sprww sprww) {
      Iterator iterator;
      Iterator iterator1 = iterator = sprww.iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         sprvz.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }
   }

   public static sprmy spr_u2593__u2158_/* $VF was: spr▓⅘ */(sprmy sprmy) {
      return new sprsvca(sprmy);
   }
}
