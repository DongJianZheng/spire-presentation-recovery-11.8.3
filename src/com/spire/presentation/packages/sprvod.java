package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbdd;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprbud;
import com.spire.presentation.packages.sprcyd;
import com.spire.presentation.packages.sprfzd;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprjie;
import com.spire.presentation.packages.sprkhb;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprmee;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sprppd;
import com.spire.presentation.packages.sprpse;
import com.spire.presentation.packages.sprpyd;
import com.spire.presentation.packages.sprqa;
import com.spire.presentation.packages.sprrke;
import com.spire.presentation.packages.sprsee;
import com.spire.presentation.packages.sprszd;
import com.spire.presentation.packages.spruhe;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class sprvod {
   private List spr_u203C_ = new ArrayList();
   private sprmee spr_u201D_ = null;
   private sprszd spr_u2031_ = null;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 2 ^ 5;
      int k1 = 5 << 4 ^ 2 << 1;
      int l1 = 2 << 3 ^ 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprppd spr_u2535__u2013_/* $VF was: spr┵– */() throws sprbud {
      return this.spr_u00B6__u21C7_/* $VF was: spr¶⇇ */(null, null);
   }

   public sprvod spr_u06E9__u21C7_/* $VF was: spr۩⇇ */(sprfzd sprfzd) {
      this.spr_u203C_.add(new sprpyd(this, sprfzd, null));
      return this;
   }

   public sprvod spr_u222F__u21AE_/* $VF was: spr∯↮ */(spruhe spruhe) {
      this.spr_u201D_ = new sprmee(4, spruhe);
      return this;
   }

   public sprppd spr_u3027__u21AE_/* $VF was: spr〧↮ */(sprqa sprqa, sprcyd[] asprcyd) throws sprbud, IllegalArgumentException {
      if (sprqa == null) {
         throw new IllegalArgumentException(sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n+D7\r#\n!\u0016d\u00174\u0001'\r\"\r!\u0000"));
      } else {
         return this.spr_u00B6__u21C7_/* $VF was: spr¶⇇ */(sprqa, asprcyd);
      }
   }

   public sprvod spr_uFE3C__u21AE_/* $VF was: spr︼↮ */(sprszd sprszd) {
      this.spr_u2031_ = sprszd;
      return this;
   }

   public sprvod spr_u21AE__u21AE_/* $VF was: spr↮↮ */(sprmee sprmee) {
      this.spr_u201D_ = sprmee;
      return this;
   }

   public sprvod spr_u2026__u21AE_/* $VF was: spr…↮ */(sprfzd sprfzd, sprszd sprszd) {
      this.spr_u203C_.add(new sprpyd(this, sprfzd, sprszd));
      return this;
   }

   private com.spire.presentation.packages.sprppd spr_u00B6__u21C7_(com.spire.presentation.packages.sprqa arg0, com.spire.presentation.packages.sprcyd[] arg1) throws com.spire.presentation.packages.sprbud {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprvod)(this)).spr_u203C_;
      java.util.Iterator recoveredValue1 = ((java.util.List)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprlre recoveredValue4 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue5 = recoveredValue4;
      java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue2);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprrke recoveredValue14 = new com.spire.presentation.packages.sprrke((com.spire.presentation.packages.sprmee)((((com.spire.presentation.packages.sprvod)(this)).spr_u201D_)), (com.spire.presentation.packages.sprbne)((new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue5)))), (com.spire.presentation.packages.sprszd)((((com.spire.presentation.packages.sprvod)(this)).spr_u2031_)));
            com.spire.presentation.packages.sprrke recoveredValue15 = recoveredValue14;
            java.lang.Object recoveredValue16 = null;
            if (arg0 == null) {
               com.spire.presentation.packages.sprppd recoveredValue20 = new com.spire.presentation.packages.sprppd((com.spire.presentation.packages.sprsee)((new com.spire.presentation.packages.sprsee((com.spire.presentation.packages.sprrke)(recoveredValue15), (com.spire.presentation.packages.sprjie)((com.spire.presentation.packages.sprjie)(recoveredValue16))))));
               return (com.spire.presentation.packages.sprppd)(recoveredValue20);
            } else {
               com.spire.presentation.packages.sprmee recoveredValue21 = ((com.spire.presentation.packages.sprvod)(this)).spr_u201D_;
               if (!(recoveredValue21 != null)) {
                  com.spire.presentation.packages.sprbud recoveredValue25 = new com.spire.presentation.packages.sprbud((java.lang.String)((com.spire.presentation.packages.sprbdd.spr_u2156__u201C_((java.lang.String)(("\u0016!\u00151\u00017\u0010+\u0016\n\u0005)\u0001d\t1\u00170D&\u0001d\u00174\u0001'\r\"\r!\u0000d\r\"D6\u00015\u0011!\u00170D-\u0017d\u0017-\u0003*\u0001 J"))))));
                  throw recoveredValue25;
               }
               java.io.OutputStream recoveredValue42;
               tryExitrecoveredValue26: {
         try {
                  java.io.OutputStream recoveredValue27 = ((com.spire.presentation.packages.sprqa)(arg0)).spr_u233C_();
                  java.io.OutputStream recoveredValue28 = recoveredValue27;
                  java.lang.String recoveredValue29 = "DER";
                  byte[] recoveredValue30 = ((com.spire.presentation.packages.sprrke)(recoveredValue15)).spr_u2339__u201C_((java.lang.String)(recoveredValue29));
                  ((java.io.OutputStream)(recoveredValue27)).write((byte[])(recoveredValue30));
                  ((java.io.OutputStream)(recoveredValue27)).close();
                  recoveredValue42 = (java.io.OutputStream)(recoveredValue28);
                  break tryExitrecoveredValue26;
               } catch (java.lang.Exception recoveredValue32) {
                  com.spire.presentation.packages.sprbud recoveredValue41 = new com.spire.presentation.packages.sprbud((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkhb.spr_u2156__u201C_((java.lang.String)(("\u0001f\u0007{\u0014j\rq\n>\u0014l\u000b}\u0001m\u0017w\nyDJ&M6{\u0015k\u0001m\u0010$D"))))))))).append((java.lang.Object)(recoveredValue32))))).toString())), (java.lang.Throwable)(recoveredValue32));
                  throw recoveredValue41;
               }
               }
               com.spire.presentation.packages.sprmra recoveredValue45 = new com.spire.presentation.packages.sprmra((byte[])((((com.spire.presentation.packages.sprqa)(arg0)).spr_u2046_())));
               com.spire.presentation.packages.sprmra recoveredValue46 = recoveredValue45;
               com.spire.presentation.packages.sprije recoveredValue47 = ((com.spire.presentation.packages.sprqa)(arg0)).spr_u250C_();
               com.spire.presentation.packages.sprije recoveredValue48 = recoveredValue47;
               if (arg1 == null) {
                  com.spire.presentation.packages.sprjie recoveredValue50 = new com.spire.presentation.packages.sprjie((com.spire.presentation.packages.sprije)(recoveredValue48), (com.spire.presentation.packages.sprmra)(recoveredValue46));
                  com.spire.presentation.packages.sprjie recoveredValue51 = recoveredValue50;
                  com.spire.presentation.packages.sprppd recoveredValue55 = new com.spire.presentation.packages.sprppd((com.spire.presentation.packages.sprsee)((new com.spire.presentation.packages.sprsee((com.spire.presentation.packages.sprrke)(recoveredValue15), (com.spire.presentation.packages.sprjie)(recoveredValue51)))));
                  return (com.spire.presentation.packages.sprppd)(recoveredValue55);
               } else {
                  int recoveredValue56 = arg1.length;
                  if (recoveredValue56 <= 0) {
                     com.spire.presentation.packages.sprjie recoveredValue58 = new com.spire.presentation.packages.sprjie((com.spire.presentation.packages.sprije)(recoveredValue48), (com.spire.presentation.packages.sprmra)(recoveredValue46));
                     com.spire.presentation.packages.sprjie recoveredValue59 = recoveredValue58;
                     com.spire.presentation.packages.sprppd recoveredValue63 = new com.spire.presentation.packages.sprppd((com.spire.presentation.packages.sprsee)((new com.spire.presentation.packages.sprsee((com.spire.presentation.packages.sprrke)(recoveredValue15), (com.spire.presentation.packages.sprjie)(recoveredValue59)))));
                     return (com.spire.presentation.packages.sprppd)(recoveredValue63);
                  } else {
                     com.spire.presentation.packages.sprlre recoveredValue65 = new com.spire.presentation.packages.sprlre();
                     com.spire.presentation.packages.sprlre recoveredValue66 = recoveredValue65;
                     int recoveredValue67 = 0;
                     int recoveredValue68 = (int)(recoveredValue67);
                     int recoveredValue69 = (int)(0);
                     looprecoveredValue70: while (true) {
                        int recoveredValue71 = arg1.length;
                        if (recoveredValue69 == recoveredValue71) {
                           com.spire.presentation.packages.sprjie recoveredValue75 = new com.spire.presentation.packages.sprjie((com.spire.presentation.packages.sprije)(recoveredValue48), (com.spire.presentation.packages.sprmra)(recoveredValue46), (com.spire.presentation.packages.sprbne)((new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue66)))));
                           com.spire.presentation.packages.sprjie recoveredValue76 = recoveredValue75;
                           com.spire.presentation.packages.sprppd recoveredValue80 = new com.spire.presentation.packages.sprppd((com.spire.presentation.packages.sprsee)((new com.spire.presentation.packages.sprsee((com.spire.presentation.packages.sprrke)(recoveredValue15), (com.spire.presentation.packages.sprjie)(recoveredValue76)))));
                           return (com.spire.presentation.packages.sprppd)(recoveredValue80);
                        } else {
                           int recoveredValue81 = recoveredValue68 + (1);
                           com.spire.presentation.packages.sprcyd recoveredValue82 = arg1[recoveredValue68];
                           com.spire.presentation.packages.sprcge recoveredValue83 = ((com.spire.presentation.packages.sprcyd)(recoveredValue82)).spr_u2509__u201D_();
                           ((com.spire.presentation.packages.sprlre)(recoveredValue66)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue83));
                           int recoveredValue84 = (int)(recoveredValue81);
                           int recoveredValue85 = (int)(recoveredValue81);
                           recoveredValue68 = recoveredValue84;
                           recoveredValue69 = recoveredValue85;
                           continue looprecoveredValue70;
                        }
                     }
                  }
               }
            }
         } else {
            tryExitrecoveredValue86: {
      try {
               java.lang.Object recoveredValue87 = ((java.util.Iterator)(recoveredValue2)).next();
               com.spire.presentation.packages.sprpyd recoveredValue88 = (com.spire.presentation.packages.sprpyd)((java.lang.Object)(recoveredValue87));
               com.spire.presentation.packages.sprjje recoveredValue89 = ((com.spire.presentation.packages.sprpyd)(recoveredValue88)).spr_u232C__u21C7_();
               ((com.spire.presentation.packages.sprlre)(recoveredValue5)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue89));
               
               break tryExitrecoveredValue86;
            } catch (java.lang.Exception recoveredValue91) {
               com.spire.presentation.packages.sprbud recoveredValue95 = new com.spire.presentation.packages.sprbud((java.lang.String)((com.spire.presentation.packages.sprkhb.spr_u2156__u201C_((java.lang.String)(("{\u001c}\u0001n\u0010w\u000bpD}\u0016{\u0005j\rp\u0003>6{\u0015k\u0001m\u0010"))))), (java.lang.Throwable)(recoveredValue91));
               throw recoveredValue95;
            }
            }
            java.util.Iterator recoveredValue96 = (java.util.Iterator)(recoveredValue2);
            recoveredValue6 = recoveredValue96;
            continue looprecoveredValue7;
         }
      }
   }
}
