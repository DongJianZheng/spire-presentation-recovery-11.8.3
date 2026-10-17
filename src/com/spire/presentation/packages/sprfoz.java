package com.spire.presentation.packages;

import com.spire.presentation.ParagraphEx;
import com.spire.presentation.TriState;
import java.lang.reflect.InvocationTargetException;

public class sprfoz extends sprzmz {
   private String spr_u203C_ = "urn:oasis:names:tc:opendocument:xmlns:style:1.0";
   public static String[] spr_u201D_;
   private String spr_u2031_ = "urn:oasis:names:tc:opendocument:xmlns:text:1.0";

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprkmz spr_u3020__u2592_/* $VF was: spr〠▒ */(sprcjz sprcjz, ParagraphEx paragraphex, int i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprkmz sprkmz = null;
      ParagraphEx paragraphex1 = paragraphex;
      sprpmz textProps = null;

      sprkmz sprkmzx;
      label124: {
         try {
            sprkmz = (sprkmz)this.spr_u25A1__u253B_/* $VF was: spr□┻ */("list-style", this.spr_u2031_);
         } catch (IllegalAccessException illegalaccessexception) {
            sprkmzx = sprkmz;
            illegalaccessexception.printStackTrace();
            break label124;
         } catch (InvocationTargetException invocationtargetexception) {
            sprkmzx = sprkmz;
            invocationtargetexception.printStackTrace();
            break label124;
         } catch (InstantiationException instantiationexception) {
            sprkmzx = sprkmz;
            instantiationexception.printStackTrace();
            break label124;
         }

         sprkmzx = sprkmz;
      }

      sprkmzx.spr_u2503__u00AC_/* $VF was: spr┃¬ */(new StringBuilder().insert(0, sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r")).append(sprcjz.spr_u203B_++).toString());
      switch (sprapz.spr_u201D_[paragraphex.getParagraphProperties().getTextTextBulletType().ordinal()]) {
         case 1: {

            sprigz a = (sprigz)sprkmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("list-level-style-bullet", this.spr_u2031_);
            a.spr_u2546__u2510_/* $VF was: spr╆┐ */(i);
            a.spr_u215A__u2593_/* $VF was: spr⅚▓ */(paragraphex.getParagraphProperties().getBulletChar());
            sprelz sprelz = (sprelz)a.spr_u25A1__u253B_/* $VF was: spr□┻ */("list-level-properties", this.spr_u203C_);
            if (!Double.isNaN(paragraphex.getParagraphProperties().getIndent()) && !Double.isNaN(paragraphex.getParagraphProperties().getLeftMargin())) {
               sprelz.spr_u00AC__u2594_/* $VF was: spr¬▔ */(paragraphex.getParagraphProperties().getIndent() + paragraphex.getParagraphProperties().getLeftMargin());
            }

            if (!Double.isNaN(paragraphex.getParagraphProperties().getIndent())) {
               sprelz.spr_u3180__u2593_/* $VF was: sprㆀ▓ */(paragraphex.getParagraphProperties().getIndent() * -1.0F);
            }

            sprpmz sprpmzx;
            label111: {
               (sprpmzx = (sprpmz)a.spr_u25A1__u253B_/* $VF was: spr□┻ */("text-properties", this.spr_u203C_))
                  .spr_u2026__u2591_/* $VF was: spr…░ */(paragraphex.getParagraphProperties().getBulletSize());
               label110:
               if (paragraphex.getParagraphProperties().isBulletInheritFont() == TriState.TRUE) {
                  try {
                     sprpmzx.spr_u2444__u252C_/* $VF was: spr⑄┬ */(
                        paragraphex.getParagraphProperties().getBulletFont().getFontName().charAt(0) != '+'
                           ? new StringBuilder()
                              .insert(0, sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("w"))
                              .append(paragraphex.getParagraphProperties().getBulletFont().getFontName())
                              .append(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("f"))
                              .toString()
                           : new StringBuilder()
                              .insert(0, sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("w"))
                              .append(paragraphex.getParagraphProperties().getBulletFont().getFontName(paragraphex.getSlide().getTheme()))
                              .append(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("f"))
                              .toString()
                     );
                  } catch (Exception exception2) {
                     exception2.printStackTrace();
                     break label110;
                  }

                  paragraphex1 = paragraphex;
                  break label111;
               }

               paragraphex1 = paragraphex;
            }

            if (paragraphex1.getParagraphProperties().spr_u21A1_ == TriState.TRUE) {
               try {
                  sprpmzx.spr_u2580__u2591_/* $VF was: spr▀░ */(paragraphex.getParagraphProperties().getBulletColor().spr_u2121__u2539_/* $VF was: spr℡┹ */());
                  return sprkmz;
               } catch (Exception exception) {
                  exception.printStackTrace();
                  return sprkmz;
               }
            }
         }
         case 3:
         default:
            return sprkmz;
         case 2: {
            sprtnz a;
            (a = (sprtnz)sprkmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("list-level-style-number", this.spr_u2031_)).spr_u2546__u2510_/* $VF was: spr╆┐ */(i);
            sprtnz sprtnzx;
            switch (sprapz.spr_u2031_[paragraphex.getParagraphProperties().getNumberedBulletStyle().ordinal()]) {
               case 1:
                  sprtnzx = a;


                  a.spr_u233A__u2594_/* $VF was: spr⌺▔ */("(");
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(")");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */("a");
                  break;
               case 2:
                  sprtnzx = a;
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(")");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */("a");
                  break;
               case 3:
                  sprtnzx = a;
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(".");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */("a");
                  break;
               case 4:
                  sprtnzx = a;
                  a.spr_u233A__u2594_/* $VF was: spr⌺▔ */("(");
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(")");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011"));
                  break;
               case 5:
                  sprtnzx = a;
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(")");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000"));
                  break;
               case 6:
                  sprtnzx = a;
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(".");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011"));
                  break;
               case 7:
               case 8:
                  sprtnzx = a;
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(".");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */("1");
                  break;
               case 9:
                  sprtnzx = a;
                  a.spr_u233A__u2594_/* $VF was: spr⌺▔ */("(");
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(")");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */("1");
                  break;
               case 10:
                  sprtnzx = a;
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(")");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */("1");
                  break;
               case 11:
                  sprtnzx = a;
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */("1");
                  break;
               case 12:
                  sprtnzx = a;
                  a.spr_u233A__u2594_/* $VF was: spr⌺▔ */("(");
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(")");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */("i");
                  break;
               case 13:
                  sprtnzx = a;
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(")");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */("i");
                  break;
               case 14:
                  sprtnzx = a;
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(".");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */("i");
                  break;
               case 15:
                  sprtnzx = a;
                  a.spr_u233A__u2594_/* $VF was: spr⌺▔ */("(");
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(")");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b"));
                  break;
               case 16:
                  sprtnzx = a;
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(")");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019"));
                  break;
               case 17:
                  sprtnzx = a;
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(".");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b"));
                  break;
               default:
                  sprtnzx = a;
                  a.spr_u257F__u2592_/* $VF was: spr╿▒ */(".");
                  a.spr_u2444__u2593_/* $VF was: spr⑄▓ */("1");
            }

            sprelz bulletProps = (sprelz)sprtnzx.spr_u25A1__u253B_/* $VF was: spr□┻ */("list-level-properties", this.spr_u203C_);
            if (!Double.isNaN(paragraphex.getParagraphProperties().getIndent()) && !Double.isNaN(paragraphex.getParagraphProperties().getLeftMargin())) {
               bulletProps.spr_u00AC__u2594_/* $VF was: spr¬▔ */(paragraphex.getParagraphProperties().getIndent() + paragraphex.getParagraphProperties().getLeftMargin());
            }

            if (!Double.isNaN(paragraphex.getParagraphProperties().getIndent())) {
               bulletProps.spr_u3180__u2593_/* $VF was: sprㆀ▓ */(paragraphex.getParagraphProperties().getIndent() * -1.0F);
            }

            label94: {
               (textProps = (sprpmz)bulletProps.spr_u25A1__u253B_/* $VF was: spr□┻ */("text-properties", this.spr_u203C_))
                  .spr_u2026__u2591_/* $VF was: spr…░ */(paragraphex.getParagraphProperties().getBulletSize());
               label93:
               if (paragraphex.getParagraphProperties().isBulletInheritFont() == TriState.TRUE
                  && paragraphex.getParagraphProperties().getBulletFont().getFontName().length() > 0) {
                  try {
                     textProps.spr_u2444__u252C_/* $VF was: spr⑄┬ */(
                        paragraphex.getParagraphProperties().getBulletFont().getFontName().charAt(0) != '+'
                           ? new StringBuilder()
                              .insert(0, sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("w"))
                              .append(paragraphex.getParagraphProperties().getBulletFont().getFontName())
                              .append(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("f"))
                              .toString()
                           : new StringBuilder()
                              .insert(0, sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("w"))
                              .append(paragraphex.getParagraphProperties().getBulletFont().getFontName(paragraphex.getSlide().getTheme()))
                              .append(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("f"))
                              .toString()
                     );
                  } catch (Exception exception1) {
                     exception1.printStackTrace();
                     break label93;
                  }

                  textProps = textProps;
                  break label94;
               }

               textProps = textProps;
            }

            textProps.spr_u2026__u2591_/* $VF was: spr…░ */(paragraphex.getParagraphProperties().getBulletSize());
            return sprkmz;
         }
      }
   }

   public sprfoz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "styles";
      astring[1] = "automatic-styles";
      astring[2] = "master-styles";
      spr_u201D_ = astring;
   }

   public sprokz spr_u2518__u2592_/* $VF was: spr┘▒ */(String s) {
      sprokz sprokz = null;

      sprokz sprokzx;
      label19: {
         try {
            sprokz = (sprokz)this.spr_u25A1__u253B_/* $VF was: spr□┻ */("style", this.spr_u203C_);
         } catch (IllegalAccessException illegalaccessexception) {
            sprokzx = sprokz;
            illegalaccessexception.printStackTrace();
            break label19;
         } catch (InvocationTargetException invocationtargetexception) {
            sprokzx = sprokz;
            invocationtargetexception.printStackTrace();
            break label19;
         } catch (InstantiationException instantiationexception) {
            sprokzx = sprokz;
            instantiationexception.printStackTrace();
            break label19;
         }

         sprokzx = sprokz;
      }

      sprokzx.spr_u2503__u00AC_/* $VF was: spr┃¬ */(s);
      return sprokz;
   }
}
