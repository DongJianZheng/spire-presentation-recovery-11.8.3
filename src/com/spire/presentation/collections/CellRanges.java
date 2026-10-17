package com.spire.presentation.collections;

import com.spire.presentation.charts.entity.CellRange;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprfql;
import com.spire.presentation.packages.sprhml;
import com.spire.presentation.packages.sprkvba;
import com.spire.presentation.packages.sprolba;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprwvn;
import java.util.Iterator;

public class CellRanges implements sproq {
   public sprwvn spr_u201D_ = new sprwvn();
   public sprebca spr_u2031_;

   @Override
   public sprtca iterator() {
      return new sprkvba(this.spr_u201D_);
   }

   public int add(Object object) throws Exception {
      CellRange cellrange = this.spr_u2031_.spr_u2532__u3028_/* $VF was: spr┲〨 */().spr_u2551__u3020_/* $VF was: spr║〠 */().spr_u2529__u3027_/* $VF was: spr┩〧 */();
      cellrange.setValue(object);
      return this.spr_u2159__u3004_/* $VF was: spr⅙〄 */(cellrange.spr_u21C7__u3020_/* $VF was: spr⇇〠 */());
   }

   public int add(CellRange cellrange) {
      return this.spr_u2159__u3004_/* $VF was: spr⅙〄 */(cellrange.spr_u21C7__u3020_/* $VF was: spr⇇〠 */());
   }

   public void removeAt(int i) {
      this.spr_u201D_.remove(i);
   }

   public String spr_u2510__u3020_/* $VF was: spr┐〠 */() {
      if (this.spr_u201D_.size() == 0) {
         return "";
      }

      if (this.spr_u201D_.size() == 1) {
         sprolba sprolba = (sprolba)this.spr_u201D_.get(0);
         return new StringBuilder()
            .insert(0, sprolba.spr_u253B__u3004_/* $VF was: spr┻〄 */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
            .append("!")
            .append(spr_u2542__u3020_/* $VF was: spr╂〠 */(sprolba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
            .toString();
      }

      sprolba sprolba = (sprolba)this.spr_u201D_.get(0);
      sprolba sprolbax = (sprolba)this.spr_u201D_.get(0);
      sprolba sprolbaxx = (sprolba)this.spr_u201D_.get(0);
      sprolba sprolbaxxx = (sprolba)this.spr_u201D_.get(0);
      sprolba sprolbaxxxx = (sprolba)this.spr_u201D_.get(0);

      int a;
      for (int l = a = 0; l < this.spr_u201D_.size(); l = ++a) {
         sprolba ax;
         if ((ax = (sprolba)this.spr_u201D_.get(a)).spr_u250E__u2540_/* $VF was: spr┎╀ */() < sprolba.spr_u250E__u2540_/* $VF was: spr┎╀ */()) {
            sprolba = ax;
         }

         if (ax.spr_u250E__u2540_/* $VF was: spr┎╀ */() > sprolbax.spr_u250E__u2540_/* $VF was: spr┎╀ */()) {
            sprolbax = ax;
         }

         if (ax.spr_u21AE__u2541_/* $VF was: spr↮╁ */() < sprolbaxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */()) {
            sprolbaxx = ax;
         }

         if (ax.spr_u21AE__u2541_/* $VF was: spr↮╁ */() > sprolbaxxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */()) {
            sprolbaxxx = ax;
         }

         if ((
               ax.spr_u21AE__u2541_/* $VF was: spr↮╁ */() > sprolbaxxxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */()
                  || ax.spr_u21AE__u2541_/* $VF was: spr↮╁ */() == sprolbaxxxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */()
            )
            && (
               ax.spr_u250E__u2540_/* $VF was: spr┎╀ */() > sprolbaxxxx.spr_u250E__u2540_/* $VF was: spr┎╀ */()
                  || ax.spr_u250E__u2540_/* $VF was: spr┎╀ */() == sprolbaxxxx.spr_u250E__u2540_/* $VF was: spr┎╀ */()
            )) {
            sprolbaxxxx = ax;
         }
      }

      if (sprolba.spr_u250E__u2540_/* $VF was: spr┎╀ */() == sprolbax.spr_u250E__u2540_/* $VF was: spr┎╀ */()
         && sprolbaxxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */() - sprolbaxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */() + 1 == this.spr_u201D_.size()) {
         return new StringBuilder()
            .insert(0, sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */("U"))
            .append(sprolbaxx.spr_u253B__u3004_/* $VF was: spr┻〄 */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
            .append(sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e"))
            .append("!")
            .append(spr_u2542__u3020_/* $VF was: spr╂〠 */(sprolbaxx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
            .append(":")
            .append(spr_u2542__u3020_/* $VF was: spr╂〠 */(sprolbaxxx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
            .toString();
      }

      if (sprolbaxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */() == sprolbax.spr_u21AE__u2541_/* $VF was: spr↮╁ */()
         && sprolbax.spr_u250E__u2540_/* $VF was: spr┎╀ */() - sprolba.spr_u250E__u2540_/* $VF was: spr┎╀ */() + 1 == this.spr_u201D_.size()) {
         return new StringBuilder()
            .insert(0, sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */("U"))
            .append(sprolba.spr_u253B__u3004_/* $VF was: spr┻〄 */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
            .append(sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e"))
            .append("!")
            .append(spr_u2542__u3020_/* $VF was: spr╂〠 */(sprolba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
            .append(":")
            .append(spr_u2542__u3020_/* $VF was: spr╂〠 */(sprolbax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
            .toString();
      }

      if ((sprolbaxxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */() - sprolbaxx.spr_u21AE__u2541_/* $VF was: spr↮╁ */() + 1)
            * (sprolbax.spr_u250E__u2540_/* $VF was: spr┎╀ */() - sprolba.spr_u250E__u2540_/* $VF was: spr┎╀ */() + 1)
         == this.spr_u201D_.size()) {
         return new StringBuilder()
            .insert(0, sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */("U"))
            .append(sprolba.spr_u253B__u3004_/* $VF was: spr┻〄 */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
            .append(sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e"))
            .append("!")
            .append(spr_u2542__u3020_/* $VF was: spr╂〠 */(sprolba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
            .append(":")
            .append(spr_u2542__u3020_/* $VF was: spr╂〠 */(sprolbaxxxx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
            .toString();
      }

      String s = "";

      int j;
      for (int k = j = 0; k < this.spr_u201D_.size(); k = ++j) {
         sprolba ax = (sprolba)this.spr_u201D_.get(j);
         s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(
            s,
            sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */("U")
               + ax.spr_u253B__u3004_/* $VF was: spr┻〄 */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
               + sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e")
               + "!"
               + spr_u2542__u3020_/* $VF was: spr╂〠 */(ax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
         );
         if (this.spr_u201D_.size() > 1 && j < this.spr_u201D_.size() - 1) {
            s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u2555__u232C__uFEFF__u2014_/* $VF was: spr╕⌬﻿— */().spr_u251B__u232C__uFEFF__u2014_/* $VF was: spr┛⌬﻿— */());
         }
      }

      return s;
   }

   public int getCount() {
      return this.spr_u201D_.size();
   }

   public String spr_u2506__u3020_/* $VF was: spr┆〠 */() {
      String s = "";

      Iterator a;
      for (Iterator iterator1 = a = this.iterator(); iterator1.hasNext(); iterator1 = a) {
         CellRange ax = (CellRange)a.next();
         s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, ax.spr_u21C7__u3020_/* $VF was: spr⇇〠 */().spr_u21AE__u250E_/* $VF was: spr↮┎ */() + ' ');
      }

      return sprraia.spr_u252A__u222B__uFEFF__u2014_/* $VF was: spr┪∫﻿— */(s, s.length() - 1);
   }

   public CellRange get(int i) {
      return new CellRange((sprolba)this.spr_u201D_.get(i));
   }

   private static java.lang.String spr_u2542__u3020_(java.lang.String arg0) {
      java.lang.String recoveredValue0 = ((java.lang.String)(arg0)).toUpperCase();
      java.lang.String recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      java.lang.String recoveredValue3 = (java.lang.String)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = ((java.lang.String)(recoveredValue3)).length();
         if (recoveredValue5 >= recoveredValue7) {
            java.lang.String recoveredValue8 = "\u001d";
            java.lang.String recoveredValue9 = com.spire.presentation.packages.sprfql.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
            java.lang.String recoveredValue10 = com.spire.presentation.packages.sprraia.spr_u2522__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue3), (int)(0), (java.lang.String)(recoveredValue9));
            return (java.lang.String)(recoveredValue10);
         } else {
            char recoveredValue11 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue4));
            boolean recoveredValue12 = java.lang.Character.isDigit((char)(recoveredValue11));
            if ((recoveredValue12 ? 1 : 0) == 0) {
               int recoveredValue13 = recoveredValue4 + (1);
               java.lang.String recoveredValue14 = (java.lang.String)(recoveredValue3);
               int recoveredValue15 = (int)(recoveredValue13);
               int recoveredValue16 = (int)(recoveredValue13);
               recoveredValue3 = recoveredValue14;
               recoveredValue4 = recoveredValue15;
               recoveredValue5 = recoveredValue16;
               continue looprecoveredValue6;
            } else {
               java.lang.String recoveredValue17 = "V";
               java.lang.String recoveredValue18 = com.spire.presentation.packages.sprhml.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
               java.lang.String recoveredValue19 = com.spire.presentation.packages.sprraia.spr_u2522__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue3), (int)(recoveredValue4), (java.lang.String)(recoveredValue18));
               java.lang.String recoveredValue20 = recoveredValue19;
               java.lang.String recoveredValue21 = "\u001d";
               java.lang.String recoveredValue22 = com.spire.presentation.packages.sprfql.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
               java.lang.String recoveredValue23 = com.spire.presentation.packages.sprraia.spr_u2522__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue19), (int)(0), (java.lang.String)(recoveredValue22));
               return (java.lang.String)(recoveredValue23);
            }
         }
      }
   }

   private int spr_u2159__u3004_(com.spire.presentation.packages.sprolba arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         com.spire.presentation.packages.sprwvn recoveredValue4 = ((com.spire.presentation.collections.CellRanges)(this)).spr_u201D_;
         int recoveredValue5 = ((com.spire.presentation.packages.sprwvn)(recoveredValue4)).size();
         if (recoveredValue2 >= recoveredValue5) {
            com.spire.presentation.packages.sprwvn recoveredValue6 = ((com.spire.presentation.collections.CellRanges)(this)).spr_u201D_;
            int recoveredValue7 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue6), (java.lang.Object)(arg0));
            return (int)(recoveredValue7);
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue8 = ((com.spire.presentation.collections.CellRanges)(this)).spr_u201D_;
            java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprwvn)(recoveredValue8)).get((int)(recoveredValue1));
            java.lang.Class recoveredValue10 = com.spire.presentation.packages.sprolba.class;
            java.lang.Object recoveredValue11 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue9), (java.lang.Class)(recoveredValue10));
            com.spire.presentation.packages.sprolba recoveredValue12 = (com.spire.presentation.packages.sprolba)((java.lang.Object)(recoveredValue11));
            java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprolba)(recoveredValue12)).spr_u232D__uFEFF__u2014_();
            java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprolba)(arg0)).spr_u232D__uFEFF__u2014_();
            boolean recoveredValue15 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue14));
            if (!((recoveredValue15 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprwvn recoveredValue16 = ((com.spire.presentation.collections.CellRanges)(this)).spr_u201D_;
               java.lang.Object recoveredValue17 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).set((int)(recoveredValue1), (java.lang.Object)(arg0));
               com.spire.presentation.packages.sprwvn recoveredValue18 = ((com.spire.presentation.collections.CellRanges)(this)).spr_u201D_;
               int recoveredValue19 = ((com.spire.presentation.packages.sprwvn)(recoveredValue18)).indexOf((java.lang.Object)(arg0));
               return (int)(recoveredValue19);
            }
            int recoveredValue20 = recoveredValue1 + (1);
            int recoveredValue21 = (int)(recoveredValue20);
            int recoveredValue22 = (int)(recoveredValue20);
            recoveredValue1 = recoveredValue21;
            recoveredValue2 = recoveredValue22;
            continue looprecoveredValue3;
         }
      }
   }
}
