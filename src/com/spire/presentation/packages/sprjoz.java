package com.spire.presentation.packages;

public class sprjoz extends sprhpz {
   public static String spr_u00B6_ = "http://www.w3.org/1999/xlink";
   public static String spr_u201C_ = "urn:oasis:names:tc:opendocument:xmlns:office:1.0";
   public static String spr_u2018_ = "urn:oasis:names:tc:opendocument:xmlns:animation:1.0";
   public static sprsiz spr_u2020_ = new sprsiz(spr_u201C_);
   public static String spr_u2026_ = "urn:oasis:names:tc:opendocument:xmlns:presentation:1.0";
   public static String spr_u203C_ = "urn:oasis:names:tc:opendocument:xmlns:smil-compatible:1.0";
   public static String spr_u201D_ = "http://openoffice.org/2004/office";
   public static String spr_u2031_ = "urn:oasis:names:tc:opendocument:xmlns:config:1.0";

   static {
      try {
         spr_u2020_.spr_u2529__u2590_/* $VF was: spr┩▐ */(spr_u201C_, "document-settings", spruhz.class);
         spr_u2020_.spr_u2529__u2590_/* $VF was: spr┩▐ */(spr_u201C_, "settings", spruhz.class);
         spr_u2020_.spr_u252D__u2590_/* $VF was: spr┭▐ */(spr_u2031_, spraqz.spr_u2031_, spraqz.class);
         spr_u2020_.spr_u2529__u2590_/* $VF was: spr┩▐ */(spr_u2031_, sprxqz.spr_u2031_, sprxqz.class);
      } catch (NoSuchMethodException nosuchmethodexception) {
         nosuchmethodexception.printStackTrace();
      } catch (sprpjz sprpjz) {
         sprpjz.printStackTrace();
      }
   }

   @Override
   public sprsiz spr_u2586__u253B_/* $VF was: spr▆┻ */() {
      return spr_u2020_;
   }

   public sprjoz(sprcjz sprcjz) {
      super(sprcjz);
   }
}
