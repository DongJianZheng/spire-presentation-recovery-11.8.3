package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprbhja;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprkgp;
import com.spire.presentation.packages.sprkw;
import com.spire.presentation.packages.sprncn;
import com.spire.presentation.packages.sprniaa;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrdn;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprruha;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtzja;
import com.spire.presentation.packages.spryql;
@sprtea
public class sprdym {
   private static sprkw spr_u203C_ = sprkgp.spr_u251C__u2528_/* $VF was: spr├┨ */(3);
   public static sprszca spr_u201D_ = sprszca.spr_u3181__u252E_/* $VF was: sprㆁ┮ */("UTF-8");
   public static sprszca spr_u2031_ = sprszca.spr_u3181__u252E_/* $VF was: sprㆁ┮ */(sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("b_f)\u0018*"));

   @sprtea
   public static String spr_u00A7__u2505_/* $VF was: spr§┅ */(byte[] abyte, sprszca sprszca) {
      return sprszca.spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, 0, abyte.length);
   }

   @sprtea
   public static sprgtja spr_u215D__u2504_/* $VF was: spr⅝┄ */(int i) throws sprrdn {
      if (i != 65535 && i != 0) {
         short short1 = (short)(i & 65535);
         short short2 = (short)((i & 4294901760L) >> 16);
         int j = 1980 + ((short2 & '︀') >> 9);
         int k = (short2 & 480) >> 5;
         int l = short2 & 31;
         int i1 = (short1 & '\uf800') >> 11;
         int j1 = (short1 & 2016) >> 5;
         int k1;
         if ((k1 = (short1 & 31) * 2) >= 60) {
            k1 = 0;
            j1++;
         }

         if (j1 >= 60) {
            j1 = 0;
            i1++;
         }

         if (i1 >= 24) {
            i1 = 0;
            l++;
         }

         sprgtja sprgtja = com.spire.presentation.packages.sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */();
         boolean flag = false;

         int l1;
         label149: {
            try {
               sprgtja = new sprgtja(j, k, l, i1, j1, k1, 0);
               flag = true;
            } catch (sprawja sprawja) {
               label144:
               if (j == 1980 && k == 0 && l == 0) {
                  try {
                     sprgtja = new sprgtja(1980, 1, 1, i1, j1, k1, 0);
                     flag = true;
                  } catch (sprawja sprawjax) {
                     try {
                        sprgtja = new sprgtja(1980, 1, 1, 0, 0, 0, 0);
                        flag = true;
                     } catch (sprawja sprawjaxx) {
                     }
                     break label144;
                  }

                  l1 = flag ? 1 : 0;
                  break label149;
               } else {
                  label163: {
                     try {
                        l1 = j;

                        while (l1 < 1980) {
                           l1 = ++j;
                        }

                        l1 = j;

                        while (l1 > 2030) {
                           l1 = --j;
                        }

                        l1 = k;

                        while (l1 < 1) {
                           l1 = ++k;
                        }

                        l1 = k;

                        while (l1 > 12) {
                           l1 = --k;
                        }

                        l1 = l;

                        while (l1 < 1) {
                           l1 = ++l;
                        }

                        l1 = l;

                        while (l1 > 28) {
                           l1 = --l;
                        }

                        l1 = j1;

                        while (l1 < 0) {
                           l1 = ++j1;
                        }

                        l1 = j1;

                        while (l1 > 59) {
                           l1 = --j1;
                        }

                        l1 = k1;

                        while (l1 < 0) {
                           l1 = ++k1;
                        }

                        l1 = k1;

                        while (l1 > 59) {
                           l1 = --k1;
                        }

                        sprgtja = new sprgtja(j, k, l, i1, j1, k1, 0);
                        flag = true;
                     } catch (IllegalArgumentException illegalargumentexception) {
                        break label163;
                     }

                     l1 = flag ? 1 : 0;
                     break label149;
                  }
               }

               l1 = flag ? 1 : 0;
               break label149;
            }

            l1 = flag ? 1 : 0;
         }

         if (l1 == 0) {
            String s1 = sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0003f\u001b`\u0002=F5P,V4\u000by\u0003f\u0019`\u0002=C5P.V4\u000bp\u0003f\u001f`\u0002=X5P(V4");
            Object[] aobject1 = new Object[6];
            boolean flag1 = true;
            aobject1[0] = j;
            aobject1[1] = k;
            aobject1[2] = l;
            aobject1[3] = i1;
            aobject1[4] = j1;
            aobject1[5] = k1;
            String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject1);
            String s2 = spryql.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "`\u0011FPF\u0011V\u0015\r\u0004K\u001dGPD\u001fP\u001dC\u0004\u0002\u0019LPV\u0018GPX\u0019RPD\u0019N\u0015\fP\n\u000b\u0012\r\u000b"
            );
            Object[] aobject = new Object[1];
            boolean flag2 = true;
            aobject[0] = s;
            throw new sprrdn(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject));
         } else {
            return sprgtja;
         }
      } else {
         return new sprgtja(1995, 1, 1, 0, 0, 0, 0);
      }
   }

   @sprtea
   public static String spr_u2540__u2505_/* $VF was: spr╀┅ */(String s) {
      if (s.startsWith(sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00052"))) {
         s = s.substring(2);
      }

      s = s.replace(spryql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r^\r"), "/");
      return new sprruha(sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u00033\u00012\u0002\u007f\u00145pC\u0004Aw3v6\u0004Aw3wA\u00052\u00025\u00056\u00029"))
         .spr_u2550__u21C7__uFEFF__u2014_/* $VF was: spr═⇇﻿— */(s, spryql.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0013T\u0011"));
   }

   @sprtea
   public static int spr_u2515__u2505_/* $VF was: spr┕┅ */(int i) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u203C_.spr_u2120_/* $VF was: spr℠ */(abyte);
      return sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(abyte, 0)) % i;
   }

   @sprtea
   public static int spr_u2516__u2505_/* $VF was: spr┖┅ */(spreen spreen, byte[] abyte, int i, int j, String s) throws Exception {
      int k = 0;
      boolean flag = false;
      boolean flag1 = false;

      do {
         try {
            k = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
            flag = true;
         } catch (sprwdda sprwdda) {
            throw sprwdda;
         }
      } while (!flag);

      return k;
   }

   @sprtea
   public static sprgtja spr_u201C__u2505_/* $VF was: spr“┅ */(sprgtja sprgtja) {
      return sprgtja;
   }

   @sprtea
   public static int spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen spreen) throws Exception {
      return spr_u3027__u2505_/* $VF was: spr〧┅ */(
         spreen, sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("hr^qO=Er_=YxJy\u000b\u007fGrHv\u000b0\u000bsD=O|_|\n=\u000b5[rXt_tDs\u000b-Sf\u001b's%V4")
      );
   }

   @sprtea
   public static long spr_u25A7__u2504_/* $VF was: spr▧┄ */(spreen spreen, int i) throws Exception {
      long j = spreen.spr_u25A6_/* $VF was: spr▦ */();
      int k = 65536;
      byte[] abyte2 = new byte[4];
      boolean flag2 = true;
      byte[] abyte = abyte2;
      abyte[0] = (byte)(i >> 24);
      abyte[1] = (byte)((i & 0xFF0000) >> 16);
      abyte[2] = (byte)((i & 0xFF00) >> 8);
      abyte[3] = (byte)(i & 0xFF);
      abyte2 = new byte[k];
      flag2 = true;
      byte[] abyte1 = abyte2;
      boolean flag = false;

      while (true) {
         int l;
         if ((l = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, abyte1.length)) == 0) {
            
            break;
         }

         int i1;
         for (int k1 = i1 = 0; k1 < l; k1 = ++i1) {
            if (abyte1[i1] == abyte[3]) {
               long j1 = spreen.spr_u25A6_/* $VF was: spr▦ */();
               spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(i1 - l, 1);
               flag = spr_u253A__u2504_/* $VF was: spr┺┄ */(spreen) == i;
               if (flag) {
                  break;
               }

               spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(j1, 0);
            }
         }

         if (flag) {
            
            break;
         }
      }

      if (!flag) {
         spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(j, 0);
         return -1L;
      } else {
         return spreen.spr_u25A6_/* $VF was: spr▦ */() - j - 4L;
      }
   }

   @sprtea
   public static int spr_u253A__u2504_/* $VF was: spr┺┄ */(spreen spreen) throws Exception {
      boolean flag = false;
      return spr_u3027__u2505_/* $VF was: spr〧┅ */(spreen, spryql.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0005N"));
   }

   @sprtea
   public static sprgtja spr_u2586__u2505_/* $VF was: spr▆┅ */(sprgtja sprgtja) {
      return sprgtja;
   }

   @sprtea
   public static String spr_u257B__u2504_/* $VF was: spr╻┄ */(String s) {
      if (s.startsWith(sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005A"))) {
         s = s.substring(2);
      }

      s = s.replace(spryql.spr_u2156__u201C_/* $VF was: spr⅖“ */("~^~"), "\\");
      return new sprruha(sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u00033\u0001Aw4\u00145pCwAw3v6wAw3w3wA\u00025\u00056\u00029"))
         .spr_u2550__u21C7__uFEFF__u2014_/* $VF was: spr═⇇﻿— */(s, spryql.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0013T\u0011"));
   }

   @sprtea
   public static int spr_u2580__u2504_/* $VF was: spr▀┄ */(sprgtja sprgtja) {
      sprgtja sprgtjax;
      int i = (
            (sprgtjax = spr_u201C__u2505_/* $VF was: spr“┅ */(sprgtja.spr_u3181__u233E__uFEFF__u2014_/* $VF was: sprㆁ⌾﻿— */())).spr_u2541__u2013__uFEFF__u2014_/* $VF was: spr╁–﻿— */() & 31
               | sprgtjax.spr_u2122__u233E__uFEFF__u2014_/* $VF was: spr™⌾﻿— */() << 5 & 480
               | sprgtjax.spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */() - 1980 << 9 & 65024
         )
         & 65535;
      int j = (
            sprgtjax.spr_u233E__u2440__uFEFF__u2014_/* $VF was: spr⌾⑀﻿— */() / 2 & 31
               | sprgtjax.spr_u215A__u2440__uFEFF__u2014_/* $VF was: spr⅚⑀﻿— */() << 5 & 2016
               | sprgtjax.spr_u2155__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅕﻿—﻿— */() << 11 & 63488
         )
         & 65535;
      return (int)((i & 65535) << 16 | j & 65535);
   }

   @sprtea
   public static String spr_u3028__u2505_/* $VF was: spr〨┅ */(byte[] abyte) {
      return spr_u00A7__u2505_/* $VF was: spr§┅ */(abyte, spr_u201D_);
   }

   public static String spr_u00AE__u2505_/* $VF was: spr®┅ */() {
      String s;
      while (
         sprbhja.spr_u2547__u2516_/* $VF was: spr╇┖ */(
            s = new StringBuilder()
               .insert(0, sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("or_SNiqt[0"))
               .append(spr_u3020__u2505_/* $VF was: spr〠┅ */(8, 97))
               .append(spryql.spr_u2156__u201C_/* $VF was: spr⅖“ */("^V\u001dR"))
               .toString()
         )
      ) {
      }

      return s;
   }

   public static String spr_u25A4__u2504_/* $VF was: spr▤┄ */(String s) {
      if (s != null && s.length() != 0) {
         return s.length() < 2 ? s.replace('\\', '/') : (s.charAt(1) == ':' && s.charAt(2) == '\\' ? s.substring(3) : s).replace('\\', '/');
      } else {
         return s;
      }
   }

   @sprtea
   public static byte[] spr_u2504__u2505_/* $VF was: spr┄┅ */(String s, sprszca sprszca) {
      return sprszca.spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
   }

   @sprtea
   public static byte[] spr_u2157__u2505_/* $VF was: spr⅗┅ */(String s) {
      return spr_u2504__u2505_/* $VF was: spr┄┅ */(s, spr_u2031_);
   }

   private static /* synthetic */ int spr_u3027__u2505_(spreen arg0, String arg1) throws Exception {
        byte[] byArray = new byte[4];
        if (arg0.spr_u2586__u00AC_(byArray, 0, byArray.length) != byArray.length) {
            Object[] objectArray = new Object[1];
            objectArray[0] = arg0.spr_u25A6_();
            throw new sprncn(sprraia.spr_u215C__u2031__uFEFF__u2014_((String)arg1, (Object[])objectArray));
        }
        return (((byArray[3] & 0xFF) * 256 + (byArray[2] & 0xFF)) * 256 + (byArray[1] & 0xFF)) * 256 + (byArray[0] & 0xFF);
    }


    private static  String spr_u3020__u2505_(int arg0, int arg1) {
        int n;
        boolean bl = arg1 == 0;
        String string = "";
        char[] cArray = new char[arg0];
        int n2 = n = 0;
        while (n2 < arg0) {
            if (bl) {
                arg1 = sprdym.spr_u2515__u2505_(2) == 0 ? 65 : 97;
            }
            cArray[n++] = sprdym.spr_u25D0__u2505_(arg1);
            n2 = n;
        }
        string = new String(cArray);
        return string;
    }


    private static  char spr_u25D0__u2505_(int arg0) {
        return (char)(sprdym.spr_u2515__u2505_(26) + arg0);
    }
}
