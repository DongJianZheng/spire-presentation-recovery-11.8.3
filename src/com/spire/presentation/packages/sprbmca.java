package com.spire.presentation.packages;

import java.net.URL;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Set;

public abstract class sprbmca {
   public static final String spr_u2031_ = "com/spire/metadata/";

   public abstract Set<sprnica> spr_uFE3C__u2158_/* $VF was: spr︼⅘ */(URL url) throws Exception;

   public final sprnica[] spr_u00A7_/* $VF was: spr§ */() {
      LinkedHashSet linkedhashset = new LinkedHashSet();

      try {
         Enumeration enumeration = Thread.currentThread()
            .getContextClassLoader()
            .getResources(new StringBuilder().insert(0, "com/spire/metadata/").append(this.spr_u2538__u2157_/* $VF was: spr┸⅗ */()).toString());

         label25:
         while (true) {
            Enumeration enumeration1 = enumeration;

            while (true) {
               if (!enumeration1.hasMoreElements()) {
                  break label25;
               }

               try {
                  URL url = (URL)enumeration.nextElement();
                  linkedhashset.addAll(this.spr_uFE3C__u2158_/* $VF was: spr︼⅘ */(url));
               } catch (Exception exception) {
                  sprvsca.spr_u2524__u00AE_/* $VF was: spr┤® */(exception.toString());
                  break;
               }

               enumeration1 = enumeration;
            }
         }
      } catch (Exception exception1) {
         sprvsca.spr_u2524__u00AE_/* $VF was: spr┤® */(exception1.toString());
      }

      Set set = spr_u222F__u2157_/* $VF was: spr∯⅗ */(linkedhashset);
      sprnica[] asprnica = new sprnica[set.size()];
      boolean flag = true;
      return (com.spire.presentation.packages.sprnica[])set.toArray(asprnica);
   }

   public abstract String spr_u2538__u2157_/* $VF was: spr┸⅗ */();


    private static  Set<sprnica> spr_u222F__u2157_(Set<sprnica> arg0) {
        LinkedHashSet<sprnica> linkedHashSet = new LinkedHashSet<sprnica>();
        for (sprnica sprnica2 : arg0) {
            sprnica sprnica3 = sprbmca.spr_u252A__u2157_(linkedHashSet, sprnica2);
            if (sprnica3 == null) {
                linkedHashSet.add(sprnica2);
                continue;
            }
            Set<sprjoca> set = sprbmca.spr_u233B__u2157_(sprnica3, sprnica2);
            sprnica3.spr_u2031_ = set.toArray(new sprjoca[set.size()]);
        }
        return linkedHashSet;
    }

   private static java.util.Set<com.spire.presentation.packages.sprjoca> spr_u233B__u2157_(com.spire.presentation.packages.sprnica arg0, com.spire.presentation.packages.sprnica arg1) {
      java.util.LinkedHashSet recoveredValue1 = new java.util.LinkedHashSet();
      java.util.LinkedHashSet recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprjoca[] recoveredValue3 = ((com.spire.presentation.packages.sprnica)(arg0)).spr_u2031_;
      boolean recoveredValue4 = java.util.Collections.addAll((java.util.Collection)(recoveredValue1), (java.lang.Object[])(recoveredValue3));
      com.spire.presentation.packages.sprjoca[] recoveredValue5 = ((com.spire.presentation.packages.sprnica)(arg1)).spr_u2031_;
      boolean recoveredValue6 = java.util.Collections.addAll((java.util.Collection)(recoveredValue2), (java.lang.Object[])(recoveredValue5));
      return (java.util.Set<com.spire.presentation.packages.sprjoca>)((java.util.Set)(recoveredValue2));
   }

   private static com.spire.presentation.packages.sprnica spr_u252A__u2157_(java.util.Set<com.spire.presentation.packages.sprnica> arg0, com.spire.presentation.packages.sprnica arg1) {
      java.util.Iterator recoveredValue0 = ((java.util.Set)(arg0)).iterator();
      java.util.Iterator recoveredValue1 = recoveredValue0;
      java.util.Iterator recoveredValue2 = (java.util.Iterator)(recoveredValue0);
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprnica)(null);
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue1)).next();
            com.spire.presentation.packages.sprnica recoveredValue6 = (com.spire.presentation.packages.sprnica)(recoveredValue5);
            com.spire.presentation.packages.sprnica recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprtmca recoveredValue8 = ((com.spire.presentation.packages.sprnica)(recoveredValue6)).spr_u203C_;
            java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprtmca)(recoveredValue8)).spr_u201D_;
            com.spire.presentation.packages.sprtmca recoveredValue10 = ((com.spire.presentation.packages.sprnica)(arg1)).spr_u203C_;
            java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprtmca)(recoveredValue10)).spr_u201D_;
            boolean recoveredValue12 = ((java.lang.String)(recoveredValue9)).equals((java.lang.Object)(recoveredValue11));
            if ((recoveredValue12 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprtmca recoveredValue13 = ((com.spire.presentation.packages.sprnica)(recoveredValue7)).spr_u203C_;
               java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprtmca)(recoveredValue13)).spr_u203C_;
               com.spire.presentation.packages.sprtmca recoveredValue15 = ((com.spire.presentation.packages.sprnica)(arg1)).spr_u203C_;
               java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprtmca)(recoveredValue15)).spr_u203C_;
               boolean recoveredValue17 = ((java.lang.String)(recoveredValue14)).equals((java.lang.Object)(recoveredValue16));
               if ((recoveredValue17 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprtmca recoveredValue18 = ((com.spire.presentation.packages.sprnica)(recoveredValue7)).spr_u203C_;
                  com.spire.presentation.packages.sprcmha recoveredValue19 = ((com.spire.presentation.packages.sprtmca)(recoveredValue18)).spr_u2031_;
                  com.spire.presentation.packages.sprtmca recoveredValue20 = ((com.spire.presentation.packages.sprnica)(arg1)).spr_u203C_;
                  com.spire.presentation.packages.sprcmha recoveredValue21 = ((com.spire.presentation.packages.sprtmca)(recoveredValue20)).spr_u2031_;
                  boolean recoveredValue22 = ((com.spire.presentation.packages.sprcmha)(recoveredValue19)).equals((java.lang.Object)(recoveredValue21));
                  if ((recoveredValue22 ? 1 : 0) != 0) {
                     return (com.spire.presentation.packages.sprnica)(recoveredValue7);
                  } else {
                     java.util.Iterator recoveredValue23 = (java.util.Iterator)(recoveredValue1);
                     recoveredValue2 = recoveredValue23;
                     continue looprecoveredValue3;
                  }
               } else {
                  java.util.Iterator recoveredValue24 = (java.util.Iterator)(recoveredValue1);
                  recoveredValue2 = recoveredValue24;
                  continue looprecoveredValue3;
               }
            } else {
               java.util.Iterator recoveredValue25 = (java.util.Iterator)(recoveredValue1);
               recoveredValue2 = recoveredValue25;
               continue looprecoveredValue3;
            }
         }
      }
   }
}
