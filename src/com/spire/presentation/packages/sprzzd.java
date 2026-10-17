package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbcca;
import com.spire.presentation.packages.sprbqe;
import com.spire.presentation.packages.spribe;
import com.spire.presentation.packages.sprjyk;
import com.spire.presentation.packages.sprmma;
import com.spire.presentation.packages.sprnke;
import com.spire.presentation.packages.sprok;
import com.spire.presentation.packages.sprqge;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprvfe;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprx;
import com.spire.presentation.packages.sprywa;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class sprzzd {
   public static String spr_u2103__u21C7_/* $VF was: spr℃⇇ */(spra spra) {
      StringBuffer stringbuffer = new StringBuffer();
      StringBuffer stringbuffer1;
      if (spra instanceof sprx && !(spra instanceof sprbqe)) {
         String s;
         if ((s = ((sprx)spra).spr_u2327_/* $VF was: spr⌧ */()).length() > 0 && s.charAt(0) == '#') {
            stringbuffer.append("\\" + s);
         } else {
            stringbuffer.append(s);
         }

         stringbuffer1 = stringbuffer;
      } else {
         try {
            stringbuffer.append(
               new StringBuilder()
                  .insert(0, "#")
                  .append(spr_u2120__u2030_/* $VF was: spr℠‰ */(sprmma.spr_u251C__u201D_/* $VF was: spr├” */(spra.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"))))
                  .toString()
            );
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("V!q0kuo4u |uq4juw:90w6v1|193v't"));
         }

         stringbuffer1 = stringbuffer;
      }

      int k = stringbuffer1.length();
      int i = 0;
      if (stringbuffer.length() >= 2 && stringbuffer.charAt(0) == '\\' && stringbuffer.charAt(1) == '#') {
         i += 2;
      }

      for (int l = i; l != k; l = ++i) {
         if (stringbuffer.charAt(i) == ','
            || stringbuffer.charAt(i) == '"'
            || stringbuffer.charAt(i) == '\\'
            || stringbuffer.charAt(i) == '+'
            || stringbuffer.charAt(i) == '='
            || stringbuffer.charAt(i) == '<'
            || stringbuffer.charAt(i) == '>'
            || stringbuffer.charAt(i) == ';') {
            stringbuffer.insert(i++, "\\");
            k++;
         }
      }

      byte b0 = 0;
      if (stringbuffer.length() > 0) {
         stringbuffer1 = stringbuffer;

         while (stringbuffer1.length() > b0 && stringbuffer.charAt(b0) == ' ') {
            stringbuffer1 = stringbuffer;
            byte b1 = b0;
            b0 += 2;
            stringbuffer.insert(b1, "\\");
         }
      }

      int j;
      for (int i1 = j = stringbuffer.length() - 1; i1 >= 0 && stringbuffer.charAt(j) == ' '; i1 = j) {
         stringbuffer.insert(j--, '\\');
      }

      return stringbuffer.toString();
   }

   public static String spr_u2507__u2031_/* $VF was: spr┇‱ */(String s) {
      StringBuffer stringbuffer = new StringBuffer();
      if (s.length() != 0) {
         char c0;
         stringbuffer.append(c0 = s.charAt(0));
         int i = 1;

         for (int j = i; j < s.length(); j = i) {
            char c1 = s.charAt(i);
            if (c0 != ' ' || c1 != ' ') {
               stringbuffer.append(c1);
            }

            i++;
            c0 = c1;
         }
      }

      return stringbuffer.toString();
   }

      public static boolean spr_u2524__u21C7_(com.spire.presentation.packages.sprnke arg0, com.spire.presentation.packages.sprnke arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprnke)(arg0)).spr_u2504__u21C6_();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprnke)(arg1)).spr_u2504__u21C6_();
         if (!((recoveredValue1 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprqge recoveredValue2 = ((com.spire.presentation.packages.sprnke)(arg0)).spr_u2530__u21C7_();
            com.spire.presentation.packages.sprqge recoveredValue3 = ((com.spire.presentation.packages.sprnke)(arg1)).spr_u2530__u21C7_();
            boolean recoveredValue4 = com.spire.presentation.packages.sprzzd.spr_u253F__u21C7_((com.spire.presentation.packages.sprqge)(recoveredValue2), (com.spire.presentation.packages.sprqge)(recoveredValue3));
            return recoveredValue4;
         }
         return ((0 & 1) != 0);
      } else {
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprnke)(arg1)).spr_u2504__u21C6_();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprqge[] recoveredValue6 = ((com.spire.presentation.packages.sprnke)(arg0)).spr_u2540__u21C6_();
            com.spire.presentation.packages.sprqge[] recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprqge[] recoveredValue8 = ((com.spire.presentation.packages.sprnke)(arg1)).spr_u2540__u21C6_();
            com.spire.presentation.packages.sprqge[] recoveredValue9 = recoveredValue8;
            int recoveredValue10 = recoveredValue7.length;
            int recoveredValue11 = recoveredValue9.length;
            if (!(recoveredValue10 == recoveredValue11)) {
               return ((0 & 1) != 0);
            }
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(0);
            looprecoveredValue15: while (true) {
               int recoveredValue16 = recoveredValue7.length;
               if (recoveredValue14 == recoveredValue16) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprqge recoveredValue17 = recoveredValue7[recoveredValue13];
                  com.spire.presentation.packages.sprqge recoveredValue18 = recoveredValue9[recoveredValue13];
                  boolean recoveredValue19 = com.spire.presentation.packages.sprzzd.spr_u253F__u21C7_((com.spire.presentation.packages.sprqge)(recoveredValue17), (com.spire.presentation.packages.sprqge)(recoveredValue18));
                  if (!((recoveredValue19 ? 1 : 0) != 0)) {
                     return ((0 & 1) != 0);
                  }
                  int recoveredValue20 = recoveredValue13 + (1);
                  int recoveredValue21 = (int)(recoveredValue20);
                  int recoveredValue22 = (int)(recoveredValue20);
                  recoveredValue13 = recoveredValue21;
                  recoveredValue14 = recoveredValue22;
                  continue looprecoveredValue15;
               }
            }
         }
      }
   }


   public static String[] spr_u252B__u21C6_/* $VF was: spr┫⇆ */(sprtzd sprtzd, Hashtable hashtable) {
      int i = 0;
      Enumeration enumeration = hashtable.elements();

      label28:
      while (true) {
         for (Enumeration enumeration2 = enumeration; enumeration2.hasMoreElements(); i++) {
            if (!sprtzd.equals(enumeration.nextElement())) {
               continue label28;
            }

            enumeration2 = enumeration;
         }

         String[] astring1 = new String[i];
         boolean flag = true;
         String[] astring = astring1;
         i = 0;
         Enumeration enumeration1 = hashtable.keys();

         while (enumeration1.hasMoreElements()) {
            String s = (String)enumeration1.nextElement();
            if (sprtzd.equals(hashtable.get(s))) {
               astring[i++] = s;
            }
         }

         return astring;
      }
   }

   public static java.lang.String spr_u233C__u2031_(java.lang.String arg0) {
      java.lang.String recoveredValue0 = ((java.lang.String)(arg0)).trim();
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprywa.spr_u2578__u201D_((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((java.lang.String)(recoveredValue1)).length();
      if (recoveredValue3 <= 0) {
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprzzd.spr_u2507__u2031_((java.lang.String)(recoveredValue2));
         java.lang.String recoveredValue5 = recoveredValue4;
         return (java.lang.String)(recoveredValue4);
      } else {
         char recoveredValue6 = ((java.lang.String)(recoveredValue2)).charAt((int)(0));
         if (recoveredValue6 != 35) {
            java.lang.String recoveredValue7 = com.spire.presentation.packages.sprzzd.spr_u2507__u2031_((java.lang.String)(recoveredValue2));
            java.lang.String recoveredValue8 = recoveredValue7;
            return (java.lang.String)(recoveredValue7);
         } else {
            com.spire.presentation.packages.sprvva recoveredValue9 = com.spire.presentation.packages.sprzzd.spr_u2446__u2031_((java.lang.String)(recoveredValue2));
            com.spire.presentation.packages.sprvva recoveredValue10 = recoveredValue9;
            boolean recoveredValue11 = (recoveredValue9 instanceof com.spire.presentation.packages.sprx);
            if ((recoveredValue11 ? 1 : 0) == 0) {
               java.lang.String recoveredValue12 = com.spire.presentation.packages.sprzzd.spr_u2507__u2031_((java.lang.String)(recoveredValue2));
               java.lang.String recoveredValue13 = recoveredValue12;
               return (java.lang.String)(recoveredValue12);
            } else {
               com.spire.presentation.packages.sprx recoveredValue14 = (com.spire.presentation.packages.sprx)(recoveredValue10);
               java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprx)(recoveredValue14)).spr_u2327_();
               java.lang.String recoveredValue16 = ((java.lang.String)(recoveredValue15)).trim();
               java.lang.String recoveredValue17 = com.spire.presentation.packages.sprywa.spr_u2578__u201D_((java.lang.String)(recoveredValue16));
               java.lang.String recoveredValue18 = recoveredValue17;
               java.lang.String recoveredValue19 = com.spire.presentation.packages.sprzzd.spr_u2507__u2031_((java.lang.String)(recoveredValue18));
               java.lang.String recoveredValue20 = recoveredValue19;
               return (java.lang.String)(recoveredValue19);
            }
         }
      }
   }

   public static spra spr_u252A__u21C6_/* $VF was: spr┪⇆ */(String s, int i) throws IOException {
      byte[] abyte1 = new byte[(s.length() - i) / 2];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int j;
      for (int k = j = 0; k != abyte.length; k = j) {
         char c0 = s.charAt(j * 2 + i);
         char c1 = s.charAt(j * 2 + i + 1);
         int l = j;
         b0 = (byte)(spr_u2533__u21C7_/* $VF was: spr┳⇇ */(c0) << 4 | spr_u2533__u21C7_/* $VF was: spr┳⇇ */(c1));
         j++;
         abyte[l] = b0;
      }

      return sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
   }

   public static sprtzd spr_u250D__u21C7_/* $VF was: spr┍⇇ */(String s, Hashtable hashtable) {
      if (sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s).startsWith(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aP\u00117"))) {
         return new sprtzd(s.substring(4));
      } else if (s.charAt(0) >= '0' && s.charAt(0) <= '9') {
         return new sprtzd(s);
      } else {
         sprtzd sprtzd;
         if ((sprtzd = (sprtzd)hashtable.get(sprywa.spr_u2578__u201D_/* $VF was: spr╸” */(s))) == null) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprjyk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015@+@/Y.\u000e/L*K#Z`G$\u000em\u000e"))
                  .append(s)
                  .append(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9x9%x&j0}um:91p&m<w2l<j=|19;x8|"))
                  .toString()
            );
         } else {
            return sprtzd;
         }
      }
   }

   public static void spr_u2502__u21C6_/* $VF was: spr│⇆ */(StringBuffer stringbuffer, sprnke sprnke, Hashtable hashtable) {
      if (sprnke.spr_u2504__u21C6_/* $VF was: spr┄⇆ */()) {
         sprqge[] asprqge = sprnke.spr_u2540__u21C6_/* $VF was: spr╀⇆ */();
         boolean flag = true;

         int i;
         for (int j = i = 0; j != asprqge.length; j = i) {
            StringBuffer stringbuffer1;
            if (flag) {
               flag = false;
               stringbuffer1 = stringbuffer;
            } else {
               stringbuffer1 = stringbuffer;
               stringbuffer.append('+');
            }

            spr_u2026__u21C6_/* $VF was: spr…⇆ */(stringbuffer1, asprqge[i++], hashtable);
         }
      } else {
         spr_u2026__u21C6_/* $VF was: spr…⇆ */(stringbuffer, sprnke.spr_u2530__u21C7_/* $VF was: spr┰⇇ */(), hashtable);
      }
   }

   public static sprnke[] spr_u2158__u21C7_/* $VF was: spr⅘⇇ */(String s, sprok sprok) {
      spribe spribexxxxx = new spribe(s);
      sprvfe sprvfe = new sprvfe(sprok);

      while (spribexxxxx.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
         String s1;
         if ((s1 = spribexxxxx.spr_u3028__u21AE_/* $VF was: spr〨↮ */()).indexOf(43) > 0) {
            spribe spribex = new spribe(s1, '+');
            spribe spribexx;
            spribe spribexxx = spribexx = new spribe(spribex.spr_u3028__u21AE_/* $VF was: spr〨↮ */(), '=');
            String s4 = spribexxx.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
            if (!spribexxx.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
               throw new IllegalArgumentException(sprjyk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"O$B9\u000e&A2C!Z4K$\u000e$G2K#Z/\\9\u000e3Z2G.I"));
            }

            String s5 = spribexx.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
            sprtzd sprtzd = sprok.spr_u215D_/* $VF was: spr⅝ */(s4.trim());
            if (spribex.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
               Vector vector = new Vector();
               Vector vector1 = new Vector();
               spribexxx = spribex;
               vector.addElement(sprtzd);
               vector1.addElement(spr_u2328__u2030_/* $VF was: spr⌨‰ */(s5));

               while (spribexxx.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
                  spribexxx = spribexx = new spribe(spribex.spr_u3028__u21AE_/* $VF was: spr〨↮ */(), '=');
                  s4 = spribexxx.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
                  if (!spribexxx.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
                     throw new IllegalArgumentException(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("7x1u,93v't4m!|191p'|6m:k,9&m'p;~"));
                  }

                  s5 = spribexx.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
                  sprtzd = sprok.spr_u215D_/* $VF was: spr⅝ */(s4.trim());
                  spribexxx = spribex;
                  vector.addElement(sprtzd);
                  vector1.addElement(spr_u2328__u2030_/* $VF was: spr⌨‰ */(s5));
               }

               sprvfe.spr_u2587__u21C7_/* $VF was: spr▇⇇ */(spr_u251B__u21C7_/* $VF was: spr┛⇇ */(vector), spr_u2447__u21C7_/* $VF was: spr⑇⇇ */(vector1));
            } else {
               sprvfe.spr_u250E__u21C7_/* $VF was: spr┎⇇ */(sprtzd, spr_u2328__u2030_/* $VF was: spr⌨‰ */(s5));
            }
         } else {
            spribe spribex;
            spribe spribexx = spribex = new spribe(s1, '=');
            String s2 = spribexx.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
            if (!spribexx.spr_u2031__u21AE_/* $VF was: spr‱↮ */()) {
               throw new IllegalArgumentException(sprjyk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"O$B9\u000e&A2C!Z4K$\u000e$G2K#Z/\\9\u000e3Z2G.I"));
            }

            String s3 = spribex.spr_u3028__u21AE_/* $VF was: spr〨↮ */();
            sprtzd sprtzdx = sprok.spr_u215D_/* $VF was: spr⅝ */(s2.trim());
            sprvfe.spr_u250E__u21C7_/* $VF was: spr┎⇇ */(sprtzdx, spr_u2328__u2030_/* $VF was: spr⌨‰ */(s3));
         }
      }

      return sprvfe.spr_u2535__u2013_/* $VF was: spr┵– */().spr_u2525__u21C6_/* $VF was: spr┥⇆ */();
   }

   public static void spr_u2026__u21C6_/* $VF was: spr…⇆ */(StringBuffer stringbuffer, sprqge sprqge, Hashtable hashtable) {
      String s;
      StringBuffer stringbuffer1;
      if ((s = (String)hashtable.get(sprqge.spr_u2583_/* $VF was: spr▃ */())) != null) {
         stringbuffer1 = stringbuffer;
         stringbuffer.append(s);
      } else {
         stringbuffer1 = stringbuffer;
         stringbuffer.append(sprqge.spr_u2583_/* $VF was: spr▃ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
      }

      stringbuffer1.append('=');
      stringbuffer.append(spr_u2103__u21C7_/* $VF was: spr℃⇇ */(sprqge.spr_u2540_/* $VF was: spr╀ */()));
   }

   private static String spr_u2328__u2030_(String arg0) {
      if (arg0.length() != 0 && (arg0.indexOf(92) >= 0 || arg0.indexOf(34) >= 0)) {
         char[] var1 = arg0.toCharArray();
         boolean var2 = false;
         boolean var3 = false;
         StringBuffer var4 = new StringBuffer(arg0.length());
         byte var5 = 0;
         if (var1[0] == '\\' && var1[1] == '#') {
            var5 = 2;
            var4.append(sprbcca.spr_u2156__u201C_("\t:"));
         }

         boolean var6 = false;
         int var7 = 0;
         char var8 = 0;

         int var9;
         for(int var10000 = var9 = var5; var10000 != var1.length; var10000 = var9) {
            char var10;
            if ((var10 = var1[var9]) != ' ') {
               var6 = true;
            }

            if (var10 == '"') {
               if (!var2) {
                  var3 = !var3;
               } else {
                  var4.append(var10);
               }

               var2 = false;
            } else if (var10 == '\\' && !var2 && !var3) {
               var2 = true;
               var7 = var4.length();
            } else if (var10 != ' ' || var2 || var6) {
               if (var2 && spr_u2512__u21C7_(var10)) {
                  if (var8 != 0) {
                     var4.append((char)(spr_u2533__u21C7_(var8) * 16 + spr_u2533__u21C7_(var10)));
                     var2 = false;
                     var8 = 0;
                  } else {
                     var8 = var10;
                  }
               } else {
                  var4.append(var10);
                  var2 = false;
               }
            }

            ++var9;
         }

         if (var4.length() > 0) {
            StringBuffer var11 = var4;

            while(var11.charAt(var4.length() - 1) == ' ' && var7 != var4.length() - 1) {
               var11 = var4;
               var4.setLength(var4.length() - 1);
            }
         }

         return var4.toString();
      } else {
         return arg0.trim();
      }
   }

   private static int spr_u2533__u21C7_(char arg0) {
      if (48 <= arg0 && arg0 <= 57) {
         return arg0 - 48;
      } else {
         return 97 <= arg0 && arg0 <= 102 ? arg0 - 97 + 10 : arg0 - 65 + 10;
      }
   }

   private static /* synthetic */ boolean spr_u253F__u21C7_(sprqge arg0, sprqge arg1) {
        String string;
        sprtzd sprtzd2;
        if (arg0 == arg1) {
            return true;
        }
        if (arg0 == null) {
            return false;
        }
        if (arg1 == null) {
            return false;
        }
        sprtzd sprtzd3 = arg0.spr_u2583_();
        if (!sprtzd3.equals((Object)(sprtzd2 = arg1.spr_u2583_()))) {
            return false;
        }
        String string2 = sprzzd.spr_u233C__u2031_(sprzzd.spr_u2103__u21C7_(arg0.spr_u2540_()));
        return string2.equals(string = sprzzd.spr_u233C__u2031_(sprzzd.spr_u2103__u21C7_(arg1.spr_u2540_())));
    }

   private static boolean spr_u2512__u21C7_(char arg0) {
      if (48 > arg0) {
         if (97 > arg0) {
            if (65 > arg0) {
               return ((0 & 1) != 0);
            } else {
               if (arg0 > 70) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         } else {
            if (arg0 <= 102) {
               return ((1 & 1) != 0);
            } else {
               if (65 > arg0) {
                  return ((0 & 1) != 0);
               } else {
                  if (arg0 > 70) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      } else {
         if (arg0 <= 57) {
            return ((1 & 1) != 0);
         } else {
            if (97 > arg0) {
               if (65 > arg0) {
                  return ((0 & 1) != 0);
               } else {
                  if (arg0 > 70) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               if (arg0 <= 102) {
                  return ((1 & 1) != 0);
               } else {
                  if (65 > arg0) {
                     return ((0 & 1) != 0);
                  } else {
                     if (arg0 > 70) {
                        return ((0 & 1) != 0);
                     } else {
                        return ((1 & 1) != 0);
                     }
                  }
               }
            }
         }
      }
   }

   private static java.lang.String[] spr_u2447__u21C7_(java.util.Vector arg0) {
      int recoveredValue0 = ((java.util.Vector)(arg0)).size();
      java.lang.String[] recoveredValue1 = new java.lang.String[recoveredValue0];
      java.lang.String[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 == recoveredValue7) {
            return (java.lang.String[])(recoveredValue2);
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Vector)(arg0)).elementAt((int)(recoveredValue4));
            java.lang.String recoveredValue9 = (java.lang.String)(recoveredValue8);
            int recoveredValue10 = recoveredValue4 + (1);
            ((java.lang.Object[])(recoveredValue2))[recoveredValue4] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue11;
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }

   private static com.spire.presentation.packages.sprtzd[] spr_u251B__u21C7_(java.util.Vector arg0) {
      int recoveredValue0 = ((java.util.Vector)(arg0)).size();
      com.spire.presentation.packages.sprtzd[] recoveredValue1 = new com.spire.presentation.packages.sprtzd[recoveredValue0];
      com.spire.presentation.packages.sprtzd[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 == recoveredValue7) {
            return (com.spire.presentation.packages.sprtzd[])(recoveredValue2);
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Vector)(arg0)).elementAt((int)(recoveredValue4));
            com.spire.presentation.packages.sprtzd recoveredValue9 = (com.spire.presentation.packages.sprtzd)(recoveredValue8);
            int recoveredValue10 = recoveredValue4 + (1);
            ((java.lang.Object[])(recoveredValue2))[recoveredValue4] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue11;
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }

   private static java.lang.String spr_u2120__u2030_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      char[] recoveredValue1 = new char[recoveredValue0];
      char[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 == recoveredValue7) {
            java.lang.String recoveredValue9 = new java.lang.String((char[])(recoveredValue2));
            return (java.lang.String)(recoveredValue9);
         } else {
            byte recoveredValue10 = arg0[recoveredValue4];
            int recoveredValue11 = (recoveredValue10 & 255);
            char recoveredValue12 = (char)(recoveredValue11);
            int recoveredValue13 = recoveredValue4 + (1);
            recoveredValue2[recoveredValue4] = recoveredValue12;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue13);
            recoveredValue4 = recoveredValue14;
            recoveredValue5 = recoveredValue15;
            continue looprecoveredValue6;
         }
      }
   }

   private static com.spire.presentation.packages.sprvva spr_u2446__u2031_(java.lang.String arg0) {
      try {
         java.lang.String recoveredValue0 = ((java.lang.String)(arg0)).substring((int)(1));
         byte[] recoveredValue1 = com.spire.presentation.packages.sprmma.spr_u250A__u201D_((java.lang.String)(recoveredValue0));
         com.spire.presentation.packages.sprvva recoveredValue2 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue1));
         return (com.spire.presentation.packages.sprvva)(recoveredValue2);
      } catch (java.io.IOException recoveredValue3) {
         java.lang.IllegalStateException recoveredValue12 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjyk.spr_u2156__u201C_((java.lang.String)(("5@+@/Y.\u000e%@#A$G.I`G.\u000e.O-Kz\u000e"))))))))).append((java.lang.Object)(recoveredValue3))))).toString())));
         throw recoveredValue12;
      }
   }
}
