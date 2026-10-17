package com.spire.presentation.packages;

public class spribs {
   public static void spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr sprshr) {
      float f = 0.0F;
      float f1 = 0.0F;
      float f2 = 0.0F;
      float f3 = 0.0F;
      byte[] abyte = null;
      sprqgp sprqgp = null;
      String s = null;
      String s1 = null;
      sprxln sprxln = null;
      sprxkr sprxkr = sprshr.spr_u2531__u00AC_/* $VF was: spr┱¬ */();

      while (sprshr.spr_u252D__u2542_/* $VF was: spr┭╂ */()) {
         String a;
         if ((a = sprshr.spr_u25A7__u253B_/* $VF was: spr▧┻ */()).equals("transform")) {
            sprqgp = sprmir.spr_u21A1__u2541_/* $VF was: spr↡╁ */(sprshr.spr_u2540_/* $VF was: spr╀ */(), sprxkr);
         } else if (a.equals("x")) {
            f = sprmir.spr_u253D__u2540_/* $VF was: spr┽╀ */(sprshr.spr_u2540_/* $VF was: spr╀ */(), sprxkr);
         } else if (a.equals("y")) {
            f1 = sprmir.spr_u253D__u2540_/* $VF was: spr┽╀ */(sprshr.spr_u2540_/* $VF was: spr╀ */(), sprxkr);
         } else if (a.equals("width")) {
            f2 = sprmir.spr_u253D__u2540_/* $VF was: spr┽╀ */(sprshr.spr_u2540_/* $VF was: spr╀ */(), sprxkr);
         } else if (a.equals("height")) {
            f3 = sprmir.spr_u253D__u2540_/* $VF was: spr┽╀ */(sprshr.spr_u2540_/* $VF was: spr╀ */(), sprxkr);
         } else if (a.equals("href")) {
            s = sprshr.spr_u2540_/* $VF was: spr╀ */();
            abyte = sprxkr.spr_u2530__u2542_/* $VF was: spr┰╂ */(s);
         } else if (a.equals("id")) {
            s1 = sprshr.spr_u2540_/* $VF was: spr╀ */();
         } else if (a.equals(sprxqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("9M3QwQ;U2"))) {
            sprxln = sprxkr.spr_u3027__u2541_/* $VF was: spr〧╁ */(sprshr.spr_u2540_/* $VF was: spr╀ */());
         } else {
            sprfpaa sprfpaa = com.spire.presentation.packages.sprfpaa.spr_u2019_;
            String s4 = sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("u!@']7A!Qu\u0013.\u0004(\u0013u]&\u0014 Z0L%Q6@0PuU;PuC<X9\u00147Qu]2Z:F0P");
            Object[] aobject1 = new Object[1];
            boolean flag1 = true;
            aobject1[0] = sprshr.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
            sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(sprfpaa, String.format(s4, aobject1));
         }
      }

      if (abyte == null) {
         sprfpaa sprfpaax = sprfpaa.spr_u2026_;
         String s3 = sprxqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019@4O5UzM5@>\u00013L;F?\u0001xZj\\x");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = s;
         sprxkr.spr_u215D__u2542_/* $VF was: spr⅝╂ */(sprfpaax, String.format(s3, aobject));
         abyte = sprsto.spr_u2509__u251B_/* $VF was: spr┉┛ */();
      }

      sprson sprson = new sprson(new sprsuja(f, f1), new sprphja(f2, f3), abyte);
      if (sprqgp == null && sprxln == null) {
         sprxkr.spr_u25A2__u2509_/* $VF was: spr▢┉ */(sprson);
      } else {
         sprmrn a = new sprmrn();
         a.spr_u2595__u2508_/* $VF was: spr▕┈ */(sprqgp);
         a.spr_u258B__u2508_/* $VF was: spr▋┈ */(sprxln);
         sprxkr.spr_u25A2__u2509_/* $VF was: spr▢┉ */(a);
         sprxkr.spr_u2242__u250B_/* $VF was: spr≂┋ */(a);
         sprxkr.spr_u25A2__u2509_/* $VF was: spr▢┉ */(sprson);
         sprxkr.spr_u2519__u2509_/* $VF was: spr┙┉ */();
      }
   }
}
