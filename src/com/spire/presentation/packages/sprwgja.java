package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Properties;

public abstract class sprwgja {
   public String spr_u2013__u232B__uFEFF__u2014_/* $VF was: spr–⌫﻿— */(String s) {
      for (sprdjca sprdjca : sprmlca.spr_u2339__u2159_/* $VF was: spr⌹⅙ */(
         sprjqca.spr_u246B__u2159_/* $VF was: spr⑫⅙ */(this.spr_u2508__u232B__uFEFF__u2014_/* $VF was: spr┈⌫﻿— */(), this.spr_u2509__u2021_/* $VF was: spr┉‡ */())
      )) {
         Properties properties = new Properties();

         Properties properties1;
         label30: {
            try {
               properties.load(sprdjca.spr_u2534__u00AE_/* $VF was: spr┴® */().spr_u2541__u2502_/* $VF was: spr╁│ */());
            } catch (IOException ioexception) {
               properties1 = properties;
               ioexception.printStackTrace();
               break label30;
            }

            properties1 = properties;
         }

         Enumeration enumeration = properties1.keys();

         while (enumeration.hasMoreElements()) {
            String s1;
            if ((s1 = (String)enumeration.nextElement()).equals(s)) {
               return properties.getProperty(s1);
            }
         }
      }

      return "";
   }

   public abstract String spr_u2508__u232B__uFEFF__u2014_/* $VF was: spr┈⌫﻿— */();

   public abstract String spr_u2509__u2021_/* $VF was: spr┉‡ */();
}
