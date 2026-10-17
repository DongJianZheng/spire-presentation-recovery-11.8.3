package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class sprvgf implements sprug<sprycf> {
   private Map<spryze, List<sprycf>> spr_u201D_ = new HashMap<>();
   private sprjj spr_u2031_ = null;

   @Override
   public java.util.Collection<com.spire.presentation.packages.sprycf> spr_u2159_(com.spire.presentation.packages.sprhd<com.spire.presentation.packages.sprycf> arg0) throws com.spire.presentation.packages.sprine {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprfff);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 != null) {
            java.util.HashSet recoveredValue2 = new java.util.HashSet();
            java.util.HashSet recoveredValue3 = recoveredValue2;
            java.util.Map recoveredValue4 = ((com.spire.presentation.packages.sprvgf)(this)).spr_u201D_;
            java.util.Collection recoveredValue5 = ((java.util.Map)(recoveredValue4)).values();
            java.util.Iterator recoveredValue6 = ((java.util.Collection)(recoveredValue5)).iterator();
            java.util.Iterator recoveredValue7 = recoveredValue6;
            looprecoveredValue8: while (true) {
               boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  java.util.ArrayList recoveredValue11 = new java.util.ArrayList((java.util.Collection)(recoveredValue3));
                  java.util.List recoveredValue12 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue11));
                  return (java.util.Collection<com.spire.presentation.packages.sprycf>)((java.util.Collection)(recoveredValue12));
               } else {
                  java.lang.Object recoveredValue13 = ((java.util.Iterator)(recoveredValue7)).next();
                  java.util.List recoveredValue14 = (java.util.List)((java.lang.Object)(recoveredValue13));
                  java.util.List recoveredValue15 = recoveredValue14;
                  int recoveredValue16 = 0;
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(0);
                  looprecoveredValue19: while (true) {
                     int recoveredValue20 = ((java.util.List)(recoveredValue15)).size();
                     if (recoveredValue18 == recoveredValue20) {
                        continue looprecoveredValue8;
                     } else {
                        java.lang.Object recoveredValue21 = ((java.util.List)(recoveredValue15)).get((int)(recoveredValue17));
                        boolean recoveredValue22 = ((com.spire.presentation.packages.sprhd)(arg0)).spr_u2021_((java.lang.Object)(recoveredValue21));
                        if ((recoveredValue22 ? 1 : 0) == 0) {
                           int recoveredValue23 = recoveredValue17 + (1);
                           int recoveredValue24 = (int)(recoveredValue23);
                           int recoveredValue25 = (int)(recoveredValue23);
                           recoveredValue17 = recoveredValue24;
                           recoveredValue18 = recoveredValue25;
                           continue looprecoveredValue19;
                        } else {
                           java.lang.Object recoveredValue26 = ((java.util.List)(recoveredValue15)).get((int)(recoveredValue17));
                           boolean recoveredValue27 = ((java.util.Set)(recoveredValue3)).add((java.lang.Object)(recoveredValue26));
                           int recoveredValue28 = recoveredValue17 + (1);
                           int recoveredValue29 = (int)(recoveredValue28);
                           int recoveredValue30 = (int)(recoveredValue28);
                           recoveredValue17 = recoveredValue29;
                           recoveredValue18 = recoveredValue30;
                           continue looprecoveredValue19;
                        }
                     }
                  }
               }
            }
         } else {
            java.util.HashSet recoveredValue34 = new java.util.HashSet((int)((((java.util.Map)((((com.spire.presentation.packages.sprvgf)(this)).spr_u201D_))).size())));
            java.util.HashSet recoveredValue35 = recoveredValue34;
            java.util.Map recoveredValue36 = ((com.spire.presentation.packages.sprvgf)(this)).spr_u201D_;
            java.util.Collection recoveredValue37 = ((java.util.Map)(recoveredValue36)).values();
            java.util.Iterator recoveredValue38 = ((java.util.Collection)(recoveredValue37)).iterator();
            java.util.Iterator recoveredValue39 = recoveredValue38;
            java.util.Iterator recoveredValue40 = (java.util.Iterator)(recoveredValue38);
            looprecoveredValue41: while (true) {
               boolean recoveredValue42 = ((java.util.Iterator)(recoveredValue40)).hasNext();
               if ((recoveredValue42 ? 1 : 0) == 0) {
                  java.util.ArrayList recoveredValue44 = new java.util.ArrayList((java.util.Collection)(recoveredValue35));
                  java.util.List recoveredValue45 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue44));
                  return (java.util.Collection<com.spire.presentation.packages.sprycf>)((java.util.Collection)(recoveredValue45));
               } else {
                  java.lang.Object recoveredValue46 = ((java.util.Iterator)(recoveredValue39)).next();
                  java.util.List recoveredValue47 = (java.util.List)((java.lang.Object)(recoveredValue46));
                  boolean recoveredValue48 = ((java.util.Set)(recoveredValue35)).addAll((java.util.Collection)(recoveredValue47));
                  java.util.Iterator recoveredValue49 = (java.util.Iterator)(recoveredValue39);
                  recoveredValue40 = recoveredValue49;
                  continue looprecoveredValue41;
               }
            }
         }
      } else {
         com.spire.presentation.packages.spryze recoveredValue55 = new com.spire.presentation.packages.spryze((byte[])((((com.spire.presentation.packages.spren)((((com.spire.presentation.packages.sprfff)(((com.spire.presentation.packages.sprfff)((java.lang.Object)(arg0))))).spr_u2534__u00AE_()))).spr_u2046__uFEFF__u2014_((com.spire.presentation.packages.sprjj)((((com.spire.presentation.packages.sprvgf)(this)).spr_u2031_)), (byte[])(null)))));
         com.spire.presentation.packages.spryze recoveredValue56 = recoveredValue55;
         java.util.Map recoveredValue57 = ((com.spire.presentation.packages.sprvgf)(this)).spr_u201D_;
         java.lang.Object recoveredValue58 = ((java.util.Map)(recoveredValue57)).get((java.lang.Object)(recoveredValue56));
         java.util.List recoveredValue59 = (java.util.List)((java.lang.Object)(recoveredValue58));
         java.util.List recoveredValue60 = recoveredValue59;
         if (recoveredValue59 == null) {
            java.util.List recoveredValue61 = java.util.Collections.emptyList();
            return (java.util.Collection<com.spire.presentation.packages.sprycf>)((java.util.Collection)(recoveredValue61));
         } else {
            java.util.ArrayList recoveredValue64 = new java.util.ArrayList((int)((((java.util.List)(recoveredValue60)).size())));
            java.util.ArrayList recoveredValue65 = recoveredValue64;
            int recoveredValue66 = 0;
            int recoveredValue67 = (int)(recoveredValue66);
            int recoveredValue68 = (int)(0);
            looprecoveredValue69: while (true) {
               int recoveredValue70 = ((java.util.List)(recoveredValue60)).size();
               if (recoveredValue68 == recoveredValue70) {
                  java.util.List recoveredValue71 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue65));
                  return (java.util.Collection<com.spire.presentation.packages.sprycf>)((java.util.Collection)(recoveredValue71));
               } else {
                  java.lang.Object recoveredValue72 = ((java.util.List)(recoveredValue60)).get((int)(recoveredValue67));
                  com.spire.presentation.packages.sprycf recoveredValue73 = (com.spire.presentation.packages.sprycf)((java.lang.Object)(recoveredValue72));
                  com.spire.presentation.packages.sprycf recoveredValue74 = recoveredValue73;
                  boolean recoveredValue75 = ((com.spire.presentation.packages.sprhd)(arg0)).spr_u2021_((java.lang.Object)(recoveredValue74));
                  if ((recoveredValue75 ? 1 : 0) == 0) {
                     int recoveredValue76 = recoveredValue67 + (1);
                     int recoveredValue77 = (int)(recoveredValue76);
                     int recoveredValue78 = (int)(recoveredValue76);
                     recoveredValue67 = recoveredValue77;
                     recoveredValue68 = recoveredValue78;
                     continue looprecoveredValue69;
                  } else {
                     boolean recoveredValue79 = ((java.util.List)(recoveredValue65)).add((java.lang.Object)(recoveredValue74));
                     int recoveredValue80 = recoveredValue67 + (1);
                     int recoveredValue81 = (int)(recoveredValue80);
                     int recoveredValue82 = (int)(recoveredValue80);
                     recoveredValue67 = recoveredValue81;
                     recoveredValue68 = recoveredValue82;
                     continue looprecoveredValue69;
                  }
               }
            }
         }
      }
   }

   public sprvgf(Collection<sprycf> collection) throws sprhjg {
      Iterator iterator = collection.iterator();

      while (iterator.hasNext()) {
         sprycf sprycf;
         sprrgm sprrgm = (sprycf = (sprycf)iterator.next()).spr_u2157__u222C_/* $VF was: spr⅗∬ */()[0];
         if (this.spr_u2031_ == null) {
            sprlj sprlj = sprycf.spr_u06E9__u222D_/* $VF was: spr۩∭ */();
            this.spr_u2031_ = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprrgm.spr_u251F_/* $VF was: spr┟ */());
         }

         sprqgf sprqgf;
         if ((sprqgf = sprrgm.spr_u2547__u2500_/* $VF was: spr╇─ */()) == null) {
            this.spr_u2440__u222C_/* $VF was: spr⑀∬ */(new spryze(sprrgm.spr_u2513__u2500_/* $VF was: spr┓─ */()), sprycf);
         } else {
            byte[][] abyte;
            if ((abyte = sprqgf.spr_u2551__u00AC_/* $VF was: spr║¬ */()).length > 1) {
               int i;
               for (int j = i = 0; j != abyte.length; j = i) {
                  byte[] abyte1 = abyte[i];
                  i++;
                  this.spr_u2440__u222C_/* $VF was: spr⑀∬ */(new spryze(abyte1), sprycf);
               }

               this.spr_u2440__u222C_/* $VF was: spr⑀∬ */(new spryze(sprohf.spr_u2247__u222D_/* $VF was: spr≇∭ */(this.spr_u2031_, sprqgf)), sprycf);
            } else {
               this.spr_u2440__u222C_/* $VF was: spr⑀∬ */(new spryze(abyte[0]), sprycf);
            }
         }
      }
   }

   private void spr_u2440__u222C_(spryze arg0, sprycf arg1) {
      List var3;
      if ((var3 = (List)this.spr_u201D_.get(arg0)) != null) {
         ArrayList var4;
         (var4 = new ArrayList(var3.size() + 1)).addAll(var3);
         var4.add(arg1);
         this.spr_u201D_.put(arg0, var4);
      } else {
         this.spr_u201D_.put(arg0, Collections.singletonList(arg1));
      }
   }
}
