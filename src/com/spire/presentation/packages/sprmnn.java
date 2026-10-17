package com.spire.presentation.packages;

@sprtea
public class sprmnn extends sprjin {
   @sprtea
   @Override
   public boolean spr_u246B__u2508_/* $VF was: spr⑫┈ */(int i) {
      switch (i) {
         case 5:
         case 6:
         case 8:

            return true;
         case 7:
         default:
            return false;
      }
   }

   @sprtea
   public static boolean spr_u2547__u2507_/* $VF was: spr╇┇ */(byte[] abyte) {
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         sprmzo sprmzo;
         (sprmzo = new sprmzo(sprpdja)).spr_u201C__u2514_/* $VF was: spr“└ */();
         int i = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();

         while ((i & 65535 & 65520) != 65472 || (i & 65535) == 65476 || (i & 65535) == 65484) {
            switch (i) {
               case 65504:
               case 65505:
               case 65506:
               case 65517:
               case 65518:

                  return true;
               case 65507:
               case 65508:
               case 65509:
               case 65510:
               case 65511:
               case 65512:
               case 65513:
               case 65514:
               case 65515:
               case 65516:
               default:
                  int j = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
                  sprpdja.spr_u2509__u2502_/* $VF was: spr┉│ */((j & 65535) - 2, 1);
                  i = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
            }
         }
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }

      return false;
   }

   @sprtea
   public static boolean spr_u250E__u2507_/* $VF was: spr┎┇ */(byte[] abyte) {
      sprpdja sprpdjax = new sprpdja(abyte);

      try {
         sprmzo sprmzo = new sprmzo(sprpdjax);
         byte b0 = 8;
         sprpdja sprpdjax__local70_18 = sprpdjax;
         sprpdjax__local70_18.spr_u25CF__u2501_/* $VF was: spr●━ */(b0);
         String s = "";
         String s1 = "";
         boolean flag = true;

         while (sprpdjax__local70_18.spr_u25A6_/* $VF was: spr▦ */() <= sprpdjax__local70_18.spr_u2031__u2013_/* $VF was: spr‱– */() - 8L) {
            long i = sprmzo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
            String s2 = new String(sprmzo.spr_u2522__u2517_/* $VF was: spr┢┗ */(4));
            if (flag) {
               s = s2;
               flag = false;
            }

            s1 = s2;
            if (sprpdjax__local70_18.spr_u25A6_/* $VF was: spr▦ */() + (i & 4294967295L) + 4L > sprpdjax__local70_18.spr_u2031__u2013_/* $VF was: spr‱– */()) {
               break;
            }

            sprpdjax__local70_18 = sprpdjax__local70_18;
            sprpdjax__local70_18.spr_u2509__u2502_/* $VF was: spr┉│ */((i & 4294967295L) + 4L, 1);
         }

         return "IHDR".equals(s) && "IEND".equals(s1);
      } finally {
         if (sprpdjax != null) {
            sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @sprtea
   public static boolean spr_u2446__u2508_/* $VF was: spr⑆┈ */(byte[] abyte) {
      return new spryvo(abyte).spr_u2121__u251B_/* $VF was: spr℡┛ */();
   }

   public sprmnn(int i, sprqt sprqt, int j) {
      super(i, sprqt, j);
   }

   @sprtea
   @Override
   public boolean spr_u3181__u2507_/* $VF was: sprㆁ┇ */(byte[] abyte) {
      switch (sprsto.spr_u253A__u251B_/* $VF was: spr┺┛ */(abyte)) {
         case 5:

            return spr_u2547__u2507_/* $VF was: spr╇┇ */(abyte);
         case 6:
            return spr_u250E__u2507_/* $VF was: spr┎┇ */(abyte);
         case 7:
         default:
            return false;
         case 8:
            return spr_u2446__u2508_/* $VF was: spr⑆┈ */(abyte);
      }
   }
}
