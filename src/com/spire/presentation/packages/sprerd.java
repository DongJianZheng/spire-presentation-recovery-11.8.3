package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbod;
import com.spire.presentation.packages.sprbsa;
import com.spire.presentation.packages.sprcge;
import com.spire.presentation.packages.sprcoe;
import com.spire.presentation.packages.sprcwe;
import com.spire.presentation.packages.sprcyd;
import com.spire.presentation.packages.sprere;
import com.spire.presentation.packages.spreud;
import com.spire.presentation.packages.sprewd;
import com.spire.presentation.packages.sprfdf;
import com.spire.presentation.packages.sprgl;
import com.spire.presentation.packages.sprgle;
import com.spire.presentation.packages.sprgve;
import com.spire.presentation.packages.sprhse;
import com.spire.presentation.packages.sprhue;
import com.spire.presentation.packages.sprkpa;
import com.spire.presentation.packages.sprlqd;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprlya;
import com.spire.presentation.packages.sprnte;
import com.spire.presentation.packages.spro;
import com.spire.presentation.packages.sproqd;
import com.spire.presentation.packages.sprpa;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.spruva;
import com.spire.presentation.packages.spryje;
import com.spire.presentation.packages.spryte;
import com.spire.presentation.packages.sprywa;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class sprerd {
   public static Collection spr_uFE34__u21A0_/* $VF was: spr︴↠ */(sprtzd sprtzd, spro spro) {
      ArrayList arraylist = new ArrayList();
      Iterator iterator;
      Iterator iterator1 = iterator = spro.spr_u2019_/* $VF was: spr’ */(null).iterator();

      while (iterator1.hasNext()) {
         spra spra = (spra)iterator.next();
         sprhue sprhue = new sprhue(sprtzd, spra);
         iterator1 = iterator;
         spr_u25D0__u21A1_/* $VF was: spr◐↡ */(sprhue);
         arraylist.add(new sprhse(false, 1, sprhue));
      }

      return arraylist;
   }

   public static byte[] spr_u2505__u21A0_/* $VF was: spr┅↠ */(InputStream inputstream, int i) throws IOException {
      return sprbsa.spr_u232E__u2021_/* $VF was: spr⌮‡ */(inputstream, i);
   }

   public static InputStream spr_u2539__u21A0_/* $VF was: spr┹↠ */(Collection collection, InputStream inputstream) {
      InputStream inputstream1 = inputstream;

      Iterator iterator;
      for (Iterator iterator1 = iterator = collection.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprpa sprpa = (sprpa)iterator.next();
         inputstream1 = new sprkpa(inputstream1, sprpa.spr_u233C_/* $VF was: spr⌼ */());
      }

      return inputstream1;
   }

   public static sprnte spr_u2532__u21A0_/* $VF was: spr┲↠ */(InputStream inputstream) throws sprlqd {
      return spr_u25CD__u21A1_/* $VF was: spr◍↡ */(new sprgle(inputstream));
   }

   public static sprnte spr_u2327__u21A0_/* $VF was: spr⌧↠ */(byte[] abyte) throws sprlqd {
      return spr_u25CD__u21A1_/* $VF was: spr◍↡ */(new sprgle(abyte));
   }

   public static List spr_u257D__u21A1_/* $VF was: spr╽↡ */(spro spro) throws sprlqd {
      ArrayList arraylist = new ArrayList();

      try {
         Iterator iterator;
         Iterator iterator1 = iterator = spro.spr_u2019_/* $VF was: spr’ */(null).iterator();

         while (iterator1.hasNext()) {
            sproqd sproqd = (sproqd)iterator.next();
            iterator1 = iterator;
            arraylist.add(new sprhse(false, 2, sproqd.spr_u2509__u201D_/* $VF was: spr┉” */()));
         }

         return arraylist;
      } catch (ClassCastException classcastexception) {
         throw new sprlqd(sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */("G!P<PsR!M0G Q:L4\u00020G!V "), classcastexception);
      }
   }

   public static OutputStream spr_u251F__u21A0_/* $VF was: spr┟↠ */(OutputStream outputstream, int i, boolean j, int k) throws IOException {
      sprcoe sprcoe = new sprcoe(outputstream, i, (boolean)j);
      if (k != 0) {
         byte[] abyte = new byte[k];
         boolean flag = true;
         return sprcoe.spr_u257C__u21C6_/* $VF was: spr╼⇆ */(abyte);
      } else {
         return sprcoe.spr_u257C__u222B_/* $VF was: spr╼∫ */();
      }
   }

   public static byte[] spr_u21A0__u21A0_(int arg0, char[] arg1) {
      if (arg0 != 0) {
         byte[] recoveredValue0 = com.spire.presentation.packages.sprerd.spr_uFEFF__u2014__u2031_((char[])(arg1));
         return (byte[])(recoveredValue0);
      } else {
         byte[] recoveredValue1 = com.spire.presentation.packages.sprerd.spr_u2444__u2031_((char[])(arg1));
         return (byte[])(recoveredValue1);
      }
   }

   public static List spr_u257F__u21A0_/* $VF was: spr╿↠ */(spro spro) throws sprlqd {
      ArrayList arraylist = new ArrayList();

      try {
         Iterator iterator = spro.spr_u2019_/* $VF was: spr’ */(null).iterator();

         while (iterator.hasNext()) {
            Object object;
            if ((object = iterator.next()) instanceof spreud) {
               spreud spreud = (spreud)object;
               arraylist.add(spreud.spr_u2509__u201D_/* $VF was: spr┉” */());
            } else if (object instanceof sprhue) {
               sprhue sprhue;
               spr_u25D0__u21A1_/* $VF was: spr◐↡ */(sprhue = com.spire.presentation.packages.sprhue.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
               arraylist.add(new sprhse(false, 1, sprhue));
            } else if (object instanceof spryte) {
               arraylist.add(object);
            }
         }

         return arraylist;
      } catch (ClassCastException classcastexception) {
         throw new sprlqd(sprlya.spr_u2156__u201C_/* $VF was: spr⅖“ */("cFt[t\u0014vFiWcGu]hS&WcFrG"), classcastexception);
      }
   }

   public static OutputStream spr_u2592__u21A0_/* $VF was: spr▒↠ */(Collection collection, OutputStream outputstream) {
      OutputStream outputstream1 = outputstream;

      Iterator iterator;
      for (Iterator iterator1 = iterator = collection.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprbod sprbod = (sprbod)iterator.next();
         outputstream1 = spr_u250E__u21A0_/* $VF was: spr┎↠ */(outputstream1, sprbod.spr_u2529__u21A0_/* $VF was: spr┩↠ */());
      }

      return outputstream1;
   }

   public static byte[] spr_u2550__u21A1_/* $VF was: spr═↡ */(InputStream inputstream) throws IOException {
      return sprbsa.spr_u203C__u201D_/* $VF was: spr‼” */(inputstream);
   }

   public static OutputStream spr_u250E__u21A0_/* $VF was: spr┎↠ */(OutputStream outputstream, OutputStream outputstream1) {
      if (outputstream == null) {
         return spr_u224C__u21A0_/* $VF was: spr≌↠ */(outputstream1);
      } else {
         return outputstream1 == null ? spr_u224C__u21A0_/* $VF was: spr≌↠ */(outputstream) : new spruva(outputstream, outputstream1);
      }
   }

   public static OutputStream spr_u224C__u21A0_/* $VF was: spr≌↠ */(OutputStream outputstream) {
      return outputstream == null ? new sprewd() : outputstream;
   }

   public static sprere spr_u25D0__u21A0_/* $VF was: spr◐↠ */(List list) {
      sprlre sprlre = new sprlre();

      Iterator iterator;
      for (Iterator iterator1 = iterator = list.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */((spra)iterator.next());
      }

      return new sprgve(sprlre);
   }

   public static sprere spr_u2013__u21A0_/* $VF was: spr–↠ */(List list) {
      sprlre sprlre = new sprlre();

      Iterator iterator;
      for (Iterator iterator1 = iterator = list.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */((spra)iterator.next());
      }

      return new sprcwe(sprlre);
   }

   public static List spr_u2242__u21A0_/* $VF was: spr≂↠ */(spro spro) throws sprlqd {
      ArrayList arraylist = new ArrayList();

      try {
         Iterator iterator;
         Iterator iterator1 = iterator = spro.spr_u2019_/* $VF was: spr’ */(null).iterator();

         while (iterator1.hasNext()) {
            sprcyd sprcyd = (sprcyd)iterator.next();
            iterator1 = iterator;
            arraylist.add(sprcyd.spr_u2509__u201D_/* $VF was: spr┉” */());
         }

         return arraylist;
      } catch (ClassCastException classcastexception) {
         throw new sprlqd(sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */("G!P<PsR!M0G Q:L4\u00020G!V "), classcastexception);
      }
   }

   private static /* synthetic */ void spr_u25D0__u21A1_(sprhue arg0) {
        if (sprgl.spr_u00A9_.equals((Object)arg0.spr_u00AE__u222B_()) && spryje.spr_u2531__u201C_((Object)arg0.spr_u2154__uFE3B_()).spr_u2529__u21C6_().spr_u2540_().intValue() != 0) {
            throw new IllegalArgumentException(sprfdf.spr_u2156__u201C_((String)"0C=L<VsC7FsW=Q&A0G Q5W?\u0002\u001ca\u0000rsP6Q#M=Q6\u0002'Msa\u001eqsq:E=G7f2V2"));
        }
    }

   private static /* synthetic */ sprnte spr_u25CD__u21A1_(sprgle arg0) throws sprlqd {
        try {
            return sprnte.spr_u2531__u201C_((Object)arg0.spr_u2500__uFEFF__u2014_());
        }
        catch (IOException iOException) {
            throw new sprlqd(sprlya.spr_u2156__u201C_((String)"O{CLeQv@o[h\u0014tQgPoZa\u0014e[h@cZr\u001a"), (Exception)iOException);
        }
        catch (ClassCastException classCastException) {
            throw new sprlqd(sprfdf.spr_u2156__u201C_((String)"o2N5M!O6FsA<L'G=V}"), (Exception)classCastException);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new sprlqd(sprlya.spr_u2156__u201C_((String)"KUjRiFkQb\u0014e[h@cZr\u001a"), (Exception)illegalArgumentException);
        }
    }

   private static byte[] spr_uFEFF__u2014__u2031_(char[] arg0) {
      if (arg0 == null) {
         byte[] recoveredValue0 = new byte[0];
         return (byte[])(recoveredValue0);
      } else {
         byte[] recoveredValue1 = com.spire.presentation.packages.sprywa.spr_u25A8__u201D_((char[])(arg0));
         return (byte[])(recoveredValue1);
      }
   }

   private static byte[] spr_u2444__u2031_(char[] arg0) {
      if (arg0 == null) {
         byte[] recoveredValue0 = new byte[0];
         return (byte[])(recoveredValue0);
      } else {
         int recoveredValue1 = arg0.length;
         byte[] recoveredValue2 = new byte[recoveredValue1];
         byte[] recoveredValue3 = recoveredValue2;
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = recoveredValue3.length;
            if (recoveredValue6 == recoveredValue8) {
               return (byte[])(recoveredValue3);
            } else {
               char recoveredValue9 = arg0[recoveredValue5];
               byte recoveredValue10 = (byte)(recoveredValue9);
               int recoveredValue11 = recoveredValue5 + (1);
               recoveredValue3[recoveredValue5] = recoveredValue10;
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue5 = recoveredValue12;
               recoveredValue6 = recoveredValue13;
               continue looprecoveredValue7;
            }
         }
      }
   }
}
