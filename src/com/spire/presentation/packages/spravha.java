package com.spire.presentation.packages;

public final class spravha {
   private String spr_uFE3C_;
   private String spr_u2023_;
   public static final String spr_u2013_ = "Content Type";
   public static final String spr_uFEFF__u2014_ = "2.5.29.17";
   public static final String spr_u00AC_ = "Signing Time";
   public static final String spr_uFE3B_ = "Subject Alternative Name";
   public static final String spr_u203B_ = "1.2.840.113549.1.9.3";
   public static final String spr_u00A7_ = "1.2.840.113549.3.7";
   public static final String spr_u2046_ = "1.3.14.3.2.26";
   public static final String spr_u2122_ = "1.2.840.113549.1.9.5";
   public static final String spr_u2021_ = "1.2.840.113549.1.7.1";
   public static final String spr_u2022_ = "1.2.840.113549.1.9.4";
   public static final String spr_u00AE_ = "PKCS 7 Data";
   public static final String spr_u00A9_ = "Netscape Cert Type";
   public static final String spr_u2019_ = "1.2.840.113549.1.1.1";
   public static final String spr_u00B6_ = "2.16.840.1.113730.1.1";
   public static final String spr_u201C_ = "md5";
   public static final String spr_u2018_ = "Message Digest";
   public static final String spr_u2020_ = "3des";
   private static final sprusca spr_u2026_;
   public static final String spr_u203C_ = "RSA";
   public static final String spr_u201D_ = "1.2.840.113549.2.5";
   public static final String spr_u2031_ = "sha1";

   public spravha(spravha spravha) {
      if (spravha == null) {
         throw new sprkyja(sprfmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("@PK"));
      }

      this.spr_uFE3C_ = spravha.spr_u2540_/* $VF was: spr╀ */();
      this.spr_u2023_ = spravha.spr_u25A4__u2588_/* $VF was: spr▤█ */();
   }

   public void spr_u3027__u222C__uFEFF__u2014_(java.lang.String arg0) {
      this.spr_u2023_ = arg0;
      java.lang.String recoveredValue0 = this.spr_u2023_;
      java.lang.String recoveredValue1 = this.spr_u2502__u2019_((java.lang.String)(recoveredValue0));
      this.spr_uFE3C_ = recoveredValue1;
      return;
   }

   public spravha(String s, String s1) {
      this.spr_uFE3C_ = s;
      this.spr_u2023_ = s1;
   }

   static {
      String[] astring = new String[28];
      boolean flag = true;
      astring[0] = "1.2.840.113549.1.1.1";
      astring[1] = "1.2.840.113549.1.7.1";
      astring[2] = "1.2.840.113549.1.9.3";
      astring[3] = "1.2.840.113549.1.9.4";
      astring[4] = "1.2.840.113549.1.9.5";
      astring[5] = "1.2.840.113549.3.7";
      astring[6] = "2.5.29.19";
      astring[7] = "2.5.29.15";
      astring[8] = "2.5.29.37";
      astring[9] = "2.5.29.14";
      astring[10] = "2.5.29.17";
      astring[11] = "2.16.840.1.113730.1.1";
      astring[12] = "1.2.840.113549.2.5";
      astring[13] = "1.3.14.3.2.26";
      astring[14] = "RSA";
      astring[15] = "PKCS 7 Data";
      astring[16] = "Content Type";
      astring[17] = "Message Digest";
      astring[18] = "Signing Time";
      astring[19] = "3des";
      astring[20] = "Basic Constraints";
      astring[21] = "Key Usage";
      astring[22] = "Enhanced Key Usage";
      astring[23] = "Subject Key Identifier";
      astring[24] = "Subject Alternative Name";
      astring[25] = "Netscape Cert Type";
      astring[26] = "md5";
      astring[27] = "sha1";
      spr_u2026_ = new sprusca(astring);
   }

   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_uFE3C_;
   }

   public spravha() {
   }

   public String spr_u25A4__u2588_/* $VF was: spr▤█ */() {
      return this.spr_u2023_;
   }

   public spravha(String s) {
      if (s == null) {
         throw new sprkyja(sprdtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0018B"));
      }

      this.spr_uFE3C_ = s;
      this.spr_u2023_ = this.spr_u00AE__u250E_/* $VF was: spr®┎ */(s);
   }

   public void spr_u25CD__u2506_/* $VF was: spr◍┆ */(String s) {
      this.spr_uFE3C_ = s;
      this.spr_u2023_ = this.spr_u00AE__u250E_/* $VF was: spr®┎ */(this.spr_uFE3C_);
   }

   private String spr_u00AE__u250E_(String arg0) {
      switch (spr_u2026_.spr_u2327__u2157_(arg0)) {
         case 0:

            return "RSA";
         case 1:
            return "PKCS 7 Data";
         case 2:
            return "Content Type";
         case 3:
            return "Message Digest";
         case 4:
            return "Signing Time";
         case 5:
            return "3des";
         case 6:
            return "Basic Constraints";
         case 7:
            return "Key Usage";
         case 8:
            return "Enhanced Key Usage";
         case 9:
            return "Subject Key Identifier";
         case 10:
            return "Subject Alternative Name";
         case 11:
            return "Netscape Cert Type";
         case 12:
            return "md5";
         case 13:
            return "sha1";
         default:
            return this.spr_u2023_;
      }
   }

   private java.lang.String spr_u2502__u2019_(java.lang.String arg0) {
      com.spire.presentation.packages.sprusca recoveredValue0 = com.spire.presentation.packages.spravha.spr_u2026_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprusca)(recoveredValue0)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue1) {
         case 14: {
         java.lang.String recoveredValue2 = "1.2.840.113549.1.1.1";
         java.lang.String recoveredValue3 = (java.lang.String)(recoveredValue2);
         looprecoveredValue4: while (true) {
            if (!(0 != 0)) {
               return (java.lang.String)(recoveredValue3);
            }
            java.lang.String recoveredValue5 = (java.lang.String)(recoveredValue3);
            recoveredValue3 = recoveredValue5;
            continue looprecoveredValue4;
         }
         }
         case 15: {
         java.lang.String recoveredValue6 = "1.2.840.113549.1.7.1";
         return (java.lang.String)(recoveredValue6);
         }
         case 16: {
         java.lang.String recoveredValue7 = "1.2.840.113549.1.9.3";
         return (java.lang.String)(recoveredValue7);
         }
         case 17: {
         java.lang.String recoveredValue8 = "1.2.840.113549.1.9.4";
         return (java.lang.String)(recoveredValue8);
         }
         case 18: {
         java.lang.String recoveredValue9 = "1.2.840.113549.1.9.5";
         return (java.lang.String)(recoveredValue9);
         }
         case 19: {
         java.lang.String recoveredValue10 = "1.2.840.113549.3.7";
         return (java.lang.String)(recoveredValue10);
         }
         case 20: {
         java.lang.String recoveredValue11 = "2.5.29.19";
         return (java.lang.String)(recoveredValue11);
         }
         case 21: {
         java.lang.String recoveredValue12 = "2.5.29.15";
         return (java.lang.String)(recoveredValue12);
         }
         case 22: {
         java.lang.String recoveredValue13 = "2.5.29.37";
         return (java.lang.String)(recoveredValue13);
         }
         case 23: {
         java.lang.String recoveredValue14 = "2.5.29.14";
         return (java.lang.String)(recoveredValue14);
         }
         case 24: {
         java.lang.String recoveredValue15 = "2.5.29.17";
         return (java.lang.String)(recoveredValue15);
         }
         case 25: {
         java.lang.String recoveredValue16 = "2.16.840.1.113730.1.1";
         return (java.lang.String)(recoveredValue16);
         }
         case 26: {
         java.lang.String recoveredValue17 = "1.2.840.113549.2.5";
         return (java.lang.String)(recoveredValue17);
         }
         case 27: {
         java.lang.String recoveredValue18 = "1.3.14.3.2.26";
         return (java.lang.String)(recoveredValue18);
         }
         default: {
         java.lang.String recoveredValue19 = ((com.spire.presentation.packages.spravha)(this)).spr_uFE3C_;
         return (java.lang.String)(recoveredValue19);
         }
      }
   }
}
