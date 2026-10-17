package com.spire.presentation.license;

import com.spire.presentation.Presentation;
import com.spire.presentation.packages.sprsfka;
import com.spire.presentation.packages.sprujaa;
import java.io.InputStream;

public class LicenseProvider {
   public static void setLicenseKey(String s) {
      sprsfka.spr_u258E__u2532_/* $VF was: spr▎┲ */(s);
   }

   public static void setLicense(String s) {
      sprsfka.spr_u2120__u2447__uFEFF__u2014_/* $VF was: spr℠⑇﻿— */(s);
   }

   public static void clearLicense() {
      sprsfka.spr_u250D__u2449__uFEFF__u2014_/* $VF was: spr┍⑉﻿— */();
   }

   public static void setLicense(InputStream inputstream) {
      sprsfka.spr_u25A6__u2449__uFEFF__u2014_/* $VF was: spr▦⑉﻿— */(inputstream);
   }

   public static void setLicenseFileName(String s) {
      sprsfka.spr_u2504__u2449__uFEFF__u2014_/* $VF was: spr┄⑉﻿— */(s);
   }

   public static void loadLicense() {
      sprsfka.spr_u2243__u244A__uFEFF__u2014_/* $VF was: spr≃⑊﻿— */();
   }

   public static boolean unbindDevelopmentOrTestingLicenses() {
      return sprsfka.spr_u2021__u2449__uFEFF__u2014_/* $VF was: spr‡⑉﻿— */(
         sprsfka.spr_u252B__u2449__uFEFF__u2014_/* $VF was: spr┫⑉﻿— */(Presentation.spr_u201D_.getProperty(sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d+\u0019")))
      );
   }

   public static void setLicenseKey(String s, boolean i) {
      sprsfka.spr_u2586__u2449__uFEFF__u2014_/* $VF was: spr▆⑉﻿— */(s, (boolean)i);
   }
}
